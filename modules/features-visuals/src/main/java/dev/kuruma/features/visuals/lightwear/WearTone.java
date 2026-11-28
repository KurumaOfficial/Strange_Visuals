package dev.kuruma.features.visuals.lightwear;

/**
 * Colour arithmetic of the worn light (ADR-0191): colours are {@code 0xRRGGBB}, alphas are added
 * only when a vertex is written. Pure functions, safe on any thread.
 */
public final class WearTone {

    private static final float FULL_TURN = 360.0f;

    private WearTone() {}

    /** The colour with an alpha of {@code opacity} (0…1, clamped, rounded to the nearest step of 255). */
    public static int withAlpha(int rgb, float opacity) {
        int step = Math.round(opacity * 255.0f);
        if (step < 0) {
            step = 0;
        } else if (step > 255) {
            step = 255;
        }
        return step << 24 | rgb & 0xFFFFFF;
    }

    /** Each channel moved from {@code a} toward {@code b} by {@code t} (clamped to 0…1), rounded. */
    public static int toward(int a, int b, float t) {
        float k = t < 0.0f ? 0.0f : Math.min(t, 1.0f);
        int red = channel(a >> 16 & 0xFF, b >> 16 & 0xFF, k);
        int green = channel(a >> 8 & 0xFF, b >> 8 & 0xFF, k);
        int blue = channel(a & 0xFF, b & 0xFF, k);
        return red << 16 | green << 8 | blue;
    }

    private static int channel(int from, int to, float k) {
        return Math.round(from + (to - from) * k);
    }

    /** Toward white by {@code amount}. */
    public static int paler(int rgb, float amount) {
        return toward(rgb, 0xFFFFFF, amount);
    }

    /** Toward black by {@code amount}. */
    public static int darker(int rgb, float amount) {
        return toward(rgb, 0x000000, amount);
    }

    /**
     * The hue turned by {@code degrees} on the HSV wheel, saturation and value kept. The six sectors
     * of the wheel are read from {@link #SECTOR_CHANNELS}: which channel holds the value, which the
     * rising or falling edge and which the floor.
     */
    public static int turnHue(int rgb, float degrees) {
        int top = 0;
        for (int channel = 1; channel < 3; channel++) {
            if (level(rgb, channel) > level(rgb, top)) {
                top = channel;
            }
        }
        float value = level(rgb, top);
        float floor = Math.min(level(rgb, 0), Math.min(level(rgb, 1), level(rgb, 2)));
        float spread = value - floor;
        float hue = 0.0f;
        if (spread > 0.00001f) {
            // The sixth of the wheel past the top channel's primary, measured by the other two.
            float lean = level(rgb, (top + 1) % 3) - level(rgb, (top + 2) % 3);
            hue = (lean / spread + 2.0f * top) / 6.0f;
        }
        hue = (unit(hue) + degrees / FULL_TURN) % 1.0f;
        if (hue < 0.0f) {
            hue += 1.0f;
        }
        return wheel(hue, value <= 0.0f ? 0.0f : spread / value, value);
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

    /**
     * A repeatable value in 0…1 for an integer seed: a golden-ratio multiply followed by two rounds
     * of the MurmurHash3 finaliser, keeping 16 of the middle bits.
     */
    public static float scatter(int seed) {
        int h = seed * 0x9E3779B1;
        h = h ^ h >>> 15;
        h = h * 0x85EBCA6B;
        h = h ^ h >>> 13;
        return (h >>> 8 & 0xFFFF) / 65535.0f;
    }

    /** The cubic Hermite step between two edges. */
    public static float ease(float from, float to, float x) {
        float t = Math.clamp((x - from) / (to - from), 0.0f, 1.0f);
        return t * t * (3.0f - 2.0f * t);
    }
}
