package dev.kuruma.render.hud;

/**
 * How the kill streak card moves at a moment (ADR-0187), worked out once per frame into fields
 * that the card reads: its scale, offset, tilt and the spread of its ghost copies.
 *
 * <p>Up to the second tier the card pops: it grows through 0.7, 1.06, 0.98 to 1 and rises 7 units
 * on the curve {@code cubic-bezier(0.22, 1.2, 0.36, 1)}, its ghosts spread 2.5 units and close.
 * From the third it slams in: 0.6, 1.12, 1, shaking up to 1.5 units and 0.6 degrees, the shake
 * dying out. At rampage it breathes 2.5 % every 1.6 s. Between keyframes the value follows
 * smoothstep.
 */
final class StreakMotion {

    private static final float[] POP_AT = {0, 0.5f, 0.75f, 1};
    private static final float[] POP_SIZE = {0.7f, 1.06f, 0.98f, 1};
    private static final float[] SLAM_AT = {0, 0.5f, 1};
    private static final float[] SLAM_SIZE = {0.6f, 1.12f, 1};
    private static final float RISE = 7;
    private static final float GHOST = 2.5f;
    private static final float SHAKE = 1.5f;

    float scale = 1;
    float dx;
    float dy;
    float degrees;
    float ghost;

    /** The motion {@code shown} ms after the card appeared at {@code tier}, at clock {@code now}. */
    void at(int tier, long shown, long now) {
        dx = 0;
        dy = 0;
        degrees = 0;
        ghost = 0;
        if (tier >= 2) {
            float p = KillStreakCard.unit(shown, Beat.SLAM.millis);
            float fade = SHAKE * (1 - p);
            scale = track(SLAM_AT, SLAM_SIZE, p);
            dx = fade * (float) Math.sin(0.062 * shown);
            dy = fade * (float) Math.cos(0.077 * shown);
            degrees = 0.4f * fade * (float) Math.sin(0.055 * shown);
        } else {
            float p = KillStreakCard.unit(shown, Beat.POP.millis);
            scale = track(POP_AT, POP_SIZE, p);
            dy = RISE * (cubicBezier(0.22f, 1.2f, 0.36f, 1, p) - 1);
            ghost = GHOST * (1 - p);
        }
        if (tier >= KillStreakCard.RAMPAGE) {
            double phase = (now % Beat.BREATH.millis) / (double) Beat.BREATH.millis;
            scale *= (float) (1 + 0.0125 * (1 - Math.cos(2 * Math.PI * phase)));
        }
    }

    /** The value of a keyframe track at {@code p}, smoothstep between neighbouring keys. */
    static float track(float[] at, float[] values, float p) {
        int last = at.length - 1;
        if (p >= at[last]) {
            return values[last];
        }
        int key = 0;
        while (key < last - 1 && p >= at[key + 1]) {
            key++;
        }
        float local = (p - at[key]) / (at[key + 1] - at[key]);
        float eased = local <= 0 ? 0 : local * local * (3 - 2 * local);
        return values[key] + (values[key + 1] - values[key]) * eased;
    }

    /**
     * The CSS curve {@code cubic-bezier(ax, ay, bx, by)} at time {@code p}: the curve's parameter is
     * found by bisection on its x, which rises monotonically for control x between 0 and 1.
     */
    static float cubicBezier(float ax, float ay, float bx, float by, float p) {
        if (p <= 0 || p >= 1) {
            return p <= 0 ? 0 : 1;
        }
        double low = 0;
        double high = 1;
        double s = p;
        for (int step = 0; step < 40; step++) {
            s = (low + high) / 2;
            if (bernstein(s, ax, bx) < p) {
                low = s;
            } else {
                high = s;
            }
        }
        return (float) bernstein(s, ay, by);
    }

    /** One coordinate of a cubic from 0 to 1 with inner controls {@code c1} and {@code c2}. */
    private static double bernstein(double s, double c1, double c2) {
        double r = 1 - s;
        return s * (3 * r * (r * c1 + s * c2) + s * s);
    }

    /** The card's timings, in milliseconds. */
    enum Beat {
        POP(480), SLAM(620), COUNT_POP(420), SHINE(1_100), SHINE_DELAY(250), SPEED_LINES(700), RING(800),
        FLASH(700), TURN(3_000), GLITCH_PERIOD(2_200), GLITCH_BURST(150), SHIMMER(2_000), BREATH(1_600), DOTS(250);

        final long millis;

        Beat(long millis) {
            this.millis = millis;
        }
    }
}
