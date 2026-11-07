package dev.kuruma.features.hud.crosshair;

import dev.kuruma.api.localization.Translatable;

/**
 * Blob easing options in Soup order.
 */
enum CrosshairAnimation implements Translatable {
    EASE_OUT("ease_out"),
    SPRING("spring"),
    DECELERATE("decelerate"),
    FAST("fast"),
    SMOOTH("smooth"),
    BALANCED("balanced"),
    ELASTIC("elastic"),
    BOUNCE("bounce");

    private final String key;

    CrosshairAnimation(String name) {
        this.key = "setting.crosshair.animation." + name;
    }

    @Override
    public String translationKey() {
        return key;
    }
}
