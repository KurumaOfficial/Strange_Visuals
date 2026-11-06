package dev.kuruma.core.gui;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Ordered GUI theme registry owned by the core composition root.
 */
public final class GuiThemeRegistryImpl implements GuiThemeRegistry {
    private final List<GuiTheme> themes = new ArrayList<>();

    @Override
    public void register(GuiTheme theme) {
        Objects.requireNonNull(theme, "theme");
        String id = Objects.requireNonNull(theme.id(), "theme.id()");
        if (id.isBlank()) {
            throw new IllegalArgumentException("GUI theme id must not be blank");
        }
        for (int i = 0; i < themes.size(); i++) {
            if (themes.get(i).id().equals(id)) {
                throw new IllegalArgumentException("Duplicate GUI theme id: " + id);
            }
        }
        themes.add(theme);
    }

    /**
     * Returns an immutable snapshot of registered themes.
     *
     * @return theme snapshot
     */
    public List<GuiTheme> themes() {
        return List.copyOf(themes);
    }

    /**
     * Returns the number of registered themes.
     *
     * @return theme count
     */
    public int size() {
        return themes.size();
    }
}
