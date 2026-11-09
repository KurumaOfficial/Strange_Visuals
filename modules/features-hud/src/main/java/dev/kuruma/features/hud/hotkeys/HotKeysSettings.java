package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the HotKeys feature.
 */
final class HotKeysSettings {
    private final Setting<HotKeysMode> mode;
    private final Setting<Boolean> showHeader;
    private final Setting<Boolean> darkenHeader;
    private final List<Setting<?>> all;

    HotKeysSettings() {
        this.mode = Settings.enumValue("mode", HotKeysMode.class, HotKeysMode.ALL);
        this.showHeader = Settings.bool("showheader", true);
        this.darkenHeader = Settings.bool("darkenheader", true)
            .visibleWhen(showHeader::value);
        this.all = List.of(mode, showHeader, darkenHeader);
    }

    List<Setting<?>> all() {
        return all;
    }

    HotKeysMode mode() {
        return mode.value();
    }

    boolean showHeader() {
        return showHeader.value();
    }

    boolean darkenHeader() {
        return darkenHeader.value();
    }
}
