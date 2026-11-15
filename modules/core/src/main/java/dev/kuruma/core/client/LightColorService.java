package dev.kuruma.core.client;

import dev.kuruma.api.client.LightColor;

/** State of the light colour; the feature writes it, the attribute layer reads it. */
public final class LightColorService implements LightColor {

    private boolean active;
    private int color = 0xFFFFFFFF;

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
