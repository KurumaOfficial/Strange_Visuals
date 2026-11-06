package dev.kuruma.api.theme;

/**
 * Built-in Soup-compatible theme palettes.
 */
public final class ThemePalettes {
    /** Default dark palette. */
    public static final ThemePalette DARK = new ThemePalette(
        0xFF1A1A20,
        0xFF1E1E24,
        0xFF22222A,
        0xFF1C1C22,
        0xFF181820,
        0xFFD4D4D8,
        0xFF878894,
        0xFF3A3A42,
        0xFF4ADE80,
        "Dark",
        true
    );

    /** Default light palette. */
    public static final ThemePalette LIGHT = new ThemePalette(
        0xFFF5F5F7,
        0xFFFFFFFF,
        0xFFE8E8EA,
        0xFFC7C7CC,
        0xFFC7C7CC,
        0xFF1D1D1F,
        0xFF86868B,
        0xFFD1D1D6,
        0xFF22C55E,
        "Light",
        false
    );

    /** Soft dark palette. */
    public static final ThemePalette SOFT_DARK = new ThemePalette(
        0xFF262624,
        0xFF30302E,
        0xFF1F1E1D,
        0xFF41413E,
        0xFF41413E,
        0xFF98968E,
        0xFF98968E,
        0xFF41413E,
        0xFF4ADE80,
        "Soft Dark",
        true
    );

    /** Soft light palette. */
    public static final ThemePalette SOFT_LIGHT = new ThemePalette(
        0xFFFAF9F5,
        0xFFFFFFFF,
        0xFFF0EEE6,
        0xFFDAD9D4,
        0xFFDAD9D4,
        0xFF30302F,
        0xFF615F57,
        0xFFDAD9D4,
        0xFF22C55E,
        "Soft Light",
        false
    );

    private ThemePalettes() {
    }

    /**
     * Builds a custom palette from the seven configurable colors.
     *
     * @param mainGuiColor     main GUI background
     * @param guiRectColor     primary GUI rectangle
     * @param guiRectColor2    secondary GUI rectangle
     * @param rectColor        general rectangle
     * @param rectDarkerColor  darker rectangle
     * @param textColor        primary text
     * @param descriptionColor secondary text
     * @return custom palette
     */
    public static ThemePalette custom(
        int mainGuiColor,
        int guiRectColor,
        int guiRectColor2,
        int rectColor,
        int rectDarkerColor,
        int textColor,
        int descriptionColor
    ) {
        boolean dark = brightness(mainGuiColor) < 128;
        return new ThemePalette(
            mainGuiColor,
            guiRectColor,
            guiRectColor2,
            rectColor,
            rectDarkerColor,
            textColor,
            descriptionColor,
            dark ? 0xFF3A3A42 : 0xFFCCCCCC,
            dark ? 0xFF4ADE80 : 0xFF22C55E,
            "Custom",
            dark
        );
    }

    private static int brightness(int argb) {
        int red = (argb >> 16) & 0xFF;
        int green = (argb >> 8) & 0xFF;
        int blue = argb & 0xFF;
        return (red + green + blue) / 3;
    }
}
