package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2fc;

/**
 * GUI render state for a rounded rectangle evaluated by {@code kuruma:core/sdf_panel}.
 *
 * <p>Vertex data:</p>
 * <ul>
 *   <li>{@code UV0} — local 0..1 coordinates;</li>
 *   <li>{@code UV1} — rectangle width and height in GUI pixels;</li>
 *   <li>{@code UV2} — corner radius and softness in 1/16 pixel units.</li>
 * </ul>
 *
 * @param bounds precomputed transformed screen bounds
 */
public record SdfRectangleRenderState(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    int x0,
    int y0,
    int x1,
    int y1,
    int color,
    int radius,
    int cornerMask,
    float softness,
    ScreenRectangle scissorArea,
    ScreenRectangle bounds
) implements GuiElementRenderState {
    private static final float FIXED_POINT = 16.0f;

    /**
     * Creates a state and computes its bounds once.
     *
     * @param pipeline     solid pipeline
     * @param textureSetup texture setup
     * @param pose         GUI pose
     * @param x0           left edge
     * @param y0           top edge
     * @param x1           right edge
     * @param y1           bottom edge
     * @param color        ARGB color
     * @param radius       corner radius
     * @param cornerMask   enabled corner mask
     * @param softness     edge softness
     * @param scissorArea  active scissor rectangle, or {@code null}
     */
    public SdfRectangleRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        int x0,
        int y0,
        int x1,
        int y1,
        int color,
        int radius,
        int cornerMask,
        float softness,
        ScreenRectangle scissorArea
    ) {
        this(
            pipeline,
            textureSetup,
            pose,
            x0,
            y0,
            x1,
            y1,
            color,
            radius,
            cornerMask,
            softness,
            scissorArea,
            GuiBounds.compute(pose, x0, y0, x1, y1)
        );
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        int width = x1 - x0;
        int height = y1 - y0;
        int radiusFixed = SdfCorners.pack(radius, cornerMask);
        int softnessFixed = Math.round(softness * FIXED_POINT);

        vertex(consumer, x0, y0, 0.0f, 0.0f, width, height, radiusFixed, softnessFixed);
        vertex(consumer, x0, y1, 0.0f, 1.0f, width, height, radiusFixed, softnessFixed);
        vertex(consumer, x1, y1, 1.0f, 1.0f, width, height, radiusFixed, softnessFixed);
        vertex(consumer, x1, y0, 1.0f, 0.0f, width, height, radiusFixed, softnessFixed);
    }

    @Override
    public ScreenRectangle bounds() {
        return GuiBounds.resolve(bounds, pose, x0, y0, x1, y1);
    }

    private void vertex(
        VertexConsumer consumer,
        int x,
        int y,
        float u,
        float v,
        int width,
        int height,
        int radiusFixed,
        int softnessFixed
    ) {
        consumer.addVertexWith2DPose(pose, x, y)
            .setColor(color)
            .setUv(u, v)
            .setUv1(width, height)
            .setUv2(radiusFixed, softnessFixed);
    }
}
