package dev.kuruma.hooks;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.rendertype.RenderType;

/**
 * Carries the opacity of a first-person item from where vanilla submits it to where vanilla draws it
 * (ADR-0238).
 *
 * <p>The item is submitted inside {@code ItemInHandRenderer} and drawn later by the feature
 * renderer, so a flag around the submit cannot reach the draw. The one thing both calls see is the
 * tint array of the layer, so the submit swaps it for one of a few arrays owned here, with the same
 * colours, and the draw multiplies the alpha of every quad of such an array. The arrays are reused
 * between frames: a frame allocates only when an item has more tint layers than any before it.
 */
public final class HeldItemFade {

    private static final int SLOTS = 8;
    private static final int[][] MARKED = new int[SLOTS][];
    private static final float[] OPACITY = new float[SLOTS];
    private static int next;
    private static float current = 1.0f;

    private HeldItemFade() {
    }

    /** Starts fading the items submitted from now on, until {@link #end}. */
    public static void begin(float opacity) {
        current = opacity;
    }

    public static void end() {
        current = 1.0f;
    }

    /** Whether an item submitted now is faded. */
    public static boolean fading() {
        return current < 1.0f;
    }

    /** A marked copy of {@code tints} that remembers the current opacity, valid until the frame is drawn. */
    public static int[] mark(int[] tints) {
        int slot = next;
        next = (next + 1) % SLOTS;
        int[] marked = MARKED[slot];
        if (marked == null || marked.length != tints.length) {
            marked = new int[tints.length];
            MARKED[slot] = marked;
        }
        System.arraycopy(tints, 0, marked, 0, tints.length);
        OPACITY[slot] = current;
        return marked;
    }

    /** The opacity a draw with {@code tints} has to apply: one for any array not made by {@link #mark}. */
    public static float opacityOf(int[] tints) {
        for (int slot = 0; slot < SLOTS; slot++) {
            if (MARKED[slot] == tints) {
                return OPACITY[slot];
            }
        }
        return 1.0f;
    }

    /** The render type that blends: the cutout sheet cannot show a half-clear pixel. */
    public static RenderType blending(RenderType type) {
        return type == Sheets.cutoutBlockSheet() ? Sheets.translucentBlockItemSheet() : type;
    }
}
