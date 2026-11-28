package dev.kuruma.features.visuals.anim;

/**
 * How far a picker is open, 0 to 1, as the source's pickers animate it: opening from closed over
 * 0.25 s with a back-out curve (which passes 1 briefly), closing from where it is over 0.15 s with
 * a quadratic ease-in. Times are wall-clock milliseconds.
 */
public final class OpenCurve {

    public static final long OPEN_MILLIS = 250;
    public static final long CLOSE_MILLIS = 150;

    private double from;
    private double to;
    private double value;
    private long started;
    private long duration;
    private boolean opening;

    public void open(long now) {
        value = 0;
        start(1, OPEN_MILLIS, true, now);
    }

    public void close(long now) {
        start(0, CLOSE_MILLIS, false, now);
    }

    /** Closed at once. */
    public void reset() {
        value = 0;
        to = 0;
        duration = 0;
    }

    /** The open fraction at {@code now}. */
    public double value(long now) {
        if (duration <= 0) {
            return to;
        }
        double t = (now - started) / (double) duration;
        if (t >= 1) {
            duration = 0;
            value = to;
            return to;
        }
        value = from + (to - from) * (opening ? backOut(t) : t * t);
        return value;
    }

    private void start(double target, long millis, boolean backOut, long now) {
        from = value;
        to = target;
        started = now;
        duration = millis;
        opening = backOut;
    }

    /** The back-out curve with the source's constants. */
    public static double backOut(double t) {
        double x = t - 1;
        return 1 + 2.7015782197805507 * x * x * x + 1.7015793203676497 * x * x;
    }
}
