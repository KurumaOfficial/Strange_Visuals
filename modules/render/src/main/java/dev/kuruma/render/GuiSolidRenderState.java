package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2fc;

import java.util.Objects;

/**
 * GUI render state for an axis-aligned solid quad with float geometry.
 *
 * <p>{@link net.minecraft.client.gui.GuiGraphics#fill} only accepts integer coordinates. Crosshair
 * arms and other 0.5-pixel HUD lines need the exact float rectangle, so this state submits four
 * vertices directly through the existing {@code kuruma:pipeline/gui_solid} pipeline.</p>
 *
 * @param pipeline     solid pipeline
 * @param textureSetup texture setup, normally {@link TextureSetup#noTexture()}
 * @param pose         GUI pose
 * @param x0           left edge
 * @param y0           top edge
 * @param x1           right edge
 * @param y1           bottom edge
 * @param color        ARGB color
 * @param scissorArea  active scissor rectangle, or {@code null}
 * @param bounds       precomputed transformed screen bounds
 */
public record GuiSolidRenderState(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    float x0,
    float y0,
    float x1,
    float y1,
    int color,
    ScreenRectangle scissorArea,
    ScreenRectangle bounds
) implements GuiElementRenderState {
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
     * @param scissorArea  active scissor rectangle, or {@code null}
     */
    public GuiSolidRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        float x0,
        float y0,
        float x1,
        float y1,
        int color,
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
            scissorArea,
            GuiBounds.compute(pose, x0, y0, x1, y1)
        );
    }

    /**
     * Validates required fields.
     */
    public GuiSolidRenderState {
        Objects.requireNonNull(pipeline, "pipeline");
        Objects.requireNonNull(textureSetup, "textureSetup");
        Objects.requireNonNull(pose, "pose");
        Objects.requireNonNull(bounds, "bounds");
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        consumer.addVertexWith2DPose(pose, x0, y0).setColor(color);
        consumer.addVertexWith2DPose(pose, x0, y1).setColor(color);
        consumer.addVertexWith2DPose(pose, x1, y1).setColor(color);
        consumer.addVertexWith2DPose(pose, x1, y0).setColor(color);
    }

    @Override
    public ScreenRectangle bounds() {
        return GuiBounds.resolve(bounds, pose, x0, y0, x1, y1);
    }
}
