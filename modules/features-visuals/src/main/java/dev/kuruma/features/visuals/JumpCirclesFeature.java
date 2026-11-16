package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.Easing;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Jumps;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;

/**
 * The reference's JumpCircles: each jump leaves a glowing ring on the ground that grows in, stays,
 * fades out and turns slowly meanwhile. The ring is one of four textures added onto the scene,
 * coloured by the accent or by custom colours, as one flowing colour or running round its corners.
 */
public final class JumpCirclesFeature extends Feature implements WorldRender.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEXES }

    public enum AnimationType { FADE, SCALE, BOTH }

    private final GroupSetting colors = settings().group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().group("appearance");
    private final EnumSetting<RingTexture> circleStyle = settings().in(appearance).enumValue("circlestyle", RingTexture.class, RingTexture.DEFAULT);
    private final EnumSetting<AnimationType> animationType = settings().in(appearance).enumValue("animationtype", AnimationType.class, AnimationType.BOTH);
    private final GroupSetting duration = settings().group("duration");
    private final FloatSetting appearDuration = settings().in(duration).floating("appearduration", 1.0f, 0.1f, 3.0f);
    private final FloatSetting existDuration = settings().in(duration).floating("existduration", 1.5f, 0.1f, 3.0f);
    private final FloatSetting disappearDuration = settings().in(duration).floating("disappearduration", 1.0f, 0.1f, 3.0f);
    private final GroupSetting animation = settings().group("animation");
    private final EnumSetting<Easing> appearEasing = settings().in(animation).enumValue("appearinterpolation", Easing.class, Easing.BOUNCE);
    private final EnumSetting<Easing> disappearEasing = settings().in(animation).enumValue("disappearinterpolation", Easing.class, Easing.SMOOTH);
    private final FloatSetting rotateSpeed = settings().in(animation).floating("rotatespeed", 2.0f, 0.5f, 5.0f);
    private final FloatSetting circleScale = settings().in(animation).floating("circlescale", 1.0f, 0.5f, 3.0f);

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
        jumps = services.require(Jumps.class);
        world = services.require(WorldRender.class);
        jumps.addListener(onJump);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (jumps != null) {
            jumps.removeListener(onJump);
        }
        if (world != null) {
            world.removeListener(this);
        }
        jumps = null;
        world = null;
        circles.clear();
    }

    private void jumped() {
        var player = Minecraft.getInstance().player;
        if (player != null) {
            circles.add(new Circle(player.position(), System.nanoTime(),
                (float) (ThreadLocalRandom.current().nextDouble() * 2 + 1)));
        }
    }

    @Override
    public void render(WorldRender.Context context) {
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
