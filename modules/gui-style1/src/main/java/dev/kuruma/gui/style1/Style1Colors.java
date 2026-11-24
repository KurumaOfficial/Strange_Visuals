package dev.kuruma.gui.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.SurfaceLook;

/**
 * The reference's dark palette and the colour arithmetic its menu is drawn with.
 *
 * <p>The arithmetic matches the reference exactly, because the visible colours depend on it:
 * alpha is multiplied in {@code float} and rounded half up, brightness divides each channel, and
 * a blend between two colours truncates every channel towards the first one.
 */
final class Style1Colors {

    /** The reference's dark palette; in effect until the screen hands over the client's palette. */
    private static final Palette DARK = new Palette(0xFF1A1A20, 0xFF1E1E24, 0xFF22222A, 0xFF1C1C22, 0xFF181820,
        0xFFD4D4D8, 0xFF878894, 0xFF3A3A42, 0xFF4ADE80, true);
    private static Palette palette = DARK;
    private static SurfaceLook look = SurfaceLook.STYLE1;
    /** Colour of a key name on a bind tag. */
    static final int BIND_TEXT = 0xFF878894;
    /** The empty part of a slider track. */
    static final int TRACK = 0x2D2E414D;

    private Style1Colors() {
    }

    /** The palette of this frame; the menu sets it before it draws. */
    static void use(ClientTheme theme) {
        look = SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.STYLE1);
        palette = look.palette(theme.palette());
    }

    static SurfaceLook look() {
        return look;
    }

    static int mainGui() {
        return palette.mainGui();
    }

    static int text() {
        return palette.text();
    }

    static int description() {
        return palette.description();
    }

    static int outline() {
        return palette.outline();
    }

    static int rect(float alpha) {
        return alpha(palette.rect(), alpha);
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
        return alpha(palette.guiRect(), alpha);
    }

    static int guiRect2(float alpha) {
        return alpha(palette.guiRect2(), alpha);
    }

    static int text(float alpha) {
        return alpha(palette.text(), alpha);
    }

    static int outline(float alpha) {
        return alpha(palette.outline(), alpha);
    }

    /** The outline with its alpha scaled and every channel divided by {@code brightness}. */
    static int outline(float alpha, float brightness) {
        int color = alpha(palette.outline(), alpha);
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
