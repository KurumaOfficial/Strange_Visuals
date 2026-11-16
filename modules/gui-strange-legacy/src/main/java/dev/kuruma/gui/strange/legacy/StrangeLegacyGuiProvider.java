package dev.kuruma.gui.strange.legacy;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import java.util.List;

/** Registers the Strange Legacy GUI style. */
public final class StrangeLegacyGuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new StrangeLegacyGuiTheme());
    }
}
