package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.localization.Translatable;

/**
 * End-crystal color sources.
 */
enum CrystalColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    CrystalColorMode(String id) {
        this.translationKey = "setting.endcrystal.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
