package dev.kuruma.features.client.hitbubbles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.render.PaletteColor;
import dev.kuruma.features.client.render.WorldBillboard;
import dev.kuruma.render.KurumaRenderTypes;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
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
        RenderType renderType = KurumaRenderTypes.additiveTextured(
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
                WorldBillboard.cameraFacing(
                    pose,
                    consumer,
                    size,
                    color0,
                    color1,
                    color2,
                    color3
                );
            } finally {
                pose.popPose();
            }
        }
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }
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
            return PaletteColor.multiplyAlpha(syncColor, alpha);
        }
        if (!vertexColors) {
            return PaletteColor.wave(palette, paletteSize, nowMs, alpha, 0);
        }
        return PaletteColor.vertex(palette, paletteSize, vertexIndex * 90, nowMs, alpha);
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

    private static float clamp(double value) {
        return (float) Math.max(0.0, Math.min(1.0, value));
    }
}
