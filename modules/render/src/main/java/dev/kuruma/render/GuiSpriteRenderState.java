package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Objects;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2fc;

/**
 * GUI render state for one textured quad.
 *
 * <p>Uses the text pipeline: it already samples one texture, takes a per-vertex colour and uses the
 * GUI vertex format, so an icon costs one state and one quad.
 *
 * @param pipeline    textured pipeline
 * @param textureSetup icon texture
 * @param pose        GUI pose
 * @param x           left edge in GUI coordinates
 * @param y           top edge in GUI coordinates
 * @param width       width in GUI pixels
 * @param height      height in GUI pixels
 * @param color       ARGB tint
 * @param scissorArea active scissor rectangle, or {@code null}
 * @param bounds      precomputed transformed screen bounds
 */
public record GuiSpriteRenderState(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    int x,
    int y,
    int width,
    int height,
    int color,
    ScreenRectangle scissorArea,
    ScreenRectangle bounds
) implements GuiElementRenderState {

    public GuiSpriteRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        int x,
        int y,
        int width,
        int height,
        int color,
        ScreenRectangle scissorArea
    ) {
        this(pipeline, textureSetup, pose, x, y, width, height, color, scissorArea,
            GuiBounds.compute(pose, x, y, x + width, y + height));
    }

    public GuiSpriteRenderState {
        Objects.requireNonNull(pipeline, "pipeline");
        Objects.requireNonNull(textureSetup, "textureSetup");
        Objects.requireNonNull(pose, "pose");
        Objects.requireNonNull(bounds, "bounds");
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Sprite size must be positive: " + width + "x" + height);
        }
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        GuiVertex.add(consumer, pose, x, y).setUv(0.0f, 0.0f).setColor(color);
        GuiVertex.add(consumer, pose, x, y + height).setUv(0.0f, 1.0f).setColor(color);
        GuiVertex.add(consumer, pose, x + width, y + height).setUv(1.0f, 1.0f).setColor(color);
        GuiVertex.add(consumer, pose, x + width, y).setUv(1.0f, 0.0f).setColor(color);
    }
}
