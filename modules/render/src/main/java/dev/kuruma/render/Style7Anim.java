package dev.kuruma.render;

/**
 * Style 7's {@code AnimationUtil}: a value that eases towards a target over a duration in
 * milliseconds, starting again from where it is whenever the target or the duration changes, read
 * against the wall clock. The easings are style 7's cubic Bézier curves ({@code Easings}), solved as
 * Style 7 solves them.
 */
public final class Style7Anim {

    /** An easing curve on {@code [0, 1]}. */
    public interface Easing {
        float apply(float t);
    }

    public static final Easing LINEAR = t -> Math.clamp(t, 0.0f, 1.0f);
    /** Style 7's {@code standard} (0.2, 0, 0, 1). */
    public static final Easing STANDARD = t -> cubicBezier(t, 0.2f, 0.0f, 0.0f, 1.0f);
    /** Style 7's {@code standardDecelerate} (0, 0, 0, 1). */
    public static final Easing STANDARD_DECELERATE = t -> cubicBezier(t, 0.0f, 0.0f, 0.0f, 1.0f);
    /** Style 7's {@code standardAccelerate} (0.3, 0, 1, 1). */
    public static final Easing STANDARD_ACCELERATE = t -> cubicBezier(t, 0.3f, 0.0f, 1.0f, 1.0f);
    /** Style 7's {@code emphasizedDecelerate} (0.05, 0.7, 0.1, 1). */
    public static final Easing EMPHASIZED_DECELERATE = t -> cubicBezier(t, 0.05f, 0.7f, 0.1f, 1.0f);

    private float startValue;
    private float targetValue;
    private float currentValue;
    private float durationMs;
    private long startTimeMs;

    public Style7Anim(float value) {
        currentValue = value;
        startValue = value;
        targetValue = value;
    }

    public Style7Anim() {
        this(0.0f);
    }

    public float animate(float target, float duration, Easing easing) {
        long now = System.currentTimeMillis();
        if (target != targetValue || duration != durationMs) {
            startValue = currentValue;
            targetValue = target;
            durationMs = duration;
            startTimeMs = now;
        }
        if (durationMs <= 0.0f) {
            currentValue = targetValue;
            return currentValue;
        }
        float t = Math.clamp((float) (now - startTimeMs) / durationMs, 0.0f, 1.0f);
        currentValue = startValue + (targetValue - startValue) * easing.apply(t);
        return currentValue;
    }

    /** {@code animate(target, 0)}: jumps there. */
    public float snap(float target) {
        return animate(target, 0.0f, LINEAR);
    }

    public float current() {
        return currentValue;
    }

    public static float cubicBezier(float t, float x1, float y1, float x2, float y2) {
        float x = Math.clamp(t, 0.0f, 1.0f);
        float solved = solveCurveX(x, x1, x2);
        return Math.clamp(sampleCurve(solved, y1, y2), 0.0f, 1.0f);
    }

    private static float solveCurveX(float x, float x1, float x2) {
        float guess = x;
        for (int i = 0; i < 6; i++) {
            float error = sampleCurve(guess, x1, x2) - x;
            if (Math.abs(error) < 1.0E-5f) {
                return guess;
            }
            float slope = sampleCurveDerivative(guess, x1, x2);
            if (!(Math.abs(slope) < 1.0E-6f)) {
                guess -= error / slope;
            }
        }
        float lower = 0.0f;
        float upper = 1.0f;
        float middle;
        for (middle = x; lower < upper; middle = (upper + lower) * 0.5f) {
            float value = sampleCurve(middle, x1, x2);
            if (Math.abs(value - x) < 1.0E-5f) {
                return middle;
            }
            if (x > value) {
                lower = middle;
            } else {
                upper = middle;
            }
        }
        return middle;
    }

    private static float sampleCurve(float t, float a, float b) {
        float inverse = 1.0f - t;
        return 3.0f * inverse * inverse * t * a + 3.0f * inverse * t * t * b + t * t * t;
    }

    private static float sampleCurveDerivative(float t, float a, float b) {
        float inverse = 1.0f - t;
        return 3.0f * inverse * inverse * a + 6.0f * inverse * t * (b - a) + 3.0f * t * t * (1.0f - b);
    }
}
