package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2fc;

import java.util.Objects;

/**
 * GUI render state for a rounded outline evaluated by {@code kuruma:core/sdf_panel}.
 *
 * <p>Unlike drawing a filled outer rectangle and a filled inner rectangle, this state emits only
 * the border ring. The panel interior therefore keeps its own alpha and does not become opaque.
 * The border thickness is packed as a negative value so the unified panel shader selects the ring
 * mode while sharing the fill pipeline and draw.</p>
 *
 * <p>Vertex data:</p>
 * <ul>
 *   <li>{@code UV0} — local 0..1 coordinates;</li>
 *   <li>{@code UV1} — rectangle width and height in GUI pixels;</li>
 *   <li>{@code UV2} — corner radius and negated border thickness in 1/16 pixel units.</li>
 * </ul>
 *
 * @param pipeline     outline pipeline
 * @param textureSetup texture setup, normally {@link TextureSetup#noTexture()}
 * @param pose         GUI pose
 * @param x0           left edge
 * @param y0           top edge
 * @param x1           right edge
 * @param y1           bottom edge
 * @param color        ARGB outline color
 * @param radius       corner radius in GUI pixels
 * @param thickness    border thickness in GUI pixels
 * @param scissorArea  active scissor rectangle, or {@code null}
 */
public record SdfOutlineRectangleRenderState(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    float x0,
    float y0,
    float x1,
    float y1,
    int color,
    int radius,
    int cornerMask,
    float thickness,
    ScreenRectangle scissorArea,
    ScreenRectangle bounds
) implements GuiElementRenderState {
    private static final float FIXED_POINT = 16.0f;

    /**
     * Creates a state and computes its bounds once.
     */
    public SdfOutlineRectangleRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        float x0,
        float y0,
        float x1,
        float y1,
        int color,
        int radius,
        int cornerMask,
        float thickness,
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
            thickness,
            scissorArea,
            GuiBounds.compute(pose, x0, y0, x1, y1)
        );
    }

    /**
     * Validates required render state fields.
     */
    public SdfOutlineRectangleRenderState {
        Objects.requireNonNull(pipeline, "pipeline");
        Objects.requireNonNull(textureSetup, "textureSetup");
        Objects.requireNonNull(pose, "pose");
        Objects.requireNonNull(bounds, "bounds");
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        int width = Math.round(x1 - x0);
        int height = Math.round(y1 - y0);
        int radiusFixed = SdfCorners.pack(radius, cornerMask);
        int thicknessFixed = Math.round(thickness * FIXED_POINT);
        int packedThickness = pipeline == Pipelines.SDF_PANEL ? -thicknessFixed : thicknessFixed;

        vertex(consumer, x0, y0, 0.0f, 0.0f, width, height, radiusFixed, packedThickness);
        vertex(consumer, x0, y1, 0.0f, 1.0f, width, height, radiusFixed, packedThickness);
        vertex(consumer, x1, y1, 1.0f, 1.0f, width, height, radiusFixed, packedThickness);
        vertex(consumer, x1, y0, 1.0f, 0.0f, width, height, radiusFixed, packedThickness);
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
        int packedThickness
    ) {
        consumer.addVertexWith2DPose(pose, x, y)
            .setColor(color)
            .setUv(u, v)
            .setUv1(width, height)
            .setUv2(radiusFixed, packedThickness);
    }
}
