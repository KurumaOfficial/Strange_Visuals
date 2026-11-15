package dev.kuruma.core.client;

import dev.kuruma.api.client.LightOverride;

/** State of the light override; the features write it, the attribute layer reads it. */
public final class LightOverrideService implements LightOverride {

    private static final int VANILLA_COLOR = 0xFFFFFFFF;
    private static final float VANILLA_FACTOR = 1.0f;

    private boolean customColor;
    private int color = VANILLA_COLOR;
    private float factor = VANILLA_FACTOR;

    @Override
    public boolean customColor() {
        return customColor;
    }

    @Override
    public int color() {
        return color;
    }

    @Override
    public float factor() {
        return factor;
    }

    @Override
    public void set(boolean customColor, int color, float factor) {
        this.customColor = customColor;
        this.color = color;
        this.factor = factor;
    }

    /** Whether anything differs from vanilla. */
    public boolean isActive() {
        return customColor || factor != VANILLA_FACTOR;
    }
}
