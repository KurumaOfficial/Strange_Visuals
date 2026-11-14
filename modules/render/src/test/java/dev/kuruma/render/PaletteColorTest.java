package dev.kuruma.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PaletteColorTest {
    private static final int[] TWO = {0xFFFF0000, 0xFF0000FF};
    private static final int[] THREE = {0xFFFF0000, 0xFF00FF00, 0xFF0000FF};

    @Test
    void waveFoldsAtHalfCycleWithSoupFlooring() {
        assertEquals(0xFFFF0000, PaletteColor.wave(TWO, 2, 0L, 1.0f, 0));
        assertEquals(0xFF7F007F, PaletteColor.wave(TWO, 2, 8L * 90L, 1.0f, 0));
        assertEquals(0xFF0000FF, PaletteColor.wave(TWO, 2, 8L * 180L, 1.0f, 0));
    }

    @Test
    void vertexGradientUsesAngleOffsets() {
        assertEquals(0xFFFF0000, PaletteColor.vertex(THREE, 3, 0, 0L, 1.0f));
        assertEquals(
            PaletteColor.vertex(THREE, 3, 0, 8L * 90L, 1.0f),
            PaletteColor.vertex(THREE, 3, 90, 0L, 1.0f)
        );
        assertEquals(0xFF007F7F, PaletteColor.vertex(THREE, 3, 0, 8L * 180L, 1.0f));
    }

    @Test
    void alphaMultiplicationClampsAndRounds() {
        assertEquals(0x80FF0000, PaletteColor.multiplyAlpha(0xFFFF0000, 0.5f));
        assertEquals(0x00FF0000, PaletteColor.multiplyAlpha(0xFFFF0000, 0.0f));
        assertEquals(0xFFFF0000, PaletteColor.multiplyAlpha(0xFFFF0000, 2.0f));
    }

    @Test
    void alphaReplacementClampsAndTruncates() {
        assertEquals(0xFFFF0000, PaletteColor.withAlpha(0x80FF0000, 1.0f));
        assertEquals(0x66FF0000, PaletteColor.withAlpha(0xFFFF0000, 0.4f));
        assertEquals(0x7FFF0000, PaletteColor.withAlpha(0xFFFF0000, 0.5f));
        assertEquals(0x00FF0000, PaletteColor.withAlpha(0xFFFF0000, 0.0f));
        assertEquals(0xFFFF0000, PaletteColor.withAlpha(0xFFFF0000, 2.0f));
    }

    @Test
    void alphaMultiplicationTruncatesWhenAsked() {
        assertEquals(0x7FFF0000, PaletteColor.multiplyAlphaTruncated(0xFFFF0000, 0.5f));
        assertEquals(0x00FF0000, PaletteColor.multiplyAlphaTruncated(0x01FF0000, 0.5f));
        assertEquals(0xFFFF0000, PaletteColor.multiplyAlphaTruncated(0xFFFF0000, 2.0f));
    }

    @Test
    void emptyPaletteFallsBackToWhite() {
        assertEquals(0xFFFFFFFF, PaletteColor.wave(null, 0, 0L, 1.0f, 0));
        assertEquals(0x80FFFFFF, PaletteColor.vertex(new int[0], 0, 0, 0L, 0.5f));
    }

    @Test
    void brighterAndDarkerMatchAwt() {
        assertEquals(0xFFFF2A8D, PaletteColor.brighten(0xFFE91E63));
        assertEquals(0xFFA31545, PaletteColor.darken(0xFFE91E63));
        assertEquals(0xFF030303, PaletteColor.brighten(0xFF000000));
        assertEquals(0xFF040000, PaletteColor.brighten(0xFF010000));
    }

    @Test
    void fadeFoldsAtOneEightyDegrees() {
        int accent = 0xFFE91E63;

        assertEquals(0xFFFF2A8D, PaletteColor.fade(accent, 0, 0L));
        assertEquals(0xFFA31545, PaletteColor.fade(accent, 180, 0L));
    }

    @Test
    void precomputedFadeMatchesDirectFade() {
        int[] accents = {0xFFE91E63, 0xFF3574F0, 0x8012AB34, 0xFF000000, 0xFFFFFFFF};
        long[] times = {0L, 8L, 37L, 1_600_000_000_000L, 1_600_000_000_123L};
        int[] offsets = {0, 22, 45, 67, 180, 359};
        for (int accent : accents) {
            int brighter = PaletteColor.brighten(accent);
            int darker = PaletteColor.darken(accent);
            for (long time : times) {
                for (int offset : offsets) {
                    assertEquals(
                        PaletteColor.fade(accent, offset, time),
                        PaletteColor.fade(brighter, darker, offset, time)
                    );
                }
            }
        }
    }

    @Test
    void interpolationEndpointsReturnExactColors() {
        assertEquals(0x80112233, PaletteColor.mix(0x80112233, 0xFF445566, 0.0f));
        assertEquals(0xFF445566, PaletteColor.mix(0x80112233, 0xFF445566, 1.0f));
        assertEquals(0x80112233, PaletteColor.mix(0x80112233, 0xFF445566, -2.0f));
        assertEquals(0xFF445566, PaletteColor.mix(0x80112233, 0xFF445566, 2.0f));
    }

    @Test
    void alphaMultiplicationEndpointsAreExact() {
        assertEquals(0x80112233, PaletteColor.multiplyAlpha(0x80112233, 1.0f));
        assertEquals(0x00112233, PaletteColor.multiplyAlpha(0x80112233, 0.0f));
        assertEquals(0x00112233, PaletteColor.multiplyAlpha(0x80112233, -1.0f));
        assertEquals(0x80112233, PaletteColor.multiplyAlpha(0x80112233, 2.0f));
    }
}
