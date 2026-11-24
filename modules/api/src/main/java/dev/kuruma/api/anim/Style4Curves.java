package dev.kuruma.api.anim;

/**
 * The animation curves of the style 4 style's reference, with its exact float arithmetic: powers
 * taken in double and cast back, as the reference writes them. Its menu, its HUD and its theme
 * blend share them, so one copy keeps them alike to the last bit. Other references write their
 * curves with other arithmetic and keep their own copies on purpose (a different rounding is a
 * different picture).
 */
public final class Style4Curves {

    private Style4Curves() {
    }

    public static float easeOutCubic(float t) {
        return 1.0f - (float) Math.pow(1.0f - t, 3.0);
    }

    public static float easeInOutCubic(float t) {
        return t < 0.5f ? 4.0f * t * t * t : 1.0f - (float) Math.pow(-2.0f * t + 2.0f, 3.0) / 2.0f;
    }

    public static float easeInOutQuad(float t) {
        return t < 0.5f ? 2.0f * t * t : 1.0f - (float) Math.pow(-2.0f * t + 2.0f, 2.0) / 2.0f;
    }

    /** The back-out curve (overshoot 1.70158). */
    public static float easeOutBack(float t) {
        float c1 = 1.70158f;
        float c3 = c1 + 1.0f;
        return 1.0f + c3 * (float) Math.pow(t - 1.0f, 3.0) + c1 * (float) Math.pow(t - 1.0f, 2.0);
    }
}
