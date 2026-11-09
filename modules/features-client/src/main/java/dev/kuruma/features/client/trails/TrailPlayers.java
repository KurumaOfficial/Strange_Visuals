package dev.kuruma.features.client.trails;

import dev.kuruma.api.localization.Translatable;

/**
 * Which players receive a trail.
 */
enum TrailPlayers implements Translatable {
    TRAIL("trail"),
    TAIL("tail"),
    NONE("none");

    private final String translationKey;

    TrailPlayers(String id) {
        this.translationKey = "setting.trails.players." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
