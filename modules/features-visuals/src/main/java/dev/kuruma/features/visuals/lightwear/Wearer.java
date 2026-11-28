package dev.kuruma.features.visuals.lightwear;

/**
 * What the shapes of one frame read about the wearer and the settings (ADR-0191). Filled by the
 * feature before the shapes are written; reused from frame to frame.
 */
public final class Wearer {

    /** Horizontal speed, in blocks a second, at which motion stops adding to a shape. */
    private static final float FULL_DRIVE = 5.6f;

    /** Seconds of the shapes' own clock, run at the chosen speed. */
    public float time;
    /** The size setting, a factor of the reference sizes. */
    public float size;
    /** The chosen colour, {@code 0xRRGGBB}. */
    public int rgb;
    /** How far the latest hurt shake still runs, 1 when just hit, 0 when over. */
    public float hurt;
    /** Height of the wearer's box in blocks, at standing height when the body lies along the ground. */
    public float height;
    /** True while the wearer holds sneak. */
    public boolean sneaking;
    private float drive;

    /** Sets {@link #drive()} from the horizontal speed in blocks a second. */
    public void speed(float blocksPerSecond) {
        drive = Math.min(1.0f, blocksPerSecond / FULL_DRIVE);
    }

    /** Walking pace as a share of a sprint-jump pace, 0…1: wings open and lash with it. */
    public float drive() {
        return drive;
    }
}
