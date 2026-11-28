package dev.kuruma.render;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * The style 7 style's drawing: its boxes (style 7's {@code BASIC_RECT}, {@code BLURRED_RECT} and
 * {@code TEXTURE_RECT}) and its text ({@code MsdfFont}), at the size and place they are given and
 * through the current pose. Colours are ARGB. See {@code style7_rect.fsh} and {@code style7_text.fsh}.
 */
public final class Style7Look {

    /** Corners for {@link #rect(GuiGraphics, float, float, float, float, float, int, int)}. */
    public static final int ALL_CORNERS = Style7RectElement.ALL;
    public static final int LEFT_CORNERS = Style7RectElement.TOP_LEFT | Style7RectElement.BOTTOM_LEFT;

    private static final GuiTexture HUE = GuiTexture.classpath("/assets/kuruma/textures/style7/hue.png");
    private static final Matrix3x2fc IDENTITY = new Matrix3x2f();
    private static final Deque<float[]> CLIPS = new ArrayDeque<>();
    private static final float[] NO_CLIP = {-100000, -100000, 100000, 100000};

    private Style7Look() {
    }

    /** {@code BASIC_RECT}: a fill of one colour. */
    public static void rect(GuiGraphics graphics, float x, float y, float width, float height, float radius, int color) {
        submit(graphics, null, x, y, width, height, radius, ALL_CORNERS, Style7RectElement.PLAIN, color, 0, 0);
    }

    /** {@code BASIC_RECT} with only some corners round. */
    public static void rect(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                            int corners, int color) {
        submit(graphics, null, x, y, width, height, radius, corners, Style7RectElement.PLAIN, color, 0, 0);
    }

    /** {@code BASIC_RECT} with a border of {@code borderWidth} in {@code border}. */
    public static void bordered(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                int color, float borderWidth, int border) {
        submit(graphics, null, x, y, width, height, radius, ALL_CORNERS, Style7RectElement.PLAIN | Style7RectElement.BORDER,
            color, border, borderWidth);
    }

    /** {@code BLURRED_RECT}: the blurred scene under the colour, by style 7's mix. */
    public static void blurred(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                               int corners, int color) {
        submit(graphics, Style7Blur.request(), x, y, width, height, radius, corners, Style7RectElement.BLURRED, color, 0, 0);
    }

    /** {@code BLURRED_RECT} with a border. */
    public static void blurred(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                               int color, float borderWidth, int border) {
        submit(graphics, Style7Blur.request(), x, y, width, height, radius, ALL_CORNERS,
            Style7RectElement.BLURRED | Style7RectElement.BORDER, color, border, borderWidth);
    }

    /** {@code BLURRED_RECT} at style 7's HUD mix (0.9). */
    public static void hudBlurred(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                  int color) {
        submit(graphics, Style7Blur.request(), x, y, width, height, radius, ALL_CORNERS,
            Style7RectElement.BLURRED | Style7RectElement.MIX_HUD, color, 0, 0);
    }

    /** {@code BLURRED_RECT.drawWithBorder} at style 7's HUD mix (0.9). */
    public static void hudBlurred(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                  int color, float borderWidth, int border) {
        submit(graphics, Style7Blur.request(), x, y, width, height, radius, ALL_CORNERS,
            Style7RectElement.BLURRED | Style7RectElement.MIX_HUD | Style7RectElement.BORDER, color, border, borderWidth);
    }

    /** {@code BLURRED_RECT} at style 7's HUD mix, its top corners {@code top} round and its bottom ones {@code bottom}. */
    public static void hudBlurred(GuiGraphics graphics, float x, float y, float width, float height, float top,
                                  float bottom, int color) {
        submit(graphics, Style7Blur.request(), x, y, width, height, top,
            Style7RectElement.TOP_LEFT | Style7RectElement.TOP_RIGHT | Style7RectElement.SECOND_RADIUS,
            Style7RectElement.BLURRED | Style7RectElement.MIX_HUD, color, Float.floatToRawIntBits(bottom), 0);
    }

