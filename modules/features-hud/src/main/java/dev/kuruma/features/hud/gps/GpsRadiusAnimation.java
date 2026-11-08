package dev.kuruma.features.hud.gps;

/**
 * Soup's 150 ms decelerate radius animation.
 *
 * <p>The output grows to {@code 12} while sprinting and returns to {@code 0} otherwise; the
 * renderer adds it to the configured arrow radius.</p>
 */
final class GpsRadiusAnimation {
    static final float MAX_RADIUS = 12.0f;
    static final long DURATION_MS = 150L;

    private float from;
    private float to;
    private long startMs;
    private boolean initialized;

    void target(boolean sprinting, long nowMs) {
        float next = sprinting ? MAX_RADIUS : 0.0f;
        if (!initialized) {
            initialized = true;
            from = 0.0f;
            to = next;
            startMs = nowMs;
            return;
        }
        if (next != to) {
            from = value(nowMs);
            to = next;
            startMs = nowMs;
        }
    }

    float value(long nowMs) {
        if (!initialized) {
            return 0.0f;
        }
        float progress = (nowMs - startMs) / (float) DURATION_MS;
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        float eased = 1.0f - (clamped - 1.0f) * (clamped - 1.0f);
        return from + (to - from) * eased;
    }
}
