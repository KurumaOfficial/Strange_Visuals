package dev.kuruma.features.world;

/**
 * The animation time of the sky shaders: it moves on by the wall-clock time since the last painted
 * frame, at most a given step a frame (0.1 s for the sixth style, ADR-0179; no limit for the
 * seventh, whose time is the wall clock's, ADR-0211), times the speed, and wraps at 100 000.
 * The first frame after a restart does not move it.
 */
final class SkyShaderClock {

    static final float MAX_STEP = 0.1f;
    static final float WRAP = 100000.0f;

    private float time;
    private long last;

    /** The time for a frame painted at {@code nowMillis}, moving at most {@code maxStep} seconds. */
    float advance(long nowMillis, float speed, float maxStep) {
        if (last != 0L) {
            float step = (float) (nowMillis - last) / 1000.0f;
            if (step < 0.0f) {
                step = 0.0f;
            }
            if (step > maxStep) {
                step = maxStep;
            }
            time = (time + step * speed) % WRAP;
        }
        last = nowMillis;
        return time;
    }

    /** The next frame starts the count again without moving the time. */
    void restart() {
        last = 0L;
    }
}
