package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2fc;

import java.util.Objects;

/**
 * GUI render state for an SDF arc segment evaluated by {@code kuruma:core/sdf_arc}.
 *
 * <p>The arc is square. {@code UV0} carries local 0..1 coordinates, {@code UV1} the square size and
 * radius fraction, {@code UV2} the thickness fraction and sweep, and {@code Normal} the second RGB
 * color. Fractions use 1/10000 and angles use 1/10 degree fixed point. The layout avoids per-draw
 * uniforms, so the arc stays batched with the rest of the GUI geometry.</p>
 *
 * @param pipeline          arc pipeline
 * @param textureSetup      texture setup, normally {@link TextureSetup#noTexture()}
 * @param pose              GUI pose
 * @param x0                left edge
 * @param y0                top edge
 * @param x1                right edge
 * @param y1                bottom edge
 * @param color             first ARGB color at angle 0/180
 * @param color2            second RGB color at angle 90/270; alpha comes from {@code color}
 * @param radiusFraction    inner radius as a fraction of half-size
 * @param thicknessFraction ring thickness as a fraction of half-size
 * @param endDegrees        arc sweep in degrees from 0
 * @param scissorArea       active scissor rectangle, or {@code null}
 */
public record SdfArcRenderState(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    float x0,
    float y0,
    float x1,
    float y1,
    int color,
    int color2,
    float radiusFraction,
    float thicknessFraction,
    float endDegrees,
    ScreenRectangle scissorArea,
    ScreenRectangle bounds
) implements GuiElementRenderState {
    /**
     * Creates a state and computes its bounds once.
     */
    public SdfArcRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        float x0,
        float y0,
        float x1,
        float y1,
        int color,
        int color2,
        float radiusFraction,
        float thicknessFraction,
        float endDegrees,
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
            color2,
            radiusFraction,
            thicknessFraction,
            endDegrees,
            scissorArea,
            GuiBounds.compute(pose, x0, y0, x1, y1)
        );
    }

    /**
     * Validates required render state fields.
     */
    public SdfArcRenderState {
        Objects.requireNonNull(pipeline, "pipeline");
        Objects.requireNonNull(textureSetup, "textureSetup");
        Objects.requireNonNull(pose, "pose");
        Objects.requireNonNull(bounds, "bounds");
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        int size = Math.max(1, Math.round(Math.min(x1 - x0, y1 - y0)));
        float right = x0 + size;
        float bottom = y0 + size;
        int radiusFixed = fixedFraction(radiusFraction);
        int thicknessFixed = fixedFraction(thicknessFraction);
        int endFixed = fixedAngle(endDegrees);
        float normalX = ((color2 >>> 16) & 0xFF) / 127.5f - 1.0f;
        float normalY = ((color2 >>> 8) & 0xFF) / 127.5f - 1.0f;
        float normalZ = (color2 & 0xFF) / 127.5f - 1.0f;

        vertex(consumer, x0, y0, 0.0f, 0.0f, size, radiusFixed, thicknessFixed, endFixed,
            normalX, normalY, normalZ);
        vertex(consumer, x0, bottom, 0.0f, 1.0f, size, radiusFixed, thicknessFixed, endFixed,
            normalX, normalY, normalZ);
        vertex(consumer, right, bottom, 1.0f, 1.0f, size, radiusFixed, thicknessFixed, endFixed,
            normalX, normalY, normalZ);
        vertex(consumer, right, y0, 1.0f, 0.0f, size, radiusFixed, thicknessFixed, endFixed,
            normalX, normalY, normalZ);
    }

    @Override
    public ScreenRectangle bounds() {
        return GuiBounds.resolve(bounds, pose, x0, y0, x1, y1);
    }

    private static int fixedFraction(float value) {
        float clamped = Math.max(0.0f, Math.min(1.0f, value));
        return Math.round(clamped * 10_000.0f);
    }

    private static int fixedAngle(float value) {
        float clamped = Math.max(0.0f, Math.min(360.0f, value));
        return Math.round(clamped * 10.0f);
    }

    private void vertex(
        VertexConsumer consumer,
        float x,
        float y,
        float u,
        float v,
        int size,
        int radiusFixed,
        int thicknessFixed,
        int endFixed,
        float normalX,
        float normalY,
        float normalZ
    ) {
        consumer.addVertexWith2DPose(pose, x, y)
            .setColor(color)
            .setUv(u, v)
            .setUv1(size, radiusFixed)
            .setUv2(thicknessFixed, endFixed)
            .setNormal(normalX, normalY, normalZ);
    }
}
