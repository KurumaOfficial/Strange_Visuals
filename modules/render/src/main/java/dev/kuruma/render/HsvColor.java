package dev.kuruma.render;

/**
 * HSV arithmetic on {@code 0xRRGGBB} colours, rounded back to whole channel steps. Pure functions,
 * safe on any thread.
 */
public final class HsvColor {

    private static final float FULL_TURN = 360.0f;

    private HsvColor() {}

    /**
     * The hue turned by {@code degrees} on the HSV wheel, saturation and value kept. The six sectors
     * of the wheel are read from {@link #SECTOR_CHANNELS}: which channel holds the value, which the
     * rising or falling edge and which the floor.
     */
    public static int turnHue(int rgb, float degrees) {
        int top = topChannel(rgb);
        float value = level(rgb, top);
        float spread = value - Math.min(level(rgb, 0), Math.min(level(rgb, 1), level(rgb, 2)));
        float hue = (hueOf(rgb, top, spread) + degrees / FULL_TURN) % 1.0f;
        if (hue < 0.0f) {
            hue += 1.0f;
        }
        return wheel(hue, value <= 0.0f ? 0.0f : spread / value, value);
    }

    /** The first brightest channel: red before green before blue on a tie. */
    private static int topChannel(int rgb) {
        int top = 0;
        for (int channel = 1; channel < 3; channel++) {
            if (level(rgb, channel) > level(rgb, top)) {
                top = channel;
            }
        }
        return top;
    }

    /** The hue in 0…1: the sixth of the wheel past the top channel's primary, measured by the other two. */
    private static float hueOf(int rgb, int top, float spread) {
        if (spread <= 0.00001f) {
            return 0.0f;
        }
        float lean = level(rgb, (top + 1) % 3) - level(rgb, (top + 2) % 3);
        return unit((lean / spread + 2.0f * top) / 6.0f);
    }

    /**
     * Toward white by {@code amount} in HSV: saturation times (1 − amount), value moved that share
     * of the way to 1, hue kept.
     */
    public static int lighten(int rgb, float amount) {
        int top = topChannel(rgb);
        float value = level(rgb, top);
        float spread = value - Math.min(level(rgb, 0), Math.min(level(rgb, 1), level(rgb, 2)));
        float saturation = value <= 0.0f ? 0.0f : spread / value;
        return wheel(hueOf(rgb, top, spread), saturation * (1.0f - amount), Math.min(1.0f, value + (1.0f - value) * amount));
    }

    /**
     * The eighth style's glass tint of {@code rgb}: its hue, {@code saturationScale} of its
     * saturation, at full value.
     */
    public static int glassTint(int rgb, float saturationScale) {
        int top = topChannel(rgb);
        float value = level(rgb, top);
        float spread = value - Math.min(level(rgb, 0), Math.min(level(rgb, 1), level(rgb, 2)));
        float saturation = value <= 0.0f ? 0.0f : spread / value;
        return wheel(hueOf(rgb, top, spread), saturation * saturationScale, 1.0f);
    }

    /**
     * {@code rgb} with its value raised to {@code minimum} where lower, hue and saturation kept:
     * a colour that cannot go dark.
     */
    public static int atLeastValue(int rgb, float minimum) {
        int top = topChannel(rgb);
        float value = level(rgb, top);
        float spread = value - Math.min(level(rgb, 0), Math.min(level(rgb, 1), level(rgb, 2)));
        return wheel(hueOf(rgb, top, spread), value <= 0.0f ? 0.0f : spread / value, Math.max(minimum, value));
    }

    /**
     * A neighbour of {@code rgb} on the HSV wheel: the hue moved on by {@code turns} of the wheel,
     * saturation and value multiplied (neither goes past 1).
     */
    public static int neighbour(int rgb, float turns, float saturationScale, float valueScale) {
        int top = topChannel(rgb);
        float value = level(rgb, top);
        float spread = value - Math.min(level(rgb, 0), Math.min(level(rgb, 1), level(rgb, 2)));
        float saturation = value <= 0.0f ? 0.0f : spread / value;
        return wheel(hueOf(rgb, top, spread) + turns, Math.min(1.0f, saturation * saturationScale),
            Math.min(1.0f, value * valueScale));
    }

    private static float level(int rgb, int channel) {
        return (rgb >> 16 - 8 * channel & 0xFF) / 255.0f;
    }

    private static float unit(float value) {
        return (value % 1.0f + 1.0f) % 1.0f;
    }

    /** Per sector: the channel at full value, the channel on the moving edge, and whether that edge rises. */
    private static final int[][] SECTOR_CHANNELS = {{0, 1, 1}, {1, 0, 0}, {1, 2, 1}, {2, 1, 0}, {2, 0, 1}, {0, 2, 0}};

    private static int wheel(float hue, float saturation, float value) {
        float position = unit(hue) * 6.0f;
        float s = Math.clamp(saturation, 0.0f, 1.0f);
        float v = Math.clamp(value, 0.0f, 1.0f);
        int sector = (int) position;
        float within = position - sector;
        int[] order = SECTOR_CHANNELS[sector % 6];
        float edge = order[2] == 1 ? v * (1.0f - s * (1.0f - within)) : v * (1.0f - s * within);
        int packed = 0;
        for (int channel = 0; channel < 3; channel++) {
            float level = channel == order[0] ? v : channel == order[1] ? edge : v * (1.0f - s);
            packed |= Math.round(level * 255.0f) << 16 - 8 * channel;
        }
        return packed;
    }
}
