package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;

/**
 * The vertex layout of a shape and its encoding.
 *
 * <p>Every parameter of a rounded box travels with its vertices, so any number of boxes with any
 * mix of sizes, radii, strokes and colours share one pipeline and one draw call. Only elements the
 * vanilla {@link VertexConsumer} can write are used; the meaning of each one is documented in
 * {@code shape.vsh}, which decodes them.
 */
final class ShapeFormat {

    /** Position, colour, local position, half extents, radii, softness and stroke. */
    static final VertexFormat FORMAT = VertexFormat.builder()
        .add("Position", VertexFormatElement.POSITION)
        .add("Color", VertexFormatElement.COLOR)
        .add("UV0", VertexFormatElement.UV0)
        .add("UV1", VertexFormatElement.UV1)
        .add("UV2", VertexFormatElement.UV2)
        .add("Normal", VertexFormatElement.NORMAL)
        .padding(1)
        .add("LineWidth", VertexFormatElement.LINE_WIDTH)
        .build();

    /** Half extents are stored in eighths of a GUI unit. */
    static final float EXTENT_STEPS = 8.0f;
    /** The largest half extent a signed short can hold at that precision. */
    static final float MAX_HALF_EXTENT = Short.MAX_VALUE / EXTENT_STEPS;
    /** Radii are stored in halves of a GUI unit, seven bits each. */
    static final float RADIUS_STEPS = 2.0f;
    /** The largest radius seven bits hold at that precision. */
    static final float MAX_RADIUS = 127 / RADIUS_STEPS;
    /** Softness is a normalised byte scaled by this many GUI units. */
    static final float MAX_SOFTNESS = 8.0f;

    private ShapeFormat() {
    }

    /** Packs two corner radii into one short of the {@code UV2} element. */
    static int packRadii(float first, float second) {
        return radiusSteps(first) | radiusSteps(second) << 7;
    }

    /** Converts a half extent into its stored value. */
    static int extentSteps(float halfExtent) {
        return Math.round(Math.min(Math.max(halfExtent, 0.0f), MAX_HALF_EXTENT) * EXTENT_STEPS);
    }

    /** Edge as described by softness and stroke in GUI units. */
    static final int PROFILE_PLAIN = 0;
    /**
     * The ring of a bordered box: a band centred on the edge that fades inwards over the last two
     * pixels of its width and outwards over the softness. Stroke and softness are screen pixels.
     */
    static final int PROFILE_BORDER = 1;
    /** The fill of a bordered box: the inside, fading out where the border band covers it. */
    static final int PROFILE_BORDER_FILL = 2;

    /**
     * Edge modes of the style 2 style, stored in the normal's third component in quarters.
     * Each measures from the box shrunk by one GUI unit on every side, as that style does.
     */
    static final int MODE_NONE = 0;
    /** A fill whose last {@code softness} units before that shrunk edge fade out. */
    static final int MODE_INSET_FILL = 1;
    /** A soft line on that shrunk edge, {@code stroke} wide, fading one unit to either side. */
    static final int MODE_INSET_BORDER = 2;
    /** Only outside the shrunk edge: fades out over {@code stroke} units. */
    static final int MODE_OUTER_SHADOW = 3;

    /**
     * A drop glow, the style 6 style's shadow: full inside the box (its radius limited to the box)
     * and fading out over {@code stroke} units outside it with a smoothstep.
     */
    static final int MODE_GLOW = -1;

    /** A round light filling the circle the box holds, falling off as f²(0.6 + 0.4 f) from the centre. */
    static final int MODE_RADIAL = -2;

    /** Frosted pipeline only: the blurred scene without a tint. */
    static final int MODE_PLAIN_BLUR = 4;

    /** Stores a mode in the normal's third component. */
    static float modeComponent(int mode) {
        return mode * 0.25f;
    }

    /** Stores a profile in the normal's second component, in halves. */
    static float profileComponent(int profile) {
        return profile * 0.5f;
    }

    /** Converts a softness into the normal component that stores it. */
    static float softnessComponent(float softness) {
        return Math.min(Math.max(softness, 0.0f), MAX_SOFTNESS) / MAX_SOFTNESS;
    }

    private static int radiusSteps(float radius) {
        return Math.round(Math.min(Math.max(radius, 0.0f), MAX_RADIUS) * RADIUS_STEPS);
    }
}
