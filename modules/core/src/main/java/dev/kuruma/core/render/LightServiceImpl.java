package dev.kuruma.core.render;

import dev.kuruma.api.render.LightService;

/**
 * Volatile lightmap-color state shared with the render hooks.
 */
public final class LightServiceImpl implements LightService {
    private volatile boolean active;
    private volatile int color = 0xFFFFFFFF;

    @Override
    public void apply(boolean active, int color) {
        this.active = active;
        this.color = color;
    }

    @Override
    public void reset() {
        active = false;
        color = 0xFFFFFFFF;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public int color() {
        return color;
    }
}
