package dev.kuruma.themes.gui;

import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;

/**
 * Registers the default Kuruma GUI theme.
 */
public final class Theme1Provider implements GuiThemeProvider {
    @Override
    public void registerThemes(GuiThemeContext context) {
        context.themes().register(new Theme1());
    }
}
