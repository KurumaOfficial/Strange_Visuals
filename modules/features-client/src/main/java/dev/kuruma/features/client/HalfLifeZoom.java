package dev.kuruma.features.client;

/**
 * The sixth style's zoom (ADR-0100): the field of view halves its distance to the target every
 * 20 ms of frame time, snapping within 0.2 degrees; the wheel moves the target 20 degrees a notch,
 * scaled down as it nears the 5-degree floor, never past the player's own field of view.
 */
final class HalfLifeZoom {

    /** Narrowest field of view. */
    static final double FLOOR = 5.0;
    /** Time for the field of view to halve its distance to the target, in seconds. */
    static final double HALF_LIFE = 0.02;
    private static final double SNAP = 0.2;
    private static final double CLOSE = 0.1;
    private static final double FIRST_FRAME = 1.0 / 60.0;
    private static final double LONGEST_FRAME = 0.25;

    private double base = 70.0;
    private double target = 70.0;
    private double current = 70.0;
    private boolean zooming;
    private long lastFrame;

    /** One frame: {@code held} whether the key is down, {@code fov} the player's own field of view. */
    void frame(long nanos, boolean held, double fov, double start) {
        if (held && !zooming) {
            zooming = true;
            base = fov;
            current = fov;
            target = Math.min(base, Math.max(FLOOR, start));
        } else if (!held && zooming) {
            zooming = false;
            target = base;
        }
        if (!zooming && Math.abs(current - target) <= SNAP) {
            base = fov;
            target = fov;
            current = fov;
        }
        double elapsed = lastFrame == 0L ? FIRST_FRAME : (nanos - lastFrame) / 1.0e9;
        lastFrame = nanos;
        if (elapsed > LONGEST_FRAME) {
            elapsed = FIRST_FRAME;
        }
        current = step(current, target, elapsed);
    }

    /** One frame's move of {@code current} towards {@code target} over {@code elapsed} seconds. */
    static double step(double current, double target, double elapsed) {
        if (Math.abs(current - target) <= CLOSE) {
            return target;
        }
        double factor = Math.clamp(1.0 - Math.pow(0.5, elapsed / HALF_LIFE), 0.0, 1.0);
        double next = current + (target - current) * factor;
        return Math.abs(next - target) <= SNAP ? target : next;
    }

    /** The target after a wheel turn of {@code notches} (up positive), clamped to the floor and the base. */
    static double scrolled(double target, double base, double notches) {
        double delta = -notches * 20.0;
        if (base > FLOOR) {
            delta *= (target - FLOOR) / (base - FLOOR);
        }
        return Math.clamp(target + delta, FLOOR, base);
    }

    /** Takes a wheel turn while zoomed; whether it was taken. */
    boolean scroll(double notches) {
        if (!zooming) {
            return false;
        }
        target = scrolled(target, base, notches);
        return true;
    }

    /** The field of view as a share of the player's own. */
    float factor() {
        return base <= 0.0 ? 1.0f : (float) (current / base);
    }

    void reset() {
        zooming = false;
        lastFrame = 0L;
        target = base;
        current = base;
    }
}