    /**
     * {@code BLURRED_RECT.drawPointer} at style 7's HUD mix: the box {@code height} tall, and under
     * the middle of its bottom edge a pointer {@code pointerWidth} wide narrowing over
     * {@code pointerHeight} along style 7's curve, in one shape.
     */
    public static void hudPointer(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                  float pointerWidth, float pointerHeight, int color) {
        submit(graphics, Style7Blur.request(), x, y, width, height + pointerHeight, radius,
            ALL_CORNERS | Style7RectElement.POINTER, Style7RectElement.BLURRED | Style7RectElement.MIX_HUD, color,
            Style7RectElement.pointerSize(pointerWidth, pointerHeight), 0);
    }

    /** {@code BLURRED_RECT} at a full mix: style 7's dots, the colour alone. */
    public static void fullBlurred(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                   int color) {
        submit(graphics, Style7Blur.request(), x, y, width, height, radius, ALL_CORNERS,
            Style7RectElement.BLURRED | Style7RectElement.MIX_FULL, color, 0, 0);
    }

    /**
     * {@code BLURRED_RECT} with a radius for each corner (style 7's per-corner {@code Vector4f}) as
     * other designs give them: the corners of the larger radius take it and the rest the smaller
     * one, so one or two radii come through exactly. {@code hud} takes style 7's HUD mix (0.9), its
     * menu's (0.95) otherwise; a {@code borderWidth} above 0 draws style 7's border band, unless the box
     * has two radii (style 7 has no such box).
     */
    public static void blurred(GuiGraphics graphics, float x, float y, float width, float height, float topLeft,
                               float topRight, float bottomRight, float bottomLeft, int color, float borderWidth,
                               int border, boolean hud) {
        float large = Math.max(Math.max(topLeft, topRight), Math.max(bottomRight, bottomLeft));
        float small = Math.min(Math.min(topLeft, topRight), Math.min(bottomRight, bottomLeft));
        int corners = (topLeft == large ? Style7RectElement.TOP_LEFT : 0) | (topRight == large ? Style7RectElement.TOP_RIGHT : 0)
            | (bottomRight == large ? Style7RectElement.BOTTOM_RIGHT : 0)
            | (bottomLeft == large ? Style7RectElement.BOTTOM_LEFT : 0);
        int kind = Style7RectElement.BLURRED | (hud ? Style7RectElement.MIX_HUD : 0);
        int second = 0;
        if (small > 0 && small < large) {
            corners |= Style7RectElement.SECOND_RADIUS;
            // The second radius takes the place of the border colour, so such a box has no band.
            second = Float.floatToRawIntBits(small);
        }
        if (borderWidth > 0 && (corners & Style7RectElement.SECOND_RADIUS) == 0) {
            kind |= Style7RectElement.BORDER;
            second = border;
        }
        submit(graphics, Style7Blur.request(), x, y, width, height, large, corners, kind, color, second, borderWidth);
    }

    /**
     * {@code BLURRED_RECT} with {@code radialGradient()} from white to {@code bottom} and a free
     * {@code mix}: the glass of style 7's start screen buttons.
     */
    public static void glass(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                             int bottom, float mix) {
        submit(graphics, Style7Blur.request(), x, y, width, height, radius, ALL_CORNERS,
            Style7RectElement.BLURRED | Style7RectElement.GLASS, bottom, Float.floatToRawIntBits(mix), 0);
    }

    /**
     * {@code ADVANCED_RECT.drawShadow} without a spread: the box's shape, every corner {@code radius}
     * (at most half its shorter side), blurred over {@code blur} (sigma half of it) in {@code color},
     * drawn outside the box only, on a quad grown by three sigmas on every side.
     */
    public static void shadow(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                              float blur, int color) {
        if (width <= 0 || height <= 0 || blur <= 0 || color >>> 24 == 0) {
            return;
        }
        float sigma = blur * 0.5f;
        float grow = sigma * 3.0f + 0.0f;
        float corner = Math.clamp(radius, 0.0f, Math.min(width, height) * 0.5f);
        submit(graphics, null, x - grow, y - grow, width + grow * 2.0f, height + grow * 2.0f, corner, ALL_CORNERS,
            Style7RectElement.SHADOW, color, Float.floatToRawIntBits(sigma), 0);
    }

