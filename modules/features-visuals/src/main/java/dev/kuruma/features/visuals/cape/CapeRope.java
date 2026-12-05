package dev.kuruma.features.visuals.cape;

/**
 * The cloth of a waving cape (ADR-0473) as a hanging chain seen from the side: {@link #LINKS} points one unit apart
 * (a unit is one texel row of the cape, 1/16 block), the first pinned to the player's back, the rest falling under
 * gravity and pulled back into place by length constraints, so the cape swings and folds like cloth rather than
 * turning as one board. One axis runs along the player's facing (negative is behind), the other is up.
 *
 * <p>A tick is pure arithmetic on fixed arrays: nothing is allocated. Positions along the facing are kept near zero
 * by moving the whole chain with its pin, so a long run never costs precision.
 */
public final class CapeRope {

    /** Points of the chain: one per texel row of the cape's 16 rows. */
    public static final int LINKS = 16;

    /** Fall per tick, in units: gravity 25 units/s² over one 50 ms tick. */
    static final float FALL = 25.0f * 0.05f;
    /** Rounds of length constraints per tick. */
    static final int ROUNDS = 30;
    /** How far a joint may bend away from straight, degrees. */
    static final double BEND = 5.0;
    /** Units per block of the player's height: the chain moves six units for every block the player rises or falls. */
    static final double RISE = 6.0;
    /** How far the pin drops while crouching, in units. */
    static final float CROUCH_DROP = 4.0f;
    /** Ticks the chain is settled for when it is made, so it hangs at once. */
    static final int SETTLE = 10;

    private final float[] along = new float[LINKS];
    private final float[] up = new float[LINKS];
    private final float[] alongBefore = new float[LINKS];
    private final float[] upBefore = new float[LINKS];
    private boolean built;

    public boolean built() {
        return built;
    }

    /** Forgets the chain: the next tick hangs it straight down from the pin again. */
    public void reset() {
        built = false;
    }

    /**
     * One tick. {@code lag} is how far the player has moved ahead of the cape's trailing point this tick, along the
     * facing, in blocks (positive: the player went forward and the cape is left behind); {@code y} is the player's
     * height in blocks.
     */
    public void tick(double lag, double y, boolean crouching) {
        float pinUp = (float) (y * RISE) - (crouching ? CROUCH_DROP : 0.0f);
        if (!built) {
            for (int i = 0; i < LINKS; i++) {
                along[i] = 0.0f;
                up[i] = pinUp - i;
            }
            System.arraycopy(along, 0, alongBefore, 0, LINKS);
            System.arraycopy(up, 0, upBefore, 0, LINKS);
            built = true;
            for (int i = 0; i < SETTLE; i++) {
                tick(0.0, y, crouching);
            }
            return;
        }
        System.arraycopy(along, 0, alongBefore, 0, LINKS);
        System.arraycopy(up, 0, upBefore, 0, LINKS);
        // Falling, the air under the cape lifts its hem a little: up to one unit per tick of drop.
        double drop = Math.min(1.0, Math.max(0.0, up[0] - y * RISE));
        along[0] += (float) (lag + drop);
        up[0] = pinUp;
        fall();
        keepBehind();
        limitBend();
        for (int round = 0; round < ROUNDS; round++) {
            relax();
        }
        fixLengths();
        recentre();
    }

    private void fall() {
        for (int i = 1; i < LINKS; i++) {
            up[i] -= FALL;
        }
    }

    /** The cloth never goes into the player: every point stays a little behind the pin. */
    private void keepBehind() {
        for (int i = 1; i < LINKS; i++) {
            if (along[i] > along[0]) {
                along[i] = along[0] - 0.1f;
            }
        }
    }

