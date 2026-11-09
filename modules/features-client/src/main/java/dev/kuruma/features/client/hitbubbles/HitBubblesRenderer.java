package dev.kuruma.features.client.hitbubbles;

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
 * Soup-compatible hit-bubble billboard renderer.
 */
final class HitBubblesRenderer {
    private final HitBubblesSettings settings;
    private final ThemeService theme;
    private final int[] palette = new int[4];
    private final Quaternionf yawRotation = new Quaternionf();
    private final Quaternionf pitchRotation = new Quaternionf();
    private final Quaternionf rollRotation = new Quaternionf();

    HitBubblesRenderer(HitBubblesSettings settings, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    /**
     * Draws all active bubbles.
     *
     * @param context after-entities context
     * @param bubbles active bubbles
     * @param nowMs   current time
     */
    void render(WorldRenderContext context, List<HitBubble> bubbles, long nowMs) {
        if (bubbles.isEmpty()) {
            return;
        }
        Camera camera = context.gameRenderer().getMainCamera();
        Vec3 cameraPos = camera.position();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        RenderType renderType = RenderTypes.entityTranslucentEmissive(
            settings.bubbleTexture().texture()
        );
        VertexConsumer consumer = consumers.getBuffer(renderType);
        int paletteSize = updatePalette();
        boolean vertexColors = settings.colorMode() == BubbleColorMode.CUSTOM
            && settings.colorAnimation() == BubbleColorAnimation.VERTEX;
        int syncColor = theme.primaryClientColor();
        BubbleAnimationType animationType = settings.animationType();

        for (int i = 0; i < bubbles.size(); i++) {
            HitBubble bubble = bubbles.get(i);
            double elapsed = bubble.elapsedSeconds(nowMs);
            double value = bubble.animation().value(elapsed);
            float alpha = animationAlpha(animationType, value);
            float scale = animationScale(animationType, settings.scale(), value);
            float size = 2.0f * scale;
            int color0 = bubbleColor(0, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color1 = bubbleColor(1, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color2 = bubbleColor(2, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color3 = bubbleColor(3, vertexColors, paletteSize, nowMs, alpha, syncColor);

            pose.pushPose();
            try {
                pose.translate(
                    bubble.pos().x - cameraPos.x,
                    bubble.pos().y - cameraPos.y,
                    bubble.pos().z - cameraPos.z
                );
                pose.mulPose(camera.rotation());
                yawRotation.rotationY((float) Math.toRadians(bubble.yaw()));
                pose.mulPose(yawRotation);
                pitchRotation.rotationX((float) Math.toRadians(bubble.pitch()));
                pose.mulPose(pitchRotation);
                rollRotation.rotationZ((float) Math.toRadians(bubble.rotationAngle()));
                pose.mulPose(rollRotation);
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
        vertex(consumer, entry, -half, -half, 0.0f, 1.0f, color0);
        vertex(consumer, entry, half, -half, 1.0f, 1.0f, color1);
        vertex(consumer, entry, half, half, 1.0f, 0.0f, color2);
        vertex(consumer, entry, -half, half, 0.0f, 0.0f, color3);
    }

    private static void vertex(
        VertexConsumer consumer,
        PoseStack.Pose entry,
        float x,
        float y,
        float u,
        float v,
        int color
    ) {
        consumer.addVertex(entry, x, y, 0.0f)
            .setColor(color)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightTexture.FULL_BRIGHT)
            .setNormal(entry, 0.0f, 0.0f, 1.0f);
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

    private int bubbleColor(
        int vertexIndex,
        boolean vertexColors,
        int paletteSize,
        long nowMs,
        float alpha,
        int syncColor
    ) {
        if (settings.colorMode() == BubbleColorMode.SYNC) {
            return multiplyAlpha(syncColor, alpha);
        }
        if (!vertexColors) {
            return waveColor(palette, paletteSize, nowMs, alpha, 0);
        }
        return vertexColor(palette, paletteSize, nowMs, alpha, vertexIndex * 90);
    }

    /**
     * Soup wave color for the custom palette.
     *
     * @param colors  palette array
     * @param count   active color count
     * @param nowMs   current time
     * @param alpha   output alpha
     * @param offset  time offset
     * @return ARGB color
     */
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

    /**
     * Soup vertex color for the custom palette.
     *
     * @param colors       palette array
     * @param count        active color count
     * @param nowMs        current time
     * @param alpha        output alpha
     * @param angleOffset  vertex angle offset (0/90/180/270)
     * @return ARGB color
     */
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

    /**
     * Animation alpha channel.
     *
     * @param type  animation channels
     * @param value normalized animation value
     * @return alpha multiplier
     */
    static float animationAlpha(BubbleAnimationType type, double value) {
        return type.fade() ? clamp(value) : 1.0f;
    }

    /**
     * Animation scale multiplier.
     *
     * @param type  animation channels
     * @param base  configured scale
     * @param value normalized animation value
     * @return scale
     */
    static float animationScale(BubbleAnimationType type, float base, double value) {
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
        return Math.round(start + (end - start) * progress);
    }
}
