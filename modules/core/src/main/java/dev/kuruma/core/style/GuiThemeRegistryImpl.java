package dev.kuruma.core.style;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/** Metadata registry of GUI themes; registration ends with {@link #freeze()}. */
public final class GuiThemeRegistryImpl implements GuiThemeRegistry {

    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]*");

    private final Map<String, GuiTheme> themes = new LinkedHashMap<>();
    private final List<GuiTheme> ordered = new ArrayList<>();
    private final List<GuiTheme> view = Collections.unmodifiableList(ordered);
    private boolean frozen;

    @Override
    public void register(GuiTheme theme) {
        Objects.requireNonNull(theme, "theme");
        if (frozen) {
            throw new IllegalStateException("GUI theme registration is over, cannot register '" + theme.id() + "'");
        }
        String id = Objects.requireNonNull(theme.id(), "theme id");
        if (!ID.matcher(id).matches()) {
            throw new IllegalArgumentException("GUI theme id '" + id + "' must match " + ID.pattern());
        }
        if (themes.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate GUI theme id: " + id);
        }
        themes.put(id, theme);
        ordered.add(theme);
    }

    /** Ends registration. */
    public void freeze() {
        frozen = true;
    }

    @Override
    public List<GuiTheme> themes() {
        return view;
    }

    @Override
    public Optional<GuiTheme> find(String id) {
        return Optional.ofNullable(themes.get(Objects.requireNonNull(id, "id")));
    }

    @Override
    public GuiTheme require(String id) {
        GuiTheme theme = themes.get(Objects.requireNonNull(id, "id"));
        if (theme == null) {
            throw new IllegalArgumentException("No GUI theme with id: " + id);
        }
        return theme;
    }

    @Override
    public int size() {
        return themes.size();
    }
}
