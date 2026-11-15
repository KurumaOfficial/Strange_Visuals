package dev.kuruma.gui.soup;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import java.util.List;

/** Registers the first GUI theme. */
public final class SoupGuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new SoupGuiTheme());
    }
}
