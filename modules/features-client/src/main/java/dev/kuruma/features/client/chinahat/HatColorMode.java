package dev.kuruma.features.client.chinahat;

import dev.kuruma.api.localization.Translatable;

/**
 * China-hat color sources.
 */
enum HatColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    HatColorMode(String id) {
        this.translationKey = "setting.chinahat.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
