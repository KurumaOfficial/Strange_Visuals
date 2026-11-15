package dev.kuruma.core.client;

import dev.kuruma.api.client.BrightOverride;

/** State of the brightness boost; the feature writes it, the lightmap hook reads it. */
public final class BrightOverrideService implements BrightOverride {

    private static final float VANILLA = 0.0f;

    private float brightness = VANILLA;

    @Override
    public float brightness() {
        return brightness;
    }

    @Override
    public void set(float brightness) {
        this.brightness = brightness;
    }

    /** Whether the boost differs from vanilla. */
    public boolean isActive() {
        return brightness != VANILLA;
    }
}
