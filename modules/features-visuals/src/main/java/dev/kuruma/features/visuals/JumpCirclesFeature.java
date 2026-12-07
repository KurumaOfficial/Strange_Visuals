package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.Easing;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Jumps;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.TotemPops;
import dev.kuruma.api.client.WorldProjection;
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
 * Or style 2's JumpCircle ({@link Style2JumpCircles}): a spinning circle and a ground scan, on
 * a jump, a totem pop or a kill. Or the sixth style's ({@link RippleJumps}, ADR-0100): a growing
 * circle, a particle burst or a wave through the blocks around. Or the seventh style's ({@link Style7JumpCircles},
 * ADR-0432): a glowing or ringed square that grows and fades on the ground.
 */
public final class JumpCirclesFeature extends Feature implements WorldRender.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEXES }

    public enum AnimationType { FADE, SCALE, BOTH }

    public enum Variant { STYLE1, STYLE2, STYLE4, STYLE6, STYLE7 }

    public enum Style4Mode { PARTICLES, WAVES }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final RippleJumps ripples = new RippleJumps(settings(), () -> variant.value() == Variant.STYLE6,
        () -> this.theme == null ? 0xFFFFFFFF : this.theme.accent());
    private final BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final BooleanSupplier style2 = () -> variant.value() == Variant.STYLE2;
    private final GroupSetting colors = settings().when(style1).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().when(style1).group("appearance");
    private final EnumSetting<RingTexture> circleStyle = settings().in(appearance).enumValue("circlestyle", RingTexture.class, RingTexture.DEFAULT);
    private final EnumSetting<AnimationType> animationType = settings().in(appearance).enumValue("animationtype", AnimationType.class, AnimationType.BOTH);
    private final GroupSetting duration = settings().when(style1).group("duration");
    private final FloatSetting appearDuration = settings().in(duration).floating("appearduration", 1.0f, 0.1f, 3.0f);
    private final FloatSetting existDuration = settings().in(duration).floating("existduration", 1.5f, 0.1f, 3.0f);
    private final FloatSetting disappearDuration = settings().in(duration).floating("disappearduration", 1.0f, 0.1f, 3.0f);
    private final GroupSetting animation = settings().when(style1).group("animation");
    private final EnumSetting<Easing> appearEasing = settings().in(animation).enumValue("appearinterpolation", Easing.class, Easing.BOUNCE);
    private final EnumSetting<Easing> disappearEasing = settings().in(animation).enumValue("disappearinterpolation", Easing.class, Easing.SMOOTH);
    private final FloatSetting rotateSpeed = settings().in(animation).floating("rotatespeed", 2.0f, 0.5f, 5.0f);
    private final FloatSetting circleScale = settings().in(animation).floating("circlescale", 1.0f, 0.5f, 3.0f);
    // Style 2's JumpCircle, with its defaults.
    private final GroupSetting style2Group = settings().when(style2).group("style2");
    private final EnumSetting<Style2JumpCircles.Effect> effect = settings().in(style2Group)
        .enumValue("effect", Style2JumpCircles.Effect.class, Style2JumpCircles.Effect.BOTH);
    private final BooleanSetting jumpTrigger = settings().in(style2Group).bool("triggerjump", true);
    private final BooleanSetting onTotem = settings().in(style2Group).bool("triggertotem", true);
    private final BooleanSetting onKill = settings().in(style2Group).bool("triggerkill", false);
    private final ColorSetting style2Color = settings().in(style2Group).color("style2color", 0xFF83A6E8);
    private final ColorSetting style2Accent = settings().in(style2Group).color("style2accent", 0xFFFFFFFF);
    private final BooleanSetting shaderColors = settings().in(style2Group).bool("shadercolors", false);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group).when(shaderColors::get)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final FloatSetting style2Radius = settings().in(style2Group)
        .when(() -> effect.value() != Style2JumpCircles.Effect.SCAN).floating("style2radius", 1.0f, 0.55f, 2.5f);
    private final BooleanSupplier scanShown = () -> effect.value() != Style2JumpCircles.Effect.CIRCLE;
    private final FloatSetting scanRadius = settings().in(style2Group).when(scanShown).floating("scanradius", 14, 6, 28);
    private final FloatSetting scanWidth = settings().in(style2Group).when(scanShown).floating("scanwidth", 1.4f, 0.4f, 3.5f);
    private final FloatSetting scanLifetime = settings().in(style2Group).when(scanShown).floating("scanlifetime", 1.2f, 0.5f, 3.0f);
    private final IntSetting scanSegments = settings().in(style2Group).when(scanShown).integer("scansegments", 56, 24, 96);
    private final FloatSetting scanWave = settings().in(style2Group).when(scanShown).floating("scanwave", 0.18f, 0.0f, 0.6f);
    private final Style2JumpCircles style2Circles = new Style2JumpCircles();
    private final GroupSetting style4Group = settings().when(() -> variant.value() == Variant.STYLE4).group("style4");
    private final EnumSetting<Style4Mode> style4Mode = settings().in(style4Group)
        .enumValue("style4mode", Style4Mode.class, Style4Mode.PARTICLES);
    private final BooleanSupplier style4Stars = () -> style4Mode.value() == Style4Mode.PARTICLES;
    private final BooleanSupplier style4Wave = () -> style4Mode.value() == Style4Mode.WAVES;
    private final IntSetting style4Count = settings().in(style4Group).when(style4Stars).integer("style4count", 30, 5, 50);
    private final FloatSetting style4Size = settings().in(style4Group).when(style4Stars)
        .floating("style4size", 0.3f, 0.05f, 0.5f, 2);
    private final FloatSetting style4Lifetime = settings().in(style4Group).when(style4Stars)
        .floating("style4lifetime", 2f, 0.5f, 5f, 1);
    private final FloatSetting style4Speed = settings().in(style4Group).when(style4Stars)
        .floating("style4speed", 0.1f, 0.05f, 0.5f, 2);
    private final BooleanSetting style4Rainbow = settings().in(style4Group).when(style4Stars).bool("style4rainbow", false);
    private final ColorSetting style4StarColor = settings().in(style4Group).when(style4Stars).color("style4starcolor", 0xFF64C8FF);
    private final ColorSetting style4WaveColor = settings().in(style4Group).when(style4Wave).color("style4wavecolor", 0xFF55AAFF);
    private final FloatSetting style4Duration = settings().in(style4Group).when(style4Wave)
        .steppedFloat("style4duration", 1000f, 300f, 1500f, 100f);
    private final IntSetting style4Radius = settings().in(style4Group).when(style4Wave).integer("style4radius", 8, 3, 10);
    private final FloatSetting style4Width = settings().in(style4Group).when(style4Wave)
        .steppedFloat("style4width", 2f, 0.5f, 3f, 0.5f);
    private final BooleanSetting style4Glow = settings().in(style4Group).when(style4Wave).bool("style4glow", false);
    private final FloatSetting style4Appear = settings().in(style4Group).when(style4Wave)
        .steppedFloat("style4appear", 150f, 50f, 500f, 50f);
    private final FloatSetting style4Disappear = settings().in(style4Group).when(style4Wave)
        .steppedFloat("style4disappear", 300f, 100f, 800f, 50f);
    // The seventh style's circle, with its defaults (ADR-0432).
    private final GroupSetting style7Group = settings().when(() -> variant.value() == Variant.STYLE7).group("style7");
    private final EnumSetting<Style7JumpCircles.Look> style7Look = settings().in(style7Group)
        .enumValue("style7look", Style7JumpCircles.Look.class, Style7JumpCircles.Look.GLOW);
    private final BooleanSetting style7ClientColor = settings().in(style7Group).bool("style7clientcolor", false);
    private final ColorSetting style7Color = settings().in(style7Group).when(() -> !style7ClientColor.get())
        .color("style7color", 0xFFFFFFFF);
    private final FloatSetting style7Size = settings().in(style7Group).steppedFloat("style7size", 2.0f, 1.0f, 6.0f, 0.1f);
    private final IntSetting style7Life = settings().in(style7Group).integer("style7life", 5, 1, 20);
    private final IntSetting style7Spawn = settings().in(style7Group).integer("style7spawn", 5, 1, 20);
    private final IntSetting style7Die = settings().in(style7Group).integer("style7die", 5, 1, 20);
    private final Style7JumpCircles style7Circles = new Style7JumpCircles();
    private final Style4Particles style4Particles = new Style4Particles();
    private final Style4JumpWaves style4Waves = new Style4JumpWaves();
    private ClientLevel style4Level;
    private Overrides overrides;
    private final TotemPops.Listener popListener = this::popped;
    private final Attacks.Listener killListener = new Attacks.Listener() {
        @Override
        public void landed(Attacks.Hit hit) {
            if (variant.value() == Variant.STYLE2 && onKill.get() && hit.killed()) {
                style2Circles.spawn(hit.target().position().add(0.0, 0.04, 0.0), look());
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
    private WorldProjection projection;
    private ClientTheme theme;

    public JumpCirclesFeature() {
        super("jumpcircles", FeatureCategory.VISUALS);
        // Circles of the variant left behind would go on drawing under the new one for seconds (ADR-0501).
        variant.addListener(ignored -> {
            circles.clear();
            style2Circles.clear();
            style7Circles.clear();
            ripples.clear();
            resetStyle4(null);
        });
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
        projection = services.get(WorldProjection.class).orElse(null);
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
        projection = null;
        pops = null;
        attacks = null;
        circles.clear();
        style2Circles.clear();
        style7Circles.clear();
        ripples.clear();
        resetStyle4(null);
    }

    private Style2JumpCircles.Look look() {
        return new Style2JumpCircles.Look(effect.value(), style2Color.get(), style2Accent.get(),
            shaderColors.get() ? shaderTheme.value() : null, style2Radius.get(), scanRadius.get(), scanWidth.get(),
            scanLifetime.get(), scanSegments.get(), scanWave.get());
    }

    private boolean popped(Entity entity) {
        if (variant.value() == Variant.STYLE2 && onTotem.get() && entity != null) {
            style2Circles.spawn(entity.position().add(0.0, 0.04, 0.0), look());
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
        if (variant.value() == Variant.STYLE7) {
            if (player != null) {
                style7Circles.jumped(player.getX(), player.getY(), player.getZ(), style7Size.get(), style7Life.get(),
                    style7Spawn.get(), style7Die.get());
            }
            return;
        }
        if (variant.value() == Variant.STYLE4) {
            if (player == null || minecraft.level == null || player.isSpectator()) {
                return;
            }
            if (style4Level != minecraft.level) {
                resetStyle4(minecraft.level);
            }
            int amount = EffectLimits.of(overrides).particles(style4Count.get());
            if (amount > 0) {
                if (style4Stars.getAsBoolean()) {
                    style4Particles.launchRing(player.getX(), player.getY(), player.getZ(), amount, style4Speed.get());
                } else {
                    BlockPos ground = BlockPos.containing(player.getX(), player.getY() - 0.1, player.getZ());
                    style4Waves.start(style4Level, ground);
                }
            }
            return;
        }
        if (variant.value() == Variant.STYLE2) {
            if (player != null && jumpTrigger.get()) {
                style2Circles.spawn(player.position().add(0.0, 0.05, 0.0), look());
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
        if (variant.value() != Variant.STYLE4) {
            if (style4Level != null) {
                resetStyle4(null);
            }
            return;
        }
        circles.clear();
        style2Circles.clear();
        ClientLevel level = Minecraft.getInstance().level;
        if (level != style4Level || EffectLimits.of(overrides).particles(1) == 0) {
            resetStyle4(level);
        }
        if (style4Stars.getAsBoolean()) {
            style4Waves.clear();
        } else {
            style4Particles.clear();
            if (level != null) {
                style4Waves.tick(level, style4Duration.get());
            }
        }
    }

    private void resetStyle4(ClientLevel level) {
        style4Level = level;
        style4Particles.clear();
        style4Waves.clear();
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (variant.value() == Variant.STYLE6) {
            ripples.render(context, projection);
            return;
        }
        if (!style7Circles.isEmpty()) {
            if (minecraft.level == null || minecraft.player == null) {
                style7Circles.clear();
            } else {
                style7Circles.render(context, style7Look.value(),
                    style7ClientColor.get() ? theme.accent() | 0xFF000000 : style7Color.get());
            }
        }
        if (variant.value() == Variant.STYLE7) {
            return;
        }
        if (variant.value() == Variant.STYLE4) {
            if (style4Level == null || minecraft.level != style4Level || EffectLimits.of(overrides).particles(1) == 0) {
                return;
            }
            if (style4Stars.getAsBoolean()) {
                style4Particles.render(context, minecraft.gameRenderer.getMainCamera(), style4Lifetime.get(), style4Size.get(),
                    1f, style4StarColor.get(), style4Rainbow.get(), false);
            } else {
                style4Waves.render(context, style4Radius.get(), style4Duration.get(), style4Appear.get(), style4Disappear.get(),
                    style4Width.get(), style4WaveColor.get(), style4Glow.get());
            }
            return;
        }
        if (minecraft.level == null || minecraft.player == null) {
            style2Circles.clear();
        } else if (!style2Circles.isEmpty()) {
            style2Circles.render(context, look());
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
