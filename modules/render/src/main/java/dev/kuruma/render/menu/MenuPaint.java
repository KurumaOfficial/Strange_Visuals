package dev.kuruma.render.menu;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/** Drawing operations used by the shared menu widgets. */
public abstract class MenuPaint {

    protected GuiGraphics graphics;

    public final void graphics(GuiGraphics graphics) {
        this.graphics = graphics;
    }

    public final GuiGraphics graphics() {
        return graphics;
    }

    public abstract void update(Palette palette, long now);

    public void update(ClientTheme theme, long now) {
        update(theme.palette(), now);
    }

    public abstract int bg();

    public abstract int main();

    public abstract int text();

    public int accent() {
        return text();
    }

    public abstract boolean seeThrough();

    public abstract int control();

    public abstract int cardBorder();

    public abstract void rect(float x, float y, float width, float height, float radius, int color);

    public abstract void border(float x, float y, float width, float height, float radius, float thickness, int color);

    public void panel(float x, float y, float width, float height, float radius, int color) {
        rect(x, y, width, height, radius, color);
        border(x, y, width, height, radius, 0.7f, cardBorder());
    }

    /** The design this paint draws in, or {@code null} for a style's own native look. */
    public SurfaceLook look() {
        return null;
    }

    /** A box whose colour falls from {@code top} to {@code bottom}. */
    public void gradient(float x, float y, float width, float height, float radius, int top, int bottom) {
        Draw.gradientRect(graphics, x, y, width, height, radius, top, top, bottom, bottom);
    }

    /** A box with a radius per corner whose colour blends between the four corner colours. */
    public void shape(float x, float y, float width, float height, float topLeft, float topRight,
                      float bottomRight, float bottomLeft, int colorTopLeft, int colorTopRight,
                      int colorBottomRight, int colorBottomLeft) {
        Draw.shape(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, 0, 0,
            colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft);
    }

    /** A line {@code width} wide. */
    public void line(float x1, float y1, float x2, float y2, float width, int color) {
        Draw.line(graphics, x1, y1, x2, y2, width, color);
    }

    /** A soft light round a point, fading out over twice {@code radius}. */
    public void glow(float centerX, float centerY, float radius, int color) {
        Draw.glowDot(graphics, centerX, centerY, radius, color);
    }

    public void line(float x1, float y1, float x2, float y2, int color) {
        Draw.line(graphics, x1, y1, x2, y2, 1, color);
    }

    /** Draws a widget glyph supplied by this style. */
    public abstract void icon(String id, float x, float y, float width, float height, int color);

    /** A glyph of an icon face with the top of its line at {@code top}. */
    public void glyph(FontFamily family, float size, String value, float x, float top, int color) {
        Draw.text(graphics, family, size, value, x, top, color);
    }

    public void text(float size, String value, float x, float y, int color) {
        Draw.baselineText(graphics, FontFamily.INTER_MEDIUM, size, value, x, y, color);
    }

    public final void fittedText(float size, String value, float x, float y, float maxWidth, int color) {
        text(Fonts.fitSize(size, measure(size, value), maxWidth), value, x, y, color);
    }

    public float measure(float size, String value) {
        return width(size, value);
    }

    /** Text in this style's regular weight, placed by its baseline; most styles have one weight. */
    public void regularText(float size, String value, float x, float y, int color) {
        text(size, value, x, y, color);
    }

    public float regularMeasure(float size, String value) {
        return measure(size, value);
    }

    /** Distance from the top of a line to its baseline in this style's face. */
    public float ascent(float size) {
        return Fonts.ascent(FontFamily.INTER_MEDIUM, size);
    }

    /** Height of a line in this style's face. */
    public float lineHeight(float size) {
        return Fonts.lineHeight(FontFamily.INTER_MEDIUM, size);
    }

    public boolean covers(String value) {
        return Fonts.covers(FontFamily.INTER_MEDIUM, value);
    }

    public static float width(float size, String value) {
        return Fonts.inkWidth(FontFamily.INTER_MEDIUM, size, value);
    }

    public static int alpha(int color, int alpha) {
        return alpha << 24 | color & 0xFFFFFF;
    }
}
