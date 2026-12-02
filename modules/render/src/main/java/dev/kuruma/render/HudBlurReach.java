package dev.kuruma.render;

/**
 * The geometry of the HUD blur cascade (ADR-0382): where each of its seven passes has to write so that the
 * boxes of the cards see what a cascade over the whole screen would give them, and nothing more is computed.
 *
 * <p>The cascade is the dual-Kawase one: four levels of half, a quarter, an eighth and a sixteenth of the
 * screen. Four downward passes make them in turn (the first reads the screen), then three upward passes
 * rebuild the three above the last, the result left in the first. A pass's pixel reads its input within
 * a few texels of its own place, so a card's box needs the first level over the box itself, the second over the
 * box and a little more, and so on out to the screen's pixels under the farthest tap. The margins here are worst
 * cases of that chain, counted in pixels of the screen; a pass writes only inside the boxes widened by its margin
 * (a scissor each), so the cost follows the area of the cards and not the screen's. Pure arithmetic, no GPU.
 */
final class HudBlurReach {

    /** Levels below the screen: the cascade's textures. */
    static final int LEVELS = 4;
    /** Four downward passes and three upward ones. */
    static final int PASSES = 2 * LEVELS - 1;

    /** The tap offset of a 1080-pixel-high screen; the radius in pixels stays the same at other sizes (see {@link #offsetFor}). */
    static final float BASE_OFFSET = 0.75f;

    private HudBlurReach() {
    }

    /** The level pass {@code pass} writes, 1 (half the screen) to {@link #LEVELS}. */
    static int levelOf(int pass) {
        return pass < LEVELS ? pass + 1 : PASSES - pass;
    }

    /**
     * The offset of the taps, in input texels. With the base offset the cascade spreads like a Gaussian of
     * sigma about 11 pixels on a screen 1080 high (the reference's radius 32 read as three sigma); the offset follows
     * the height so the spread in pixels stays that at other sizes.
     */
    static float offsetFor(int screenHeight) {
        return Math.clamp(BASE_OFFSET * 1080.0f / Math.max(screenHeight, 1), 0.3f, 1.5f);
    }

    /**
     * How far past the card's box, in screen pixels, a pass's output has to be right. A level's texel is
     * {@code 2^level} pixels at most (the sizes round up), a bilinear read reaches one texel further than
     * its tap and one more is kept against rounding of the scissor.
     *
     * @param margins receives {@link #PASSES} values, by pass
     */
    static void margins(float offset, float[] margins) {
        float up = offset + 2;
        float down = 0.5f * offset + 2;
        margins[6] = 2 * texel(1);
        margins[5] = margins[6] + up * texel(2);
        margins[4] = margins[5] + up * texel(3);
        margins[3] = margins[4] + up * texel(4);
        margins[2] = margins[3] + down * texel(3);
        margins[1] = margins[2] + down * texel(2);
        margins[0] = margins[1] + down * texel(1);
    }

    private static float texel(int level) {
        return 1 << level;
    }

    /** The size of a level of a screen: halved and rounded up, level by level. */
    static int levelSize(int screen, int level) {
        int size = screen;
        for (int i = 0; i < level; i++) {
            size = Math.max((size + 1) / 2, 1);
        }
        return size;
    }

    /**
     * The scissor of one pass for one card, in the pass's own texels from the bottom left corner.
     *
     * @param box left, bottom, right, top of the card in screen pixels from the bottom left corner
     * @param out receives x, y, width and height
     * @return whether anything is left to draw
     */
    static boolean scissor(float[] box, int offset, float margin, int levelWidth, int levelHeight, int screenWidth,
                           int screenHeight, int[] out) {
        int x0 = Math.max(0, (int) Math.floor((box[offset] - margin) * levelWidth / screenWidth));
        int y0 = Math.max(0, (int) Math.floor((box[offset + 1] - margin) * levelHeight / screenHeight));
        int x1 = Math.min(levelWidth, (int) Math.ceil((box[offset + 2] + margin) * levelWidth / screenWidth));
        int y1 = Math.min(levelHeight, (int) Math.ceil((box[offset + 3] + margin) * levelHeight / screenHeight));
        if (x1 <= x0 || y1 <= y0) {
            return false;
        }
        out[0] = x0;
        out[1] = y0;
        out[2] = x1 - x0;
        out[3] = y1 - y0;
        return true;
    }
}
