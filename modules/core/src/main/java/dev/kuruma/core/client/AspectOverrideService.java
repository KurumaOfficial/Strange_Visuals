package dev.kuruma.core.client;

import dev.kuruma.api.client.AspectOverride;

/** State of the aspect override; the feature writes it, the projection hook reads it. */
public final class AspectOverrideService implements AspectOverride {

    private boolean active;
    private float scale = 1.0f;

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public float scale() {
        return scale;
    }

    @Override
    public void set(boolean active, float scale) {
        this.active = active;
        this.scale = scale;
    }
}
