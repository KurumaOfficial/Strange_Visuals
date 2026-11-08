package dev.kuruma.core.render;

import dev.kuruma.api.render.FireOverlayService;

/**
 * Volatile fire-overlay state shared with the render hooks.
 */
public final class FireOverlayServiceImpl implements FireOverlayService {
    private volatile boolean active;
    private volatile boolean hidden;
    private volatile float yOffset;
    private volatile float alpha = 1.0f;

    @Override
    public void apply(boolean active, boolean hidden, float yOffset, float alpha) {
        this.active = active;
        this.hidden = hidden;
        this.yOffset = yOffset;
        this.alpha = Math.max(0.0f, Math.min(1.0f, alpha));
    }

    @Override
    public void reset() {
        active = false;
        hidden = false;
        yOffset = 0.0f;
        alpha = 1.0f;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public boolean hidden() {
        return hidden;
    }

    @Override
    public float yOffset() {
        return yOffset;
    }

    @Override
    public float alpha() {
        return alpha;
    }
}
