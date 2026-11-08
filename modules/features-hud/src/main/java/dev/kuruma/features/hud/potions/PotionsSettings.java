package dev.kuruma.features.hud.potions;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Potions feature.
 *
 * <p>Identifiers and defaults mirror Soup's {@code Potions} module: header enabled and darkened,
 * Arabic levels and colored beneficial/harmful names by default.</p>
 */
final class PotionsSettings {
    private final Setting<Boolean> showHeader;
    private final Setting<Boolean> darkenHeader;
    private final Setting<Boolean> romanNumerals;
    private final Setting<Boolean> coloredEffects;
    private final List<Setting<?>> all;

    PotionsSettings() {
        this.showHeader = Settings.bool("showheader", true);
        this.darkenHeader = Settings.bool("darkenheader", true)
            .visibleWhen(showHeader::value);
        this.romanNumerals = Settings.bool("romannumerals", false);
        this.coloredEffects = Settings.bool("coloredeffects", true);
        this.all = List.of(showHeader, darkenHeader, romanNumerals, coloredEffects);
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

    boolean romanNumerals() {
        return romanNumerals.value();
    }

    boolean coloredEffects() {
        return coloredEffects.value();
    }
}
