package dev.kuruma.api.anim;

import java.util.function.DoubleUnaryOperator;

/**
 * A timed glide from the value it holds to a target, shaped by an easing curve, as style 6's
 * reference animates its HUD. Time is given by the caller in milliseconds, so a feature on the tick
 * and a style in the frame read the same motion. Not thread-safe; client thread.
 */
public final class Tween {

    /** Quadratic, slow start. */
    public static final DoubleUnaryOperator IN_QUAD = t -> t * t;
    /** Quadratic, slow end. */
    public static final DoubleUnaryOperator OUT_QUAD = t -> 1 - (1 - t) * (1 - t);
    /** Cubic, slow start. */
    public static final DoubleUnaryOperator IN_CUBIC = t -> t * t * t;
    /** Cubic, slow end. */
    public static final DoubleUnaryOperator OUT_CUBIC = t -> 1 - (1 - t) * (1 - t) * (1 - t);
    /** Quartic, slow end. */
    public static final DoubleUnaryOperator OUT_QUART = t -> 1 - Math.pow(1 - t, 4);
    /** Overshoots past 1 and settles, with the reference's constants. */
    public static final DoubleUnaryOperator OUT_BACK = t -> 1 + 2.7015782197805507 * Math.pow(t - 1, 3)
        + 1.7015793203676497 * Math.pow(t - 1, 2);

    private double from;
    private double to;
    private double value;
    private long start;
    private double duration;
    private DoubleUnaryOperator easing = OUT_QUAD;

    public Tween(double initial) {
        set(initial);
    }

    /** Jumps to {@code target} and stops there. */
    public Tween set(double target) {
        from = target;
        to = target;
        value = target;
        duration = 0;
        return this;
    }

    /** Starts from the value at {@code nowMillis} towards {@code target}, over {@code seconds}. */
    public Tween to(double target, double seconds, DoubleUnaryOperator shape, long nowMillis) {
        value(nowMillis);
        from = value;
        to = target;
        easing = shape;
        duration = seconds * 1000;
        start = nowMillis;
        if (duration <= 0) {
            set(target);
        }
        return this;
    }

    /** The value the tween is heading to. */
    public double target() {
        return to;
    }

    /** Whether the glide has reached its target by {@code nowMillis}. */
    public boolean settled(long nowMillis) {
        value(nowMillis);
        return duration == 0;
    }

    /** The value at {@code nowMillis}. */
    public float value(long nowMillis) {
        if (duration > 0) {
            double t = (nowMillis - start) / duration;
            if (t >= 1) {
                value = to;
                duration = 0;
            } else {
                value = from + (to - from) * easing.applyAsDouble(Math.max(0, t));
            }
        }
        return (float) value;
    }
}
