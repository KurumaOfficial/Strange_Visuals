package dev.kuruma.gui.system;

/**
 * The reference's small animations, each driven by the time between two frames.
 *
 * <p>All of them ease out along a cubic curve, the reference's default.
 */
final class Motion {

    private Motion() {
    }

    static float easeOutCubic(float t) {
        return 1.0f - (float) Math.pow(1.0f - t, 3.0);
    }

    static float easeInOutCubic(float t) {
        return t < 0.5f ? 4.0f * t * t * t : 1.0f - (float) Math.pow(-2.0f * t + 2.0f, 3.0) / 2.0f;
    }

    /** The reference's back-out curve (overshoot 1.70158). */
    static float easeOutBack(float t) {
        float c1 = 1.70158f;
        float c3 = c1 + 1.0f;
        return 1.0f + c3 * (float) Math.pow(t - 1.0f, 3.0) + c1 * (float) Math.pow(t - 1.0f, 2.0);
    }

    /**
     * A per-frame approach by {@code factor} of the remaining distance, as the reference does at
     * 60 frames a second, scaled to the frame's length so it runs alike at any frame rate.
     */
    static float approach(float from, float to, float factor, float seconds) {
        float scaled = 1.0f - (float) Math.pow(1.0f - factor, seconds * 60.0f);
        return from + (to - from) * scaled;
    }

    /**
     * The press-and-hover scale of the reference's buttons: 1 at rest, {@code hover} while hovered
     * (0.3 s), {@code press} while held (0.15 s), back to hover or rest on release (0.15 s).
     */
    static final class Press {
        private final float hoverScale;
        private final float pressScale;
        private boolean hovered;
        private boolean pressed;
        private float from = 1.0f;
        private float to = 1.0f;
        private float duration = 0.3f;
        private float elapsed;
        private float scale = 1.0f;

        Press(float hoverScale, float pressScale) {
            this.hoverScale = hoverScale;
            this.pressScale = pressScale;
        }

        void hover(boolean hover) {
            if (hovered != hover && !pressed) {
                hovered = hover;
                start(hover ? hoverScale : 1.0f, 0.3f);
            }
        }

        void press(boolean press) {
            if (pressed != press) {
                pressed = press;
                start(press ? pressScale : hovered ? hoverScale : 1.0f, 0.15f);
            }
        }

        private void start(float target, float seconds) {
            from = scale;
            to = target;
            duration = seconds;
            elapsed = 0;
        }

        float update(float seconds) {
            elapsed += seconds;
            float t = Math.min(elapsed / duration, 1.0f);
            scale = from + (to - from) * easeOutCubic(t);
            return scale;
        }

        float scale() {
            return scale;
        }
    }

    /**
     * A brightness that moves towards its target at {@code rate} of the gap per second, as the
     * reference's category buttons (0.3, 0.7 hovered, 1 picked; rate 8) and cards (0.3 off, 1 on;
     * rate 10) do.
     */
    static final class Level {
        private final float rate;
        private final float min;
        private float value;
        private float target;
        private boolean started;

        Level(float rate, float min, float value) {
            this.rate = rate;
            this.min = min;
            this.value = value;
            this.target = value;
        }

        void target(float level) {
            if (!started) {
                started = true;
                value = level;
            }
            target = level;
        }

        float update(float seconds) {
            float gap = target - value;
            if (Math.abs(gap) > 0.001f) {
                // The reference steps by rate x frame time, which overshoots at low frame rates;
                // the exact solution of that easing never does and matches it at high ones.
                value += gap * (1.0f - (float) Math.exp(-rate * seconds));
                if (Math.abs(target - value) < 0.01f) {
                    value = target;
                }
                value = Math.max(min, Math.min(1.0f, value));
            } else {
                value = target;
            }
            return value;
        }

        float value() {
            return value;
        }
    }

    /** A value that follows its target by 5 % of the gap each 60th of a second: the reference's scroll. */
    static final class Smooth {
        private float value;
        private float target;

        void target(float to) {
            target = to;
        }

        void jump(float to) {
            value = to;
            target = to;
        }

        float update(float seconds) {
            value = approach(value, target, 0.05f, seconds);
            if (Math.abs(target - value) < 0.01f) {
                value = target;
            }
            return value;
        }

        float value() {
            return value;
        }

        float target() {
            return target;
        }
    }
}
