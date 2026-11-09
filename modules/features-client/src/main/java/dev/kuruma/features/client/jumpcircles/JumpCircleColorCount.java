package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.localization.Translatable;

/**
 * Number of active colors in the jump-circle palette.
 */
enum JumpCircleColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String translationKey;

    JumpCircleColorCount(String id) {
        this.translationKey = "setting.jumpcircles.colorcount." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
