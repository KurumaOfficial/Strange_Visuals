package dev.kuruma.core.client;

import dev.kuruma.api.client.LightOverride;

/** State of the light colour; the feature writes it, the attribute layer reads it. */
public final class LightOverrideService implements LightOverride {

    private static final int VANILLA_COLOR = 0xFFFFFFFF;

    private boolean customColor;
    private int color = VANILLA_COLOR;

    @Override
    public boolean customColor() {
        return customColor;
    }

    @Override
    public int color() {
        return color;
    }

    @Override
    public void set(boolean customColor, int color) {
        this.customColor = customColor;
        this.color = color;
    }

    /** Whether anything differs from vanilla. */
    public boolean isActive() {
        return customColor;
    }
}
