package dev.kuruma.features.client;

import dev.kuruma.api.anim.SystemCurves;
import net.minecraft.util.Mth;

/** The eased hold transition and frame-rate-independent change of wheel magnification. */
final class ZoomMotion {

    static final int MIN_FOV = 7;
    static final int UNZOOMED_FOV = 70;
    private static final long NANOS_PER_SECOND = 1_000_000_000;

    private float progress;
    private float angle;
    private float target;
    private float factor = 1.0f;
    private long previousFrame;

    void reset(float fov) {
        angle = fov;
        target = fov;
        clearTransition();
    }

    void clearTransition() {
        previousFrame = 0;
        factor = 1.0f;
        progress = 0.0f;
    }

    void target(float fov) {
        target = fov;
    }

    void scroll(double delta, int step) {
        target = (float) Math.clamp(target - delta * step, MIN_FOV, UNZOOMED_FOV);
    }

    void advance(long time, boolean held, float speed) {
        long last = previousFrame;
        previousFrame = time;
        long elapsed = time - last;
        if (last == 0 || elapsed <= 0 || elapsed > NANOS_PER_SECOND) {
            return;
        }
        float seconds = elapsed / (float) NANOS_PER_SECOND;
        float step = seconds * speed;
        progress = Mth.clamp(progress + (held ? step : -step), 0.0f, 1.0f);
        if (angle != target) {
            float next = Mth.lerp((float) -Math.expm1(-2.0f * step), angle, target);
            angle = Math.abs(target - next) <= 0.01f ? target : next;
        }
        factor = Mth.lerp(SystemCurves.easeInOutCubic(progress), 1.0f, angle / UNZOOMED_FOV);
    }

    float factor() {
        return factor;
    }
}
