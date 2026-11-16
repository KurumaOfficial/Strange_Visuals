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
        return wave(colors, 0, now);
    }

    /** {@link #wave(int[], long)} running {@code offset} steps ahead, so many shapes do not flow in step. */
    public static int wave(int[] colors, int offset, long now) {
        if (colors.length == 1) {
            return colors[0];
        }
        if (colors.length == 2) {
            return mix(colors[0], colors[1], pingPong((int) ((now / 8 + offset) % 360)));
        }
        float progress = (float) ((now / 10 + offset) % (colors.length * 360L)) / 360f;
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

    /**
     * The reference's accent {@code fade}: the accent swinging between its lighter and darker shade
     * over 2.88 seconds, {@code offset} degrees along the swing.
     */
    public static int accentFade(int accent, int offset, long now) {
        return mix(brighter(accent), darker(accent), pingPong((int) ((now / 8 + offset) % 360)));
    }

    /** {@code java.awt.Color.brighter()}: divide by 0.7, lifting near-black channels to 3 first. */
    public static int brighter(int argb) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        int floor = 3;
        if (r == 0 && g == 0 && b == 0) {
            return argb & 0xFF000000 | floor << 16 | floor << 8 | floor;
        }
        r = r > 0 && r < floor ? floor : r;
        g = g > 0 && g < floor ? floor : g;
        b = b > 0 && b < floor ? floor : b;
        return argb & 0xFF000000 | Math.min((int) (r / 0.7), 255) << 16 | Math.min((int) (g / 0.7), 255) << 8
            | Math.min((int) (b / 0.7), 255);
    }

    /** {@code java.awt.Color.darker()}: times 0.7. */
    public static int darker(int argb) {
        return argb & 0xFF000000 | (int) ((argb >> 16 & 0xFF) * 0.7) << 16 | (int) ((argb >> 8 & 0xFF) * 0.7) << 8
            | (int) ((argb & 0xFF) * 0.7);
    }

    /** The reference's {@code gradientToRed}: towards pure red as {@code amount} goes to 1. */
    public static int towardsRed(int argb, float amount) {
        float t = Math.clamp(amount, 0, 1);
        int r = Math.round((argb >> 16 & 0xFF) + (255 - (argb >> 16 & 0xFF)) * t);
        int g = Math.round((argb >> 8 & 0xFF) * (1 - t));
        int b = Math.round((argb & 0xFF) * (1 - t));
        return argb & 0xFF000000 | r << 16 | g << 8 | b;
    }

    private static float pingPong(int angle) {
        return (angle >= 180 ? 360 - angle : angle) / 180f;
    }
}
