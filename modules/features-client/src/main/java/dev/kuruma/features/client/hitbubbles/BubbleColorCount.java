package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.localization.Translatable;

/**
 * Number of active colors in the hit-bubble palette.
 */
enum BubbleColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String translationKey;

    BubbleColorCount(String id) {
        this.translationKey = "setting.hitbubbles.colorcount." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
