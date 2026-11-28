package dev.kuruma.render.hud;

/**
 * A value that runs between 0 and 1 over a fixed time on the sine in-out curve, and turns back
 * from where it is when its direction changes: style 5's island animations (ADR-0186). Time is in
 * milliseconds and is passed in, so it is tested without a clock.
 */
final class IslandFade {

    private final long duration;
    private boolean forward;
    private long start = Long.MIN_VALUE / 2;

    IslandFade(long duration) {
        this.duration = duration;
    }

    /** Runs towards 1 when {@code on}, towards 0 otherwise; a change keeps the current value. */
    void set(boolean on, long now) {
        if (forward == on) {
            return;
        }
        long elapsed = elapsed(now);
        start = now - (duration - elapsed);
        forward = on;
    }

    /** Starts again from 0 towards 1. */
    void restart(long now) {
        forward = true;
        start = now;
    }

    /** The eased value at {@code now}. */
    float value(long now) {
        float eased = (float) sine(elapsed(now) / (double) duration);
        return forward ? eased : 1 - eased;
    }

    private long elapsed(long now) {
        return Math.clamp(now - start, 0, duration);
    }

    /** The sine in-out curve, {@code (1 - cos(pi t)) / 2}. */
    static double sine(double t) {
        return (1 - Math.cos(Math.PI * t)) / 2;
    }
}
