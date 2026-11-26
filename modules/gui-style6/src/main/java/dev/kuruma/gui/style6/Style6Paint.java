package dev.kuruma.gui.style6;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.menu.MenuPaint;
import java.util.Map;

/**
 * Style 6's surfaces: near-black violet panels darkening downwards, lavender-white text and
 * the violet accent; its icons are the glyphs of style 6's icon face.
 */
final class Style6Paint extends MenuPaint {

    /** The shared widgets' icon names and the style 6 glyphs that draw them. */
    private static final Map<String, String> GLYPHS = Map.ofEntries(
        Map.entry("person", ""),
        Map.entry("menu", ""),
        Map.entry("plus", ""),
        Map.entry("close", ""),
        Map.entry("settings", ""),
        Map.entry("search", ""),
        Map.entry("b_s", ""),
        Map.entry("t_s", ""),
        Map.entry("m_d", ""));

    private SurfaceLook look = SurfaceLook.STYLE6;
    private Palette colors = look.palette(null);
    private int accent = 0xFF7353FF;

    @Override
    public void update(ClientTheme theme, long now) {
        look = SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.STYLE6);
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
        Draw.outline(graphics, x, y, width, height, radius, thickness, color);
    }

    @Override
    public void panel(float x, float y, float width, float height, float radius, int color) {
        look.panel(graphics, x, y, width, height, radius, color, cardBorder());
    }

    @Override
    public void icon(String id, float x, float y, float width, float height, int color) {
        String glyph = GLYPHS.get(id);
        if (glyph == null) {
            return;
        }
        float size = height;
        float glyphWidth = Fonts.width(FontFamily.STYLE6_ICONS, size, glyph);
        Draw.text(graphics, FontFamily.STYLE6_ICONS, size, glyph, x + (width - glyphWidth) / 2,
            y + (height - Fonts.lineHeight(FontFamily.STYLE6_ICONS, size)) / 2, color);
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
    public void regularText(float size, String value, float x, float y, int color) {
        look.baselineText(graphics, FontFamily.INTER, size, value, x, y, color);
    }

    @Override
    public float regularMeasure(float size, String value) {
        return look.width(FontFamily.INTER, size, value);
    }

    @Override
    public float ascent(float size) {
        return Fonts.ascent(look.font(FontFamily.INTER_MEDIUM), size);
    }

    @Override
    public float lineHeight(float size) {
        return Fonts.lineHeight(look.font(FontFamily.INTER_MEDIUM), size);
    }

    @Override
    public boolean covers(String value) {
        return look.usesStyle4Font(value) || Fonts.covers(look.font(FontFamily.INTER_MEDIUM), value);
    }
}
