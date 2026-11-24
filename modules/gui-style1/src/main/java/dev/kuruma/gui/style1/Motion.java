package dev.kuruma.gui.style1;

/**
 * A timed transition between 0 and a target value, run forwards or backwards.
 *
 * <p>Reversing midway continues from where the value is, instead of jumping: the clock is moved so
 * the remaining time of the new direction equals the time already spent in the old one. A motion
 * starts running forwards when it is created; turning it backwards right away leaves it at 0.
 */
final class Motion {

    /** How the value moves over time. */
    enum Curve {
        LINEAR,
        /** Fast first, then slowing down: {@code 1 - (1 - t)^2}. */
        DECELERATE,
        /** Slow, fast, slow: a cubic in and out. */
        EASE_IN_OUT
    }

    private final Curve curve;
    private final long duration;
    private final float target;
    private boolean forwards = true;
    private long start = System.nanoTime();

    private Motion(Curve curve, int millis, float target) {
        this.curve = curve;
        this.duration = millis * 1_000_000L;
        this.target = target;
    }

    static Motion linear(int millis, float target) {
        return new Motion(Curve.LINEAR, millis, target);
    }

    static Motion decelerate(int millis, float target) {
        return new Motion(Curve.DECELERATE, millis, target);
    }

    static Motion easeInOut(int millis, float target) {
        return new Motion(Curve.EASE_IN_OUT, millis, target);
    }

    /** Runs towards the target ({@code true}) or towards 0. */
    void direction(boolean forwards) {
        if (this.forwards != forwards) {
            this.forwards = forwards;
            long now = System.nanoTime();
            long spent = Math.min(duration, now - start);
            start = now - (duration - spent);
        }
    }

    boolean forwards() {
        return forwards;
    }

    /** Starts the current direction again from its beginning. */
    void restart() {
        start = System.nanoTime();
    }

    boolean done() {
        return System.nanoTime() - start >= duration;
    }

    /** Whether the motion runs in {@code forwards} direction and has arrived. */
    boolean finished(boolean forwards) {
        return this.forwards == forwards && done();
    }

    float value() {
        long elapsed = System.nanoTime() - start;
        if (elapsed >= duration) {
            return forwards ? target : 0.0f;
        }
        float progress = progress(duration == 0 ? 1.0f : (float) elapsed / duration);
        return forwards ? progress * target : (1.0f - progress) * target;
    }

    private float progress(float t) {
        return switch (curve) {
            case LINEAR -> t;
            case DECELERATE -> 1.0f - (t - 1.0f) * (t - 1.0f);
            case EASE_IN_OUT -> {
                if (t < 0.5f) {
                    yield 4.0f * t * t * t;
                }
                float f = 2.0f * t - 2.0f;
                yield 1.0f - f * f * f / 2.0f;
            }
        };
    }
}
