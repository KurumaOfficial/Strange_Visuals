package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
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

    public enum CircleStyle {
        DEFAULT("circle"), BOLD("circle_bold"), PORTAL("portal"), SOUP("soup");

        final WorldTexture texture;

        CircleStyle(String file) {
            texture = WorldTexture.classpath("/assets/kuruma/textures/circles/" + file + ".png");
        }
    }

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
    private final EnumSetting<CircleStyle> circleStyle = settings().in(appearance).enumValue("circlestyle", CircleStyle.class, CircleStyle.DEFAULT);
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
    private final int[] corners = new int[4];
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

    /** The ring's strength at {@code seconds} after the jump: eases in, holds at 1, eases out. */
    private double strength(double seconds, double appear, double exist, double disappear) {
        if (seconds <= appear) {
            return appearEasing.value().apply(seconds / appear);
        }
        if (seconds <= appear + exist) {
            return 1;
        }
        return 1 - disappearEasing.value().apply((seconds - appear - exist) / disappear);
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
            float turn = seconds <= appear + exist ? 1 : (float) (1 - (seconds - appear - exist) / disappear);
            circle.angle -= circle.spin * frames * turn * speed;

            float value = (float) Math.clamp(strength(seconds, appear, exist, disappear), 0, 1);
            float alpha = motion == AnimationType.SCALE ? 1 : value;
            float size = 2 * circleScale.get() * (motion == AnimationType.FADE ? 1 : value);
            colors(palette, alpha, now);
            quad(consumer, pose, circle, camera, size / 2);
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

    /** Fills {@link #corners} in the reference's order: first, second, third, fourth. */
    private void colors(int[] palette, float alpha, long now) {
        if (palette == null) {
            java.util.Arrays.fill(corners, ColorCycles.fade(theme.accent() | 0xFF000000, alpha));
        } else if (colorAnimation.value() == ColorAnimation.WAVE || palette.length == 1) {
            java.util.Arrays.fill(corners, ColorCycles.fade(ColorCycles.wave(palette, now), alpha));
        } else {
            for (int i = 0; i < 4; i++) {
                corners[i] = ColorCycles.fade(ColorCycles.around(palette, i * 90, now), alpha);
            }
        }
    }

    /**
     * A flat square of half-size {@code half} on the ground at the jump, turned by its angle. The
     * texture's corners and the colours sit as the reference places them.
     */
    private void quad(VertexConsumer consumer, PoseStack.Pose pose, Circle circle, Vec3 camera, float half) {
        float x = (float) (circle.at.x - camera.x);
        float y = (float) (circle.at.y - camera.y + 0.01);
        float z = (float) (circle.at.z - camera.z);
        double radians = Math.toRadians(circle.angle);
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        vertex(consumer, pose, x, y, z, cos, sin, -half, half, 0, 0, corners[0]);
        vertex(consumer, pose, x, y, z, cos, sin, half, half, 0, 1, corners[1]);
        vertex(consumer, pose, x, y, z, cos, sin, half, -half, 1, 1, corners[3]);
        vertex(consumer, pose, x, y, z, cos, sin, -half, -half, 1, 0, corners[2]);
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z,
                               float cos, float sin, float u, float v, float texU, float texV, int color) {
        float a = u * cos - v * sin;
        float b = u * sin + v * cos;
        consumer.addVertex(pose, x + a, y, z + b).setUv(texU, texV).setColor(color);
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
