package dev.kuruma.features.client.trails;

import dev.kuruma.api.localization.Translatable;

/**
 * Trail gradient style.
 */
enum TrailStyle implements Translatable {
    SOLID("solid"),
    FADED("faded"),
    INVERT("invert");

    private final String translationKey;

    TrailStyle(String id) {
        this.translationKey = "setting.trails.style." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
