package dev.kuruma.features.client.particles;

import dev.kuruma.api.localization.Translatable;

/**
 * Shared Soup particle physics.
 */
public enum ParticlePhysics implements Translatable {
    FALL("fall"),
    FLY("fly"),
    EMERGE("emerge");

    private final String id;

    ParticlePhysics(String id) {
        this.id = id;
    }

    public String id() {
        return id;
    }

    @Override
    public String translationKey() {
        return "setting.particles.physics." + id + ".name";
    }
}
