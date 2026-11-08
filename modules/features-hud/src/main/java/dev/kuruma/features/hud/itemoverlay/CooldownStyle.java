package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.localization.Translatable;

/**
 * Custom cooldown-overlay shape.
 */
enum CooldownStyle implements Translatable {
    BAR("bar"),
    RING("ring");

    private final String translationKey;

    CooldownStyle(String id) {
        this.translationKey = "setting.itemoverlay.cooldownstyle." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
