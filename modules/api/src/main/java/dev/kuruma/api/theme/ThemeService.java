package dev.kuruma.api.theme;

/**
 * Shared theme state consumed by GUI and HUD themes.
 *
 * <p>The service is updated by the Theme feature and read by theme modules and render code.
 * Client-thread confined.</p>
 */
public interface ThemeService {
    /**
     * Returns the active palette.
     *
     * @return active palette
     */
    ThemePalette palette();

    /**
     * Returns the active client colors used for gradients and effects.
     *
     * @return copy of the active color array
     */
    int[] clientColors();

    /**
     * Returns the color animation speed.
     *
     * @return fade speed
     */
    float fadeSpeed();

    /**
     * Replaces the active theme state.
     *
     * @param palette      new palette
     * @param clientColors one to four ARGB colors
     * @param fadeSpeed    fade speed in the range 0.1..5.0
     */
    void apply(ThemePalette palette, int[] clientColors, float fadeSpeed);
}
