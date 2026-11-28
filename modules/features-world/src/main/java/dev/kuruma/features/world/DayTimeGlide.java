package dev.kuruma.features.world;

/**
 * The sixth style's change of the time of day (ADR-0100): a {@link TickGlide} of the day time in
 * ticks that snaps when within a tick.
 */
final class DayTimeGlide {

    /** Length of one ease, in milliseconds. */
    static final double DURATION_MILLIS = TickGlide.DURATION_MILLIS;
    /** Gap under which the shown time snaps to the target. */
    static final double SNAP = 1.0;

    private final TickGlide glide = new TickGlide(SNAP);

    /** An exponential ease out, exactly 1 at the end. */
    static double easeOutExpo(double progress) {
        return TickGlide.easeOutExpo(progress);
    }

    /** Forgets the shown time; the next step starts from {@code current}. */
    void reset() {
        glide.reset();
    }

    /**
     * One tick at {@code now} milliseconds towards {@code target}, from {@code current} the first time.
     *
     * @return the time of day to show
     */
    long step(long target, long current, long now) {
        return (long) glide.step(target, current, now);
    }
}
