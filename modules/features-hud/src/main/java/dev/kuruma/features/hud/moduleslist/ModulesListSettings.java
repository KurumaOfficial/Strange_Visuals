package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the ModulesList feature.
 *
 * <p>Identifiers and defaults mirror Soup: {@code sortmode=Length}, background on, lowercase off,
 * gradient text on, side line on and gradient side line on.</p>
 */
final class ModulesListSettings {
    private final Setting<ModulesListSortMode> sortMode;
    private final Setting<Boolean> showBackground;
    private final Setting<Boolean> lowercase;
    private final Setting<Boolean> gradientText;
    private final Setting<Boolean> sideLine;
    private final Setting<Boolean> gradientSideLine;
    private final List<Setting<?>> all;

    ModulesListSettings() {
        this.sortMode = Settings.enumValue(
            "sortmode",
            ModulesListSortMode.class,
            ModulesListSortMode.LENGTH
        );
        this.showBackground = Settings.bool("showbackground", true);
        this.lowercase = Settings.bool("lowercase", false);
        this.gradientText = Settings.bool("gradienttext", true);
        this.sideLine = Settings.bool("sideline", true);
        this.gradientSideLine = Settings.bool("gradientsideline", true)
            .visibleWhen(sideLine::value);
        this.all = List.of(sortMode, showBackground, lowercase, gradientText, sideLine, gradientSideLine);
    }

    List<Setting<?>> all() {
        return all;
    }

    ModulesListSortMode sortMode() {
        return sortMode.value();
    }

    boolean showBackground() {
        return showBackground.value();
    }

    boolean lowercase() {
        return lowercase.value();
    }

    boolean gradientText() {
        return gradientText.value();
    }

    boolean sideLine() {
        return sideLine.value();
    }

    boolean gradientSideLine() {
        return gradientSideLine.value();
    }
}
