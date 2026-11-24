package dev.kuruma.gui.style1;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import java.util.List;

/** Registers the first GUI theme. */
public final class Style1GuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new Style1GuiTheme());
    }
}
