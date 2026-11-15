package dev.kuruma.api.gui;

import java.util.List;

/** A module that contributes GUI themes. Discovered through the {@link #ENTRYPOINT}. */
public interface GuiThemeProvider {

    String ENTRYPOINT = "kuruma:theme_gui";

    List<GuiTheme> provideThemes();
}
