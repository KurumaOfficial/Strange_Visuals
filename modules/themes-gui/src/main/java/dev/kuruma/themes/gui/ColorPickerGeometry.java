package dev.kuruma.themes.gui;

/**
 * Soup-compatible geometry for the floating color window.
 *
 * <p>All constants are GUI pixels. The window starts at {@link #INITIAL_HEIGHT} for placement
 * clamping, then settles to {@link #HEIGHT} once the preset grid has been measured, matching the
 * Soup {@code ColorWindow}/{@code ColorPresetComponent} contract.</p>
 */
final class ColorPickerGeometry {
    static final int WIDTH = 150;
    /** Placement height used by Soup before the preset grid is measured. */
    static final int INITIAL_HEIGHT = 165;
    static final int HEIGHT = heightFor(ColorPresets.DEFAULT.length);
    static final int HEADER_HEIGHT = 17;

    static final float SV_X = 6.0f;
    static final float SV_Y = 18.5f;
    static final float SV_WIDTH = 138.0f;
    static final float SV_HEIGHT = 50.0f;
    static final float SV_CURSOR_SIZE = 5.0f;

    static final float HUE_Y = 73.5f;
    static final float ALPHA_Y = 83.5f;
    static final float STRIP_WIDTH = 138.0f;
    static final float STRIP_HEIGHT = 4.0f;
    static final float HUE_CURSOR_SIZE = 4.0f;

    static final float HEX_Y = 90.5f;
    static final int HEX_BOX_HEIGHT = 14;
    static final int HEX_LABEL_X = 6;
    static final int HEX_LABEL_WIDTH = 31;
    static final int HEX_FIELD_X = 40;
    static final int HEX_FIELD_WIDTH = 80;
    static final int HEX_TEXT_OFFSET = 45;
    static final int ALPHA_BOX_X = 122;
    static final int ALPHA_BOX_WIDTH = 22;

    static final int SWATCH_LABEL_Y = 112;
    static final int SWATCHES_Y = 117;
    static final int SWATCH_SIZE = 8;
    static final int SWATCH_STEP = 13;
    static final int SWATCH_COLUMNS = 11;
    static final int SWATCH_ROW_STEP = 12;

    static final int FONT_SIZE = 13;
    static final int SWATCH_FONT_SIZE = 11;

    private ColorPickerGeometry() {
    }

    static int heightFor(int presetCount) {
        if (presetCount <= 0) {
            return 132 - 20;
        }
        int offset = 0;
        int column = 0;
        for (int i = 0; i < presetCount; i++) {
            column++;
            if (column >= SWATCH_COLUMNS) {
                column = 0;
                offset += SWATCH_ROW_STEP;
            }
        }
        return 156 + offset - offset / 2 - 20;
    }

    static int presetIndex(double mouseX, double mouseY, int windowX, int windowY) {
        for (int i = 0; i < ColorPresets.DEFAULT.length; i++) {
            int swatchX = windowX + 6 + (i % SWATCH_COLUMNS) * SWATCH_STEP;
            int swatchY = windowY + SWATCHES_Y + (i / SWATCH_COLUMNS) * SWATCH_ROW_STEP;
            if (mouseX >= swatchX && mouseX < swatchX + SWATCH_SIZE
                && mouseY >= swatchY && mouseY < swatchY + SWATCH_SIZE) {
                return i;
            }
        }
        return -1;
    }

    static boolean hovered(
        double mouseX,
        double mouseY,
        float x,
        float y,
        float width,
        float height
    ) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    static int clamp(int value, int minimum, int maximum) {
        return Math.max(minimum, Math.min(maximum, value));
    }

    static float clamp(float value, float minimum, float maximum) {
        return Math.max(minimum, Math.min(maximum, value));
    }

    static float clamp01(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }
}
