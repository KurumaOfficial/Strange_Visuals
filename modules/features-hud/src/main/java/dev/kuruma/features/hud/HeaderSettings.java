package dev.kuruma.features.hud;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Settings;

/** The reference's header group many elements share: show the header, darken it. */
final class HeaderSettings {

    final BooleanSetting show;
    final BooleanSetting darken;

    HeaderSettings(Settings settings) {
        GroupSetting header = settings.group("header");
        this.show = settings.in(header).bool("showheader", true);
        this.darken = settings.in(header).when(() -> show.get()).bool("darkenheader", true);
    }
}
