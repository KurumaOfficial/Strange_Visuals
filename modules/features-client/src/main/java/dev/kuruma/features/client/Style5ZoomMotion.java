package dev.kuruma.features.client;

import net.minecraft.util.Mth;

/** Fixed-step zoom in game time, interpolated for rendering. */
final class Style5ZoomMotion {
    static final float MIN_STRENGTH = 0.05f;
    static final float MAX_STRENGTH = 1.0f;
    static final float MIN_SMOOTHNESS = 0.01f;
    static final float MAX_SMOOTHNESS = 1.0f;

    private float previous;
    private float progress;

    void advance(boolean held, float smoothness) {
        previous = progress;
        float fraction = (smoothness - MIN_SMOOTHNESS) / (MAX_SMOOTHNESS - MIN_SMOOTHNESS);
        float step = Mth.lerp(fraction, MAX_SMOOTHNESS, MIN_SMOOTHNESS);
        progress = held ? Math.min(1.0f, progress + step) : Math.max(0.0f, progress - step);
    }

    float factor(float partialTick, float strength) {
        float interpolated = Mth.lerp(Mth.clamp(partialTick, 0.0f, 1.0f), previous, progress);
        float fraction = (strength - MIN_STRENGTH) / (MAX_STRENGTH - MIN_STRENGTH);
        float multiplier = Mth.lerp(fraction, MAX_STRENGTH, MIN_STRENGTH);
        return Mth.lerp(interpolated, 1.0f, multiplier);
    }

    void reset() {
        previous = 0.0f;
        progress = 0.0f;
    }
}
