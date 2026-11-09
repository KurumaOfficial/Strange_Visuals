package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.localization.Translatable;

/**
 * Jump-circle color animation.
 */
enum JumpCircleColorAnimation implements Translatable {
    WAVE("wave"),
    VERTEX("vertex");

    private final String translationKey;

    JumpCircleColorAnimation(String id) {
        this.translationKey = "setting.jumpcircles.coloranimation." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
