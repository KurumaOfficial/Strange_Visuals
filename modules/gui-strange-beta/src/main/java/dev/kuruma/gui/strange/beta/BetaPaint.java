package dev.kuruma.gui.strange.beta;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.menu.LineMenuPaint;

/** Tinted surfaces and original line glyphs for the Beta menu and overlays. */
final class BetaPaint extends LineMenuPaint {

    private int background;
    private int main;
    private int foreground;
    private SurfaceLook look = SurfaceLook.STRANGE;
    private int accent;
    private int outline;

    @Override
    public void update(ClientTheme theme, long now) {
        look = SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.STRANGE);
        accent = look.accent(theme);
        update(theme.palette(), now);
    }

    @Override
    public void update(Palette palette, long now) {
        Palette colors = look.palette(palette);
        if (look == SurfaceLook.SOUP) {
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
        return look == SurfaceLook.SOUP ? super.measure(size, value) : look.width(FontFamily.INTER_MEDIUM, size, value);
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
        return look != SurfaceLook.SYSTEM;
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

    @Override
    public void panel(float x, float y, float width, float height, float radius, int fill) {
        if (look == SurfaceLook.SOUP) {
            rect(x, y, width, height, radius, fill);
            border(x, y, width, height, radius, 0.65f, cardBorder());
        } else {
            look.panel(graphics, x, y, width, height, radius, fill, outline);
        }
    }
}
