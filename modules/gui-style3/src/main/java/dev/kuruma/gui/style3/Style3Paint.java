package dev.kuruma.gui.style3;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.menu.LineMenuPaint;

/** Tinted surfaces and original line glyphs for the style 3 menu and overlays. */
final class Style3Paint extends LineMenuPaint {

    private int background;
    private int main;
    private int foreground;
    private SurfaceLook look = SurfaceLook.STYLE2;
    private int accent;
    private int outline;
    /** The corner level's share of the default: surfaces' radii grow in proportion (ADR-0217). */
    private float corners = 1.0f;

    @Override
    public void update(ClientTheme theme, long now) {
        look = SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.STYLE2);
        corners = surfaceScale(theme.cornerLevel());
        accent = look.accent(theme);
        updateColors(look.paletteFor(theme));
    }

    @Override
    public void update(Palette palette, long now) {
        updateColors(look.palette(palette));
    }

    private void updateColors(Palette colors) {
        if (look == SurfaceLook.STYLE1) {
            boolean dark = colors.dark();
            background = dark ? 0xEE11141C : 0xF2F1F3F8;
            main = dark ? 0xF02A3041 : 0xEBDBE1EE;
            foreground = dark ? 0xFFF4F6FC : 0xFF1B2131;
            outline = dark ? 0x397C90BB : 0x40435276;
        } else {
            background = colors.mainGui();
            main = colors.guiRect();
            foreground = colors.text();
            outline = colors.outline();
        }
    }

    @Override
    public int accent() {
        return accent;
    }

    @Override
    public void text(float size, String value, float x, float y, int color) {
        look.baselineText(graphics, FontFamily.INTER_MEDIUM, size, value, x, y, color);
    }

    @Override
    public float measure(float size, String value) {
        return look == SurfaceLook.STYLE1 ? super.measure(size, value) : look.width(FontFamily.INTER_MEDIUM, size, value);
    }

    @Override
    public int bg() {
        return background;
    }

    @Override
    public int main() {
        return main;
    }

    @Override
    public int text() {
        return foreground;
    }

    @Override
    public boolean seeThrough() {
        return look != SurfaceLook.STYLE4;
    }

    @Override
    public int control() {
        return main;
    }

    @Override
    public int cardBorder() {
        return outline;
    }

    @Override
    public void rect(float x, float y, float width, float height, float radius, int color) {
        Draw.insetRect(graphics, x, y, width, height, radius, 1, color);
    }

    @Override
    public void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        Draw.insetBorder(graphics, x, y, width, height, radius, thickness, color);
    }

    /** How much a surface's radius at the default corner level grows at {@code cornerLevel}. */
    static float surfaceScale(int cornerLevel) {
        return cornerLevel / (float) ClientTheme.CORNER_LEVEL_DEFAULT;
    }

    /** A surface of the menu: its radius follows the corner level; controls keep theirs. */
    @Override
    public void panel(float x, float y, float width, float height, float radius, int fill) {
        radius *= corners;
        if (look == SurfaceLook.STYLE1) {
            rect(x, y, width, height, radius, fill);
            border(x, y, width, height, radius, 0.65f, cardBorder());
        } else {
            look.panel(graphics, x, y, width, height, radius, fill, outline);
        }
    }
}
