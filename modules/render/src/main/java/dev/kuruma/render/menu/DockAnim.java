package dev.kuruma.render.menu;

import java.util.function.DoubleUnaryOperator;

/**
 * A timed tween as Pulse Visuals animates its menu: from the value it holds towards a target
 * over a duration, shaped by one of that client's easings. Time is wall-clock milliseconds, so the
 * motion is the same at any frame rate.
 */
final class DockAnim {

    /** Pulse's {@code Easings.h}: out-quad. */
    static final DoubleUnaryOperator OUT_QUAD = t -> 1 - (1 - t) * (1 - t);
    /** {@code Easings.g}: in-quad. */
    static final DoubleUnaryOperator IN_QUAD = t -> t * t;
    /** {@code Easings.n}: out-quart. */
    static final DoubleUnaryOperator OUT_QUART = t -> 1 - Math.pow(1 - t, 4);
    /** {@code Easings.C}: out-expo. */
    static final DoubleUnaryOperator OUT_EXPO = t -> t >= 1 ? 1 : 1 - Math.pow(2, -10 * t);
    /** {@code Easings.F}: out-back with Pulse's constants. */
    static final DoubleUnaryOperator OUT_BACK = t -> 1 + 2.7015782197805507 * Math.pow(t - 1, 3)
        + 1.7015793203676497 * Math.pow(t - 1, 2);
    /** {@code Easings.i}: in-out-quad, the caret's blink. */
    static final DoubleUnaryOperator IN_OUT_QUAD = t -> t < 0.5 ? 2 * t * t : 1 - Math.pow(-2 * t + 2, 2) / 2;

    private double from;
    private double to;
    private double value;
    private long start;
    private double duration;
    private DoubleUnaryOperator easing = OUT_QUAD;

    DockAnim() {
    }

    DockAnim(double initial) {
        set(initial);
    }

    /** Jumps to {@code target} and stops. */
    DockAnim set(double target) {
        from = target;
        to = target;
        value = target;
        duration = 0;
        return this;
    }

    /** Starts towards {@code target} from the current value, unless already heading there. */
    DockAnim to(double target, double seconds, DoubleUnaryOperator shape) {
        // Bring the value up to now first: a tween that ended between frames must not restart from
        // the value of the last frame.
        get();
        if (target == to && running()) {
            return this;
        }
        if (target == value && !running()) {
            to = target;
            return this;
        }
        from = value;
        to = target;
        easing = shape;
        duration = seconds * 1000;
        start = System.currentTimeMillis();
        return this;
    }

    /** As {@link #to}, restarting even when already heading to {@code target}. */
    DockAnim restart(double target, double seconds, DoubleUnaryOperator shape) {
        get();
        from = value;
        to = target;
        easing = shape;
        duration = seconds * 1000;
        start = System.currentTimeMillis();
        return this;
    }

    boolean running() {
        return duration > 0 && System.currentTimeMillis() - start < duration;
    }

    boolean done() {
        return !running();
    }

    double target() {
        return to;
    }

    /** The current value, advanced to now. */
    float get() {
        if (duration > 0) {
            double t = (System.currentTimeMillis() - start) / duration;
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
