package dev.kuruma.features.client.particles;

import dev.kuruma.api.localization.Translatable;

/**
 * Number of active custom particle colors.
 */
public enum ParticleColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String id;

    ParticleColorCount(String id) {
        this.id = id;
    }

    public int count() {
        return ordinal() + 1;
    }

    @Override
    public String translationKey() {
        return "setting.particles.colorcount." + id + ".name";
    }
}
