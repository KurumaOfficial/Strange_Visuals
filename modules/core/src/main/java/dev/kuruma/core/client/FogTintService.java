package dev.kuruma.core.client;

import dev.kuruma.api.client.FogTint;

/** State of the fog tint; the render hook reads it, the feature writes it. */
public final class FogTintService implements FogTint {

    private boolean active;
    private int color;

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public int color() {
        return color;
    }

    @Override
    public void set(boolean active, int color) {
        this.active = active;
        this.color = color;
    }
}
