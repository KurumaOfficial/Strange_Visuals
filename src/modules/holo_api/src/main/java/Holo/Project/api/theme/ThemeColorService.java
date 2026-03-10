/**
 * Service that provides theme palettes and client colors for GUI/HUD styles.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme;

import Holo.Project.api.theme.palette.ColorPalette;
import org.jetbrains.annotations.NotNull;

public interface ThemeColorService {

    /**
     * Returns palette for the given theme style.
     */
    @NotNull
    ColorPalette getPalette(@NotNull ThemeType type, @NotNull String themeId);

    /**
     * Returns client colors based on current color mode.
     */
    @NotNull
    int[] getClientColors(@NotNull ThemeType type, @NotNull String themeId);

    /**
     * Returns animated client color (accent) for the given style.
     */
    default int getClientColor(@NotNull ThemeType type, @NotNull String themeId) {
        return getClientColorFade(type, themeId, 0);
    }

    /**
     * Returns animated client color with an offset.
     */
    int getClientColorFade(@NotNull ThemeType type, @NotNull String themeId, int offset);

    /**
     * Returns fade speed for the given style.
     */
    float getFadeSpeed(@NotNull ThemeType type, @NotNull String themeId);
}
