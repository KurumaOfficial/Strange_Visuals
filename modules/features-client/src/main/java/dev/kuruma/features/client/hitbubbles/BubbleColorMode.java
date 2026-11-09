package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup hit-bubble color sources.
 */
enum BubbleColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    BubbleColorMode(String id) {
        this.translationKey = "setting.hitbubbles.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
