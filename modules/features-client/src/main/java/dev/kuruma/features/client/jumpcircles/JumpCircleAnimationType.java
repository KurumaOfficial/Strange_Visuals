package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.localization.Translatable;

/**
 * Jump-circle animation channels.
 */
enum JumpCircleAnimationType implements Translatable {
    FADE("fade", true, false),
    SCALE("scale", false, true),
    BOTH("both", true, true);

    private final String translationKey;
    private final boolean fade;
    private final boolean scale;

    JumpCircleAnimationType(String id, boolean fade, boolean scale) {
        this.translationKey = "setting.jumpcircles.animationtype." + id + ".name";
        this.fade = fade;
        this.scale = scale;
    }

    @Override
    public String translationKey() {
        return translationKey;
    }

    boolean fade() {
        return fade;
    }

    boolean scale() {
        return scale;
    }
}
