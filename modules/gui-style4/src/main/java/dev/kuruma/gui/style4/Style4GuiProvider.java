package dev.kuruma.gui.style4;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import java.util.List;

/** Registers the style 4 GUI style. */
public final class Style4GuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new Style4GuiTheme());
    }
}
