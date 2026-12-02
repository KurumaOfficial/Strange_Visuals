package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.features.visuals.particles.Particle;
import dev.kuruma.features.visuals.particles.ParticleColors;
import dev.kuruma.features.visuals.particles.ParticleLook;
import dev.kuruma.features.visuals.particles.ParticleSystem;
import dev.kuruma.features.visuals.particles.Physics;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * The reference's HitParticles: each hit throws out a burst of particles at the point struck or the
 * target's middle, for one or more ticks, in any mix of eighteen looks and two kinds of motion.
 * Or the sixth style's Particles ({@link ParticleBursts}, ADR-0100) on attacks and totem pops.
 */
public final class HitParticlesFeature extends Feature implements WorldRender.Listener, Attacks.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEX }

    public enum SpawnAt { CENTER, HIT_LOC }

    /** The motions offered here (the engine also has EMERGE, for other features). */
    public enum Motion {
        FALL(Physics.FALL), FLY(Physics.FLY);

        final Physics physics;

        Motion(Physics physics) {
            this.physics = physics;
        }
    }

    /** The variants; style 8's Impact, Shock and Bubble come after the sixth style's bursts, the seventh style's last. */
    public enum Variant { STYLE1, STYLE2, STYLE4, STYLE2_SLASH, STYLE6, IMPACT, SHOCK, BUBBLE, STYLE7 }

    /** How the seventh style's sprites move: thrown out and fading, or falling and bouncing off blocks. */
    public enum Style7Physics { BURST, BOUNCE }

    /** The seventh style's sprites, in its order; the last picks one of the others for each particle. */
    public enum Style7Type { DOLLAR, GLOW, HEART, LIGHTNING, DOT, SNOWFLAKE, STAR, SPARKLE, RANDOM }

    /** Style 2's particles coloured by the colour, or by a shader theme. */
    public enum Style2Style { CUSTOM, THEME }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final ParticleBursts bursts = new ParticleBursts(settings(), () -> variant.value() == Variant.STYLE6,
        () -> this.theme == null ? 0xFFFFFFFF : this.theme.accent());
    private final dev.kuruma.api.client.TotemPops.Listener popListener = entity -> {
        bursts.popped(entity);
        return false;
    };
    private dev.kuruma.api.client.TotemPops pops;
    private final GroupSetting style2Group = settings().when(() -> variant.value() == Variant.STYLE2).group("style2");
    private final BooleanSetting style2Attack = settings().in(style2Group).bool("style2attack", true);
    private final BooleanSetting style2Throw = settings().in(style2Group).bool("style2throw", true);
    private final EnumSetting<Style2Style> style2Style = settings().in(style2Group)
        .enumValue("style2style", Style2Style.class, Style2Style.CUSTOM);
    private final ColorSetting style2Color = settings().in(style2Group)
        .when(() -> style2Style.value() == Style2Style.CUSTOM).color("style2color", 0xFF83A6E8);
    private final EnumSetting<Style2Particles.Type> style2Type = settings().in(style2Group)
        .when(() -> style2Style.value() == Style2Style.CUSTOM)
        .enumValue("style2type", Style2Particles.Type.class, Style2Particles.Type.BLOOM);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group)
        .when(() -> style2Style.value() == Style2Style.THEME)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final FloatSetting style2Size = settings().in(style2Group).floating("style2size", 0.5f, 0.0f, 1.0f);
    private final Style2PlayerParticles style2Particles = new Style2PlayerParticles();
    private final Style2SlashEffect slash = new Style2SlashEffect();
    private ClientLevel slashLevel;
    private final GroupSetting strikeGroup = settings().when(this::strike).group("strike");
    private final ColorSetting strikeColor = settings().in(strikeGroup).color("strikecolor", 0xFFAFC6FF);
    private final FloatSetting strikeSize = settings().in(strikeGroup).steppedFloat("strikesize", 1.0f, 0.3f, 2.5f, 0.05f);
    private final FloatSetting strikeDuration = settings().in(strikeGroup)
        .steppedFloat("strikeduration", 0.5f, 0.2f, 1.5f, 0.05f);
    private final StrikeEffects strikes = new StrikeEffects();
    private final float[] bubbleSpots = new float[StrikeEffects.POOL * 4];
    private final float[] bubblePhases = new float[StrikeEffects.POOL * 4];
    private final org.joml.Matrix4f projectView = new org.joml.Matrix4f();
    private final org.joml.Vector3d frameCamera = new org.joml.Vector3d();
    private dev.kuruma.render.WorldLens bubbleLens;
    private boolean bubbleWarning;
    private dev.kuruma.api.client.WorldProjection projection;
    private ClientLevel strikeLevel;
    private final GroupSetting style7Group = settings().when(() -> variant.value() == Variant.STYLE7).group("style7");
    private final EnumSetting<Style7Physics> style7Physics = settings().in(style7Group)
        .enumValue("style7physics", Style7Physics.class, Style7Physics.BURST);
    private final EnumSetting<Style7Type> style7Type = settings().in(style7Group)
        .enumValue("style7type", Style7Type.class, Style7Type.GLOW);
    private final BooleanSetting style7ClientColor = settings().in(style7Group).bool("style7clientcolor", true);
    private final ColorSetting style7Color = settings().in(style7Group).when(() -> !style7ClientColor.get())
        .color("style7color", 0xFFFFFFFF);
    private final IntSetting style7Count = settings().in(style7Group).integer("style7count", 20, 1, 40);
    private final FloatSetting style7Size = settings().in(style7Group).steppedFloat("style7size", 0.15f, 0.1f, 0.25f, 0.01f);
    private final FloatSetting style7Speed = settings().in(style7Group).steppedFloat("style7speed", 1.5f, 0.6f, 2.0f, 0.05f);
    private final FloatSetting style7Gravity = settings().in(style7Group)
        .when(() -> style7Physics.value() == Style7Physics.BOUNCE).steppedFloat("style7gravity", 4.0f, 0.0f, 4.0f, 0.1f);
    private final FloatSetting style7Lifetime = settings().in(style7Group)
        .steppedFloat("style7lifetime", 0.8f, 0.5f, 2.0f, 0.05f);
    private final Style7Burst style7Burst = new Style7Burst();
    private ClientLevel style7Level;
    private final GroupSetting style4Group = settings().when(() -> variant.value() == Variant.STYLE4).group("style4");
    private final ColorSetting style4Color = settings().in(style4Group).color("style4color", 0xFFFF6464);
    private final IntSetting style4Count = settings().in(style4Group).integer("style4count", 30, 3, 30);
    private final FloatSetting style4Size = settings().in(style4Group).floating("style4size", 0.25f, 0.05f, 0.5f, 2);
    private final FloatSetting style4Lifetime = settings().in(style4Group).floating("style4lifetime", 0.5f, 0.5f, 3f, 1);
    private final FloatSetting style4Spread = settings().in(style4Group).floating("style4spread", 0.15f, 0.02f, 0.15f, 2);
    private final FloatSetting style4Gravity = settings().in(style4Group).floating("style4gravity", 0.012f, 0.005f, 0.03f, 3);
    private final FloatSetting style4Fade = settings().in(style4Group).floating("style4fade", 1f, 0.3f, 2f, 1);
    private final BooleanSetting style4Rainbow = settings().in(style4Group).bool("style4rainbow", false);
    private final Style4Particles style4Particles = new Style4Particles();
    private ClientLevel style4Level;
    private int lastHurtTime;
    private final BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final GroupSetting colors = settings().when(style1).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().when(style1).group("appearance");
    private final MultiSelectSetting<ParticleLook> looks = settings().in(appearance).multiSelect("mode", ParticleLook.class,
        List.of(ParticleLook.values()), List.of(ParticleLook.STARS, ParticleLook.HEARTS, ParticleLook.BLOOM));
    private final MultiSelectSetting<Motion> motions = settings().in(appearance).multiSelect("physics", Motion.class,
        List.of(Motion.FALL, Motion.FLY), List.of(Motion.FLY));
    private final FloatSetting scale = settings().in(appearance).floating("scale", 3, 1, 10);
    private final GroupSetting behavior = settings().when(style1).group("behavior");
    private final FloatSetting lifetime = settings().in(behavior).floating("lifetime", 2, 1, 15);
    private final FloatSetting speed = settings().in(behavior).floating("speed", 2, 1, 20);
    private final GroupSetting spawn = settings().when(style1).group("spawn");
    private final EnumSetting<SpawnAt> spawnAt = settings().in(spawn).enumValue("spawnloc", SpawnAt.class, SpawnAt.HIT_LOC);
    private final BooleanSetting showSelf = settings().in(spawn).bool("showself", true);
    private final BooleanSetting onlyCrits = settings().in(spawn).bool("onlycrits", false);
    private final IntSetting amount = settings().in(spawn).integer("amount", 2, 1, 5);
    private final IntSetting frequency = settings().in(spawn).integer("spawnfrequency", 1, 1, 10);
    private final FloatSetting linkDistance = settings().when(() -> style1.getAsBoolean() && looks.contains(ParticleLook.NETWORK))
        .floating("linkdistance", 3, 1, 10);

    private final ParticleSystem style4 = new ParticleSystem();
    private final List<Emitter> emitters = new ArrayList<>();
    private boolean lastAttackCrit;
    private WorldRender world;
    private Attacks attacks;
    private Overrides overrides;
    private ClientTheme theme;

    public HitParticlesFeature() {
        super("hitparticles", FeatureCategory.PARTICLES);
        variant.addListener(selected -> {
            resetSlash(null);
            resetStrikes(null);
            bursts.clear();
            style7Burst.clear();
            if (selected == Variant.STYLE2_SLASH || strike(selected)) {
                style4.clear();
                emitters.clear();
                style2Particles.clear();
                resetStyle4(null);
            }
        });
    }

    private Style2PlayerParticles.Look style2Look() {
        return new Style2PlayerParticles.Look(style2Attack.get(), style2Throw.get(),
            style2Style.value() == Style2Style.THEME ? shaderTheme.value() : null, style2Color.get(), style2Type.value(),
            style2Size.get(), EffectLimits.of(overrides).particles(1) == 0 ? 0 : EffectLimits.of(overrides).particleMultiplier());
    }

    /** Style 2's burst comes when the hit is seen to land. */
    @Override
    public void landed(Attacks.Hit hit) {
        if (variant.value() == Variant.STYLE2) {
            style2Particles.landed(hit.target(), style2Look());
        } else if (variant.value() == Variant.STYLE2_SLASH) {
            slashHit(hit);
        }
    }

    private void slashHit(Attacks.Hit hit) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        var target = hit.target();
        if (player == null || minecraft.level == null || target.level() != minecraft.level
            || target.isRemoved() || target.isSpectator() || target.isInvisible() || target.isInvisibleTo(player)
            || !player.hasLineOfSight(target) || EffectLimits.of(overrides).particles(1) == 0) {
            return;
        }
        if (slashLevel != minecraft.level) {
            resetSlash(minecraft.level);
        }
        Vec3 eye = player.getEyePosition();
        var bounds = target.getBoundingBox();
        Vec3 point = minecraft.hitResult instanceof EntityHitResult aim && aim.getEntity() == target
            ? aim.getLocation()
            : bounds.clip(eye, bounds.getCenter()).orElseGet(bounds::getCenter);
        slash.add(eye, point, hit.strength(), theme.accent(), System.nanoTime());
    }

    private boolean strike() {
        return strike(variant.value());
    }

    private static boolean strike(Variant selected) {
        return selected == Variant.IMPACT || selected == Variant.SHOCK || selected == Variant.BUBBLE;
    }

    /** Impact, Shock and Bubble mark the blow as it is sent, where the crosshair meets the target. */
    private void strikeAttack(Entity target) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || target.level() != minecraft.level || target.isRemoved()
            || target.isSpectator() || target.isInvisible() || target.isInvisibleTo(player)
            || !player.hasLineOfSight(target) || EffectLimits.of(overrides).particles(1) == 0) {
            return;
        }
        if (strikeLevel != minecraft.level) {
            resetStrikes(minecraft.level);
        }
        Vec3 point = minecraft.hitResult instanceof EntityHitResult aim && aim.getEntity() == target
            ? aim.getLocation()
            : target.position().add(0.0, target.getBbHeight() * 0.6, 0.0);
        strikes.add(player.getEyePosition(), point, player.getAttackStrengthScale(0.5f));
    }

    private void resetStrikes(ClientLevel level) {
        strikes.clear();
        strikeLevel = level;
        if (bubbleLens != null) {
            bubbleLens.close();
            bubbleLens = null;
        }
    }

    private void resetSlash(ClientLevel level) {
        slash.clear();
        slashLevel = level;
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        attacks = services.require(Attacks.class);
        overrides = services.require(Overrides.class);
        projection = services.require(dev.kuruma.api.client.WorldProjection.class);
        pops = services.require(dev.kuruma.api.client.TotemPops.class);
        world.addListener(this);
        attacks.addListener(this);
        pops.addListener(popListener);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (attacks != null) {
            attacks.removeListener(this);
        }
        if (pops != null) {
            pops.removeListener(popListener);
        }
        world = null;
        attacks = null;
        pops = null;
        bursts.clear();
        style4.clear();
        emitters.clear();
        style2Particles.clear();
        resetSlash(null);
        resetStrikes(null);
        resetStyle4(null);
        style7Burst.clear();
        style7Level = null;
    }

    /** The vanilla critical-hit conditions, read before the attack is sent. */
    private static boolean critical(LocalPlayer player) {
        return player.getAttackStrengthScale(0.5f) > 0.9f && player.fallDistance > 0 && !player.onGround()
            && !player.onClimbable() && !player.isInWater() && !player.hasEffect(MobEffects.BLINDNESS)
            && !player.isPassenger() && !player.isSprinting();
    }

    @Override
    public void beforeAttack(Entity target) {
        if (strike()) {
            strikeAttack(target);
            return;
        }
        if (variant.value() == Variant.STYLE2_SLASH) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && player.getAttackStrengthScale(0.5f) > 0.9f) {
            lastAttackCrit = critical(player);
        }
    }

    @Override
    public void afterAttack(Entity target) {
        if (variant.value() == Variant.STYLE2_SLASH || strike()) {
            return;
        }
        if (variant.value() == Variant.STYLE6) {
            bursts.attacked(target, overrides);
            return;
        }
        if (variant.value() == Variant.STYLE7) {
            style7Attacked(target);
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (target == null || minecraft.player == null) {
            return;
        }
        if (variant.value() == Variant.STYLE4) {
            if (style4Level != minecraft.level) {
                resetStyle4(minecraft.level);
            }
            if (target.isAlive() && !target.isInvisible() && !target.isSpectator()
                && MarkRange.within(minecraft.player.distanceToSqr(target)) && minecraft.player.hasLineOfSight(target)) {
                style4Burst(target);
            }
            return;
        }
        if (variant.value() == Variant.STYLE2 || !showSelf.get() && target == minecraft.player
            || onlyCrits.get() && !lastAttackCrit) {
            return;
        }
        Vec3 at = target.position().add(0, target.getBbHeight() / 2.0, 0);
        if (spawnAt.value() == SpawnAt.HIT_LOC && minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() == target) {
            at = hit.getLocation();
        }
        emitters.add(new Emitter(at, frequency.get()));
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (variant.value() == Variant.STYLE2_SLASH) {
            if (slashLevel != minecraft.level) {
                resetSlash(minecraft.level);
            }
            return;
        }
        if (strike()) {
            if (strikeLevel != minecraft.level) {
                resetStrikes(minecraft.level);
            }
            return;
        }
        if (variant.value() == Variant.STYLE6) {
            bursts.tick(overrides);
            return;
        }
        if (variant.value() == Variant.STYLE7) {
            if (style7Level != minecraft.level) {
                style7Burst.clear();
                style7Level = minecraft.level;
            }
            return;
        }
        if (variant.value() == Variant.STYLE4) {
            style4.clear();
            emitters.clear();
            style2Particles.clear();
            if (style4Level != minecraft.level) {
                resetStyle4(minecraft.level);
            }
            if (player != null) {
                if (player.hurtTime > lastHurtTime && !player.isInvisible() && !player.isSpectator()) {
                    style4Burst(player);
                }
                lastHurtTime = player.hurtTime;
            }
            return;
        }
        if (style4Level != null) {
            resetStyle4(null);
        }
        style4.tick();
        if (variant.value() == Variant.STYLE2 && EffectLimits.of(overrides).particles(1) > 0) {
            style2Particles.tick(style2Look());
        } else {
            style2Particles.clear();
        }
        if (player != null && player.getAttackStrengthScale(0.5f) > 0.9f) {
            lastAttackCrit = critical(player);
        }
        for (Emitter emitter : emitters) {
            emit(emitter.at);
            emitter.ticksLeft--;
        }
        emitters.removeIf(emitter -> emitter.ticksLeft <= 0);
    }

    private void resetStyle4(ClientLevel level) {
        style4Particles.clear();
        style4Level = level;
        lastHurtTime = 0;
    }

    private void style4Burst(Entity entity) {
        int count = EffectLimits.of(overrides).particles(style4Count.get());
        if (count > 0) {
            style4Particles.burst(entity.getX(), entity.getY() + entity.getBbHeight() / 2.0, entity.getZ(), count,
                style4Spread.get(), style4Gravity.get());
        }
    }

    /** The seventh style's burst: from the point struck, or the target's middle, when the blow is sent. */
    private void style7Attacked(Entity target) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || target == null || target.level() != minecraft.level
            || target.isSpectator() || target.isInvisible() || target.isInvisibleTo(player)
            || player.distanceToSqr(target) > MarkRange.SQUARED || !player.hasLineOfSight(target)) {
            return;
        }
        int count = EffectLimits.of(overrides).particles(style7Count.get());
        if (count <= 0) {
            return;
        }
        if (style7Level != minecraft.level) {
            style7Burst.clear();
            style7Level = minecraft.level;
        }
        Vec3 at = minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() == target
            ? hit.getLocation()
            : target.position().add(0.0, target.getBbHeight() * 0.5, 0.0);
        Style7Type type = style7Type.value();
        style7Burst.spawn(style7Physics.value() == Style7Physics.BOUNCE ? Style7Burst.Physics.BOUNCE : Style7Burst.Physics.BURST,
            System.nanoTime(), at.x, at.y, at.z, count, style7Speed.get(), style7Gravity.get(), style7Lifetime.get(),
            style7Size.get(), type == Style7Type.RANDOM ? -1 : type.ordinal(), Style7Type.RANDOM.ordinal());
    }

    private void renderStyle7(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        LocalPlayer player = minecraft.player;
        if (level == null || player == null || style7Level != level || EffectLimits.of(overrides).particles(1) == 0) {
            // As the reference, particles already made go when particles are turned off.
            style7Burst.clear();
            style7Level = level;
            return;
        }
        style7Burst.update(System.nanoTime(), (x0, y0, z0, x1, y1, z1) -> {
            var result = level.clip(new net.minecraft.world.level.ClipContext(new Vec3(x0, y0, z0), new Vec3(x1, y1, z1),
                net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE,
                player));
            if (result.getType() == net.minecraft.world.phys.HitResult.Type.MISS) {
                return null;
            }
            var face = result.getDirection();
            return new Style7Burst.Hit(result.getLocation().x, result.getLocation().y, result.getLocation().z,
                face.getStepX(), face.getStepY(), face.getStepZ());
        });
        if (style7Burst.isEmpty()) {
            return;
        }
        int rgb = style7ClientColor.get() ? theme.accent() : style7Color.get();
        Style7Particles.draw(context, minecraft.gameRenderer.getMainCamera(), style7Burst.particles(), rgb);
    }

    private void emit(Vec3 at) {
        List<ParticleLook> chosen = looks.value().selected();
        List<Motion> moving = motions.value().selected();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        float spread = speed.get() * 0.05f;
        int count = EffectLimits.of(overrides).particles(amount.get());
        for (int i = 0; i < count; i++) {
            ParticleLook look = chosen.isEmpty() ? ParticleLook.STARS : chosen.get(random.nextInt(chosen.size()));
            Physics physics = look == ParticleLook.NETWORK ? Physics.FLY
                : moving.isEmpty() ? Physics.FALL : moving.get(random.nextInt(moving.size())).physics;
            style4.add(new Particle(look, physics, at.x, at.y, at.z, lifetime.get(), scale.get()).burst(spread));
        }
    }

    private int[] palette() {
        if (!custom()) {
            return null;
        }
        int count = colorCount.value().ordinal() + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    @Override
    public void render(WorldRender.Context context) {
        if (strike()) {
            renderStrikes(context);
            return;
        }
        if (variant.value() == Variant.STYLE6) {
            bursts.render(context, overrides);
            return;
        }
        if (variant.value() == Variant.STYLE7) {
            renderStyle7(context);
            return;
        }
        if (variant.value() == Variant.STYLE2_SLASH) {
            var level = Minecraft.getInstance().level;
            if (slashLevel != level) {
                resetSlash(level);
            }
            if (EffectLimits.of(overrides).particles(1) == 0) {
                slash.clear();
            } else {
                slash.render(context, System.nanoTime());
            }
            return;
        }
        if (variant.value() == Variant.STYLE4) {
            Minecraft minecraft = Minecraft.getInstance();
            if (style4Level == null || minecraft.level != style4Level || EffectLimits.of(overrides).particles(1) == 0) {
                style4Particles.clear();
            } else {
                style4Particles.render(context, minecraft.gameRenderer.getMainCamera(), style4Lifetime.get(), style4Size.get(),
                    style4Fade.get(), style4Color.get(), style4Rainbow.get(), true);
            }
            return;
        }
        if (EffectLimits.of(overrides).particles(1) == 0) {
            // As the reference, particles already made go when particles are turned off.
            style4.clear();
            emitters.clear();
            style2Particles.clear();
        }
        if (!style2Particles.isEmpty()) {
            style2Particles.render(context);
        }
        if (style4.isEmpty()) {
            return;
        }
        style4.linkDistance(linkDistance.get());
        style4.render(context, new ParticleColors(theme.accent(), palette(),
            colorAnimation.value() == ColorAnimation.VERTEX, System.currentTimeMillis()));
    }

    private void renderStrikes(WorldRender.Context context) {
        strikes.advance(System.nanoTime());
        if (strikeLevel != Minecraft.getInstance().level) {
            resetStrikes(Minecraft.getInstance().level);
        }
        if (EffectLimits.of(overrides).particles(1) == 0) {
            strikes.clear();
            return;
        }
        int color = strikeColor.get();
        if (variant.value() == Variant.BUBBLE) {
            renderBubbles(context, color);
            return;
        }
        strikes.render(context, variant.value() == Variant.SHOCK ? StrikeEffects.Style.SHOCK : StrikeEffects.Style.IMPACT,
            color, (color >>> 24) / 255.0f, strikeSize.get(), strikeDuration.get());
    }

    /** Bubbles refract the world drawn so far; as the reference, their film does not move (clock 0). */
    private void renderBubbles(WorldRender.Context context, int color) {
        int count = strikes.bubbles(context.camera(), strikeSize.get(), strikeDuration.get(), bubbleSpots, bubblePhases);
        if (count == 0 || projection == null || !projection.lastFrame(projectView, frameCamera)) {
            return;
        }
        if (bubbleLens == null) {
            bubbleLens = new dev.kuruma.render.WorldLens(dev.kuruma.render.WorldLens.Kind.BUBBLE);
        }
        try {
            bubbleLens.draw(Minecraft.getInstance().getMainRenderTarget(), projectView, 0.0f, color, bubbleSpots, bubblePhases,
                count);
        } catch (RuntimeException exception) {
            if (!bubbleWarning) {
                bubbleWarning = true;
                org.slf4j.LoggerFactory.getLogger("kuruma/hitparticles").warn("Could not draw hit bubbles", exception);
            }
        }
    }

    private static final class Emitter {
        final Vec3 at;
        int ticksLeft;

        Emitter(Vec3 at, int ticks) {
            this.at = at;
            this.ticksLeft = ticks;
        }
    }
}
