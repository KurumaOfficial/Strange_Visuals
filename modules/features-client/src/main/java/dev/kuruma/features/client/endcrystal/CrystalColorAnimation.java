package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.localization.Translatable;

/**
 * Custom crystal color animation.
 */
enum CrystalColorAnimation implements Translatable {
    WAVE("wave"),
    VERTEX("vertex");

    private final String translationKey;

    CrystalColorAnimation(String id) {
        this.translationKey = "setting.endcrystal.coloranimation." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
