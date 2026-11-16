package dev.kuruma.features.client;

/**
 * The colour arithmetic of the theme: the reference's palettes and how its client colours cycle.
 */
final class ThemeColors {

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
    static int fade(int[] colors, int count, float speed, long millis, int offset) {
        if (count <= 1) {
            return colors[0];
        }
        if (count == 2) {
            int angle = (int) ((millis / (8.0 / speed) + offset) % 360);
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return mix(colors[0], colors[1], angle / 180.0f);
        }
        float progress = (float) ((millis / (10.0 / speed) + offset * 100) % (count * 360L)) / 360.0f;
        int from = (int) Math.floor(progress) % count;
        int to = (from + 1) % count;
        return mix(colors[from], colors[to], progress - (float) Math.floor(progress));
    }

    /** Blend from {@code from} to {@code to}, each channel truncated towards {@code from}. */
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
