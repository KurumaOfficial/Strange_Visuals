package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Arrays;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.renderer.RenderPipelines;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * Textured quads that share one texture, one colour (or one top and one bottom colour) and one
 * pose: a run of glyphs or a sprite.
 *
 * <p>Drawn with vanilla's textured GUI pipeline. The quad array grows to the longest run the
 * element has carried and is reused afterwards, so a pooled element stops allocating once it has
 * seen its longest string.
 */
final class TexturedElement implements GuiElementRenderState {

    /** x0, y0, x1, y1, u0, v0, u1, v1 per quad. */
    private static final int STRIDE = 8;

    private final Matrix3x2f pose = new Matrix3x2f();
    private float[] quads = new float[STRIDE * 16];
    private int count;
    private int color;
    private int bottomColor;
    private TextureSetup texture;
    private RenderPipeline pipeline = RenderPipelines.GUI_TEXTURED;
    private ScreenRectangle scissor;
    private ScreenRectangle bounds;
    private float left;
    private float top;
    private float right;
    private float bottom;

    /** Starts a new run; quads are added with {@link #add} and the run is closed by {@link #finish}. */
    void begin(Matrix3x2fc pose, ScreenRectangle scissor, TextureSetup texture, int color) {
        begin(RenderPipelines.GUI_TEXTURED, pose, scissor, texture, color);
    }

    /** Starts a run drawn with {@code pipeline}, which takes position, texture and colour. */
    void begin(RenderPipeline pipeline, Matrix3x2fc pose, ScreenRectangle scissor, TextureSetup texture, int color) {
        this.pipeline = pipeline;
        this.pose.set(pose);
        this.scissor = scissor;
        this.texture = texture;
        this.color = color;
        this.bottomColor = color;
        this.count = 0;
        this.left = Float.POSITIVE_INFINITY;
        this.top = Float.POSITIVE_INFINITY;
        this.right = Float.NEGATIVE_INFINITY;
        this.bottom = Float.NEGATIVE_INFINITY;
    }

    /** Gives the bottom edge of every quad of this run its own colour, for a vertical gradient. */
    void bottomColor(int color) {
        this.bottomColor = color;
    }

    /** Adds a quad in GUI units with its texture coordinates. */
    void add(float x0, float y0, float x1, float y1, float u0, float v0, float u1, float v1) {
        int offset = count * STRIDE;
        if (offset + STRIDE > quads.length) {
            quads = Arrays.copyOf(quads, quads.length * 2);
        }
        quads[offset] = x0;
        quads[offset + 1] = y0;
        quads[offset + 2] = x1;
        quads[offset + 3] = y1;
        quads[offset + 4] = u0;
        quads[offset + 5] = v0;
        quads[offset + 6] = u1;
        quads[offset + 7] = v1;
        count++;
        left = Math.min(left, x0);
        top = Math.min(top, y0);
        right = Math.max(right, x1);
        bottom = Math.max(bottom, y1);
    }

    /**
     * Closes the run.
     *
     * @return {@code false} when there is nothing to draw: no quads, or the scissor hides them all
     */
    boolean finish() {
        if (count == 0) {
            return false;
        }
        bounds = ElementBounds.of(pose, left, top, right, bottom, scissor, bounds);
        return bounds != null;
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        // A mirrored pose turns the quads round; they are then given in the other order, so the
        // culling GUI pipeline still draws them (a mirrored glyph, as style 6 draws its leave icon).
        boolean mirrored = pose.determinant() < 0;
        for (int quad = 0, offset = 0; quad < count; quad++, offset += STRIDE) {
            float x0 = quads[offset];
            float y0 = quads[offset + 1];
            float x1 = quads[offset + 2];
            float y1 = quads[offset + 3];
            float u0 = quads[offset + 4];
            float v0 = quads[offset + 5];
            float u1 = quads[offset + 6];
            float v1 = quads[offset + 7];
            if (mirrored) {
                consumer.addVertexWith2DPose(pose, x0, y0).setUv(u0, v0).setColor(color);
                consumer.addVertexWith2DPose(pose, x1, y0).setUv(u1, v0).setColor(color);
                consumer.addVertexWith2DPose(pose, x1, y1).setUv(u1, v1).setColor(bottomColor);
                consumer.addVertexWith2DPose(pose, x0, y1).setUv(u0, v1).setColor(bottomColor);
                continue;
            }
            consumer.addVertexWith2DPose(pose, x0, y0).setUv(u0, v0).setColor(color);
            consumer.addVertexWith2DPose(pose, x0, y1).setUv(u0, v1).setColor(bottomColor);
            consumer.addVertexWith2DPose(pose, x1, y1).setUv(u1, v1).setColor(bottomColor);
            consumer.addVertexWith2DPose(pose, x1, y0).setUv(u1, v0).setColor(color);
        }
    }

    @Override
    public RenderPipeline pipeline() {
        return pipeline;
    }

    @Override
    public TextureSetup textureSetup() {
        return texture;
    }

    @Override
    public ScreenRectangle scissorArea() {
        return scissor;
    }

    @Override
    public ScreenRectangle bounds() {
        return bounds;
    }
}