    /** {@code BASIC_RECT} with its top corners {@code top} and its bottom ones {@code bottom}. */
    public static void down(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                            int top, int bottom) {
        submit(graphics, null, x, y, width, height, radius, ALL_CORNERS, Style7RectElement.PLAIN | Style7RectElement.DOWN,
            top, bottom, 0);
    }

    /** {@code BASIC_RECT} with its left corners {@code left} and its right ones {@code right}. */
    public static void across(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                              int left, int right) {
        submit(graphics, null, x, y, width, height, radius, ALL_CORNERS, Style7RectElement.PLAIN | Style7RectElement.ACROSS,
            left, right, 0);
    }

    /**
     * {@code BASIC_RECT} with {@code topLeft} and {@code topRight} along the top and black, at the
     * top-left's opacity, along the bottom: style 7's colour field.
     */
    public static void field(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                             int topLeft, int topRight) {
        submit(graphics, null, x, y, width, height, radius, ALL_CORNERS, Style7RectElement.PLAIN | Style7RectElement.TO_BLACK,
            topLeft, topRight, 0);
    }

    /** {@code TEXTURE_RECT} of style 7's hue bar at {@code opacity}. */
    public static void hue(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                           float opacity) {
        TextureSetup setup = HUE.setup();
        if (setup != null) {
            submit(graphics, setup, x, y, width, height, radius, ALL_CORNERS, Style7RectElement.TEXTURED, 0xFFFFFFFF,
                Float.floatToRawIntBits(opacity), 0);
        }
    }

