package dev.kuruma.features.client.ambientparticles;

import dev.kuruma.api.localization.Translatable;
import dev.kuruma.features.client.particles.ParticleMode;

/**
 * Soup ambient-particle modes, including the separate Firefly trail type.
 */
public enum AmbientParticleMode implements Translatable {
    STARS("stars", ParticleMode.STARS),
    HEARTS("hearts", ParticleMode.HEARTS),
    BLOOM("bloom", ParticleMode.BLOOM),
    GLYPH("glyph", ParticleMode.GLYPH),
    THINGS("things", ParticleMode.THINGS),
    BLINK("blink", ParticleMode.BLINK),
    CORON("coron", ParticleMode.CORON),
    DOLLAR("dollar", ParticleMode.DOLLAR),
    FLAME("flame", ParticleMode.FLAME),
    GEOMETRIC("geometric", ParticleMode.GEOMETRIC),
    SNOWFLAKE("snowflake", ParticleMode.SNOWFLAKE),
    LOGO("logo", ParticleMode.LOGO),
    VIRUS("virus", ParticleMode.VIRUS),
    LEGACY_LOGO("legacy_logo", ParticleMode.LEGACY_LOGO),
    SWORD("sword", ParticleMode.SWORD),
    FIREFLY("firefly", null),
    NETWORK("network", ParticleMode.NETWORK),
    CUBE("cube", ParticleMode.CUBE),
    PYRAMID("pyramid", ParticleMode.PYRAMID);

    private final String id;
    private final ParticleMode particleMode;

    AmbientParticleMode(String id, ParticleMode particleMode) {
        this.id = id;
        this.particleMode = particleMode;
    }

    public boolean standard() {
        return particleMode != null;
    }

    public boolean geometric() {
        return this == CUBE || this == PYRAMID;
    }

    public boolean firefly() {
        return this == FIREFLY;
    }

    public boolean network() {
        return this == NETWORK;
    }

    ParticleMode particleMode() {
        return particleMode;
    }

    @Override
    public String translationKey() {
        return particleMode == null
            ? "setting.particles.mode.firefly.name"
            : particleMode.translationKey();
    }
}
