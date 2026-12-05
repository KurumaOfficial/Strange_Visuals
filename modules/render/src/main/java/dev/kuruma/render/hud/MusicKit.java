package dev.kuruma.render.hud;

import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;

/**
 * What the layouts' music players share (ADR-0466): the dancing level bars and the transport signs. The media
 * controls report no audio levels, so a bar's height is a sum of three slow waves of the clock, offset per bar; a
 * paused track lays the bars low and still. Nothing here keeps state or allocates.
 */
public final class MusicKit {

    private MusicKit() {
    }

    /** A bar's height while playing, 0.18..1, from the clock alone. */
    public static float energy(long nowNanos, int bar) {
        double seconds = nowNanos / 1.0e9;
        double a = Math.sin(seconds * 5.7 + bar * 1.1);
        double b = Math.sin(seconds * 8.9 + bar * 1.9 + 1.1);
        double c = Math.sin(seconds * 13.1 + bar * 2.3 + 2.4);
        double sum = Math.abs(a * 0.55 + b * 0.3 + c * 0.15);
        return (float) Math.min(1, 0.18 + sum * 0.82);
    }

    /** A paused bar's height: low, rising a little bar by bar. */
    public static float rest(int bar) {
        return 0.18f + bar * 0.03f;
    }

    /**
     * {@code count} rounded bars {@code width} wide, {@code step} apart, from {@code x}; their heights run between
     * {@code low} and {@code high}. When {@code centred} they grow both ways from {@code y}, otherwise up from it.
     * {@code track}, when not 0, is drawn first at full height behind each bar.
     */
    public static void bars(GuiGraphics graphics, float x, float y, int count, float width, float step, float low,
                            float high, boolean playing, boolean centred, int color, int track) {
        long now = System.nanoTime();
        for (int bar = 0; bar < count; bar++) {
            float level = playing ? energy(now, bar) : rest(bar);
            float height = low + (high - low) * level;
            float left = x + bar * step;
            if (track >>> 24 != 0) {
                Draw.roundRect(graphics, left, centred ? y - high / 2 : y - high, width, high, width / 2, track);
            }
            Draw.roundRect(graphics, left, centred ? y - height / 2 : y - height, width, height, width / 2, color);
        }
    }

    /** The width {@link #note} takes at {@code height}. */
    public static float noteWidth(float height) {
        return height * 0.62f;
    }

    /**
     * A note sign {@code height} high with its top at {@code y}: an oval head at the bottom left, a stem up its right
     * side and a flag off the top - drawn, because not every face of the mod has the glyph.
     */
    public static void note(GuiGraphics graphics, float x, float y, float height, int color) {
        float headW = height * 0.46f;
        float headH = height * 0.34f;
        float stem = Math.max(1, height * 0.12f);
        float stemX = x + headW - stem;
        Draw.roundRect(graphics, x, y + height - headH, headW, headH, headH / 2, color);
        Draw.rect(graphics, stemX, y, stem, height - headH / 2, color);
        Draw.roundRect(graphics, stemX, y, noteWidth(height) - headW + stem, height * 0.2f, stem / 2, color);
    }

    /** The width {@link #transport} takes for signs of {@code size} spaced {@code gap}. */
    public static float transportWidth(float size, float gap) {
        return size * 3 + gap * 2;
    }

    /**
     * Previous, play or pause, and next, each {@code size} across, {@code gap} apart, from {@code x}, centred on
     * {@code centreY}.
     */
    public static void transport(GuiGraphics graphics, float x, float centreY, float size, float gap, boolean playing,
                                 int color) {
        skip(graphics, x, centreY, size, true, color);
        float middle = x + size + gap;
        if (playing) {
            float bar = Math.max(1, size * 0.28f);
            Draw.roundRect(graphics, middle + size * 0.16f, centreY - size / 2, bar, size, bar / 3, color);
            Draw.roundRect(graphics, middle + size * 0.84f - bar, centreY - size / 2, bar, size, bar / 3, color);
        } else {
            triangle(graphics, middle + size * 0.12f, centreY, size * 0.82f, size, false, color);
        }
        skip(graphics, middle + size + gap, centreY, size, false, color);
    }

    private static void skip(GuiGraphics graphics, float x, float centreY, float size, boolean back, int color) {
        float bar = Math.max(1, size * 0.18f);
        float tri = size - bar - size * 0.06f;
        if (back) {
            Draw.rect(graphics, x, centreY - size / 2, bar, size, color);
            triangle(graphics, x + size - tri, centreY, tri, size, true, color);
        } else {
            triangle(graphics, x, centreY, tri, size, false, color);
            Draw.rect(graphics, x + size - bar, centreY - size / 2, bar, size, color);
        }
    }

    /**
     * A triangle {@code width} wide and {@code height} high from {@code x}, its point to the right (or the left when
     * {@code left}), built of thin columns so it needs no extra pipeline.
     */
    public static void triangle(GuiGraphics graphics, float x, float centreY, float width, float height, boolean left,
                                int color) {
        int columns = Math.max(3, Math.round(width * 2));
        float column = width / columns;
        for (int i = 0; i < columns; i++) {
            float t = (i + 0.5f) / columns;
            float half = height / 2 * (left ? t : 1 - t);
            Draw.rect(graphics, x + i * column, centreY - half, column + 0.05f, half * 2, color);
        }
    }
}
