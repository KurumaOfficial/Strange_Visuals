package dev.kuruma.core.hud;

/**
 * The show and hide animation of a HUD element: style 1's 200 ms decelerating scale-in, used as
 * opacity. Turning around restarts the curve from its end, exactly as style 1's animation does.
 */
final class HudAppear {

    static final long DURATION_MILLIS = 200;

    private boolean forwards;
    private long start;

    /** Turns the animation towards shown or hidden; does nothing when already heading there. */
    void direct(boolean shown, long now) {
        if (shown != forwards) {
            forwards = shown;
            start = now;
        }
    }

    boolean forwards() {
        return forwards;
    }

    /** Progress from 0 (hidden) to 1 (shown). */
    float value(long now) {
        float x = Math.min(1.0f, (now - start) / (float) DURATION_MILLIS);
        float remaining = (x - 1.0f) * (x - 1.0f);
        return forwards ? 1.0f - remaining : remaining;
    }

    /** Whether the element has finished disappearing. */
    boolean hidden(long now) {
        return !forwards && now - start >= DURATION_MILLIS;
    }
}
