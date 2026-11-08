package dev.kuruma.core.render;

import dev.kuruma.api.render.AspectRatioService;

/**
 * Volatile aspect-ratio state shared with the render hooks.
 */
public final class AspectRatioServiceImpl implements AspectRatioService {
    private volatile boolean active;
    private volatile float ratio = 1.0f;

    @Override
    public void apply(boolean active, float ratio) {
        this.active = active;
        this.ratio = ratio;
    }

    @Override
    public void reset() {
        active = false;
        ratio = 1.0f;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public float ratio() {
        return ratio;
    }
}
