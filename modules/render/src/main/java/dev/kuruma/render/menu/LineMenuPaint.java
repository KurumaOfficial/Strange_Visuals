package dev.kuruma.render.menu;

import dev.kuruma.render.Draw;

/** Line glyphs shared by the catalog menu layouts. */
public abstract class LineMenuPaint extends MenuPaint {

    private static final int[] HUE = {
        0xFFFF0000, 0xFFFFFF00, 0xFF00FF00, 0xFF00FFFF, 0xFF0000FF, 0xFFFF00FF, 0xFFFF0000
    };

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
