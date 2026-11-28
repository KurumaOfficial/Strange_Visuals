package dev.kuruma.menu.screens.style6;

import dev.kuruma.menu.screens.MovingBackground;

/**
 * How style 6 shows a background frame (ADR-0171): a box blur of radius 2 across and then down,
 * each output the truncated mean of the pixels of the window that lie inside the picture, alpha
 * included; then every colour taken 80 % of the way to its luma, {@code (77 r + 150 g + 29 b) >> 8},
 * in whole numbers. Frames up to 640 pixels wide are not scaled, and every background of the style
 * is narrower.
 */
final class Style6Look implements MovingBackground.Look {

    static final int RADIUS = 2;
    static final int GREY_PERCENT = 80;

    private int[] across = new int[0];

    @Override
    public void apply(int[] canvas, int[] out, int width, int height) {
        int pixels = width * height;
        if (across.length < pixels) {
            across = new int[pixels];
        }
        blur(canvas, across, width, height, true);
        blur(across, out, width, height, false);
        for (int i = 0; i < pixels; i++) {
            out[i] = grey(out[i]);
        }
    }

    /** One pass of the box blur, along rows or along columns. */
    static void blur(int[] from, int[] to, int width, int height, boolean rows) {
        int lines = rows ? height : width;
        int length = rows ? width : height;
        int step = rows ? 1 : width;
        for (int line = 0; line < lines; line++) {
            int base = rows ? line * width : line;
            int a = 0;
            int r = 0;
            int g = 0;
            int b = 0;
            int count = 0;
            for (int i = 0; i <= RADIUS && i < length; i++) {
                int pixel = from[base + i * step];
                a += pixel >>> 24;
                r += pixel >> 16 & 0xFF;
                g += pixel >> 8 & 0xFF;
                b += pixel & 0xFF;
                count++;
            }
            for (int i = 0; i < length; i++) {
                to[base + i * step] = a / count << 24 | r / count << 16 | g / count << 8 | b / count;
                int enter = i + RADIUS + 1;
                if (enter < length) {
                    int pixel = from[base + enter * step];
                    a += pixel >>> 24;
                    r += pixel >> 16 & 0xFF;
                    g += pixel >> 8 & 0xFF;
                    b += pixel & 0xFF;
                    count++;
                }
                int leave = i - RADIUS;
                if (leave >= 0) {
                    int pixel = from[base + leave * step];
                    a -= pixel >>> 24;
                    r -= pixel >> 16 & 0xFF;
                    g -= pixel >> 8 & 0xFF;
                    b -= pixel & 0xFF;
                    count--;
                }
            }
        }
    }

    /** {@code argb} with its colour taken 80 % of the way to its luma. */
    static int grey(int argb) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        int luma = r * 77 + g * 150 + b * 29 >> 8;
        r += (luma - r) * GREY_PERCENT / 100;
        g += (luma - g) * GREY_PERCENT / 100;
        b += (luma - b) * GREY_PERCENT / 100;
        return argb & 0xFF000000 | r << 16 | g << 8 | b;
    }
}
