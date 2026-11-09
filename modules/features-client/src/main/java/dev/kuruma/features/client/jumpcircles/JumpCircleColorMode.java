package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.localization.Translatable;

/**
 * Jump-circle color sources.
 */
enum JumpCircleColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    JumpCircleColorMode(String id) {
        this.translationKey = "setting.jumpcircles.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
