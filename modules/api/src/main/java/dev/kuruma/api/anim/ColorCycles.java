package dev.kuruma.api.anim;

/**
 * The reference's ways of moving through a set of custom colours over time, shared by every
 * feature and style that offers them. Colours are ARGB; times are wall-clock milliseconds.
 */
public final class ColorCycles {

    private ColorCycles() {
    }

    /** Channel by channel from {@code from} to {@code to}, as the reference blends (rounding down). */
    public static int mix(int from, int to, float progress) {
        float t = Math.clamp(progress, 0.0f, 1.0f);
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= (a + (int) Math.floor(t * (b - a))) << shift;
        }
        return result;
    }

    /** The whole shape in one colour flowing: two swing back and forth, more cycle through in turn. */
    public static int wave(int[] colors, long now) {
        if (colors.length == 1) {
            return colors[0];
        }
        if (colors.length == 2) {
            return mix(colors[0], colors[1], pingPong((int) (now / 8 % 360)));
        }
        float progress = (float) (now / 10 % (colors.length * 360L)) / 360f;
        int first = (int) Math.floor(progress) % colors.length;
        return mix(colors[first], colors[(first + 1) % colors.length], progress - (float) Math.floor(progress));
    }

    /**
     * One corner's colour when the colours run round a shape's corners: the corner {@code offset}
     * degrees on; two swing back and forth, more go round in turn.
     */
    public static int around(int[] colors, int offset, long now) {
        if (colors.length == 1) {
            return colors[0];
        }
        int angle = (int) ((now / 8 + offset) % 360);
        if (colors.length == 2) {
            return mix(colors[0], colors[1], pingPong(angle));
        }
        float at = angle / 360.0f * colors.length;
        int first = (int) at % colors.length;
        return mix(colors[first], colors[(first + 1) % colors.length], at - (int) at);
    }

    /** {@code argb} with its alpha scaled by {@code alpha} (0..1), rounded as the reference does. */
    public static int fade(int argb, float alpha) {
        return argb & 0x00FFFFFF | Math.round((argb >>> 24) * alpha) << 24;
    }

    private static float pingPong(int angle) {
        return (angle >= 180 ? 360 - angle : angle) / 180f;
    }
}
