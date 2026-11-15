package dev.kuruma.render;

/**
 * Fixed-point packing shared by the SDF rectangle states.
 *
 * <p>The SDF shaders read their geometry from the integer {@code UV2} vertex attribute and divide
 * it by {@link #FIXED_POINT}, so a value travels as sixteenths of a GUI pixel. Two encodings share
 * that attribute:</p>
 * <ul>
 *   <li>the corner radius - positive for a uniform, possibly fractional radius; negative for a
 *       whole-pixel radius in the high bits plus a corner mask in the low four bits, which is what
 *       split panel headers need;</li>
 *   <li>the fragment mode - positive for a fill carrying that edge softness, negative for a border
 *       ring carrying that thickness.</li>
 * </ul>
 *
 * <p>Both encodings live here so the Java side and the shader decode cannot drift apart.</p>
 */
public final class SdfCorners {
    public static final int TOP_LEFT = 1;
    public static final int TOP_RIGHT = 2;
    public static final int BOTTOM_LEFT = 4;
    public static final int BOTTOM_RIGHT = 8;
    public static final int ALL = TOP_LEFT | TOP_RIGHT | BOTTOM_LEFT | BOTTOM_RIGHT;
    /** Largest radius the split-corner encoding can carry, in whole pixels. */
    public static final int MAX_SPLIT_RADIUS = 15;
    /** Smallest edge softness the SDF shader is tuned for. */
    public static final float MIN_SOFTNESS = 0.5f;
    /** Largest edge softness the SDF shader is tuned for. */
    public static final float MAX_SOFTNESS = 8.0f;
    /** Smallest ring thickness the SDF shader draws without collapsing to nothing. */
    public static final float MIN_RING_THICKNESS = 0.5f;

    /** Fixed-point scale of the {@code UV2} attribute: sixteenths of a GUI pixel. */
    private static final float FIXED_POINT = 16.0f;

    private SdfCorners() {
    }

    /**
     * Clamps a corner radius so opposite corners never overlap.
     *
     * @param width  rectangle width in GUI pixels
     * @param height rectangle height in GUI pixels
     * @param radius requested radius in GUI pixels
     * @return clamped, non-negative radius
     */
    public static float clampRadius(float width, float height, float radius) {
        float limit = Math.min(width, height) * 0.5f;
        return Math.max(0.0f, Math.min(radius, limit));
    }

    /**
     * Clamps edge softness to the range the SDF shader is tuned for.
     *
     * <p>Non-finite input falls back to {@link #MIN_SOFTNESS}: a NaN would otherwise reach the
     * shader and silently erase the panel.</p>
     *
     * @param softness requested softness in GUI pixels
     * @return clamped softness
     */
    public static float clampSoftness(float softness) {
        if (!Float.isFinite(softness)) {
            return MIN_SOFTNESS;
        }
        return Math.max(MIN_SOFTNESS, Math.min(softness, MAX_SOFTNESS));
    }

    /**
     * Packs a corner radius for the exact integer radius states.
     *
     * @param radius radius in whole GUI pixels
     * @param mask   rounded-corner bit mask
     * @return packed {@code UV2.x} value
     */
    static int pack(int radius, int mask) {
        return encodeRadius(radius, mask);
    }

    /**
     * Packs a corner radius, keeping fractional pixels while every corner is rounded.
     *
     * <p>A split mask needs a whole-pixel radius, so a fractional radius is rounded there; the
     * shader decode of a negative value has no bits for a fraction.</p>
     *
     * @param radius radius in GUI pixels
     * @param mask   rounded-corner bit mask
     * @return packed {@code UV2.x} value
     */
    public static float pack(float radius, int mask) {
        return encodeRadius(radius, mask);
    }

    /**
     * Packs a fragment mode for {@code UV2.y}.
     *
     * <p>A positive value is fill softness, a negative value is ring thickness; both are in GUI
     * pixels. The shader raises the magnitude to its own minimum, so a value of zero is safe.</p>
     *
     * @param value softness or negated thickness in GUI pixels
     * @return packed {@code UV2.y} value
     */
    public static int packSoftness(float value) {
        return Math.round(value * FIXED_POINT);
    }

    /**
     * Encodes a radius with the sign selecting the uniform or the split representation.
     *
     * @param radius radius in GUI pixels
     * @param mask   rounded-corner bit mask
     * @return packed {@code UV2.x} value
     */
    private static int encodeRadius(float radius, int mask) {
        int corners = mask & ALL;
        if (corners == ALL) {
            return Math.round(Math.max(0.0f, radius) * FIXED_POINT);
        }
        int wholeRadius = Math.max(0, Math.min(Math.round(radius), MAX_SPLIT_RADIUS));
        return -((wholeRadius << 4) | corners);
    }
}
