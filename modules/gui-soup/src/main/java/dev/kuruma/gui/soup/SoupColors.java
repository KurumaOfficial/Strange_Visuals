package dev.kuruma.gui.soup;

/**
 * The reference's dark palette and the colour arithmetic its menu is drawn with.
 *
 * <p>The arithmetic matches the reference exactly, because the visible colours depend on it:
 * alpha is multiplied in {@code float} and rounded half up, brightness divides each channel, and
 * a blend between two colours truncates every channel towards the first one.
 */
final class SoupColors {

    static final int MAIN_GUI = 0xFF1A1A20;
    static final int GUI_RECT = 0xFF1E1E24;
    static final int GUI_RECT_2 = 0xFF22222A;
    static final int RECT_DARKER = 0xFF181820;
    static final int TEXT = 0xFFD4D4D8;
    static final int DESCRIPTION = 0xFF878894;
    static final int OUTLINE = 0xFF3A3A42;
    /** Colour of a key name on a bind tag. */
    static final int BIND_TEXT = 0xFF878894;
    /** The empty part of a slider track. */
    static final int TRACK = 0x2D2E414D;

    private SoupColors() {
    }

    /** {@code color} with its alpha multiplied by {@code factor}. */
    static int alpha(int color, float factor) {
        int alpha = Math.round((color >>> 24) * factor);
        return Math.clamp(alpha, 0, 255) << 24 | color & 0xFFFFFF;
    }

    /** {@code color} with its alpha scaled by {@code opacity} out of 255, truncating. */
    static int opacity(int color, int opacity) {
        return ((color >>> 24) * opacity / 255) << 24 | color & 0xFFFFFF;
    }

    static int guiRect(float alpha) {
        return alpha(GUI_RECT, alpha);
    }

    static int guiRect2(float alpha) {
        return alpha(GUI_RECT_2, alpha);
    }

    static int text(float alpha) {
        return alpha(TEXT, alpha);
    }

    static int outline(float alpha) {
        return alpha(OUTLINE, alpha);
    }

    /** The outline with its alpha scaled and every channel divided by {@code brightness}. */
    static int outline(float alpha, float brightness) {
        int color = alpha(OUTLINE, alpha);
        int r = Math.min(255, Math.round((color >> 16 & 0xFF) / brightness));
        int g = Math.min(255, Math.round((color >> 8 & 0xFF) / brightness));
        int b = Math.min(255, Math.round((color & 0xFF) / brightness));
        return color & 0xFF000000 | r << 16 | g << 8 | b;
    }

    /** Blend from {@code from} to {@code to}; {@code progress} is clamped to 0..1. */
    static int mix(int from, int to, float progress) {
        float t = Math.clamp(progress, 0.0f, 1.0f);
        return channel(from >>> 24, to >>> 24, t) << 24
            | channel(from >> 16 & 0xFF, to >> 16 & 0xFF, t) << 16
            | channel(from >> 8 & 0xFF, to >> 8 & 0xFF, t) << 8
            | channel(from & 0xFF, to & 0xFF, t);
    }

    /** The colour 30 % darker, alpha kept. */
    static int darker(int color) {
        int r = (int) ((color >> 16 & 0xFF) * 0.7);
        int g = (int) ((color >> 8 & 0xFF) * 0.7);
        int b = (int) ((color & 0xFF) * 0.7);
        return color & 0xFF000000 | r << 16 | g << 8 | b;
    }

    private static int channel(int from, int to, float t) {
        return from + (int) Math.floor(t * (to - from));
    }
}
