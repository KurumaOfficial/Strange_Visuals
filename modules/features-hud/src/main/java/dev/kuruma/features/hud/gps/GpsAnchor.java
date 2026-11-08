package dev.kuruma.features.hud.gps;

import dev.kuruma.api.localization.Translatable;

/**
 * GPS arrow anchor modes.
 */
enum GpsAnchor implements Translatable {
    POINT("point"),
    CROSSHAIR("crosshair");

    private final String translationKey;

    GpsAnchor(String id) {
        this.translationKey = "setting.gps.anchor." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
