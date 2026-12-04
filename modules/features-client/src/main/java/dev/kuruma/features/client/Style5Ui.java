package dev.kuruma.features.client;

/**
 * The numbers of style 5's UI module that are not HUD panels (ADR-0445): the range of the interface
 * scale and how it moves, the range of the GUI transparency, and the defaults of the custom scoreboard
 * and player list. They are the reference's: scale 0.75 to 1.5 moving by {@code 1 - exp(-10 dt)} of the
 * way each frame, transparency 30 to 100 percent as a multiplier of the menu's alpha, a scoreboard
 * radius of 0 to 18 (9 at first) over a fill of (18, 20, 26, 185), a player list fill of (15, 17, 22, 205).
 */
final class Style5Ui {

    static final float SCALE_MIN = 0.75f;
    static final float SCALE_MAX = 1.5f;
    static final float SCALE_DEFAULT = 1.0f;
    /** The scale moves toward its value at this rate per second (the reference's {@code SCALE_SMOOTH_SPEED}). */
    static final float SCALE_SPEED = 10.0f;
    /** The distance below which the scale has arrived. */
    static final float SCALE_ARRIVED = 0.0005f;
    static final int TRANSPARENCY_MIN = 30;
    static final int TRANSPARENCY_MAX = 100;
    static final float RADIUS_DEFAULT = 9.0f;
    static final float RADIUS_MAX = 18.0f;
    static final int SCOREBOARD_BACKGROUND = 0xB912141A;
    static final int TAB_COLOR = 0xCD0F1116;

    private Style5Ui() {
    }

    /** The multiplier of the menu's alpha for a transparency in percent, kept between 0.3 and 1. */
    static float opacity(int percent) {
        return Math.clamp(percent / 100f, TRANSPARENCY_MIN / 100f, 1f);
    }

    /**
     * The scale as it is shown: it starts at its first value and then follows the chosen one. The
     * path does not depend on how often it is read, because the share left after two steps of
     * {@code a} and {@code b} seconds is {@code e^(-10 (a + b))}.
     */
    static final class Smoother {

        private float current = Float.NaN;
        private long lastNanos;

        float follow(float target, long nowNanos) {
            float clamped = Math.clamp(target, SCALE_MIN, SCALE_MAX);
            if (Float.isNaN(current)) {
                current = clamped;
                lastNanos = nowNanos;
                return current;
            }
            double seconds = Math.max(0.0, (nowNanos - lastNanos) / 1_000_000_000.0);
            lastNanos = nowNanos;
            if (Math.abs(current - clamped) <= SCALE_ARRIVED) {
                current = clamped;
                return current;
            }
            float share = (float) (1.0 - Math.exp(-SCALE_SPEED * seconds));
            current += (clamped - current) * Math.clamp(share, 0f, 1f);
            return current;
        }
    }
}
