package dev.kuruma.render;

/**
 * Corner mask packing shared by the SDF rectangle states.
 *
 * <p>Uniform rectangles keep the original positive radius encoding. Rectangles with a subset of
 * rounded corners use a negative packed value: {@code (radius << 4) | mask}. This keeps the
 * existing vertex format and shader inputs while allowing split panel headers.</p>
 */
public final class SdfCorners {
    public static final int TOP_LEFT = 1;
    public static final int TOP_RIGHT = 2;
    public static final int BOTTOM_LEFT = 4;
    public static final int BOTTOM_RIGHT = 8;
    public static final int ALL = TOP_LEFT | TOP_RIGHT | BOTTOM_LEFT | BOTTOM_RIGHT;
    public static final int MAX_SPLIT_RADIUS = 15;

    private SdfCorners() {
    }

    static int pack(int radius, int mask) {
        int corners = mask & ALL;
        if (corners == ALL) {
            return Math.max(0, radius) * 16;
        }
        int clampedRadius = Math.max(0, Math.min(radius, MAX_SPLIT_RADIUS));
        return -((clampedRadius << 4) | corners);
    }
}