    private static void submit(GuiGraphics graphics, TextureSetup texture, float x, float y, float width, float height,
                               float radius, int corners, int kind, int first, int second, float border) {
        boolean sampled = (kind & 3) == Style7RectElement.BLURRED || (kind & 3) == Style7RectElement.TEXTURED;
        if (width <= 0 || height <= 0 || texture == null && sampled) {
            return;
        }
        Style7RectElement element = GuiFrame.STYLE7_RECTS.next();
        float[] clip = CLIPS.peekLast();
        if (element.set(texture, graphics.pose(), clip, clip == null ? GuiFrame.scissor(graphics) : null, x, y, width,
            height, radius, corners,
            kind, first, second, border)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * Style 7's {@code ScissorState.start}: from here on only what lies inside the box (through the
     * current pose, which must be a scale and a move), within any clip already set, is drawn.
     */
    public static void pushClip(GuiGraphics graphics, float x, float y, float width, float height) {
        Matrix3x2fc pose = graphics.pose();
        float x0 = pose.m00() * x + pose.m20();
        float y0 = pose.m11() * y + pose.m21();
        float x1 = pose.m00() * (x + width) + pose.m20();
        float y1 = pose.m11() * (y + height) + pose.m21();
        float[] clip = {Math.min(x0, x1), Math.min(y0, y1), Math.max(x0, x1), Math.max(y0, y1)};
        float[] outer = CLIPS.peekLast();
        if (outer != null) {
            clip[0] = Math.max(clip[0], outer[0]);
            clip[1] = Math.max(clip[1], outer[1]);
            clip[2] = Math.min(clip[2], outer[2]);
            clip[3] = Math.min(clip[3], outer[3]);
            if (clip[0] >= clip[2] || clip[1] >= clip[3]) {
                clip[0] = clip[1] = clip[2] = clip[3] = 0;
            }
        }
        CLIPS.addLast(clip);
    }

    /** Style 7's {@code ScissorState.end}. */
    public static void popClip() {
        CLIPS.pollLast();
    }

    /** Drops every clip: called when a frame is reset, so a screen that failed mid-draw leaves none. */
    static void frameFinished() {
        CLIPS.clear();
    }

    /** Style 7's {@code getWidth}. */
    public static float width(Style7Font font, CharSequence text, float size) {
        return font.width(text, size);
    }

    /**
     * Style 7's {@code drawText} with its defaults (no thickness, smoothness 0.7, no spacing): the top
     * of the line at {@code y}.
     */
    public static void text(GuiGraphics graphics, Style7Font font, CharSequence text, float x, float y, float size,
                            int color) {
        text(graphics, font, text, x, y, size, color, Style7Font.SMOOTHNESS);
    }

    /** {@link #text} with style 7's {@code smoothness} instead of its default. */
    public static void text(GuiGraphics graphics, Style7Font font, CharSequence text, float x, float y, float size,
                            int color, float smoothness) {
        if (text.isEmpty() || color >>> 24 == 0) {
            return;
        }
        TextureSetup setup = font.texture().setup();
        if (setup == null) {
            return;
        }
        Style4TextElement element = null;
        Matrix3x2fc pose = graphics.pose();
        float[] clip = CLIPS.peekLast();
        // A turned pose (style 7's turning gear) keeps its own pose; it is clipped by vanilla's
        // whole-unit scissor at the box of the clip, the nearest it can.
        boolean aligned = pose.m10() == 0 && pose.m01() == 0;
        if (!aligned && clip != null) {
            graphics.pose().pushMatrix();
            graphics.pose().identity();
            graphics.enableScissor((int) Math.floor(clip[0]), (int) Math.floor(clip[1]), (int) Math.ceil(clip[2]),
                (int) Math.ceil(clip[3]));
            graphics.pose().popMatrix();
        }
        float baseline = y + font.baseline * size;
        float pen = x;
        for (int index = 0, length = text.length(); index < length; index++) {
            int at = font.find(text.charAt(index));
            if (at < 0) {
                continue;
            }
            if (font.inked(at)) {
                if (element == null) {
                    element = GuiFrame.STYLE4_TEXTS.next();
                    element.begin(GuiPipelines.STYLE7_TEXT, aligned ? IDENTITY : pose,
                        aligned && clip != null ? null : GuiFrame.scissor(graphics), setup, color, false, 1,
                        smoothness);
                }
                float top = baseline - font.value(at, 0) * size;
                float right = pen + font.value(at, 1) * size;
                float bottom = top + font.value(at, 2) * size;
                float u0 = font.value(at, 3);
                float v0 = font.value(at, 4);
                float u1 = font.value(at, 5);
                float v1 = font.value(at, 6);
                if (aligned) {
                    float x0 = pose.m00() * pen + pose.m20();
                    float y0 = pose.m11() * top + pose.m21();
                    float x1 = pose.m00() * right + pose.m20();
                    float y1 = pose.m11() * bottom + pose.m21();
                    float[] c = clip == null ? NO_CLIP : clip;
                    float cx0 = Math.max(x0, c[0]);
                    float cy0 = Math.max(y0, c[1]);
                    float cx1 = Math.min(x1, c[2]);
                    float cy1 = Math.min(y1, c[3]);
                    if (cx0 < cx1 && cy0 < cy1) {
                        // Only a cut edge gets a new atlas coordinate, so an uncut glyph keeps its own.
                        element.add(cx0, cy0, cx1, cy1,
                            cx0 == x0 ? u0 : u0 + (u1 - u0) * ((cx0 - x0) / (x1 - x0)),
                            cy0 == y0 ? v0 : v0 + (v1 - v0) * ((cy0 - y0) / (y1 - y0)),
                            cx1 == x1 ? u1 : u0 + (u1 - u0) * ((cx1 - x0) / (x1 - x0)),
                            cy1 == y1 ? v1 : v0 + (v1 - v0) * ((cy1 - y0) / (y1 - y0)));
                    }
                } else {
                    element.add(pen, top, right, bottom, u0, v0, u1, v1);
                }
            }
            pen += font.advance(at) * size;
        }
        if (!aligned && clip != null) {
            graphics.disableScissor();
        }
        if (element != null && element.finish()) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** Style 7's {@code drawCenteredText}: centred on {@code x} by its width. */
    public static void centeredText(GuiGraphics graphics, Style7Font font, CharSequence text, float x, float y, float size,
                                    int color) {
        text(graphics, font, text, x - font.width(text, size) * 0.5f, y, size, color);
    }

    /** {@link #centeredText} with style 7's {@code smoothness} instead of its default. */
    public static void centeredText(GuiGraphics graphics, Style7Font font, CharSequence text, float x, float y, float size,
                                    int color, float smoothness) {
        text(graphics, font, text, x - font.width(text, size) * 0.5f, y, size, color, smoothness);
    }
}
