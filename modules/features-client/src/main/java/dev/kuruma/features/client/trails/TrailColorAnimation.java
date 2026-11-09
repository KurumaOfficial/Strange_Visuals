package dev.kuruma.features.client.trails;

import dev.kuruma.api.localization.Translatable;

/**
 * Trail color animation.
 */
enum TrailColorAnimation implements Translatable {
    WAVE("wave"),
    VERTEX("vertex");

    private final String translationKey;

    TrailColorAnimation(String id) {
        this.translationKey = "setting.trails.coloranimation." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
