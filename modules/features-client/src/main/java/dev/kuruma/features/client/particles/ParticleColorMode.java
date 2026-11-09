package dev.kuruma.features.client.particles;

import dev.kuruma.api.localization.Translatable;

/**
 * Shared particle color sources.
 */
public enum ParticleColorMode implements Translatable {
    SYNC("sync"),
    VANILLA("vanilla"),
    CUSTOM("custom");

    private final String id;

    ParticleColorMode(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.particles.colormode." + id + ".name";
    }
}
