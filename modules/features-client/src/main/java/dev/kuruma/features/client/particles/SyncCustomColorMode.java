package dev.kuruma.features.client.particles;

import dev.kuruma.api.localization.Translatable;

/**
 * The two-color selection shared by features that expose only Sync and Custom.
 */
public enum SyncCustomColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    SyncCustomColorMode(String id) {
        this.translationKey = "setting.particles.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
