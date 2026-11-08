package dev.kuruma.features.hud.gps;

import dev.kuruma.api.localization.Translatable;

/**
 * Where the distance label is attached.
 */
enum GpsDistancePosition implements Translatable {
    ARROW("arrow"),
    LOCATION_ICON("location_icon");

    private final String translationKey;

    GpsDistancePosition(String id) {
        this.translationKey = "setting.gps.distanceposition." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
