package dev.kuruma.features.world;

/**
 * The sixth style's change of the time of day (ADR-0100): once a tick the shown time starts a
 * two-second exponential ease-out towards the chosen one from where it is; started afresh every
 * tick, it closes in on the target by a share of the gap each tick, and snaps when within a tick.
 */
final class DayTimeGlide {

    /** Length of one ease, in milliseconds. */
    static final double DURATION_MILLIS = 2000.0;
    /** Gap under which the shown time snaps to the target. */
    static final double SNAP = 1.0;

    private double value = Double.NaN;
    private double from;
    private double to;
    private long start;
    private boolean moving;

    /** An exponential ease out, exactly 1 at the end. */
    static double easeOutExpo(double progress) {
        return progress >= 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * progress);
    }

    /** Forgets the shown time; the next step starts from {@code current}. */
    void reset() {
        value = Double.NaN;
        moving = false;
    }

    /**
     * One tick at {@code now} milliseconds towards {@code target}, from {@code current} the first time.
     *
     * @return the time of day to show
     */
    long step(long target, long current, long now) {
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
        if (Math.abs(value - target) <= SNAP) {
            value = target;
            moving = false;
        } else {
            from = value;
            to = target;
            start = now;
            moving = true;
        }
        return (long) value;
    }
}
