package dev.kuruma.render.text;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.render.GuiBounds;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2fc;

import java.util.Objects;

/**
 * GUI render state for one batched text string.
 *
 * <p>The state retains the string and font, and emits every glyph quad only when the GUI renderer
 * builds vertices. No per-glyph render state or draw call is created.</p>
 *
 * @param pipeline     text pipeline
 * @param textureSetup font atlas texture
 * @param pose         GUI pose
 * @param x            left edge in GUI coordinates
 * @param y            top edge in GUI coordinates
 * @param color        ARGB color
 * @param text         text to draw
 * @param font         font atlas
 * @param scissorArea  active scissor rectangle, or {@code null}
 * @param bounds       precomputed transformed screen bounds
 */
public record GuiTextRenderState(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    int x,
    int y,
    int color,
    String text,
    KurumaFont font,
    ScreenRectangle scissorArea,
    ScreenRectangle bounds
) implements GuiElementRenderState {
    /**
     * Creates a state and measures the text/bounds once.
     *
     * @param pipeline     text pipeline
     * @param textureSetup font atlas texture
     * @param pose         GUI pose
     * @param x            left edge
     * @param y            top edge
     * @param color        ARGB color
     * @param text         text to draw
     * @param font         font atlas
     * @param scissorArea  active scissor rectangle, or {@code null}
     */
    public GuiTextRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        int x,
        int y,
        int color,
        String text,
        KurumaFont font,
        ScreenRectangle scissorArea
    ) {
        this(
            pipeline,
            textureSetup,
            pose,
            x,
            y,
            color,
            text,
            font,
            scissorArea,
            GuiBounds.compute(
                pose,
                x,
                y,
                x + Math.max(1, (int) Math.ceil(font.width(text))),
                y + Math.max(1, (int) Math.ceil(font.height(text)))
            )
        );
    }

    /**
     * Validates and normalizes the state.
     */
    public GuiTextRenderState {
        Objects.requireNonNull(pipeline, "pipeline");
        Objects.requireNonNull(textureSetup, "textureSetup");
        Objects.requireNonNull(pose, "pose");
        Objects.requireNonNull(text, "text");
        Objects.requireNonNull(font, "font");
        Objects.requireNonNull(bounds, "bounds");
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        font.buildVertices(consumer, pose, x, y, color, text);
    }

    @Override
    public ScreenRectangle bounds() {
        if (GuiBounds.cachingEnabled()) {
            return bounds;
        }
        int width = Math.max(1, (int) Math.ceil(font.width(text)));
        int height = Math.max(1, (int) Math.ceil(font.height(text)));
        return GuiBounds.compute(pose, x, y, x + width, y + height);
    }
}
