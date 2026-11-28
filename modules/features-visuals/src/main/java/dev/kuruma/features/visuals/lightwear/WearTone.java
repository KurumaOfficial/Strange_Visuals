package dev.kuruma.features.visuals.lightwear;

import dev.kuruma.render.HsvColor;

/**
 * Colour arithmetic of the worn light (ADR-0191): colours are {@code 0xRRGGBB}, alphas are added
 * only when a vertex is written. Pure functions, safe on any thread.
 */
public final class WearTone {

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

    /** The hue turned by {@code degrees} on the HSV wheel, saturation and value kept. */
    public static int turnHue(int rgb, float degrees) {
        return HsvColor.turnHue(rgb, degrees);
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
