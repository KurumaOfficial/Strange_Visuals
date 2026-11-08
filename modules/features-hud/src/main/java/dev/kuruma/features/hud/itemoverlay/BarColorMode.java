package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.localization.Translatable;

/**
 * Durability-bar color sources in Soup order.
 */
enum BarColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    BarColorMode(String id) {
        this.translationKey = "setting.itemoverlay.barcolormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
