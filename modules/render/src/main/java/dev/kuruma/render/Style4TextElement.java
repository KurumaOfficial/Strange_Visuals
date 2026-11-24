package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Arrays;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * A run of style 4-style text in the GUI render state: glyph quads of {@link GuiPipelines#STYLE4_TEXT}
 * from the distance-field atlas, each quad the glyph's box, its corners telling the shader where in
 * the box a pixel lies. Instances are pooled per frame.
 */
final class Style4TextElement implements GuiElementRenderState {

    /** x0, y0, x1, y1, u0, v0, u1, v1. */
    private static final int STRIDE = 8;
    /** The far corner of the glyph box, as stored in a short. */
    private static final int FAR = 16384;

    private final Matrix3x2f pose = new Matrix3x2f();
    private float[] quads = new float[STRIDE * 16];
    private int count;
    private int color;
    private float shaded;
    private float opacity;
    private int smoothnessBits;
    private TextureSetup texture;
    private RenderPipeline pipeline = GuiPipelines.STYLE4_TEXT;
    private ScreenRectangle scissor;
    private ScreenRectangle bounds;
    private float left;
    private float top;
    private float right;
    private float bottom;

    void begin(Matrix3x2fc pose, ScreenRectangle scissor, TextureSetup texture, int color, boolean shaded,
        float opacity, float smoothness) {
        begin(GuiPipelines.STYLE4_TEXT, pose, scissor, texture, color, shaded, opacity, smoothness);
    }

    /** {@link #begin}, drawn by {@code pipeline}: the style 7 style's text reads the same vertices. */
    void begin(RenderPipeline pipeline, Matrix3x2fc pose, ScreenRectangle scissor, TextureSetup texture, int color,
        boolean shaded, float opacity, float smoothness) {
        this.pipeline = pipeline;
        this.pose.set(pose);
        this.scissor = scissor;
        this.texture = texture;
        this.color = color;
        this.shaded = shaded ? 1.0f : 0.0f;
        this.opacity = opacity;
        this.smoothnessBits = Float.floatToRawIntBits(smoothness);
        this.count = 0;
        this.left = Float.POSITIVE_INFINITY;
        this.top = Float.POSITIVE_INFINITY;
        this.right = Float.NEGATIVE_INFINITY;
        this.bottom = Float.NEGATIVE_INFINITY;
    }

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

    /** @return {@code false} when there is nothing to draw */
    boolean finish() {
        if (count == 0) {
            return false;
        }
        bounds = ElementBounds.of(pose, left, top, right, bottom, scissor, bounds);
        return bounds != null;
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        for (int quad = 0, offset = 0; quad < count; quad++, offset += STRIDE) {
            float x0 = quads[offset];
            float y0 = quads[offset + 1];
            float x1 = quads[offset + 2];
            float y1 = quads[offset + 3];
            float u0 = quads[offset + 4];
            float v0 = quads[offset + 5];
            float u1 = quads[offset + 6];
            float v1 = quads[offset + 7];
            // The reference meant to give its shader each corner's place across and down in the
            // colour's red and green, but wrote "across" into blue: its shader reads 0 across at
            // every corner. Kept, as it sets how its white text is shaded.
            vertex(consumer, x0, y0, u0, v0, 0, 0);
            vertex(consumer, x0, y1, u0, v1, 0, FAR);
            vertex(consumer, x1, y1, u1, v1, 0, FAR);
            vertex(consumer, x1, y0, u1, v0, 0, 0);
        }
    }

    private void vertex(VertexConsumer consumer, float x, float y, float u, float v, int placeX, int placeY) {
        consumer.addVertexWith2DPose(pose, x, y)
            .setColor(color)
            .setUv(u, v)
            .setUv1(placeX, placeY)
            .setUv2((short) smoothnessBits, (short) (smoothnessBits >>> 16))
            .setNormal(shaded, 0.0f, 0.0f)
            .setLineWidth(opacity);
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
