package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.localization.Translatable;

/**
 * Custom particle color animation.
 */
enum TrinketColorAnimation implements Translatable {
    WAVE("wave"),
    VERTEX("vertex");

    private final String id;

    TrinketColorAnimation(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.trinket.coloranimation." + id + ".name";
    }
}
