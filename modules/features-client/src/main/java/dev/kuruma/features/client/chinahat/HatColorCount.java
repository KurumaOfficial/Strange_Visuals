package dev.kuruma.features.client.chinahat;

import dev.kuruma.api.localization.Translatable;

/**
 * Number of active colors in the China-hat gradient.
 */
enum HatColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String translationKey;

    HatColorCount(String id) {
        this.translationKey = "setting.chinahat.colorcount." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
