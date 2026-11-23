package dev.kuruma.gui.strange.beta;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.menu.MenuPaint;

/** Tinted surfaces and original line glyphs for the Beta menu and overlays. */
final class BetaPaint extends MenuPaint {

    private static final int[] HUE = {
        0xFFFF0000, 0xFFFFFF00, 0xFF00FF00, 0xFF00FFFF, 0xFF0000FF, 0xFFFF00FF, 0xFFFF0000
    };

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

    int accent() {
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

    void panel(float x, float y, float width, float height, float radius, int fill) {
        if (look == SurfaceLook.SOUP) {
            rect(x, y, width, height, radius, fill);
            border(x, y, width, height, radius, 0.65f, cardBorder());
        } else {
            look.panel(graphics, x, y, width, height, radius, fill, outline);
        }
    }

    void line(float x1, float y1, float x2, float y2, int color) {
        Draw.line(graphics, x1, y1, x2, y2, 1, color);
    }

    @Override
    public void icon(String id, float x, float y, float width, float height, int color) {
        float centerX = x + width / 2;
        float centerY = y + height / 2;
        switch (id) {
            case "c_bg" -> shade(x, y, width, height);
            case "hue" -> hue(x, y, width, height);
            case "plus" -> {
                line(centerX - 2.4f, centerY, centerX + 2.4f, centerY, color);
                line(centerX, centerY - 2.4f, centerX, centerY + 2.4f, color);
            }
            case "close" -> {
                line(centerX - 2, centerY - 2, centerX + 2, centerY + 2, color);
                line(centerX + 2, centerY - 2, centerX - 2, centerY + 2, color);
            }
            case "person" -> {
                rect(centerX - 1.5f, centerY - 3, 3, 3, 1.5f, color);
                rect(centerX - 3, centerY + 0.75f, 6, 2.5f, 1.25f, color);
            }
            case "m_d" -> {
                line(centerX - 2, centerY - 1, centerX, centerY + 1, color);
                line(centerX, centerY + 1, centerX + 2, centerY - 1, color);
            }
            case "b_s" -> {
                border(centerX - 3, centerY - 2.25f, 6, 4.5f, 1, 0.8f, color);
                line(centerX - 1.5f, centerY + 0.5f, centerX + 1.5f, centerY + 0.5f, color);
            }
            case "settings", "t_s", "menu" -> {
                line(centerX - 2.5f, centerY - 2, centerX + 2.5f, centerY - 2, color);
                line(centerX - 2.5f, centerY, centerX + 2.5f, centerY, color);
                line(centerX - 2.5f, centerY + 2, centerX + 1, centerY + 2, color);
            }
            default -> {
                border(centerX - 3, centerY - 3, 6, 6, 1.4f, 0.75f, color);
                rect(centerX - 1, centerY - 1, 2, 2, 0.6f, color);
            }
        }
    }

    private void shade(float x, float y, float width, float height) {
        Draw.gradientRect(graphics, x, y, width, height, 1, 0xFFFFFFFF, 0x00FFFFFF, 0x00FFFFFF, 0xFFFFFFFF);
        Draw.gradientRect(graphics, x, y, width, height, 1, 0x00000000, 0x00000000, 0xFF000000, 0xFF000000);
    }

    private void hue(float x, float y, float width, float height) {
        float step = width / (HUE.length - 1);
        for (int i = 0; i < HUE.length - 1; i++) {
            Draw.gradientRect(graphics, x + i * step, y, step, height, 0, HUE[i], HUE[i + 1], HUE[i + 1], HUE[i]);
        }
    }
}
