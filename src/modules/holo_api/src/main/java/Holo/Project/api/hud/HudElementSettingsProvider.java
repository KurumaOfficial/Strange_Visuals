/**
 * Provides per-element HUD settings to {@link HudManagerService}.
 *
 * <p>Implementations usually live in a feature module and expose enable/style
 * decisions without coupling {@code HudManager} to a concrete feature class.</p>
 */
package Holo.Project.api.hud;

import org.jetbrains.annotations.NotNull;

public interface HudElementSettingsProvider {

    /**
     * Returns whether the HUD element should render.
     *
     * <p>Unknown element ids must keep the permissive default of
     * {@code true}, but implementations should log a diagnosable warning.</p>
     *
     * @param elementId element identifier, for example {@code "armor"}
     * @return {@code true} when the element is enabled
     */
    boolean isEnabled(@NotNull String elementId);

    /**
     * Returns the style override for a HUD element.
     *
     * <p>Return values:
     * {@code ""} for the active global HUD theme,
     * a concrete theme id such as {@code "holo_hud_theme_1"},
     * or {@code "None"} to suppress visual rendering.</p>
     *
     * <p>Unknown element ids must fall back to {@code ""}, and
     * implementations should log a diagnosable warning.</p>
     *
     * @param elementId element identifier
     * @return style id, {@code ""}, or {@code "None"}
     */
    @NotNull
    String getStyle(@NotNull String elementId);
}
