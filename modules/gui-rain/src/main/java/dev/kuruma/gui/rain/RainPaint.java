package dev.kuruma.gui.rain;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.RainFont;
import dev.kuruma.render.RainLook;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.menu.MenuPaint;
import java.util.Map;

/**
 * Rain Visuals' surfaces for the shared pages and overlays: the near-black panel, white surfaces
 * and grey values of its default theme, boxes with its edge, text in its Google Sans (regular and
 * medium) wherever the atlases hold every character, and its icon glyphs. In another design the
 * colours are that design's and the text and boxes are Kuruma's.
 */
final class RainPaint extends MenuPaint {

    /** The shared widgets' icon names and the Rain glyphs that draw them (font, glyph). */
    private static final Map<String, String[]> GLYPHS = Map.ofEntries(
        Map.entry("person", new String[] {"1", "c"}),
        Map.entry("menu", new String[] {"2", "i"}),
        Map.entry("plus", new String[] {"1", "C"}),
        Map.entry("close", new String[] {"1", "i"}),
        Map.entry("settings", new String[] {"1", "f"}),
        Map.entry("search", new String[] {"1", "g"}));

    private SurfaceLook look = SurfaceLook.RAIN;
    private Palette colors = look.palette(null);
    private int accent = 0xFFFFFFFF;

    @Override
    public void update(ClientTheme theme, long now) {
        look = SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.RAIN);
        accent = look.accent(theme);
        update(theme.palette(), now);
    }

    @Override
    public void update(Palette palette, long now) {
        colors = look.palette(palette);
    }

    @Override
    public SurfaceLook look() {
        return look;
    }

    private boolean rain() {
        return look == SurfaceLook.RAIN;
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
        if (rain()) {
            RainLook.rect(graphics, x, y, width, height, radius, color);
        } else {
            Draw.roundRect(graphics, x, y, width, height, radius, color);
        }
    }

    @Override
    public void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        if (rain()) {
            RainLook.bordered(graphics, x, y, width, height, radius, 0, thickness, color);
        } else {
            Draw.outline(graphics, x, y, width, height, radius, thickness, color);
        }
    }

    @Override
    public void panel(float x, float y, float width, float height, float radius, int color) {
        if (rain()) {
            RainLook.bordered(graphics, x, y, width, height, radius, color, 1.0f, cardBorder());
        } else {
            look.panel(graphics, x, y, width, height, radius, color, cardBorder());
        }
    }

    @Override
    public void icon(String id, float x, float y, float width, float height, int color) {
        String[] glyph = GLYPHS.get(id);
        if (glyph == null) {
            return;
        }
        RainFont font = glyph[0].equals("1") ? RainFont.ICON : RainFont.ICON2;
        float size = height;
        float glyphWidth = RainLook.width(font, glyph[1], size);
        RainLook.text(graphics, font, glyph[1], x + (width - glyphWidth) / 2, y + (height - size) / 2, size, color);
    }

    private boolean rainText(RainFont font, String value) {
        return rain() && font.covers(value);
    }

    @Override
    public void text(float size, String value, float x, float y, int color) {
        if (rainText(RainFont.MEDIUM, value)) {
            RainLook.text(graphics, RainFont.MEDIUM, value, x, y - RainFont.MEDIUM.baseline() * size, size, color);
        } else {
            look.baselineText(graphics, FontFamily.INTER_MEDIUM, size, value, x, y, color);
        }
    }

    @Override
    public float measure(float size, String value) {
        return rainText(RainFont.MEDIUM, value) ? RainLook.width(RainFont.MEDIUM, value, size)
            : look.width(FontFamily.INTER_MEDIUM, size, value);
    }

    @Override
    public void regularText(float size, String value, float x, float y, int color) {
        if (rainText(RainFont.REGULAR, value)) {
            RainLook.text(graphics, RainFont.REGULAR, value, x, y - RainFont.REGULAR.baseline() * size, size, color);
        } else {
            look.baselineText(graphics, FontFamily.INTER, size, value, x, y, color);
        }
    }

    @Override
    public float regularMeasure(float size, String value) {
        return rainText(RainFont.REGULAR, value) ? RainLook.width(RainFont.REGULAR, value, size)
            : look.width(FontFamily.INTER, size, value);
    }

    @Override
    public float ascent(float size) {
        // Google Sans's ascender is 0.966 em.
        return rain() ? 0.966f * size : Fonts.ascent(look.font(FontFamily.INTER_MEDIUM), size);
    }

    @Override
    public float lineHeight(float size) {
        // Google Sans's line is 1.252 em.
        return rain() ? 1.252f * size : Fonts.lineHeight(look.font(FontFamily.INTER_MEDIUM), size);
    }

    @Override
    public boolean covers(String value) {
        return rain() && RainFont.MEDIUM.covers(value) || look.usesSystemFont(value)
            || Fonts.covers(look.font(FontFamily.INTER_MEDIUM), value);
    }
}
