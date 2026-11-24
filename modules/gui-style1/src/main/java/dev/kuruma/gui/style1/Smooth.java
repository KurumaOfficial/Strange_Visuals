package dev.kuruma.gui.style1;

/** Frame-rate independent easing of a value towards a moving target. */
final class Smooth {

    private Smooth() {
    }

    /**
     * Moves {@code current} towards {@code target} by the part of the way that {@code frameTicks}
     * of {@code smoothness} ticks covers; a slow frame never overshoots.
     */
    static float approach(float current, float target, float frameTicks, float smoothness) {
        float step = Math.min(1.0f, frameTicks / smoothness);
        return current + (target - current) * step;
    }
}
