package dev.kuruma.features.hud.scoreboard;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the ScoreBoard feature.
 *
 * <p>Identifiers and defaults mirror Soup's {@code ScoreBoard} module: header enabled and darkened
 * by default, with the darken toggle visible only while the header is shown.</p>
 */
final class ScoreBoardSettings {
    private final Setting<Boolean> showHeader;
    private final Setting<Boolean> darkenHeader;
    private final List<Setting<?>> all;

    ScoreBoardSettings() {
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
