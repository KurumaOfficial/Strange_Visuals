package dev.kuruma.core.style;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.style.Style;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.api.style.StyleService;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The single source of truth for the active GUI and HUD styles.
 *
 * <p>The selections stay in {@link StyleSlot}s; this service adds id strings, default ids and
 * listeners on top. Listener calls happen on the client thread, after the slots are frozen.
 */
public final class StyleServiceImpl implements StyleService {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/styles");

    private final StyleSelection<GuiTheme> gui;
    private final StyleSelection<HudStyle> hud;
    private final String defaultGui;
    private final String defaultHud;
    private final CopyOnWriteArrayList<Consumer<String>> guiListeners = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<Consumer<String>> hudListeners = new CopyOnWriteArrayList<>();

    public StyleServiceImpl(
        StyleSelection<GuiTheme> gui, StyleSelection<HudStyle> hud, String defaultGui, String defaultHud
    ) {
        this.gui = Objects.requireNonNull(gui, "gui");
        this.hud = Objects.requireNonNull(hud, "hud");
        this.defaultGui = Objects.requireNonNull(defaultGui, "defaultGui");
        this.defaultHud = Objects.requireNonNull(defaultHud, "defaultHud");
        gui.addListener(theme -> {
            LOGGER.info("GUI style is now '{}'", theme.id());
            notifyListeners(guiListeners, "gui", theme.id());
        });
        hud.addListener(style -> {
            LOGGER.info("HUD style is now '{}'", style.id());
            notifyListeners(hudListeners, "hud", style.id());
        });
    }

    @Override
    public List<String> availableGuiThemes() {
        return ids(gui.available());
    }

    @Override
    public List<String> availableHudThemes() {
        return ids(hud.available());
    }

    @Override
    public List<SelectOption> guiThemeOptions() {
        return gui.options();
    }

    @Override
    public List<SelectOption> hudThemeOptions() {
        return hud.options();
    }

    @Override
    public String activeGuiTheme() {
        return gui.active().map(Style::id).orElse("");
    }

    @Override
    public String activeHudTheme() {
        return hud.active().map(Style::id).orElse("");
    }

    @Override
    public boolean activeGuiSupportsDesign() {
        return gui.active().filter(Style::supportsDesign).isPresent();
    }

    @Override
    public boolean activeHudSupportsDesign() {
        return hud.active().filter(Style::supportsDesign).isPresent();
    }

    @Override
    public String defaultGuiTheme() {
        return defaultGui;
    }

    @Override
    public String defaultHudTheme() {
        return defaultHud;
    }

    @Override
    public boolean setActiveGuiTheme(String themeId) {
        return gui.select(Objects.requireNonNull(themeId, "themeId"));
    }

    @Override
    public boolean setActiveHudTheme(String themeId) {
        return hud.select(Objects.requireNonNull(themeId, "themeId"));
    }

    @Override
    public void addGuiListener(Consumer<String> listener) {
        guiListeners.addIfAbsent(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeGuiListener(Consumer<String> listener) {
        guiListeners.remove(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void addHudListener(Consumer<String> listener) {
        hudListeners.addIfAbsent(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeHudListener(Consumer<String> listener) {
        hudListeners.remove(Objects.requireNonNull(listener, "listener"));
    }

    private static List<String> ids(List<? extends Style> styles) {
        List<String> ids = new ArrayList<>(styles.size());
        for (Style style : styles) {
            ids.add(style.id());
        }
        return List.copyOf(ids);
    }

    private static void notifyListeners(List<Consumer<String>> listeners, String surface, String id) {
        for (Consumer<String> listener : listeners) {
            try {
                listener.accept(id);
            } catch (RuntimeException e) {
                LOGGER.error("Listener failed on {} style change to '{}'", surface, id, e);
            }
        }
    }
}
