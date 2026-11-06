package dev.kuruma.themes.gui;

/**
 * Mutable ARGB color target used by the color picker.
 */
interface ColorTarget {
    /**
     * Returns the current ARGB color.
     *
     * @return ARGB color
     */
    int color();

    /**
     * Replaces the current ARGB color.
     *
     * @param argb new color
     */
    void color(int argb);
}
