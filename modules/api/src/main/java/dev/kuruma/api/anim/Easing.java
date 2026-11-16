package dev.kuruma.api.anim;

/**
 * The reference's eleven animation curves, in its menu order. Each maps progress 0..1 to a value
 * that starts at 0 and ends at 1; some overshoot or bounce on the way.
 */
public enum Easing {
    LINEAR,
    /** Quadratic, slow start. */
    SMOOTH,
    /** Quadratic, slow end. */
    FAST,
    /** Quadratic in and out. */
    BALANCED,
    /** Overshoots past 1, then settles. */
    BACK,
    /** Dips below 0 first. */
    OVERSHOOT,
    ELASTIC,
    BOUNCE,
    /** Cubic, slow end. */
    EASE_OUT,
    /** A damped spring. */
    SPRING,
    /** Quadratic, slow end, written as p(2 - p). */
    DECELERATE;

    private static final double BACK_C1 = 1.70158;
    private static final double BACK_C3 = BACK_C1 + 1;

    public double apply(double p) {
        return switch (this) {
            case LINEAR -> p;
            case SMOOTH -> p * p;
            case FAST -> 1 - (1 - p) * (1 - p);
            case BALANCED -> p < 0.5 ? 2 * p * p : 1 - (-2 * p + 2) * (-2 * p + 2) / 2;
            case BACK -> {
                double q = p - 1;
                yield 1 + BACK_C3 * q * q * q + BACK_C1 * q * q;
            }
            case OVERSHOOT -> BACK_C3 * p * p * p - BACK_C1 * p * p;
            case ELASTIC -> p == 0 ? 0 : p == 1 ? 1
                : Math.pow(2, -10 * p) * Math.sin((p * 10 - 0.75) * (2 * Math.PI / 3)) + 1;
            case BOUNCE -> bounce(p);
            case EASE_OUT -> {
                double q = 1 - p;
                yield 1 - q * q * q;
            }
            case SPRING -> {
                double decay = Math.exp(-0.7 * 1.5 * p);
                yield 1 - (decay * Math.cos(1.5 * p * Math.PI * 2) * 0.1 + decay * (1 - p));
            }
            case DECELERATE -> p * (2 - p);
        };
    }

    private static double bounce(double p) {
        double n1 = 7.5625;
        double d1 = 2.75;
        if (p < 1 / d1) {
            return n1 * p * p;
        } else if (p < 2 / d1) {
            p -= 1.5 / d1;
            return n1 * p * p + 0.75;
        } else if (p < 2.5 / d1) {
            p -= 2.25 / d1;
            return n1 * p * p + 0.9375;
        }
        p -= 2.625 / d1;
        return n1 * p * p + 0.984375;
    }
}
