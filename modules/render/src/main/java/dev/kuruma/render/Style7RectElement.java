package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * One box of the style 7 style in the GUI render state: a single quad of {@link GuiPipelines#STYLE7_RECT}
 * or {@link GuiPipelines#STYLE7_SAMPLED_RECT}, exactly the box (style 7's quads have no margin: its
 * edge fades out inside them). Size, radius and opacity reach the shader unrounded (see
 * {@code style7_rect.vsh}).
 *
 * <p>Style 7 clips by discarding the pixels whose centres lie outside a rectangle of fractional
 * pixels; here the quad itself is cut to that rectangle ({@link Style7Look#pushClip}) and its place
 * in the box cut with it, which keeps exactly the same pixels and shades each the same. Instances
 * are pooled per frame; {@link #set} fills every field.
 */
final class Style7RectElement implements GuiElementRenderState {

    static final int PLAIN = 0;
    static final int BLURRED = 1;
    static final int TEXTURED = 2;
    static final int BORDER = 4;
    static final int ACROSS = 8;
    static final int TO_BLACK = 16;
    /** A gradient down from the first colour to the second ({@link #ACROSS} and {@link #TO_BLACK} together). */
    static final int DOWN = ACROSS | TO_BLACK;
    /** Style 7's HUD mix of the blur, 0.9 ({@code ClickGuiSettings.hudBlurMix}). */
    static final int MIX_HUD = 32;
    /** A full mix: the colour alone, the blur only under its transparency. */
    static final int MIX_FULL = 64;
    /**
     * Glass (style 7's start screen buttons): the mix is the second value as float bits, the colour
     * a radial gradient from white at the top middle to the first colour.
     */
    static final int GLASS = 96;
    /** A shadow: the box's shape blurred by half the spread (the second value as float bits), outside it only. */
    static final int SHADOW = 3;

    static final int TOP_LEFT = 1;
    static final int TOP_RIGHT = 2;
    static final int BOTTOM_RIGHT = 4;
    static final int BOTTOM_LEFT = 8;
    static final int ALL = 15;
    /** With the corners: the corners left out take a second radius, given as the second value. */
    static final int SECOND_RADIUS = 16;
    /**
     * With the corners: a pointer hangs below the middle of the box's bottom edge, its width and
     * height packed as the second value ({@link #pointerSize}); the box's height takes the pointer in.
     */
    static final int POINTER = 32;

    private static final Matrix3x2fc IDENTITY = new Matrix3x2f();

    private RenderPipeline pipeline;
    private TextureSetup texture;
    private float left;
    private float top;
    private float right;
    private float bottom;
    private float u0;
    private float v0;
    private float u1;
    private float v1;
    private float width;
    private float height;
    private int radiusBits;
    private int first;
    private int secondBits;
    private float flags;
    private float corners;
    private float borderWidth;
    private ScreenRectangle scissor;
    private ScreenRectangle bounds;

    /**
     * @param pose an axis-aligned pose (scale and translation)
     * @param clip the clip in screen GUI units ({@code x0, y0, x1, y1}), or {@code null}
     * @param scissor vanilla's scissor, for boxes drawn by shared pages under it
     * @param kind {@link #PLAIN}, {@link #BLURRED}, {@link #TEXTURED} or {@link #SHADOW}, with
     *     {@link #BORDER}, {@link #ACROSS}, {@link #TO_BLACK} or {@link #GLASS} added
     * @param second the border colour, the gradient's top-right colour, or a texture's opacity as
     *     {@link Float#floatToRawIntBits}
     * @return {@code false} when nothing of the box is left to draw
     */
    boolean set(TextureSetup texture, Matrix3x2fc pose, float[] clip, ScreenRectangle scissor, float x, float y, float width,
                float height, float radius, int roundCorners, int kind, int first, int second, float border) {
        boolean sampled = (kind & 3) == BLURRED || (kind & 3) == TEXTURED;
        this.pipeline = sampled ? GuiPipelines.STYLE7_SAMPLED_RECT : GuiPipelines.STYLE7_RECT;
        this.texture = sampled ? texture : TextureSetup.noTexture();
        float x0 = pose.m00() * x + pose.m20();
        float y0 = pose.m11() * y + pose.m21();
        float x1 = pose.m00() * (x + width) + pose.m20();
        float y1 = pose.m11() * (y + height) + pose.m21();
        this.left = x0;
        this.top = y0;
        this.right = x1;
        this.bottom = y1;
        this.u0 = 0;
        this.v0 = 0;
        this.u1 = 1;
        this.v1 = 1;
        if (clip != null) {
            if (x0 < clip[0]) {
                left = clip[0];
                u0 = (left - x0) / (x1 - x0);
            }
            if (y0 < clip[1]) {
                top = clip[1];
                v0 = (top - y0) / (y1 - y0);
            }
            if (x1 > clip[2]) {
                right = clip[2];
                u1 = (right - x0) / (x1 - x0);
            }
            if (y1 > clip[3]) {
                bottom = clip[3];
                v1 = (bottom - y0) / (y1 - y0);
            }
            if (left >= right || top >= bottom) {
                return false;
            }
        }
        this.width = width;
        this.height = height;
        this.radiusBits = Float.floatToRawIntBits(radius);
        this.first = first;
        this.secondBits = second;
        // Bytes of the normal: values written a half above so the conversion's truncation keeps them.
        this.flags = (kind + 0.5f) / 127.0f;
        this.corners = (roundCorners + 0.5f) / 127.0f;
        this.borderWidth = (Math.round(Math.min(Math.max(border, 0), 12.6f) * 10) + 0.5f) / 127.0f;
        this.scissor = scissor;
        this.bounds = ElementBounds.of(IDENTITY, left, top, right, bottom, scissor, bounds);
        return bounds != null;
    }

    /** A pointer's width and height as the second value: each in 128ths of a unit, up to 511.99. */
    static int pointerSize(float width, float height) {
        int across = Math.clamp(Math.round(width * 128), 0, 0xFFFF);
        int down = Math.clamp(Math.round(height * 128), 0, 0xFFFF);
        return across | down << 16;
    }

    /** Style 7's vertex order and place in the box: top-left, bottom-left, bottom-right, top-right. */
    @Override
    public void buildVertices(VertexConsumer consumer) {
        vertex(consumer, left, top, u0, v0);
        vertex(consumer, left, bottom, u0, v1);
        vertex(consumer, right, bottom, u1, v1);
        vertex(consumer, right, top, u1, v0);
    }

    private void vertex(VertexConsumer consumer, float px, float py, float u, float v) {
        consumer.addVertex(px, py, width)
            .setColor(first)
            .setUv(u, v)
            .setUv1((short) secondBits, (short) (secondBits >>> 16))
            .setUv2((short) radiusBits, (short) (radiusBits >>> 16))
            .setNormal(flags, corners, borderWidth)
            .setLineWidth(height);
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
