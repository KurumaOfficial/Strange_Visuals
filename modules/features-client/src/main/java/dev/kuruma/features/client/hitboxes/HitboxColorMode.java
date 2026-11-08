package dev.kuruma.features.client.hitboxes;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup hitbox color sources.
 */
enum HitboxColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    HitboxColorMode(String id) {
        this.translationKey = "setting.hitboxes.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
