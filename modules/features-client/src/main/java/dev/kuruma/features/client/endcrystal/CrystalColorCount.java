package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.localization.Translatable;

/**
 * Number of active colors in the custom crystal palette.
 */
enum CrystalColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String translationKey;

    CrystalColorCount(String id) {
        this.translationKey = "setting.endcrystal.colorcount." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
