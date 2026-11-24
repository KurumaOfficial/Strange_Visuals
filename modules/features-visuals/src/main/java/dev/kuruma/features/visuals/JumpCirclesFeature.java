package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.Easing;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Jumps;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.TotemPops;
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
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * The reference's JumpCircles: each jump leaves a glowing ring on the ground that grows in, stays,
 * fades out and turns slowly meanwhile. The ring is one of four textures added onto the scene,
 * coloured by the accent or by custom colours, as one flowing colour or running round its corners.
 * Or Strange Visuals' JumpCircle ({@link StrangeJumpCircles}): a spinning circle and a ground scan, on
 * a jump, a totem pop or a kill. Or the sixth style's ({@link RippleJumps}, ADR-0100): a growing
 * circle, a particle burst or a wave through the blocks around.
 */
public final class JumpCirclesFeature extends Feature implements WorldRender.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEXES }

    public enum AnimationType { FADE, SCALE, BOTH }

    public enum Variant { SOUP, STRANGE, SYSTEM, STYLE6 }

    public enum SystemMode { PARTICLES, WAVES }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final RippleJumps ripples = new RippleJumps(settings(), () -> variant.value() == Variant.STYLE6,
        () -> this.theme == null ? 0xFFFFFFFF : this.theme.accent());
    private final BooleanSupplier soup = () -> variant.value() == Variant.SOUP;
    private final BooleanSupplier strange = () -> variant.value() == Variant.STRANGE;
    private final GroupSetting colors = settings().when(soup).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().when(soup).group("appearance");
    private final EnumSetting<RingTexture> circleStyle = settings().in(appearance).enumValue("circlestyle", RingTexture.class, RingTexture.DEFAULT);
    private final EnumSetting<AnimationType> animationType = settings().in(appearance).enumValue("animationtype", AnimationType.class, AnimationType.BOTH);
    private final GroupSetting duration = settings().when(soup).group("duration");
    private final FloatSetting appearDuration = settings().in(duration).floating("appearduration", 1.0f, 0.1f, 3.0f);
    private final FloatSetting existDuration = settings().in(duration).floating("existduration", 1.5f, 0.1f, 3.0f);
    private final FloatSetting disappearDuration = settings().in(duration).floating("disappearduration", 1.0f, 0.1f, 3.0f);
    private final GroupSetting animation = settings().when(soup).group("animation");
    private final EnumSetting<Easing> appearEasing = settings().in(animation).enumValue("appearinterpolation", Easing.class, Easing.BOUNCE);
    private final EnumSetting<Easing> disappearEasing = settings().in(animation).enumValue("disappearinterpolation", Easing.class, Easing.SMOOTH);
    private final FloatSetting rotateSpeed = settings().in(animation).floating("rotatespeed", 2.0f, 0.5f, 5.0f);
    private final FloatSetting circleScale = settings().in(animation).floating("circlescale", 1.0f, 0.5f, 3.0f);
    // Strange Visuals' JumpCircle, with its defaults.
    private final GroupSetting strangeGroup = settings().when(strange).group("strange");
    private final EnumSetting<StrangeJumpCircles.Effect> effect = settings().in(strangeGroup)
        .enumValue("effect", StrangeJumpCircles.Effect.class, StrangeJumpCircles.Effect.BOTH);
    private final BooleanSetting jumpTrigger = settings().in(strangeGroup).bool("triggerjump", true);
    private final BooleanSetting onTotem = settings().in(strangeGroup).bool("triggertotem", true);
    private final BooleanSetting onKill = settings().in(strangeGroup).bool("triggerkill", false);
    private final ColorSetting strangeColor = settings().in(strangeGroup).color("strangecolor", 0xFF83A6E8);
    private final ColorSetting strangeAccent = settings().in(strangeGroup).color("strangeaccent", 0xFFFFFFFF);
    private final BooleanSetting shaderColors = settings().in(strangeGroup).bool("shadercolors", false);
    private final EnumSetting<StrangeShaderTheme> shaderTheme = settings().in(strangeGroup).when(shaderColors::get)
        .enumValue("shadertheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);
    private final FloatSetting strangeRadius = settings().in(strangeGroup)
        .when(() -> effect.value() != StrangeJumpCircles.Effect.SCAN).floating("strangeradius", 1.0f, 0.55f, 2.5f);
    private final BooleanSupplier scanShown = () -> effect.value() != StrangeJumpCircles.Effect.CIRCLE;
    private final FloatSetting scanRadius = settings().in(strangeGroup).when(scanShown).floating("scanradius", 14, 6, 28);
    private final FloatSetting scanWidth = settings().in(strangeGroup).when(scanShown).floating("scanwidth", 1.4f, 0.4f, 3.5f);
    private final FloatSetting scanLifetime = settings().in(strangeGroup).when(scanShown).floating("scanlifetime", 1.2f, 0.5f, 3.0f);
    private final IntSetting scanSegments = settings().in(strangeGroup).when(scanShown).integer("scansegments", 56, 24, 96);
    private final FloatSetting scanWave = settings().in(strangeGroup).when(scanShown).floating("scanwave", 0.18f, 0.0f, 0.6f);
    private final StrangeJumpCircles strangeCircles = new StrangeJumpCircles();
    private final GroupSetting systemGroup = settings().when(() -> variant.value() == Variant.SYSTEM).group("system");
    private final EnumSetting<SystemMode> systemMode = settings().in(systemGroup)
        .enumValue("systemmode", SystemMode.class, SystemMode.PARTICLES);
    private final BooleanSupplier systemStars = () -> systemMode.value() == SystemMode.PARTICLES;
    private final BooleanSupplier systemWave = () -> systemMode.value() == SystemMode.WAVES;
    private final IntSetting systemCount = settings().in(systemGroup).when(systemStars).integer("systemcount", 30, 5, 50);
    private final FloatSetting systemSize = settings().in(systemGroup).when(systemStars)
        .floating("systemsize", 0.3f, 0.05f, 0.5f, 2);
    private final FloatSetting systemLifetime = settings().in(systemGroup).when(systemStars)
        .floating("systemlifetime", 2f, 0.5f, 5f, 1);
    private final FloatSetting systemSpeed = settings().in(systemGroup).when(systemStars)
        .floating("systemspeed", 0.1f, 0.05f, 0.5f, 2);
    private final BooleanSetting systemRainbow = settings().in(systemGroup).when(systemStars).bool("systemrainbow", false);
    private final ColorSetting systemStarColor = settings().in(systemGroup).when(systemStars).color("systemstarcolor", 0xFF64C8FF);
    private final ColorSetting systemWaveColor = settings().in(systemGroup).when(systemWave).color("systemwavecolor", 0xFF55AAFF);
    private final FloatSetting systemDuration = settings().in(systemGroup).when(systemWave)
        .steppedFloat("systemduration", 1000f, 300f, 1500f, 100f);
    private final IntSetting systemRadius = settings().in(systemGroup).when(systemWave).integer("systemradius", 8, 3, 10);
    private final FloatSetting systemWidth = settings().in(systemGroup).when(systemWave)
        .steppedFloat("systemwidth", 2f, 0.5f, 3f, 0.5f);
    private final BooleanSetting systemGlow = settings().in(systemGroup).when(systemWave).bool("systemglow", false);
    private final FloatSetting systemAppear = settings().in(systemGroup).when(systemWave)
        .steppedFloat("systemappear", 150f, 50f, 500f, 50f);
    private final FloatSetting systemDisappear = settings().in(systemGroup).when(systemWave)
        .steppedFloat("systemdisappear", 300f, 100f, 800f, 50f);
    private final SystemParticles systemParticles = new SystemParticles();
    private final SystemJumpWaves systemWaves = new SystemJumpWaves();
    private ClientLevel systemLevel;
    private Overrides overrides;
    private final TotemPops.Listener popListener = this::popped;
    private final Attacks.Listener killListener = new Attacks.Listener() {
        @Override
        public void landed(Attacks.Hit hit) {
            if (variant.value() == Variant.STRANGE && onKill.get() && hit.killed()) {
                strangeCircles.spawn(hit.target().position().add(0.0, 0.04, 0.0), look());
            }
        }
    };
    private TotemPops pops;
    private Attacks attacks;

    private final List<Circle> circles = new ArrayList<>();
    private final Rings rings = new Rings();
    private final org.joml.Quaternionf orientation = new org.joml.Quaternionf();
    private final Runnable onJump = this::jumped;
    private Jumps jumps;
    private WorldRender world;
    private ClientTheme theme;

    public JumpCirclesFeature() {
        super("jumpcircles", FeatureCategory.VISUALS);
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        overrides = services.require(Overrides.class);
        jumps = services.require(Jumps.class);
        world = services.require(WorldRender.class);
        pops = services.require(TotemPops.class);
        attacks = services.require(Attacks.class);
        jumps.addListener(onJump);
        world.addListener(this);
        pops.addListener(popListener);
        attacks.addListener(killListener);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (jumps != null) {
            jumps.removeListener(onJump);
        }
        if (world != null) {
            world.removeListener(this);
        }
        if (pops != null) {
            pops.removeListener(popListener);
        }
        if (attacks != null) {
            attacks.removeListener(killListener);
        }
        jumps = null;
        world = null;
        pops = null;
        attacks = null;
        circles.clear();
        strangeCircles.clear();
        ripples.clear();
        resetSystem(null);
    }

    private StrangeJumpCircles.Look look() {
        return new StrangeJumpCircles.Look(effect.value(), strangeColor.get(), strangeAccent.get(),
            shaderColors.get() ? shaderTheme.value() : null, strangeRadius.get(), scanRadius.get(), scanWidth.get(),
            scanLifetime.get(), scanSegments.get(), scanWave.get());
    }

    private boolean popped(Entity entity) {
        if (variant.value() == Variant.STRANGE && onTotem.get() && entity != null) {
            strangeCircles.spawn(entity.position().add(0.0, 0.04, 0.0), look());
        }
        return false;
    }

    private void jumped() {
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (variant.value() == Variant.STYLE6) {
            ripples.jumped(overrides);
            return;
        }
        if (variant.value() == Variant.SYSTEM) {
            if (player == null || minecraft.level == null || player.isSpectator()) {
                return;
            }
            if (systemLevel != minecraft.level) {
                resetSystem(minecraft.level);
            }
            int amount = EffectLimits.of(overrides).particles(systemCount.get());
            if (amount > 0) {
                if (systemStars.getAsBoolean()) {
                    systemParticles.launchRing(player.getX(), player.getY(), player.getZ(), amount, systemSpeed.get());
                } else {
                    BlockPos ground = BlockPos.containing(player.getX(), player.getY() - 0.1, player.getZ());
                    systemWaves.start(systemLevel, ground);
                }
            }
            return;
        }
        if (variant.value() == Variant.STRANGE) {
            if (player != null && jumpTrigger.get()) {
                strangeCircles.spawn(player.position().add(0.0, 0.05, 0.0), look());
            }
            return;
        }
        if (player != null) {
            circles.add(new Circle(player.position(), System.nanoTime(),
                (float) (ThreadLocalRandom.current().nextDouble() * 2 + 1)));
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        ripples.tick(overrides);
        if (variant.value() != Variant.SYSTEM) {
            if (systemLevel != null) {
                resetSystem(null);
            }
            return;
        }
        circles.clear();
        strangeCircles.clear();
        ClientLevel level = Minecraft.getInstance().level;
        if (level != systemLevel || EffectLimits.of(overrides).particles(1) == 0) {
            resetSystem(level);
        }
        if (systemStars.getAsBoolean()) {
            systemWaves.clear();
        } else {
            systemParticles.clear();
            if (level != null) {
                systemWaves.tick(level, systemDuration.get());
            }
        }
    }

    private void resetSystem(ClientLevel level) {
        systemLevel = level;
        systemParticles.clear();
        systemWaves.clear();
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (variant.value() == Variant.STYLE6) {
            ripples.render(context);
            return;
        }
        if (variant.value() == Variant.SYSTEM) {
            if (systemLevel == null || minecraft.level != systemLevel || EffectLimits.of(overrides).particles(1) == 0) {
                return;
            }
            if (systemStars.getAsBoolean()) {
                systemParticles.render(context, minecraft.gameRenderer.getMainCamera(), systemLifetime.get(), systemSize.get(),
                    1f, systemStarColor.get(), systemRainbow.get(), false);
            } else {
                systemWaves.render(context, systemRadius.get(), systemDuration.get(), systemAppear.get(), systemDisappear.get(),
                    systemWidth.get(), systemWaveColor.get(), systemGlow.get());
            }
            return;
        }
        if (minecraft.level == null || minecraft.player == null) {
            strangeCircles.clear();
        } else if (!strangeCircles.isEmpty()) {
            strangeCircles.render(context, look());
        }
        if (circles.isEmpty()) {
            return;
        }
        double appear = appearDuration.get();
        double exist = existDuration.get();
        double disappear = disappearDuration.get();
        double total = appear + exist + disappear;
        long nanos = System.nanoTime();
        circles.removeIf(circle -> (nanos - circle.born) / 1e9 >= total);
        RenderType type = circleStyle.value().texture.glow();
        if (circles.isEmpty() || type == null) {
            return;
        }
        long now = System.currentTimeMillis();
        int[] palette = palette();
        AnimationType motion = animationType.value();
        float speed = rotateSpeed.get();
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer consumer = context.buffers().getBuffer(type);
        for (Circle circle : circles) {
            double seconds = (nanos - circle.born) / 1e9;
            // Turning as the reference does, in degrees per 60th of a second, slowing as it fades.
            float frames = Math.min((nanos - circle.lastFrame) / 1e9f, 0.1f) * 60;
            circle.lastFrame = nanos;
            circle.angle -= circle.spin * frames * Rings.turnFactor(seconds, appear, exist, disappear) * speed;

            float value = (float) Math.clamp(Rings.strength(seconds, appear, exist, disappear,
                appearEasing.value(), disappearEasing.value()), 0, 1);
            float alpha = motion == AnimationType.SCALE ? 1 : value;
            float size = 2 * circleScale.get() * (motion == AnimationType.FADE ? 1 : value);
            rings.color(theme.accent(), palette, colorAnimation.value() == ColorAnimation.VERTEXES, alpha, now);
            // Flat on the ground: the reference turns the square a quarter about x, then by its angle.
            orientation.rotationX((float) (Math.PI / 2)).rotateZ((float) Math.toRadians(circle.angle));
            rings.square(consumer, pose, orientation, (float) (circle.at.x - camera.x),
                (float) (circle.at.y - camera.y + 0.01), (float) (circle.at.z - camera.z), size / 2);
        }
    }

    /** The custom colours in use, or {@code null} for the accent. */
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

    private static final class Circle {
        final Vec3 at;
        final long born;
        final float spin;
        long lastFrame;
        float angle;

        Circle(Vec3 at, long born, float spin) {
            this.at = at;
            this.born = born;
            this.spin = spin;
            this.lastFrame = born;
        }
    }
}
