package dev.kuruma.render;

/** ARGB colour arithmetic for styles. */
public final class Argb {

    private Argb() {
    }

    /** {@code color} with its alpha multiplied by {@code factor}, clamped to [0, 1]. */
    public static int fade(int color, float factor) {
        float clamped = Math.max(0.0f, Math.min(1.0f, factor));
        int alpha = Math.round((color >>> 24) * clamped);
        return alpha << 24 | color & 0x00FFFFFF;
    }

    /** Linear blend from {@code from} ({@code t = 0}) to {@code to} ({@code t = 1}) on every channel. */
    public static int mix(int from, int to, float t) {
        float clamped = Math.max(0.0f, Math.min(1.0f, t));
        int a = Math.round((from >>> 24) + ((to >>> 24) - (from >>> 24)) * clamped);
        int r = Math.round((from >> 16 & 0xFF) + ((to >> 16 & 0xFF) - (from >> 16 & 0xFF)) * clamped);
        int g = Math.round((from >> 8 & 0xFF) + ((to >> 8 & 0xFF) - (from >> 8 & 0xFF)) * clamped);
        int b = Math.round((from & 0xFF) + ((to & 0xFF) - (from & 0xFF)) * clamped);
        return a << 24 | r << 16 | g << 8 | b;
    }
}
