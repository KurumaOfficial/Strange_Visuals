package dev.kuruma.features.client.render;

/**
 * Soup-compatible palette animation helpers shared by the particle and circle features.
 *
 * <p>Soup repeats the same wave and vertex-gradient math in several modules. Keeping it here makes
 * the time bases, alpha multiplication and channel rounding identical everywhere.</p>
 */
public final class PaletteColor {
    private PaletteColor() {
    }

    /**
     * Returns the Soup wave color for a palette.
     *
     * @param colors palette array
     * @param count  active color count
     * @param nowMs  current time
     * @param alpha  output alpha multiplier
     * @param offset time offset in the wave cycle
     * @return ARGB color
     */
    public static int wave(int[] colors, int count, long nowMs, float alpha, int offset) {
        if (colors == null || count <= 0) {
            return multiplyAlpha(0xFFFFFFFF, alpha);
        }
        if (count == 1) {
            return multiplyAlpha(colors[0], alpha);
        }
        if (count == 2) {
            int angle = (int) ((nowMs / 8L + offset) % 360L);
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return multiplyAlpha(mix(colors[0], colors[1], angle / 180.0f), alpha);
        }
        float timeProgress = (float) ((nowMs / 10L + offset) % (count * 360L)) / 360.0f;
        int first = (int) Math.floor(timeProgress) % count;
        int second = (first + 1) % count;
        float progress = timeProgress - (float) Math.floor(timeProgress);
        return multiplyAlpha(mix(colors[first], colors[second], progress), alpha);
    }

    /**
     * Returns the Soup vertex-gradient color for a palette.
     *
     * @param colors      palette array
     * @param count       active color count
     * @param angleOffset vertex angle offset (0/90/180/270)
     * @param nowMs       current time
     * @param alpha       output alpha multiplier
     * @return ARGB color
     */
    public static int vertex(
        int[] colors,
        int count,
        int angleOffset,
        long nowMs,
        float alpha
    ) {
        if (colors == null || count <= 0) {
            return multiplyAlpha(0xFFFFFFFF, alpha);
        }
        if (count == 1) {
            return multiplyAlpha(colors[0], alpha);
        }
        int angle = (int) ((nowMs / 8L + angleOffset) % 360L);
        if (count == 2) {
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return multiplyAlpha(mix(colors[0], colors[1], angle / 180.0f), alpha);
        }
        float progress = angle / 360.0f;
        float colorIndex = progress * count;
        int first = (int) colorIndex % count;
        int second = (first + 1) % count;
        float local = colorIndex - (int) colorIndex;
        return multiplyAlpha(mix(colors[first], colors[second], local), alpha);
    }

    /**
     * Multiplies the existing alpha channel by a factor.
     *
     * @param color ARGB color
     * @param alpha multiplier in {@code [0, 1]}
     * @return color with the scaled alpha
     */
    public static int multiplyAlpha(int color, float alpha) {
        int outAlpha = Math.round(
            ((color >>> 24) & 0xFF) * Math.max(0.0f, Math.min(1.0f, alpha))
        );
        return (outAlpha << 24) | (color & 0x00FFFFFF);
    }

    /**
     * Interpolates two ARGB colors channel by channel.
     *
     * @param first    start color
     * @param second   end color
     * @param progress progress in {@code [0, 1]}
     * @return interpolated color
     */
    public static int mix(int first, int second, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int a = channel(first, second, clamped, 24);
        int r = channel(first, second, clamped, 16);
        int g = channel(first, second, clamped, 8);
        int b = channel(first, second, clamped, 0);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int channel(int first, int second, float progress, int shift) {
        int start = (first >>> shift) & 0xFF;
        int end = (second >>> shift) & 0xFF;
        // Soup's overCol resolves to MathHelper.lerp(float, int, int), which floors.
        return (int) Math.floor(start + (end - start) * progress);
    }
}
