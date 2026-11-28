package dev.kuruma.features.world;

/**
 * The sixth style's change of a shown value (ADR-0100, ADR-0168): once a tick the value starts a
 * two-second exponential ease-out towards its target from where it is; started afresh every tick,
 * it closes in on the target by a share of the gap each tick, and snaps once within a set gap.
 */
final class TickGlide {

    /** Length of one ease, in milliseconds. */
    static final double DURATION_MILLIS = 2000.0;

    private final double snap;
    private double value = Double.NaN;
    private double from;
    private double to;
    private long start;
    private boolean moving;

    /** @param snap the gap under which the value snaps to its target */
    TickGlide(double snap) {
        this.snap = snap;
    }

    /** An exponential ease out, exactly 1 at the end. */
    static double easeOutExpo(double progress) {
        return progress >= 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * progress);
    }

    /** Forgets the shown value; the next step starts from its {@code current}. */
    void reset() {
        value = Double.NaN;
        moving = false;
    }

    /** Whether a step has given a value since the last reset. */
    boolean started() {
        return !Double.isNaN(value);
    }

    /**
     * One tick at {@code now} milliseconds towards {@code target}, from {@code current} the first time.
     *
     * @return the value to show
     */
    double step(double target, double current, long now) {
        if (Double.isNaN(value)) {
            value = current;
        }
        if (moving) {
            double progress = Math.min(1.0, (now - start) / DURATION_MILLIS);
            value = from + (to - from) * easeOutExpo(progress);
            if (progress >= 1.0) {
                moving = false;
            }
        }
        if (Math.abs(value - target) <= snap) {
            value = target;
            moving = false;
        } else {
            from = value;
            to = target;
            start = now;
            moving = true;
        }
        return value;
    }
}
