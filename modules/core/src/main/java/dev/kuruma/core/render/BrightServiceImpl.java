package dev.kuruma.core.render;

import dev.kuruma.api.render.BrightService;

/**
 * Volatile lightmap-brightness state shared with the render hooks.
 */
public final class BrightServiceImpl implements BrightService {
    private volatile boolean active;
    private volatile float brightness = 1.0f;

    @Override
    public void apply(boolean active, float brightness) {
        this.active = active;
        this.brightness = Math.max(0.0f, Math.min(1.0f, brightness));
    }

    @Override
    public void reset() {
        active = false;
        brightness = 1.0f;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public float brightness() {
        return brightness;
    }
}
