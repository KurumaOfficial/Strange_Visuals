package dev.kuruma.features.client.trails;

import dev.kuruma.api.localization.Translatable;

/**
 * Number of active colors in the trail palette.
 */
enum TrailColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String translationKey;

    TrailColorCount(String id) {
        this.translationKey = "setting.trails.colorcount." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
