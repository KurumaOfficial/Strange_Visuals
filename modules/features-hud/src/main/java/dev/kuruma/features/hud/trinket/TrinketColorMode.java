package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.localization.Translatable;

/**
 * Sync/Custom color selection used by trinket trails, icons and particles.
 */
enum TrinketColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String id;

    TrinketColorMode(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.trinket.colormode." + id + ".name";
    }
}
