package dev.kuruma.features.hud.gps;

import dev.kuruma.api.localization.Translatable;

/**
 * GPS arrow textures.
 */
enum GpsArrowType implements Translatable {
    FILL("fill"),
    OUTLINE("outline");

    private final String translationKey;

    GpsArrowType(String id) {
        this.translationKey = "setting.gps.arrowtype." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
