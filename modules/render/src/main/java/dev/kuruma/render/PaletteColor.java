package dev.kuruma.render;

/**
 * Soup-compatible palette animation helpers shared by the HUD and world feature renderers.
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
        if (alpha >= 1.0f) {
            return color;
        }
        if (alpha <= 0.0f) {
            return color & 0x00FFFFFF;
        }
        int outAlpha = Math.round(((color >>> 24) & 0xFF) * alpha);
        return (outAlpha << 24) | (color & 0x00FFFFFF);
    }

    /**
     * Replaces the alpha channel using Soup's raw {@code (int) (alpha * 255)} cast.
     *
     * <p>Soup uses this truncating replacement for firefly trails, hat geometry and HUD particles,
     * while {@link #multiplyAlpha(int, float)} follows {@code ColorUtil.multAlpha}'s rounding.</p>
     *
     * @param color ARGB color
     * @param alpha alpha multiplier in {@code [0, 1]}
     * @return color with the replaced alpha
     */
    public static int withAlpha(int color, float alpha) {
        int value = (int) (Math.max(0.0f, Math.min(1.0f, alpha)) * 255.0f);
        return (value << 24) | (color & 0x00FFFFFF);
    }

    /**
     * Multiplies the existing alpha channel with Soup's raw {@code (int)} truncation.
     *
     * <p>Used where Soup keeps the original alpha and casts the scaled byte directly, such as the
     * end-crystal break fade. {@link #multiplyAlpha(int, float)} keeps the rounded {@code
     * ColorUtil.multAlpha} behaviour.</p>
     *
     * @param color ARGB color
     * @param alpha multiplier in {@code [0, 1]}
     * @return color with the scaled alpha
     */
    public static int multiplyAlphaTruncated(int color, float alpha) {
        int value = (int) (
            ((color >>> 24) & 0xFF) * Math.max(0.0f, Math.min(1.0f, alpha))
        );
        return (value << 24) | (color & 0x00FFFFFF);
    }

    /**
     * Returns Soup's animated brighter/darker accent shade.
     *
     * <p>Matches {@code ColorUtil.fade(8, index, brighter, darker)}: an 8 ms-per-step cycle folded
     * at 180 degrees, where {@code index} is the phase offset.</p>
     *
     * @param color primary color
     * @param index phase offset
     * @param nowMs current time
     * @return animated color
     */
    public static int fade(int color, int index, long nowMs) {
        return fade(brighten(color), darken(color), index, nowMs);
    }

    /**
     * Returns the animated shade for precomputed brighter/darker endpoints.
     *
     * <p>Callers that reuse one accent color for many vertices can compute
     * {@link #brighten(int)}/{@link #darken(int)} once per frame; this overload keeps the exact
     * same angle and channel interpolation as {@link #fade(int, int, long)}.</p>
     *
     * @param brighter brighter endpoint color
     * @param darker   darker endpoint color
     * @param index    phase offset
     * @param nowMs    current time
     * @return animated color
     */
    public static int fade(int brighter, int darker, int index, long nowMs) {
        int angle = (int) ((nowMs / 8L + index) % 360L);
        if (angle < 0) {
            angle += 360;
        }
        if (angle >= 180) {
            angle = 360 - angle;
        }
        return mix(brighter, darker, angle / 180.0f);
    }

    /**
     * Matches {@code java.awt.Color#brighter()}.
     *
     * @param color ARGB color
     * @return brighter color
     */
    public static int brighten(int color) {
        int r = (color >>> 16) & 0xFF;
        int g = (color >>> 8) & 0xFF;
        int b = color & 0xFF;
        if (r == 0 && g == 0 && b == 0) {
            return (color & 0xFF000000) | 0x00030303;
        }
        r = brightenChannel(r);
        g = brightenChannel(g);
        b = brightenChannel(b);
        return (color & 0xFF000000) | (r << 16) | (g << 8) | b;
    }

    private static int brightenChannel(int channel) {
        int value = channel;
        if (value > 0 && value < 3) {
            value = 3;
        }
        return Math.min(255, (int) (value / 0.7f));
    }

    /**
     * Matches {@code java.awt.Color#darker()}.
     *
     * @param color ARGB color
     * @return darker color
     */
    public static int darken(int color) {
        int r = (int) (((color >>> 16) & 0xFF) * 0.7f);
        int g = (int) (((color >>> 8) & 0xFF) * 0.7f);
        int b = (int) ((color & 0xFF) * 0.7f);
        return (color & 0xFF000000) | (r << 16) | (g << 8) | b;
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
        if (progress <= 0.0f) {
            return first;
        }
        if (progress >= 1.0f) {
            return second;
        }
        int a = channel(first, second, progress, 24);
        int r = channel(first, second, progress, 16);
        int g = channel(first, second, progress, 8);
        int b = channel(first, second, progress, 0);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int channel(int first, int second, float progress, int shift) {
        int start = (first >>> shift) & 0xFF;
        int end = (second >>> shift) & 0xFF;
        // Soup's overCol resolves to MathHelper.lerp(float, int, int), which floors.
        return (int) Math.floor(start + (end - start) * progress);
    }
}
