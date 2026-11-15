package dev.kuruma.api.gui;

import java.util.List;
import java.util.Optional;

/** Metadata registry of the installed GUI themes; the active one is owned by {@code StyleService}. */
public interface GuiThemeRegistry {

    void register(GuiTheme theme);

    List<GuiTheme> themes();

    Optional<GuiTheme> find(String id);

    GuiTheme require(String id);

    int size();
}
