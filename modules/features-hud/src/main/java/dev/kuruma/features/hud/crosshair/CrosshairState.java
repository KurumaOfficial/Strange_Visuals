package dev.kuruma.features.hud.crosshair;

/**
 * Mutable per-frame crosshair animation state.
 *
 * <p>Client-thread confined. Position starts at the screen center; dynamic drift only mutates after
 * the first frame, so a non-dynamic crosshair never jumps from the top-left corner.</p>
 */
final class CrosshairState {
    private boolean positioned;
    private float xAnim;
    private float yAnim;
    private float prevPitch;
    private float colorAnimation;
    private float hitAnimation;
    private float lastAttackProgress = 1.0f;

    void ensurePosition(float centerX, float centerY) {
        if (!positioned) {
            xAnim = centerX;
            yAnim = centerY;
            positioned = true;
        }
    }

    float xAnim() {
        return xAnim;
    }

    void xAnim(float value) {
        xAnim = value;
    }

    float yAnim() {
        return yAnim;
    }

    void yAnim(float value) {
        yAnim = value;
    }

    float prevPitch() {
        return prevPitch;
    }

    void prevPitch(float value) {
        prevPitch = value;
    }

    float colorAnimation() {
        return colorAnimation;
    }

    void colorAnimation(float value) {
        colorAnimation = value;
    }

    float hitAnimation() {
        return hitAnimation;
    }

    void hitAnimation(float value) {
        hitAnimation = value;
    }

    float lastAttackProgress() {
        return lastAttackProgress;
    }

    void lastAttackProgress(float value) {
        lastAttackProgress = value;
    }
}
