package dev.kuruma.api.gui;

/**
 * Entrypoint contract for GUI theme modules.
 */
@FunctionalInterface
public interface GuiThemeProvider {
    /**
     * Registers all themes owned by this provider.
     *
     * @param context live GUI services
     */
    void registerThemes(GuiThemeContext context);
}
