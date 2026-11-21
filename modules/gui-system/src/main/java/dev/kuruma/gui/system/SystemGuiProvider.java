package dev.kuruma.gui.system;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import java.util.List;

/** Registers the System GUI style. */
public final class SystemGuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new SystemGuiTheme());
    }
}
