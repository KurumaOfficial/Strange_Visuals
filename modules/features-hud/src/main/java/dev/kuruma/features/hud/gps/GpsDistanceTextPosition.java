package dev.kuruma.features.hud.gps;

import dev.kuruma.api.localization.Translatable;

/**
 * Distance label placement relative to the point-anchored arrow.
 */
enum GpsDistanceTextPosition implements Translatable {
    ABOVE("above"),
    FOLLOW("follow"),
    BOTTOM("bottom");

    private final String translationKey;

    GpsDistanceTextPosition(String id) {
        this.translationKey = "setting.gps.distancetextposition." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
