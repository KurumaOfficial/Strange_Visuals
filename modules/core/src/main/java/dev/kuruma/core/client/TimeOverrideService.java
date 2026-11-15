package dev.kuruma.core.client;

import dev.kuruma.api.client.TimeOverride;

/** State of the time override; the feature writes it, the packet hook reads it. */
public final class TimeOverrideService implements TimeOverride {

    private boolean active;
    private long dayTime;

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public long dayTime() {
        return dayTime;
    }

    @Override
    public void set(boolean active, long dayTime) {
        this.active = active;
        this.dayTime = dayTime;
    }
}
