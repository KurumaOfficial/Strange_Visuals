package dev.kuruma.render.menu;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.SurfaceLook;

/**
 * A style's paint seen through one opacity: every colour it draws has its alpha scaled by
 * {@link #fade}. The dock layout fades in and out as a whole, as style 6 fades its menu.
 */
final class FadingPaint extends MenuPaint {

    private final MenuPaint inner;
    float fade = 1;

    FadingPaint(MenuPaint inner) {
        this.inner = inner;
    }

    void begin(net.minecraft.client.gui.GuiGraphics graphics) {
        graphics(graphics);
        inner.graphics(graphics);
    }

    private int f(int color) {
        return fade >= 1 ? color : DockTones.fade(color, fade);
    }

    @Override
    public void update(Palette palette, long now) {
        inner.update(palette, now);
    }

    @Override
    public void update(ClientTheme theme, long now) {
        inner.update(theme, now);
    }

    @Override
    public SurfaceLook look() {
        return inner.look();
    }

    @Override
    public int bg() {
        return inner.bg();
    }

    @Override
    public int main() {
        return inner.main();
    }

    @Override
    public int text() {
        return inner.text();
    }

    @Override
    public int accent() {
        return inner.accent();
    }

    @Override
    public boolean seeThrough() {
        return inner.seeThrough();
    }

    @Override
    public int control() {
        return inner.control();
    }

    @Override
    public int cardBorder() {
        return inner.cardBorder();
    }

    @Override
    public void rect(float x, float y, float width, float height, float radius, int color) {
        inner.rect(x, y, width, height, radius, f(color));
    }

    @Override
    public void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        inner.border(x, y, width, height, radius, thickness, f(color));
    }

    @Override
    public void panel(float x, float y, float width, float height, float radius, int color) {
        if (fade >= 1) {
            inner.panel(x, y, width, height, radius, color);
        } else {
            inner.rect(x, y, width, height, radius, f(color));
            inner.border(x, y, width, height, radius, 0.7f, f(inner.cardBorder()));
        }
    }

    @Override
    public void gradient(float x, float y, float width, float height, float radius, int top, int bottom) {
        inner.gradient(x, y, width, height, radius, f(top), f(bottom));
    }

    @Override
    public void shape(float x, float y, float width, float height, float topLeft, float topRight,
                      float bottomRight, float bottomLeft, int colorTopLeft, int colorTopRight,
                      int colorBottomRight, int colorBottomLeft) {
        inner.shape(x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
            f(colorTopLeft), f(colorTopRight), f(colorBottomRight), f(colorBottomLeft));
    }

    @Override
    public void glow(float centerX, float centerY, float radius, int color) {
        inner.glow(centerX, centerY, radius, f(color));
    }

    @Override
    public void line(float x1, float y1, float x2, float y2, int color) {
        inner.line(x1, y1, x2, y2, f(color));
    }

    @Override
    public void line(float x1, float y1, float x2, float y2, float width, int color) {
        inner.line(x1, y1, x2, y2, width, f(color));
    }

    @Override
    public void icon(String id, float x, float y, float width, float height, int color) {
        inner.icon(id, x, y, width, height, f(color));
    }

    @Override
    public void glyph(dev.kuruma.render.FontFamily family, float size, String value, float x, float top, int color) {
        inner.glyph(family, size, value, x, top, f(color));
    }

    @Override
    public void text(float size, String value, float x, float y, int color) {
        inner.text(size, value, x, y, f(color));
    }

    @Override
    public float measure(float size, String value) {
        return inner.measure(size, value);
    }

    @Override
    public void regularText(float size, String value, float x, float y, int color) {
        inner.regularText(size, value, x, y, f(color));
    }

    @Override
    public float regularMeasure(float size, String value) {
        return inner.regularMeasure(size, value);
    }

    @Override
    public float ascent(float size) {
        return inner.ascent(size);
    }

    @Override
    public float lineHeight(float size) {
        return inner.lineHeight(size);
    }

    @Override
    public boolean covers(String value) {
        return inner.covers(value);
    }
}
