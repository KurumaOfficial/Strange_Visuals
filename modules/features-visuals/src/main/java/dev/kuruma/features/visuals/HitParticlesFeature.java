package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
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

    /** Effects from SOUP, Strange Legacy, System and Strange 2.0 (Slash, Impact, Shock, Bubble). */
    public enum Variant { SOUP, STRANGE, SYSTEM, STRANGE_SLASH, IMPACT, SHOCK, BUBBLE }

    /** Strange's particles coloured by the colour, or by a shader theme. */
    public enum StrangeStyle { CUSTOM, THEME }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final GroupSetting strangeGroup = settings().when(() -> variant.value() == Variant.STRANGE).group("strange");
    private final BooleanSetting strangeAttack = settings().in(strangeGroup).bool("strangeattack", true);
    private final BooleanSetting strangeThrow = settings().in(strangeGroup).bool("strangethrow", true);
    private final EnumSetting<StrangeStyle> strangeStyle = settings().in(strangeGroup)
        .enumValue("strangestyle", StrangeStyle.class, StrangeStyle.CUSTOM);
    private final ColorSetting strangeColor = settings().in(strangeGroup)
        .when(() -> strangeStyle.value() == StrangeStyle.CUSTOM).color("strangecolor", 0xFF83A6E8);
    private final EnumSetting<StrangeParticles.Type> strangeType = settings().in(strangeGroup)
        .when(() -> strangeStyle.value() == StrangeStyle.CUSTOM)
        .enumValue("strangetype", StrangeParticles.Type.class, StrangeParticles.Type.BLOOM);
    private final EnumSetting<StrangeShaderTheme> shaderTheme = settings().in(strangeGroup)
        .when(() -> strangeStyle.value() == StrangeStyle.THEME)
        .enumValue("shadertheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);
    private final FloatSetting strangeSize = settings().in(strangeGroup).floating("strangesize", 0.5f, 0.0f, 1.0f);
    private final StrangePlayerParticles strangeParticles = new StrangePlayerParticles();
    private final StrangeSlashEffect slash = new StrangeSlashEffect();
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
    private dev.kuruma.render.WorldLens bubbleLens;
    private boolean bubbleWarning;
    private dev.kuruma.api.client.WorldProjection projection;
    private ClientLevel strikeLevel;
    private final GroupSetting systemGroup = settings().when(() -> variant.value() == Variant.SYSTEM).group("system");
    private final ColorSetting systemColor = settings().in(systemGroup).color("systemcolor", 0xFFFF6464);
    private final IntSetting systemCount = settings().in(systemGroup).integer("systemcount", 30, 3, 30);
    private final FloatSetting systemSize = settings().in(systemGroup).floating("systemsize", 0.25f, 0.05f, 0.5f, 2);
    private final FloatSetting systemLifetime = settings().in(systemGroup).floating("systemlifetime", 0.5f, 0.5f, 3f, 1);
    private final FloatSetting systemSpread = settings().in(systemGroup).floating("systemspread", 0.15f, 0.02f, 0.15f, 2);
    private final FloatSetting systemGravity = settings().in(systemGroup).floating("systemgravity", 0.012f, 0.005f, 0.03f, 3);
    private final FloatSetting systemFade = settings().in(systemGroup).floating("systemfade", 1f, 0.3f, 2f, 1);
    private final BooleanSetting systemRainbow = settings().in(systemGroup).bool("systemrainbow", false);
    private final SystemParticles systemParticles = new SystemParticles();
    private ClientLevel systemLevel;
    private int lastHurtTime;
    private final BooleanSupplier soup = () -> variant.value() == Variant.SOUP;
    private final GroupSetting colors = settings().when(soup).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().when(soup).group("appearance");
    private final MultiSelectSetting<ParticleLook> looks = settings().in(appearance).multiSelect("mode", ParticleLook.class,
        List.of(ParticleLook.values()), List.of(ParticleLook.STARS, ParticleLook.HEARTS, ParticleLook.BLOOM));
    private final MultiSelectSetting<Motion> motions = settings().in(appearance).multiSelect("physics", Motion.class,
        List.of(Motion.FALL, Motion.FLY), List.of(Motion.FLY));
    private final FloatSetting scale = settings().in(appearance).floating("scale", 3, 1, 10);
    private final GroupSetting behavior = settings().when(soup).group("behavior");
    private final FloatSetting lifetime = settings().in(behavior).floating("lifetime", 2, 1, 15);
    private final FloatSetting speed = settings().in(behavior).floating("speed", 2, 1, 20);
    private final GroupSetting spawn = settings().when(soup).group("spawn");
    private final EnumSetting<SpawnAt> spawnAt = settings().in(spawn).enumValue("spawnloc", SpawnAt.class, SpawnAt.HIT_LOC);
    private final BooleanSetting showSelf = settings().in(spawn).bool("showself", true);
    private final BooleanSetting onlyCrits = settings().in(spawn).bool("onlycrits", false);
    private final IntSetting amount = settings().in(spawn).integer("amount", 2, 1, 5);
    private final IntSetting frequency = settings().in(spawn).integer("spawnfrequency", 1, 1, 10);
    private final FloatSetting linkDistance = settings().when(() -> soup.getAsBoolean() && looks.contains(ParticleLook.NETWORK))
        .floating("linkdistance", 3, 1, 10);

    private final ParticleSystem system = new ParticleSystem();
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
            if (selected == Variant.STRANGE_SLASH || strike(selected)) {
                system.clear();
                emitters.clear();
                strangeParticles.clear();
                resetSystem(null);
            }
        });
    }

    private StrangePlayerParticles.Look strangeLook() {
        return new StrangePlayerParticles.Look(strangeAttack.get(), strangeThrow.get(),
            strangeStyle.value() == StrangeStyle.THEME ? shaderTheme.value() : null, strangeColor.get(), strangeType.value(),
            strangeSize.get(), EffectLimits.of(overrides).particles(1) == 0 ? 0 : EffectLimits.of(overrides).particleMultiplier());
    }

    /** Strange's burst comes when the hit is seen to land. */
    @Override
    public void landed(Attacks.Hit hit) {
        if (variant.value() == Variant.STRANGE) {
            strangeParticles.landed(hit.target(), strangeLook());
        } else if (variant.value() == Variant.STRANGE_SLASH) {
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

    /** Impact and Shock mark the blow as it is sent, where the crosshair meets the target. */
    private void strikeAttack(Entity target) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || target.level() != minecraft.level || target.isRemoved()
            || target.isInvisibleTo(player) || EffectLimits.of(overrides).particles(1) == 0) {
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
        world.addListener(this);
        attacks.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (attacks != null) {
            attacks.removeListener(this);
        }
        world = null;
        attacks = null;
        system.clear();
        emitters.clear();
        strangeParticles.clear();
        resetSlash(null);
        resetStrikes(null);
        resetSystem(null);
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
        if (variant.value() == Variant.STRANGE_SLASH) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && player.getAttackStrengthScale(0.5f) > 0.9f) {
            lastAttackCrit = critical(player);
        }
    }

    @Override
    public void afterAttack(Entity target) {
        if (variant.value() == Variant.STRANGE_SLASH || strike()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (target == null || minecraft.player == null) {
            return;
        }
        if (variant.value() == Variant.SYSTEM) {
            if (systemLevel != minecraft.level) {
                resetSystem(minecraft.level);
            }
            if (target.isAlive() && !target.isInvisible() && !target.isSpectator()
                && minecraft.player.distanceToSqr(target) <= 400.0 && minecraft.player.hasLineOfSight(target)) {
                systemBurst(target);
            }
            return;
        }
        if (variant.value() == Variant.STRANGE || !showSelf.get() && target == minecraft.player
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
        if (variant.value() == Variant.STRANGE_SLASH) {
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
        if (variant.value() == Variant.SYSTEM) {
            system.clear();
            emitters.clear();
            strangeParticles.clear();
            if (systemLevel != minecraft.level) {
                resetSystem(minecraft.level);
            }
            if (player != null) {
                if (player.hurtTime > lastHurtTime && !player.isInvisible() && !player.isSpectator()) {
                    systemBurst(player);
                }
                lastHurtTime = player.hurtTime;
            }
            return;
        }
        if (systemLevel != null) {
            resetSystem(null);
        }
        system.tick();
        if (variant.value() == Variant.STRANGE && EffectLimits.of(overrides).particles(1) > 0) {
            strangeParticles.tick(strangeLook());
        } else {
            strangeParticles.clear();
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

    private void resetSystem(ClientLevel level) {
        systemParticles.clear();
        systemLevel = level;
        lastHurtTime = 0;
    }

    private void systemBurst(Entity entity) {
        int count = EffectLimits.of(overrides).particles(systemCount.get());
        if (count > 0) {
            systemParticles.burst(entity.getX(), entity.getY() + entity.getBbHeight() / 2.0, entity.getZ(), count,
                systemSpread.get(), systemGravity.get());
        }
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
            system.add(new Particle(look, physics, at.x, at.y, at.z, lifetime.get(), scale.get()).burst(spread));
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
        if (variant.value() == Variant.STRANGE_SLASH) {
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
        if (variant.value() == Variant.SYSTEM) {
            Minecraft minecraft = Minecraft.getInstance();
            if (systemLevel == null || minecraft.level != systemLevel || EffectLimits.of(overrides).particles(1) == 0) {
                systemParticles.clear();
            } else {
                systemParticles.render(context, minecraft.gameRenderer.getMainCamera(), systemLifetime.get(), systemSize.get(),
                    systemFade.get(), systemColor.get(), systemRainbow.get(), true);
            }
            return;
        }
        if (EffectLimits.of(overrides).particles(1) == 0) {
            // As the reference, particles already made go when particles are turned off.
            system.clear();
            emitters.clear();
            strangeParticles.clear();
        }
        if (!strangeParticles.isEmpty()) {
            strangeParticles.render(context);
        }
        if (system.isEmpty()) {
            return;
        }
        system.linkDistance(linkDistance.get());
        system.render(context, new ParticleColors(theme.accent(), palette(),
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
        if (count == 0 || projection == null || !projection.projectView(projectView)) {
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
