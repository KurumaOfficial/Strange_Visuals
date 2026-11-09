package dev.kuruma.features.client.particles;

import dev.kuruma.api.localization.Translatable;

/**
 * Shared particle color animation.
 */
public enum ParticleColorAnimation implements Translatable {
    WAVE("wave"),
    VERTEX("vertex");

    private final String id;

    ParticleColorAnimation(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.particles.coloranimation." + id + ".name";
    }
}
