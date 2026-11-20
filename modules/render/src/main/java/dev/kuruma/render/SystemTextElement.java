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
 * A run of System-style text in the GUI render state: glyph quads of {@link GuiPipelines#SYSTEM_TEXT}.
 *
 * <p>Each quad also carries where its corners lie in the glyph's box of the reference font, so the
 * shader can shade the glyph as the reference does. Instances are pooled per frame.
 */
final class SystemTextElement implements GuiElementRenderState {

    /** x0, y0, x1, y1, u0, v0, u1, v1, then the glyph-box place of (x0, y0) and of (x1, y1). */
    private static final int STRIDE = 12;
    /** Glyph-box places are stored as shorts in these steps. */
    static final float PLACE_STEPS = 16384.0f;

    private final Matrix3x2f pose = new Matrix3x2f();
    private float[] quads = new float[STRIDE * 16];
    private int count;
    private int color;
    private int shaded;
    private float opacity;
    private TextureSetup texture;
    private ScreenRectangle scissor;
    private ScreenRectangle bounds;
    private float left;
    private float top;
    private float right;
    private float bottom;

    void begin(Matrix3x2fc pose, ScreenRectangle scissor, TextureSetup texture, int color, boolean shaded,
        float opacity) {
        this.pose.set(pose);
        this.scissor = scissor;
        this.texture = texture;
        this.color = color;
        this.shaded = shaded ? 1 : 0;
        this.opacity = opacity;
        this.count = 0;
        this.left = Float.POSITIVE_INFINITY;
        this.top = Float.POSITIVE_INFINITY;
        this.right = Float.NEGATIVE_INFINITY;
        this.bottom = Float.NEGATIVE_INFINITY;
    }

    void add(float x0, float y0, float x1, float y1, float u0, float v0, float u1, float v1,
        float placeX0, float placeY0, float placeX1, float placeY1) {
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
        quads[offset + 8] = placeX0;
        quads[offset + 9] = placeY0;
        quads[offset + 10] = placeX1;
        quads[offset + 11] = placeY1;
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
            int px0 = place(quads[offset + 8]);
            int py0 = place(quads[offset + 9]);
            int px1 = place(quads[offset + 10]);
            int py1 = place(quads[offset + 11]);
            vertex(consumer, x0, y0, u0, v0, px0, py0);
            vertex(consumer, x0, y1, u0, v1, px0, py1);
            vertex(consumer, x1, y1, u1, v1, px1, py1);
            vertex(consumer, x1, y0, u1, v0, px1, py0);
        }
    }

    private void vertex(VertexConsumer consumer, float x, float y, float u, float v, int placeX, int placeY) {
        consumer.addVertexWith2DPose(pose, x, y)
            .setColor(color)
            .setUv(u, v)
            .setUv1(placeX, placeY)
            .setUv2(shaded, 0)
            .setNormal(0.0f, 0.0f, 0.0f)
            .setLineWidth(opacity);
    }

    private static int place(float value) {
        return Math.round(Math.max(-1.99f, Math.min(1.99f, value)) * PLACE_STEPS);
    }

    @Override
    public RenderPipeline pipeline() {
        return GuiPipelines.SYSTEM_TEXT;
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
