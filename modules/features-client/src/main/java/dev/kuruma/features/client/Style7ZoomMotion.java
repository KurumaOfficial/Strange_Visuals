package dev.kuruma.features.client;

/**
 * The seventh style's zoom (ADR-0402): holding the key divides the field of view by a zoom ratio that starts at the
 * chosen default and that the wheel moves a tenth of itself a notch (scaled by the scroll strength), between 1 and
 * 100; the shown ratio follows it by an exponential approach of rate 18 a second, up and down alike. Releasing the
 * key sets the ratio back to 1, and the next press starts again from the default.
 */
final class Style7ZoomMotion {

    static final double MIN_RATIO = 1.0;
    static final double MAX_RATIO = 100.0;
    /** The approach's rate, a second. */
    static final double RATE = 18.0;
    /** Longest frame the approach counts, in seconds: a stall does not jump the view. */
    private static final double LONGEST_FRAME = 0.1;
    /** Within this of its target the ratio is the target. */
    private static final double SNAP = 0.005;

    private double target = MIN_RATIO;
    private double current = MIN_RATIO;
    private boolean zooming;
    private long lastFrame;

    /** One frame: whether the key is held, the default ratio, and the time in nanoseconds. */
    void frame(long nanos, boolean held, double defaultRatio) {
        if (held != zooming) {
            zooming = held;
            target = held ? Math.clamp(defaultRatio, MIN_RATIO, MAX_RATIO) : MIN_RATIO;
        }
        double elapsed = lastFrame == 0L ? 0.0 : Math.clamp((nanos - lastFrame) / 1.0e9, 0.0, LONGEST_FRAME);
        lastFrame = nanos;
        current = step(current, target, elapsed);
    }

    /** One frame's move of {@code current} towards {@code target} over {@code elapsed} seconds. */
    static double step(double current, double target, double elapsed) {
        double next = current + (target - current) * (1.0 - Math.exp(-elapsed * RATE));
        return Math.abs(next - target) < SNAP ? target : next;
    }

    /** The ratio the target takes from a wheel turn of {@code notches} (up positive), with the scroll strength. */
    static double scrolled(double target, double notches, double strength) {
        return Math.clamp(target + notches * (target / 10.0) * strength, MIN_RATIO, MAX_RATIO);
    }

    /** Takes a wheel turn while the key is held; whether it was taken. */
    boolean scroll(double notches, double strength) {
        if (!zooming) {
            return false;
        }
        target = scrolled(target, notches, strength);
        return true;
    }

    boolean zooming() {
        return zooming;
    }

    /** The field of view as a share of the player's own. */
    float factor() {
        return current <= MIN_RATIO ? 1.0f : (float) (1.0 / current);
    }

    void reset() {
        target = MIN_RATIO;
        current = MIN_RATIO;
        zooming = false;
        lastFrame = 0L;
    }
}
