package dev.kuruma.api.anim;

/**
 * The cubic Hermite step, {@code 3t^2 - 2t^3}: 0 up to a start, 1 from an end, a smooth S between. Scenes and
 * effects that time their parts as windows of one clock share this one, so a window reads the same everywhere.
 */
public final class Smoothstep {

    private Smoothstep() {
    }

    /** The step of {@code value} between {@code from} (0) and {@code to} (1), clamped to 0..1. */
    public static float smooth(float from, float to, float value) {
        float t = Math.clamp((value - from) / (to - from), 0.0f, 1.0f);
        return t * t * (3.0f - 2.0f * t);
    }
}
