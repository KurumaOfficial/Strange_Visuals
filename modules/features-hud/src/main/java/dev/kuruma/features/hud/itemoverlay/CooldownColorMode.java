package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.localization.Translatable;

/**
 * Cooldown-overlay color sources in Soup order.
 */
enum CooldownColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    CooldownColorMode(String id) {
        this.translationKey = "setting.itemoverlay.cooldowncolormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
