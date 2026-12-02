package dev.kuruma.api.client;

/**
 * How far from the player a mark of another player or thing may show: the owner's rule for every visual that points at
 * something (target marks, trails, outlines, boxes, trajectories, nametags, break highlights): twenty blocks, never more,
 * whatever a setting or a style allows (ADR-0112, ADR-0347). One number for all of them, so a change to the rule is made
 * in one place and a test lists who reads it.
 */
public final class MarkRange {

    /** The farthest a mark shows, in blocks. */
    public static final int BLOCKS = 20;
    /** {@link #BLOCKS} squared, for tests against {@code distanceToSqr}. */
    public static final double SQUARED = (double) BLOCKS * BLOCKS;

    private MarkRange() {
    }

    /** Whether a point at {@code distanceSquared} from the player is near enough to be marked. */
    public static boolean within(double distanceSquared) {
        return distanceSquared <= SQUARED;
    }
}
