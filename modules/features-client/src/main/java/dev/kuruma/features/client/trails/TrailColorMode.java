package dev.kuruma.features.client.trails;

import dev.kuruma.api.localization.Translatable;

/**
 * Trail color sources.
 */
enum TrailColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    TrailColorMode(String id) {
        this.translationKey = "setting.trails.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
