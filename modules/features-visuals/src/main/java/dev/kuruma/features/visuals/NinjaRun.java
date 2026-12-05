package dev.kuruma.features.visuals;

/**
 * The numbers of the ninja run pose (ADR-0474), as functions of how much the player runs ({@code run}, 0 to 1). Angles
 * are radians in the model's own terms: a positive arm pitch swings the arm back, a positive lean tips the body forward.
 */
final class NinjaRun {

    /** Below this share of a run (a tenth of walking speed) the pose is not taken. */
    static final float START = 0.10f;

    private NinjaRun() {
    }

    /** The share of the run pose at a horizontal speed of {@code blocksPerTick}: full at a tenth of a block per tick. */
    static float run(double blocksPerTick) {
        float run = (float) Math.min(1.0, Math.max(0.0, blocksPerTick * 10.0));
        return run >= START ? run : 0.0f;
    }

    static float lean(float run) {
        return 0.45f * run;
    }

    /** Both arms' pitch: well back, and a little swing with the steps ({@code age} in ticks). */
    static float armBack(float run, float age) {
        return 1.25f + 0.45f * run + (float) Math.cos(age * 0.6f) * 0.20f * run;
    }

    /** The arms' roll away from the body (the right arm's; the left one's is the opposite). */
    static float armRoll(float run) {
        return 0.55f * run;
    }

    /** The arms' turn out (added to the right arm's yaw, taken from the left one's). */
    static float armTurn(float run) {
        return 0.10f * run;
    }

    /** The head's pitch added: it dips a little. */
    static float headDip(float run) {
        return -0.15f * run;
    }
}
