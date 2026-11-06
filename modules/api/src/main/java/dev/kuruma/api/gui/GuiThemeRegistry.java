package dev.kuruma.api.gui;

/**
 * Registration sink passed to GUI theme providers.
 */
@FunctionalInterface
public interface GuiThemeRegistry {
    /**
     * Registers a GUI theme.
     *
     * @param theme theme to register
     * @throws IllegalArgumentException when the identifier is blank or already registered
     */
    void register(GuiTheme theme);
}
