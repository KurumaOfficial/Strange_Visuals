package dev.kuruma.features.client.handtweaks;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup's first-person swing animation presets.
 */
enum SwingType implements Translatable {
    VANILLA("vanilla"),
    SWIPE("swipe"),
    DOWN("down"),
    SMOOTH("smooth"),
    POWER("power"),
    FEAST("feast"),
    CUSTOM("custom");

    private final String translationKey;

    SwingType(String id) {
        this.translationKey = "setting.handtweaks.swingtype." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
