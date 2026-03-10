/**
 * Theme type (GUI/HUD) for color services and overrides.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme;

import org.jetbrains.annotations.NotNull;

public enum ThemeType {
    GUI("GUI"),
    HUD("HUD");

    private final String displayName;

    ThemeType(@NotNull String displayName) {
        this.displayName = displayName;
    }

    @NotNull
    public String displayName() {
        return displayName;
    }
}
