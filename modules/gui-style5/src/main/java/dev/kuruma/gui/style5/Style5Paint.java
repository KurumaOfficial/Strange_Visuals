package dev.kuruma.gui.style5;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.menu.LineMenuPaint;

/** The graphite surfaces and green accents of the native style 5 design. */
final class Style5Paint extends LineMenuPaint {

    private SurfaceLook look = SurfaceLook.STYLE5;
    private Palette colors = look.palette(null);
    private int accent = 0xFFC0F494;
    /** The menu's "GUI transparency": every alpha this paint draws is multiplied by it. */
    private float opacity = 1;

    /** {@code color} with its alpha scaled by the menu's transparency. */
    private int faded(int color) {
        if (opacity >= 1) {
            return color;
        }
        return Math.round((color >>> 24) * opacity) << 24 | color & 0xFFFFFF;
    }

    @Override
    public void update(ClientTheme theme, long now) {
        look = SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.STYLE5);
        opacity = theme.style5MenuOpacity();
        accent = look.accent(theme);
        colors = look.paletteFor(theme);
    }

    @Override
    public void update(Palette palette, long now) {
        colors = look.palette(palette);
    }

    @Override
    public SurfaceLook look() {
        return look;
    }

    @Override
    public int bg() {
        return colors.mainGui();
    }

    @Override
    public int main() {
        return colors.guiRect();
    }

    @Override
    public int text() {
        return colors.text();
    }

    @Override
    public int accent() {
        return accent;
    }

    @Override
    public boolean seeThrough() {
        return colors.mainGui() >>> 24 < 255;
    }

    @Override
    public int control() {
        return colors.guiRect2();
    }

    @Override
    public int cardBorder() {
        return colors.outline();
    }

    @Override
    public void rect(float x, float y, float width, float height, float radius, int color) {
        Draw.roundRect(graphics, x, y, width, height, radius, faded(color));
    }

    @Override
    public void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        Draw.insetBorder(graphics, x, y, width, height, radius, thickness, faded(color));
    }

    @Override
    public void panel(float x, float y, float width, float height, float radius, int color) {
        look.panel(graphics, x, y, width, height, radius, faded(color), faded(cardBorder()));
    }

    @Override
    public void text(float size, String value, float x, float y, int color) {
        look.baselineText(graphics, FontFamily.INTER_MEDIUM, size, value, x, y, faded(color));
    }

    @Override
    public float measure(float size, String value) {
        return look.width(FontFamily.INTER_MEDIUM, size, value);
    }

    @Override
    public void line(float x1, float y1, float x2, float y2, int color) {
        super.line(x1, y1, x2, y2, faded(color));
    }

    @Override
    public void gradient(float x, float y, float width, float height, float radius, int top, int bottom) {
        super.gradient(x, y, width, height, radius, faded(top), faded(bottom));
    }

    @Override
    public void shape(float x, float y, float width, float height, float topLeft, float topRight,
                      float bottomRight, float bottomLeft, int colorTopLeft, int colorTopRight,
                      int colorBottomRight, int colorBottomLeft) {
        super.shape(x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, faded(colorTopLeft),
            faded(colorTopRight), faded(colorBottomRight), faded(colorBottomLeft));
    }

    @Override
    public void line(float x1, float y1, float x2, float y2, float width, int color) {
        super.line(x1, y1, x2, y2, width, faded(color));
    }

    @Override
    public void glow(float centerX, float centerY, float radius, int color) {
        super.glow(centerX, centerY, radius, faded(color));
    }

    @Override
    public void glyph(FontFamily family, float size, String value, float x, float top, int color) {
        super.glyph(family, size, value, x, top, faded(color));
    }

    @Override
    public boolean covers(String value) {
        return look.usesStyle4Font(value) || Fonts.covers(FontFamily.INTER_MEDIUM, value);
    }
}
