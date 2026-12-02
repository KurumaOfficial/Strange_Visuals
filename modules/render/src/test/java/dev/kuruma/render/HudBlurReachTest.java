package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * The cascade of {@link HudBlur} drawn on the CPU, whole and cut to boxes by {@link HudBlurReach}: inside the
 * boxes the two must be the same, and where the cut cascade never wrote there is NaN, so a margin that is too small
 * shows as a failure and not as a slightly different blur.
 */
class HudBlurReachTest {

    /** A one-channel texture; bilinear, clamped at the edge, as the cascade's samplers are. */
    private record Tex(int width, int height, float[] data) {

        Tex(int width, int height) {
            this(width, height, new float[width * height]);
        }

        float texel(int x, int y) {
            return data[Math.clamp(y, 0, height - 1) * width + Math.clamp(x, 0, width - 1)];
        }

        float sample(float u, float v) {
            float fx = u * width - 0.5f;
            float fy = v * height - 0.5f;
            int x = (int) Math.floor(fx);
            int y = (int) Math.floor(fy);
            float tx = fx - x;
            float ty = fy - y;
            return (texel(x, y) * (1 - tx) + texel(x + 1, y) * tx) * (1 - ty)
                + (texel(x, y + 1) * (1 - tx) + texel(x + 1, y + 1) * tx) * ty;
        }
    }

    private static Tex noise(int w, int h, long seed) {
        Tex tex = new Tex(w, h);
        Random random = new Random(seed);
        for (int i = 0; i < tex.data.length; i++) {
            tex.data[i] = random.nextFloat();
        }
        return tex;
    }

    /** One pass over {@code input} into {@code output} inside the scissor (x, y, width, height). */
    private static void pass(boolean down, float offset, Tex input, Tex output, int[] box) {
        float hx = 0.5f / input.width;
        float hy = 0.5f / input.height;
        for (int y = box[1]; y < box[1] + box[3]; y++) {
            for (int x = box[0]; x < box[0] + box[2]; x++) {
                float u = (x + 0.5f) / output.width;
                float v = (y + 0.5f) / output.height;
                float sum;
                if (down) {
                    sum = input.sample(u, v) * 4 + input.sample(u - hx * offset, v - hy * offset)
                        + input.sample(u + hx * offset, v + hy * offset) + input.sample(u + hx * offset, v - hy * offset)
                        + input.sample(u - hx * offset, v + hy * offset);
                    sum /= 8;
                } else {
                    sum = input.sample(u - 2 * hx * offset, v) + input.sample(u - hx * offset, v + hy * offset) * 2
                        + input.sample(u, v + 2 * hy * offset) + input.sample(u + hx * offset, v + hy * offset) * 2
                        + input.sample(u + 2 * hx * offset, v) + input.sample(u + hx * offset, v - hy * offset) * 2
                        + input.sample(u, v - 2 * hy * offset) + input.sample(u - hx * offset, v - hy * offset) * 2;
                    sum /= 12;
                }
                output.data[y * output.width + x] = sum;
            }
        }
    }

    /** The cascade over {@code scene}; {@code boxes} null for the whole screen. Returns the first level. */
    private static Tex cascade(Tex scene, float[] boxes, int count) {
        int w = scene.width;
        int h = scene.height;
        Tex[] levels = new Tex[HudBlurReach.LEVELS];
        for (int i = 0; i < levels.length; i++) {
            levels[i] = new Tex(HudBlurReach.levelSize(w, i + 1), HudBlurReach.levelSize(h, i + 1));
            Arrays.fill(levels[i].data, Float.NaN);
        }
        float offset = HudBlurReach.offsetFor(h);
        float[] margins = new float[HudBlurReach.PASSES];
        HudBlurReach.margins(offset, margins);
        int[] scissor = new int[4];
        for (int p = 0; p < HudBlurReach.PASSES; p++) {
            int level = HudBlurReach.levelOf(p);
            Tex output = levels[level - 1];
            Tex input = p == 0 ? scene : p < HudBlurReach.LEVELS ? levels[p - 1] : levels[level];
            if (boxes == null) {
                pass(p < HudBlurReach.LEVELS, offset, input, output, new int[] {0, 0, output.width, output.height});
                continue;
            }
            for (int b = 0; b < count; b++) {
                if (HudBlurReach.scissor(boxes, b * 4, margins[p], output.width, output.height, w, h, scissor)) {
                    pass(p < HudBlurReach.LEVELS, offset, input, output, scissor);
                }
            }
        }
        return levels[0];
    }

