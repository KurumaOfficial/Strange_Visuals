package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;

/**
 * Number of active colors in the target gradient.
 */
enum TargetColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String translationKey;

    TargetColorCount(String id) {
        this.translationKey = "setting.targetrender.colorcount." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