    /** Opens a joint that has folded more than {@link #BEND} degrees by turning the next point round it. */
    private void limitBend() {
        for (int i = LINKS - 2; i >= 1; i--) {
            double toNext = Math.atan2(up[i + 1] - up[i], along[i + 1] - along[i]);
            double toLast = Math.atan2(up[i - 1] - up[i], along[i - 1] - along[i]);
            double turn = Math.toDegrees(toNext - toLast);
            if (turn > 360.0) {
                turn -= 360.0;
            } else if (turn < -360.0) {
                turn += 360.0;
            }
            double size = Math.abs(turn);
            if (size < 180.0 - BEND) {
                turnNext(i, turn, 180.0 - BEND + 1.0);
            } else if (size > 180.0 + BEND) {
                turnNext(i, turn, 180.0 + BEND - 1.0);
            }
        }
    }

    /** Puts point {@code i + 1} at {@code degrees} from point {@code i - 1} round point {@code i}, on the side it was. */
    private void turnNext(int i, double turn, double degrees) {
        double angle = Math.toRadians(turn < 0.0 ? -degrees : degrees);
        double backAlong = along[i - 1] - along[i];
        double backUp = up[i - 1] - up[i];
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        along[i + 1] = (float) (backAlong * cos - backUp * sin + along[i]);
        up[i + 1] = (float) (backAlong * sin + backUp * cos + up[i]);
    }

    /** One round of length constraints, from the hem up: each pair is pulled to one unit about its middle. */
    private void relax() {
        for (int a = LINKS - 2; a >= 0; a--) {
            int b = a + 1;
            float midAlong = (along[a] + along[b]) * 0.5f;
            float midUp = (up[a] + up[b]) * 0.5f;
            float dAlong = along[a] - along[b];
            float dUp = up[a] - up[b];
            float length = (float) Math.sqrt(dAlong * dAlong + dUp * dUp);
            if (length < 1.0e-4f) {
                dAlong = 0.0f;
                dUp = 0.0f;
            } else {
                dAlong /= length;
                dUp /= length;
            }
            if (a != 0) {
                along[a] = midAlong + dAlong * 0.5f;
                up[a] = midUp + dUp * 0.5f;
            }
            along[b] = midAlong - dAlong * 0.5f;
            up[b] = midUp - dUp * 0.5f;
        }
    }

    /** From the pin down, sets every link to exactly one unit, so the chain cannot stretch. */
    private void fixLengths() {
        for (int a = 0; a < LINKS - 1; a++) {
            int b = a + 1;
            float dAlong = along[a] - along[b];
            float dUp = up[a] - up[b];
            float length = (float) Math.sqrt(dAlong * dAlong + dUp * dUp);
            if (length < 1.0e-4f) {
                dAlong = 0.0f;
                dUp = 0.0f;
            } else {
                dAlong /= length;
                dUp /= length;
            }
            along[b] = along[a] - dAlong;
            up[b] = up[a] - dUp;
        }
    }

    /** Shifts the whole chain, both ticks of it, so the pin is at zero along the facing; only differences are read. */
    private void recentre() {
        float shift = along[0];
        if (shift == 0.0f) {
            return;
        }
        for (int i = 0; i < LINKS; i++) {
            along[i] -= shift;
            alongBefore[i] -= shift;
        }
    }

    /** How far point {@code i} is in front of the pin at {@code partial} of the way through the tick: zero or less. */
    public float ahead(int i, float partial) {
        float now = along[i] - along[0];
        float before = alongBefore[i] - alongBefore[0];
        return Math.min(0.0f, before + (now - before) * partial);
    }

    /** How far point {@code i} is above where it would hang straight down from the pin, at {@code partial}. */
    public float lifted(int i, float partial) {
        float now = up[i] - up[0] + i;
        float before = upBefore[i] - upBefore[0] + i;
        return before + (now - before) * partial;
    }

    /** Length of link {@code i} (from point {@code i} to the next), for checks. */
    float linkLength(int i) {
        float dAlong = along[i] - along[i + 1];
        float dUp = up[i] - up[i + 1];
        return (float) Math.sqrt(dAlong * dAlong + dUp * dUp);
    }

    /** Raw position of point {@code i} along the facing, for checks. */
    float along(int i) {
        return along[i];
    }

    /** Raw height of point {@code i}, for checks. */
    float up(int i) {
        return up[i];
    }
}
