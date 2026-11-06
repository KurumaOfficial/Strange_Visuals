package dev.kuruma.features.client.theme;

/**
 * Theme selection mode.
 */
public enum ThemeMode {
    SYSTEM,
    DARK,
    LIGHT,
    CUSTOM;

    /**
     * Returns the Soup-compatible display name.
     *
     * @return display name
     */
    public String displayName() {
        return switch (this) {
            case SYSTEM -> "System";
            case DARK -> "Dark";
            case LIGHT -> "Light";
            case CUSTOM -> "Custom";
        };
    }
}