    /** What the card's shader sees: the first level sampled at the pixel's place. */
    private static float seen(Tex first, int screenW, int screenH, int x, int y) {
        return first.sample((x + 0.5f) / screenW, (y + 0.5f) / screenH);
    }

    private static void check(int w, int h, float[] boxes, int count) {
        Tex scene = noise(w, h, 7L * w + h);
        Tex whole = cascade(scene, null, 0);
        Tex cut = cascade(scene, boxes, count);
        int checked = 0;
        for (int b = 0; b < count; b++) {
            int x0 = (int) Math.floor(boxes[b * 4]);
            int y0 = (int) Math.floor(boxes[b * 4 + 1]);
            int x1 = (int) Math.ceil(boxes[b * 4 + 2]);
            int y1 = (int) Math.ceil(boxes[b * 4 + 3]);
            for (int y = Math.max(y0, 0); y < Math.min(y1, h); y++) {
                for (int x = Math.max(x0, 0); x < Math.min(x1, w); x++) {
                    float expected = seen(whole, w, h, x, y);
                    float actual = seen(cut, w, h, x, y);
                    assertFalse(Float.isNaN(actual), "reads what was never written at " + x + ", " + y + " of " + w + "x" + h);
                    assertEquals(expected, actual, 1e-6f, "at " + x + ", " + y + " of " + w + "x" + h);
                    checked++;
                }
            }
        }
        assertTrue(checked > 0);
    }

    @Test
    void aBoxInTheMiddleSeesTheWholeScreensBlur() {
        check(320, 200, new float[] {100, 60, 190, 120}, 1);
    }

    @Test
    void boxesAtTheEdgesAndOnOddSizes() {
        check(321, 203, new float[] {0, 0, 70, 40, 250, 163, 321, 203, 3.5f, 150.25f, 120.75f, 203}, 3);
    }

    @Test
    void aBoxPastTheScreenIsCutByIt() {
        check(257, 131, new float[] {-30, -20, 40, 30, 200, 100, 300, 160}, 2);
    }

    @Test
    void aSmallScreenAndALargeOffsetTheOffsetFollowsTheHeight() {
        check(64, 48, new float[] {10, 8, 50, 40}, 1);
        assertEquals(0.75f, HudBlurReach.offsetFor(1080), 1e-6f);
        assertEquals(1.5f, HudBlurReach.offsetFor(360), 1e-6f);
        assertEquals(0.375f, HudBlurReach.offsetFor(2160), 1e-6f);
        assertEquals(0.3f, HudBlurReach.offsetFor(4320), 1e-6f);
    }

    @Test
    void theLevelsAreHalvedAndRoundedUp() {
        assertEquals(540, HudBlurReach.levelSize(1080, 1));
        assertEquals(68, HudBlurReach.levelSize(1080, 4));
        assertEquals(961, HudBlurReach.levelSize(1921, 1));
        assertEquals(1, HudBlurReach.levelSize(1, 4));
        int[] expected = {1, 2, 3, 4, 3, 2, 1};
        for (int p = 0; p < HudBlurReach.PASSES; p++) {
            assertEquals(expected[p], HudBlurReach.levelOf(p));
        }
    }

    @Test
    void theCutIsASmallPartOfTheScreenForSmallCards() {
        // At 1920x1080 a card 260x84 pixels wide: the work of all seven passes, in texels, against the whole screen's.
        float[] margins = new float[HudBlurReach.PASSES];
        HudBlurReach.margins(HudBlurReach.offsetFor(1080), margins);
        float[] box = {100, 100, 360, 184};
        int[] scissor = new int[4];
        long cut = 0;
        long whole = 0;
        for (int p = 0; p < HudBlurReach.PASSES; p++) {
            int level = HudBlurReach.levelOf(p);
            int lw = HudBlurReach.levelSize(1920, level);
            int lh = HudBlurReach.levelSize(1080, level);
            assertTrue(HudBlurReach.scissor(box, 0, margins[p], lw, lh, 1920, 1080, scissor));
            cut += (long) scissor[2] * scissor[3];
            whole += (long) lw * lh;
        }
        assertTrue(cut * 5 < whole, "cut " + cut + " of " + whole);
    }
}
