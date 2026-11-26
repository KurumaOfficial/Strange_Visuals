package dev.kuruma.features.client;

import dev.kuruma.api.setting.MultiColor;
import java.awt.Color;

/**
 * The colour arithmetic of the theme: the reference's palettes and how its client colours cycle.
 */
final class ThemeColors {
    private static final int PRESET_PERIOD_MS = 6000;
    private static final int[] ASTOLFO = {0xFFFF79C6, 0xFFAA46FF, 0xFF50B5FF};

    private ThemeColors() {
    }

    /**
     * The accent at {@code millis} for the first {@code count} client colours.
     *
     * <p>One colour is constant. Two swing back and forth: a phase that advances {@code speed / 8}
     * per millisecond, folded at 180. Three or four run in a loop, one colour to the next every 360
     * units of a phase that advances {@code speed / 10} per millisecond; a step of the offset is
     * 100 units there.
     */
    static int fade(MultiColor colors, int count, float speed, long millis, int offset) {
        if (count <= 1) {
            return colors.first();
        }
        if (count == 2) {
            int angle = (int) ((millis / (8.0 / speed) + offset) % 360);
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return mix(colors.first(), colors.second(), angle / 180.0f);
        }
        float progress = (float) ((millis / (10.0 / speed) + offset * 100) % (count * 360L)) / 360.0f;
        int from = (int) Math.floor(progress) % count;
        int to = (from + 1) % count;
        return mix(colors.get(from), colors.get(to), progress - (float) Math.floor(progress));
    }

    static int astolfo(long millis, int offset) {
        float segment = presetPhase(millis, offset) * ASTOLFO.length;
        int from = (int) segment;
        return mix(ASTOLFO[from], ASTOLFO[(from + 1) % ASTOLFO.length], segment - from);
    }

    static int rainbow(long millis, int offset) {
        return Color.HSBtoRGB(presetPhase(millis, offset), 1.0f, 1.0f);
    }

    /** The position of a preset in its six-second cycle, with offsets measured in degrees. */
    private static float presetPhase(long millis, int offset) {
        double turns = Math.floorMod(millis, PRESET_PERIOD_MS) / (double) PRESET_PERIOD_MS
            + Math.floorMod(offset, 360) / 360.0;
        return (float) (turns - Math.floor(turns));
    }

    /** Blend from {@code from} to {@code to}, rounding each channel down. */
    static int mix(int from, int to, float progress) {
        float t = Math.clamp(progress, 0.0f, 1.0f);
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= (a + (int) Math.floor(t * (b - a))) << shift;
        }
        return result;
    }

    /** Whether a background colour is dark: the mean of its channels is under half. */
    static boolean dark(int argb) {
        return ((argb >> 16 & 0xFF) + (argb >> 8 & 0xFF) + (argb & 0xFF)) / 3 < 128;
    }
}
