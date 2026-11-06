package dev.kuruma.api.setting;

/**
 * Immutable four-color palette used by multi-color settings.
 *
 * @param color1 first ARGB color
 * @param color2 second ARGB color
 * @param color3 third ARGB color
 * @param color4 fourth ARGB color
 */
public record MultiColor(int color1, int color2, int color3, int color4) {
    /**
     * Creates a multi-color value from exactly four ARGB colors.
     *
     * @param colors four colors
     * @return multi-color value
     * @throws IllegalArgumentException when the array does not contain exactly four colors
     */
    public static MultiColor of(int... colors) {
        if (colors == null || colors.length != 4) {
            throw new IllegalArgumentException("MultiColor requires exactly 4 colors");
        }
        return new MultiColor(colors[0], colors[1], colors[2], colors[3]);
    }

    /**
     * Returns the four colors as a new array.
     *
     * @return color array
     */
    public int[] toArray() {
        return new int[]{color1, color2, color3, color4};
    }
}
