package dev.kuruma.features.hud.cooldowns;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the CoolDowns feature.
 *
 * <p>Mirrors Soup's {@code CoolDowns} module: header enabled and darkened by default, darken visible
 * only while the header is shown.</p>
 */
final class CoolDownsSettings {
    private final Setting<Boolean> showHeader;
    private final Setting<Boolean> darkenHeader;
    private final List<Setting<?>> all;

    CoolDownsSettings() {
        this.showHeader = Settings.bool("showheader", true);
        this.darkenHeader = Settings.bool("darkenheader", true)
            .visibleWhen(showHeader::value);
        this.all = List.of(showHeader, darkenHeader);
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean showHeader() {
        return showHeader.value();
    }

    boolean darkenHeader() {
        return darkenHeader.value();
    }
}
