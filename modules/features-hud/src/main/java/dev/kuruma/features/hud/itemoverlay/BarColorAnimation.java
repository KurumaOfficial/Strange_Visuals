package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.localization.Translatable;

/**
 * Custom durability-bar color animation.
 */
enum BarColorAnimation implements Translatable {
    WAVE("wave"),
    STATIC("static");

    private final String translationKey;

    BarColorAnimation(String id) {
        this.translationKey = "setting.itemoverlay.barcoloranimation." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
