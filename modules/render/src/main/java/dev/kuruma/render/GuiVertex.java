package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix3x2fc;

/**
 * Allocation-free 2D GUI vertex transform.
 *
 * <p>Vanilla's {@link VertexConsumer#addVertexWith2DPose(Matrix3x2fc, float, float)} allocates a
 * temporary {@code Vector2f} for every vertex. Escape analysis usually removes it, but a
 * deoptimization or a non-inlined call site can turn the whole GUI vertex stream into garbage. This
 * helper performs the same affine transform - {@code m00*x + m10*y + m20} and
 * {@code m01*x + m11*y + m21}, in the same evaluation order as JOML - and submits the result
 * directly.</p>
 *
 * <p>Client-thread confined; no state is retained.</p>
 */
public final class GuiVertex {
    private GuiVertex() {
    }

    /**
     * Adds one vertex transformed by a 2D GUI pose.
     *
     * @param consumer target vertex consumer
     * @param pose     GUI pose
     * @param x        untransformed X
     * @param y        untransformed Y
     * @return the consumer for chaining
     */
    public static VertexConsumer add(
        VertexConsumer consumer,
        Matrix3x2fc pose,
        float x,
        float y
    ) {
        float transformedX = pose.m00() * x + pose.m10() * y;
        float transformedY = pose.m01() * x + pose.m11() * y;
        return consumer.addVertex(
            transformedX + pose.m20(),
            transformedY + pose.m21(),
            0.0f
        );
    }
}
