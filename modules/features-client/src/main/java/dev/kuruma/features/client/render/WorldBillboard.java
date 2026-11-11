package dev.kuruma.features.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;

/**
 * Shared camera-relative textured billboard geometry.
 *
 * <p>Both helpers emit a single quad through the current pose and vertex consumer. They keep the
 * Soup conventions in one place: full-bright light, no overlay and a face normal that matches the
 * quad plane. The caller is responsible for selecting the additive render type and flushing its
 * batch.</p>
 */
public final class WorldBillboard {
    private WorldBillboard() {
    }

    /**
     * Emits a camera-facing quad.
     *
     * @param pose      camera-relative pose with the billboard rotation applied
     * @param consumer  additive textured vertex consumer
     * @param size      quad edge length in world units
     * @param color0    top-left ARGB color
     * @param color1    top-right ARGB color
     * @param color2    bottom-right ARGB color
     * @param color3    bottom-left ARGB color
     */
    public static void cameraFacing(
        PoseStack pose,
        VertexConsumer consumer,
        float size,
        int color0,
        int color1,
        int color2,
        int color3
    ) {
        float half = size / 2.0f;
        PoseStack.Pose entry = pose.last();
        vertex(consumer, entry, -half, -half, 0.0f, 0.0f, 1.0f, color0, 0.0f, 0.0f, 1.0f);
        vertex(consumer, entry, half, -half, 0.0f, 1.0f, 1.0f, color1, 0.0f, 0.0f, 1.0f);
        vertex(consumer, entry, half, half, 0.0f, 1.0f, 0.0f, color2, 0.0f, 0.0f, 1.0f);
        vertex(consumer, entry, -half, half, 0.0f, 0.0f, 0.0f, color3, 0.0f, 0.0f, 1.0f);
    }

    /**
     * Emits a ground-plane quad.
     *
     * @param pose      camera-relative pose with the XZ rotation applied
     * @param consumer  additive textured vertex consumer
     * @param size      quad edge length in world units
     * @param color0    corner ARGB colors in XZ order
     * @param color1    corner ARGB colors in XZ order
     * @param color2    corner ARGB colors in XZ order
     * @param color3    corner ARGB colors in XZ order
     */
    public static void groundPlane(
        PoseStack pose,
        VertexConsumer consumer,
        float size,
        int color0,
        int color1,
        int color2,
        int color3
    ) {
        float half = size / 2.0f;
        PoseStack.Pose entry = pose.last();
        vertex(consumer, entry, -half, 0.0f, -half, 0.0f, 0.0f, color0, 0.0f, 1.0f, 0.0f);
        vertex(consumer, entry, half, 0.0f, -half, 1.0f, 0.0f, color1, 0.0f, 1.0f, 0.0f);
        vertex(consumer, entry, half, 0.0f, half, 1.0f, 1.0f, color2, 0.0f, 1.0f, 0.0f);
        vertex(consumer, entry, -half, 0.0f, half, 0.0f, 1.0f, color3, 0.0f, 1.0f, 0.0f);
    }

    private static void vertex(
        VertexConsumer consumer,
        PoseStack.Pose entry,
        float x,
        float y,
        float z,
        float u,
        float v,
        int color,
        float normalX,
        float normalY,
        float normalZ
    ) {
        consumer.addVertex(entry, x, y, z)
            .setColor(color)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightTexture.FULL_BRIGHT)
            .setNormal(entry, normalX, normalY, normalZ);
    }
}
