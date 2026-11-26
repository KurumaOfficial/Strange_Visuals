package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme.UnitScale;

/**
 * The size of a style's own unit in GUI pixels. A style that draws in units of its own (style 6:
 * two frame pixels to the unit, whatever Minecraft's GUI scale) passes how many frame pixels its unit
 * is; with {@link UnitScale#GAME} every unit is one GUI pixel instead. Drawing code scales its pose
 * by the result and reads the pointer divided by it.
 */
public final class StyleUnits {

    private StyleUnits() {
    }

    /**
     * GUI pixels per unit.
     *
     * @param scale the player's choice
     * @param framePixels frame pixels per unit of the style
     * @param guiScale Minecraft's GUI scale: frame pixels per GUI pixel
     */
    public static float guiPerUnit(UnitScale scale, float framePixels, double guiScale) {
        if (scale == UnitScale.GAME || guiScale <= 0) {
            return 1;
        }
        return (float) (framePixels / guiScale);
    }

    /**
     * {@link #guiPerUnit}, made smaller when a layout of {@code needWidth} by {@code needHeight} units
     * would not fit a screen of {@code width} by {@code height} GUI pixels; never larger than it.
     */
    public static float fitted(UnitScale scale, float framePixels, double guiScale, float width, float height,
                               float needWidth, float needHeight) {
        float unit = guiPerUnit(scale, framePixels, guiScale);
        float fit = Math.min(width / needWidth, height / needHeight);
        return Math.max(0.01f, Math.min(unit, fit));
    }
}
