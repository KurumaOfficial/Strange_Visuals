package dev.kuruma.features.visuals.halo;

/**
 * Where the sprites of the sprite halo are: an outer ring of glowing points that turn over the head and
 * breathe, and a smaller, fainter ring inside it turning the other way (ADR-0426). Pure arithmetic: the
 * answer for one sprite is written into a caller's array, so a frame allocates nothing.
 */
public final class HaloSprites {

    /** Where a sprite's numbers are in the output array. */
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    public static final int SIZE = 3;
    /** Opacity from 0 to 1, before the setting's own opacity. */
    public static final int ALPHA = 4;
    /** The point of the colour cycle the sprite is at. */
    public static final int PHASE = 5;
    public static final int LENGTH = 6;

    private static final double TAU = Math.PI * 2.0;

    private HaloSprites() {
    }

    /** The number of sprites of the inner ring for {@code count} on the outer one. */
    public static int innerCount(int count) {
        return Math.max(4, count / 2);
    }

    /**
     * One sprite, relative to the point above the head. {@code orbit} is the ring's turn in radians (time times
     * speed); {@code radius} and {@code size} are the settings. The outer ring turns forward and the inner one
     * back at 0.78 of the pace; the inner is 62 % as wide, 64 % as big and 44 % as bright.
     */
    public static void place(boolean inner, int index, int count, double orbit, float radius, float size, double[] out) {
        double bob = Math.sin(orbit * 1.8) * 0.018;
        if (!inner) {
            double phase = TAU / count * index + orbit;
            double pulse = 0.85 + 0.15 * Math.sin(orbit * 2.6 + index * 0.62);
            double ring = radius + Math.sin(orbit + index * 0.35) * 0.03;
            out[X] = Math.cos(phase) * ring;
            out[Z] = Math.sin(phase) * ring;
            out[Y] = bob + Math.sin(phase * 2.0 + orbit * 1.2) * 0.016;
            out[SIZE] = size * (0.82 + 0.18 * pulse);
            out[ALPHA] = pulse;
            out[PHASE] = orbit + index * 0.08;
        } else {
            double phase = TAU / count * index - orbit * 0.78;
            double pulse = 0.85 + 0.15 * Math.sin(orbit * 2.6 + index * 0.62);
            double ring = radius * 0.62;
            out[X] = Math.cos(phase) * ring;
            out[Z] = Math.sin(phase) * ring;
            out[Y] = 0.065 + bob * 0.6 + Math.sin(phase * 1.8 - orbit) * 0.012;
            out[SIZE] = size * 0.64;
            out[ALPHA] = 0.44;
            out[PHASE] = orbit * 0.7 + index * 0.11 + 4.0;
        }
    }
}
