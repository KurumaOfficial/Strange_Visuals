package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2fc;

/**
 * GUI render state for a four-corner gradient rounded rectangle evaluated by
 * {@code kuruma:core/sdf_panel}.
 *
 * <p>Colors are interpolated by the vertex stage exactly like a bilinear gradient:
 * {@code topLeft} → {@code topRight} across X and {@code topLeft} → {@code bottomLeft} across Y.
 * The fragment stage applies the same SDF alpha as {@link SdfRectangleRenderState}, so a
 * gradient can have rounded corners without an extra mask draw.</p>
 *
 * <p>Vertex data layout matches {@link SdfRectangleRenderState}:</p>
 * <ul>
 *   <li>{@code UV0} — local 0..1 coordinates;</li>
 *   <li>{@code UV1} — rectangle width and height in GUI pixels;</li>
 *   <li>{@code UV2} — corner radius and softness in 1/16 pixel units.</li>
 * </ul>
 */
public record SdfGradientRectangleRenderState(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    float x0,
    float y0,
    float x1,
    float y1,
    int topLeft,
    int topRight,
    int bottomLeft,
    int bottomRight,
    int radius,
    int cornerMask,
    float softness,
    ScreenRectangle scissorArea,
    ScreenRectangle bounds
) implements GuiElementRenderState {
    private static final float FIXED_POINT = 16.0f;

    /**
     * Creates a state and computes its bounds once.
     */
    public SdfGradientRectangleRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        float x0,
        float y0,
        float x1,
        float y1,
        int topLeft,
        int topRight,
        int bottomLeft,
        int bottomRight,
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
            topLeft,
            topRight,
            bottomLeft,
            bottomRight,
            radius,
            cornerMask,
            softness,
            scissorArea,
            GuiBounds.compute(pose, x0, y0, x1, y1)
        );
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        float width = x1 - x0;
        float height = y1 - y0;
        int radiusFixed = SdfCorners.pack(radius, cornerMask);
        int softnessFixed = Math.round(softness * FIXED_POINT);
        int widthFixed = Math.round(width);
        int heightFixed = Math.round(height);

        vertex(consumer, x0, y0, 0.0f, 0.0f, widthFixed, heightFixed, radiusFixed, softnessFixed, topLeft);
        vertex(consumer, x0, y1, 0.0f, 1.0f, widthFixed, heightFixed, radiusFixed, softnessFixed, bottomLeft);
        vertex(consumer, x1, y1, 1.0f, 1.0f, widthFixed, heightFixed, radiusFixed, softnessFixed, bottomRight);
        vertex(consumer, x1, y0, 1.0f, 0.0f, widthFixed, heightFixed, radiusFixed, softnessFixed, topRight);
    }

    @Override
    public ScreenRectangle bounds() {
        return GuiBounds.resolve(bounds, pose, x0, y0, x1, y1);
    }

    private void vertex(
        VertexConsumer consumer,
        float x,
        float y,
        float u,
        float v,
        int width,
        int height,
        int radiusFixed,
        int softnessFixed,
        int color
    ) {
        consumer.addVertexWith2DPose(pose, x, y)
            .setColor(color)
            .setUv(u, v)
            .setUv1(width, height)
            .setUv2(radiusFixed, softnessFixed);
    }
}
