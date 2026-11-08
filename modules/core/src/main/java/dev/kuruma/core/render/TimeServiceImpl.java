package dev.kuruma.core.render;

import dev.kuruma.api.render.TimeService;

/**
 * Volatile client-world-time state shared with the level hooks.
 */
public final class TimeServiceImpl implements TimeService {
    private volatile boolean active;
    private volatile float hours = 12.0f;

    @Override
    public void apply(boolean active, float hours) {
        this.active = active;
        this.hours = Math.max(0.0f, Math.min(24.0f, hours));
    }

    @Override
    public void reset() {
        active = false;
        hours = 12.0f;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public float hours() {
        return hours;
    }
}
