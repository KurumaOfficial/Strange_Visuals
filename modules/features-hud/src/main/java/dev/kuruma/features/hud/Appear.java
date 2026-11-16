package dev.kuruma.features.hud;

/** A 150 ms decelerating grow-in that can be reversed into a shrink-out, as the reference's lists use. */
final class Appear {

    private static final long DURATION = 150;

    private long start;
    private boolean in = true;

    Appear(long nowMillis) {
        this.start = nowMillis;
    }

    /** Starts shrinking from where the grow-in is. */
    void leave(long nowMillis) {
        if (in) {
            in = false;
            long spent = Math.min(DURATION, nowMillis - start);
            start = nowMillis - (DURATION - spent);
        }
    }

    boolean gone(long nowMillis) {
        return !in && nowMillis - start >= DURATION;
    }

    float value(long nowMillis) {
        float t = Math.min(1.0f, (nowMillis - start) / (float) DURATION);
        float eased = 1.0f - (t - 1.0f) * (t - 1.0f);
        return in ? eased : 1.0f - eased;
    }
}
