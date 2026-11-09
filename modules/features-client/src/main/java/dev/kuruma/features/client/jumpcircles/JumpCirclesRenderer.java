package dev.kuruma.features.client.jumpcircles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible jump-circle renderer.
 *
 * <p>Soup's {@code camera rotation → translate → X90} sequence is expressed here as a ground-plane
 * XZ quad: the 1.21.11 world matrix stack is already camera-relative and unrotated, so a direct XZ
 * decal yields the same flat circle Soup shows without the redundant camera/pitch rotations.</p>
 */
final class JumpCirclesRenderer {
    private final JumpCirclesSettings settings;
    private final ThemeService theme;
    private final int[] palette = new int[4];
    private final Quaternionf spinRotation = new Quaternionf();

    JumpCirclesRenderer(JumpCirclesSettings settings, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    void render(WorldRenderContext context, List<JumpCircle> circles, long nowMs) {
        if (circles.isEmpty()) {
            return;
        }
        Camera camera = context.gameRenderer().getMainCamera();
        Vec3 cameraPos = camera.position();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        RenderType renderType = RenderTypes.entityTranslucentEmissive(
            settings.circleTexture().texture()
        );
        VertexConsumer consumer = consumers.getBuffer(renderType);
        int paletteSize = updatePalette();
        boolean vertexColors = settings.colorMode() == JumpCircleColorMode.CUSTOM
            && settings.colorAnimation() == JumpCircleColorAnimation.VERTEX;
        int syncColor = theme.primaryClientColor();
        JumpCircleAnimationType animationType = settings.animationType();

        for (int i = 0; i < circles.size(); i++) {
            JumpCircle circle = circles.get(i);
            double elapsed = circle.elapsedSeconds(nowMs);
            double value = circle.animation().value(elapsed);
            float alpha = animationAlpha(animationType, value);
            float scale = animationScale(animationType, settings.circleScale(), value);
            float size = 2.0f * scale;
            int color0 = circleColor(0, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color1 = circleColor(1, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color2 = circleColor(2, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color3 = circleColor(3, vertexColors, paletteSize, nowMs, alpha, syncColor);

            pose.pushPose();
            try {
                pose.translate(
                    circle.pos().x - cameraPos.x,
                    circle.pos().y - cameraPos.y + 0.01f,
                    circle.pos().z - cameraPos.z
                );
                spinRotation.rotationY((float) Math.toRadians(circle.rotationAngle()));
                pose.mulPose(spinRotation);
                quad(consumer, pose, size, color0, color1, color2, color3);
            } finally {
                pose.popPose();
            }
        }
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }
    }

    private static void quad(
        VertexConsumer consumer,
        PoseStack pose,
        float size,
        int color0,
        int color1,
        int color2,
        int color3
    ) {
        float half = size / 2.0f;
        PoseStack.Pose entry = pose.last();
        vertex(consumer, entry, -half, 0.0f, -half, 0.0f, 0.0f, color0);
        vertex(consumer, entry, half, 0.0f, -half, 1.0f, 0.0f, color1);
        vertex(consumer, entry, half, 0.0f, half, 1.0f, 1.0f, color2);
        vertex(consumer, entry, -half, 0.0f, half, 0.0f, 1.0f, color3);
    }

    private static void vertex(
        VertexConsumer consumer,
        PoseStack.Pose entry,
        float x,
        float y,
        float z,
        float u,
        float v,
        int color
    ) {
        consumer.addVertex(entry, x, y, z)
            .setColor(color)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightTexture.FULL_BRIGHT)
            .setNormal(entry, 0.0f, 1.0f, 0.0f);
    }

    private int updatePalette() {
        MultiColor colors = settings.colors();
        int count = switch (settings.colorCount()) {
            case SOLO -> 1;
            case DUO -> 2;
            case TRIPLE -> 3;
            case QUARTET -> 4;
        };
        palette[0] = colors.color1();
        palette[1] = colors.color2();
        palette[2] = colors.color3();
        palette[3] = colors.color4();
        return count;
    }

    private int circleColor(
        int vertexIndex,
        boolean vertexColors,
        int paletteSize,
        long nowMs,
        float alpha,
        int syncColor
    ) {
        if (settings.colorMode() == JumpCircleColorMode.SYNC) {
            return multiplyAlpha(syncColor, alpha);
        }
        if (!vertexColors) {
            return waveColor(palette, paletteSize, nowMs, alpha, 0);
        }
        return vertexColor(palette, paletteSize, nowMs, alpha, vertexIndex * 90);
    }

    static int waveColor(int[] colors, int count, long nowMs, float alpha, int offset) {
        if (count <= 1) {
            return multiplyAlpha(colors[0], alpha);
        }
        if (count == 2) {
            int angle = (int) ((nowMs / 8L + offset) % 360L);
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return multiplyAlpha(mix(colors[0], colors[1], angle / 180.0f), alpha);
        }
        float timeProgress = (float) ((nowMs / 10L + offset) % (count * 360L)) / 360.0f;
        int index1 = (int) Math.floor(timeProgress) % count;
        int index2 = (index1 + 1) % count;
        float lerp = timeProgress - (float) Math.floor(timeProgress);
        return multiplyAlpha(mix(colors[index1], colors[index2], lerp), alpha);
    }

    static int vertexColor(int[] colors, int count, long nowMs, float alpha, int angleOffset) {
        if (count <= 1) {
            return multiplyAlpha(colors[0], alpha);
        }
        int angle = (int) ((nowMs / 8L + angleOffset) % 360L);
        if (count == 2) {
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return multiplyAlpha(mix(colors[0], colors[1], angle / 180.0f), alpha);
        }
        float progress = angle / 360.0f;
        float colorIndex = progress * count;
        int index1 = (int) colorIndex % count;
        int index2 = (index1 + 1) % count;
        float lerp = colorIndex - (int) colorIndex;
        return multiplyAlpha(mix(colors[index1], colors[index2], lerp), alpha);
    }

    static float animationAlpha(JumpCircleAnimationType type, double value) {
        return type.fade() ? clamp(value) : 1.0f;
    }

    static float animationScale(
        JumpCircleAnimationType type,
        float base,
        double value
    ) {
        return type.scale() ? base * clamp(value) : base;
    }

    static int multiplyAlpha(int color, float alpha) {
        int outAlpha = Math.round(
            ((color >>> 24) & 0xFF) * Math.max(0.0f, Math.min(1.0f, alpha))
        );
        return (outAlpha << 24) | (color & 0x00FFFFFF);
    }

    private static float clamp(double value) {
        return (float) Math.max(0.0, Math.min(1.0, value));
    }

    private static int mix(int first, int second, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int a = channel(first, second, clamped, 24);
        int r = channel(first, second, clamped, 16);
        int g = channel(first, second, clamped, 8);
        int b = channel(first, second, clamped, 0);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int channel(int first, int second, float progress, int shift) {
        int start = (first >>> shift) & 0xFF;
        int end = (second >>> shift) & 0xFF;
        return (int) Math.floor(start + (end - start) * progress);
    }
}
