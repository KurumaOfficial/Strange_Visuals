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

    @Override
    public void update(ClientTheme theme, long now) {
        look = SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.STYLE5);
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
        Draw.roundRect(graphics, x, y, width, height, radius, color);
    }

    @Override
    public void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        Draw.insetBorder(graphics, x, y, width, height, radius, thickness, color);
    }

    @Override
    public void panel(float x, float y, float width, float height, float radius, int color) {
        look.panel(graphics, x, y, width, height, radius, color, cardBorder());
    }

    @Override
    public void text(float size, String value, float x, float y, int color) {
        look.baselineText(graphics, FontFamily.INTER_MEDIUM, size, value, x, y, color);
    }

    @Override
    public float measure(float size, String value) {
        return look.width(FontFamily.INTER_MEDIUM, size, value);
    }

    @Override
    public boolean covers(String value) {
        return look.usesStyle4Font(value) || Fonts.covers(FontFamily.INTER_MEDIUM, value);
    }
}
