package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.localization.Translatable;

/**
 * Number of active colors in the custom durability-bar palette.
 */
enum BarColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String translationKey;

    BarColorCount(String id) {
        this.translationKey = "setting.itemoverlay.barcolorcount." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
