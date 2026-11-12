package dev.kuruma.features.client.targetrender;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * Camera-facing ghost billboard that skips the PoseStack matrix composition.
 *
 * <p>The world pose is identity while world features render, so a ghost quad is only a camera
 * rotation, a uniform scale and a translation. The four rotated corner offsets are computed once
 * per frame; each ghost then emits the same four vertices, UVs and colors as
 * {@link dev.kuruma.features.client.render.WorldBillboard#cameraFacing} without multiplying a
 * matrix per vertex. Non-identity world poses keep using the matrix path.</p>
 *
 * <p>Ghosts render through {@link dev.kuruma.render.Pipelines#PARTICLE_ADDITIVE} and
 * {@link dev.kuruma.render.Pipelines#PARTICLE_SMOKE}, whose vertex format is
 * {@code POSITION_TEX_COLOR}: position, color and UV0 only. Normal, overlay and light elements are
 * absent from that format, so {@code WorldBillboard} writes for them are dropped by
 * {@code BufferBuilder}; this emitter writes only the three stored elements instead of paying for
 * those no-op lookups per vertex.</p>
 */
final class GhostBillboard {
    /** Local corner offsets in quad order: bottom-left, bottom-right, top-right, top-left. */
    private static final float[] LOCAL = {
        -0.5f, -0.5f, 0.0f,
        0.5f, -0.5f, 0.0f,
        0.5f, 0.5f, 0.0f,
        -0.5f, 0.5f, 0.0f
    };

    /** UV pairs matching {@link dev.kuruma.features.client.render.WorldBillboard}. */
    private static final float[] UV = {
        0.0f, 1.0f,
        1.0f, 1.0f,
        1.0f, 0.0f,
        0.0f, 0.0f
    };

    private final float[] corners = new float[12];
    private final Vector3f scratch = new Vector3f();

    /**
     * Pre-rotates the quad corners for the current camera rotation.
     *
     * @param rotation camera rotation applied to every ghost
     */
    void prepare(Quaternionf rotation) {
        for (int corner = 0; corner < 4; corner++) {
            scratch.set(
                LOCAL[corner * 3],
                LOCAL[corner * 3 + 1],
                LOCAL[corner * 3 + 2]
            );
            rotation.transform(scratch);
            corners[corner * 3] = scratch.x;
            corners[corner * 3 + 1] = scratch.y;
            corners[corner * 3 + 2] = scratch.z;
        }
    }

    /**
     * Emits one camera-facing quad.
     *
     * @param consumer additive textured vertex consumer
     * @param x        camera-relative quad center X
     * @param y        camera-relative quad center Y
     * @param z        camera-relative quad center Z
     * @param scale    uniform quad scale
     * @param color    ARGB color of all four corners
     */
    void emit(
        VertexConsumer consumer,
        float x,
        float y,
        float z,
        float scale,
        int color
    ) {
        for (int corner = 0; corner < 4; corner++) {
            consumer.addVertex(
                    x + corners[corner * 3] * scale,
                    y + corners[corner * 3 + 1] * scale,
                    z + corners[corner * 3 + 2] * scale
                )
                .setColor(color)
                .setUv(UV[corner * 2], UV[corner * 2 + 1]);
        }
    }

    /**
     * Emits one camera-facing quad through the direct ghost writer.
     *
     * @param writer direct POSITION_TEX_COLOR writer
     * @param x      camera-relative quad center X
     * @param y      camera-relative quad center Y
     * @param z      camera-relative quad center Z
     * @param scale  uniform quad scale
     * @param color  ARGB color of all four corners
     */
    void emit(
        GhostMeshWriter writer,
        float x,
        float y,
        float z,
        float scale,
        int color
    ) {
        for (int corner = 0; corner < 4; corner++) {
            writer.vertex(
                x + corners[corner * 3] * scale,
                y + corners[corner * 3 + 1] * scale,
                z + corners[corner * 3 + 2] * scale,
                color,
                UV[corner * 2],
                UV[corner * 2 + 1]
            );
        }
    }
}
