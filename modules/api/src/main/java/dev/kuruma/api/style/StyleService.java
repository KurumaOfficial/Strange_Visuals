package dev.kuruma.api.style;

import dev.kuruma.api.setting.SelectOption;
import java.util.List;
import java.util.function.Consumer;

/**
 * The active and installed styles of each surface.
 *
 * <p>This is the single source of truth for the active ids; the GUI theme registry only stores
 * metadata. An empty id means that no style of that surface is installed.
 */
public interface StyleService {

    List<String> availableGuiThemes();

    List<String> availableHudThemes();

    List<SelectOption> guiThemeOptions();

    List<SelectOption> hudThemeOptions();

    String activeGuiTheme();

    String activeHudTheme();

    default boolean activeGuiSupportsDesign() {
        return false;
    }

    default boolean activeHudSupportsDesign() {
        return false;
    }

    String defaultGuiTheme();

    String defaultHudTheme();

    /** @return {@code false} for an unknown id; the active theme is then unchanged */
    boolean setActiveGuiTheme(String themeId);

    /** @return {@code false} for an unknown id; the active theme is then unchanged */
    boolean setActiveHudTheme(String themeId);

    void addGuiListener(Consumer<String> listener);

    void removeGuiListener(Consumer<String> listener);

    void addHudListener(Consumer<String> listener);

    void removeHudListener(Consumer<String> listener);
}
