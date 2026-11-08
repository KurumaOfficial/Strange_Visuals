package dev.kuruma.core.render;

import dev.kuruma.api.render.FogService;

/**
 * Volatile terrain-fog state shared with the render hooks.
 */
public final class FogServiceImpl implements FogService {
    static final float DEFAULT_DISTANCE = 100.0f;
    static final int DEFAULT_COLOR = 0xFFFFFFFF;
    static final float MIN_DISTANCE = 20.0f;
    static final float MAX_DISTANCE = 200.0f;

    private volatile boolean active;
    private volatile float distance = DEFAULT_DISTANCE;
    private volatile int color = DEFAULT_COLOR;

    @Override
    public void apply(boolean active, float distance, int color) {
        this.active = active;
        this.distance = Math.max(MIN_DISTANCE, Math.min(MAX_DISTANCE, distance));
        this.color = color;
    }

    @Override
    public void reset() {
        active = false;
        distance = DEFAULT_DISTANCE;
        color = DEFAULT_COLOR;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public float distance() {
        return distance;
    }

    @Override
    public int color() {
        return color;
    }
}
