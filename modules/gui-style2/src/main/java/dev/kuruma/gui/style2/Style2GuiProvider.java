package dev.kuruma.gui.style2;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import java.util.List;

/** Registers the style 2 GUI style. */
public final class Style2GuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new Style2GuiTheme());
    }
}
