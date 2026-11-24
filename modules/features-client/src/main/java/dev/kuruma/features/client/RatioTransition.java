package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots.ProjectionRatio;
import java.util.function.LongSupplier;

/**
 * The projection ratio, either fixed or gliding to each new value: a quarter of a second with a
 * quartic ease-out, starting from the window's own ratio when the feature is turned on.
 */
final class RatioTransition implements ProjectionRatio {

    /** Length of one glide, in nanoseconds. */
    static final long DURATION_NANOS = 250_000_000L;

    private final LongSupplier clock;
    private boolean gliding;
    /** Where the glide starts; NaN until the first projection names the window's ratio. */
    private float from = Float.NaN;
    private float to;
    private long start;

    RatioTransition(LongSupplier clock) {
        this.clock = clock;
    }

    /** Shows {@code target} at once. */
    void snap(float target) {
        gliding = false;
        from = target;
        to = target;
    }

    /** Glides to {@code target} from the value shown now, or from the window's ratio at the start. */
    void glide(float target) {
        long now = clock.getAsLong();
        if (gliding && target == to) {
            return;
        }
        from = Float.isNaN(from) ? Float.NaN : value(now, from);
        to = target;
        start = now;
        gliding = true;
    }

    /** Begins a fresh glide from the window's ratio on the next projection. */
    void restartFromWindow(float target) {
        gliding = false;
        from = Float.NaN;
        glide(target);
    }

    @Override
    public float ratio(float window) {
        long now = clock.getAsLong();
        if (Float.isNaN(from)) {
            from = window;
            start = now;
        }
        return value(now, window);
    }

    private float value(long now, float fallback) {
        float origin = Float.isNaN(from) ? fallback : from;
        if (!gliding) {
            return to;
        }
        double progress = (double) (now - start) / DURATION_NANOS;
        if (progress >= 1.0) {
            gliding = false;
            from = to;
            return to;
        }
        return (float) (origin + (to - origin) * easeOutQuart(Math.max(0.0, progress)));
    }

    static double easeOutQuart(double progress) {
        double rest = 1.0 - progress;
        return 1.0 - rest * rest * rest * rest;
    }
}
