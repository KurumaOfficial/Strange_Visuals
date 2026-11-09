package dev.kuruma.features.client.hitbubbles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HitBubblesRendererTest {
    private static final int[] TWO = {0xFFFF0000, 0xFF0000FF};
    private static final int[] THREE = {0xFFFF0000, 0xFF00FF00, 0xFF0000FF};

    @Test
    void singleColorWaveIgnoresTime() {
        assertEquals(0x80FF0000, HitBubblesRenderer.waveColor(
            new int[]{0xFFFF0000}, 1, 12_345L, 0.5f, 0
        ));
    }

    @Test
    void twoColorWaveFoldsAtHalfCycle() {
        assertEquals(0xFFFF0000, HitBubblesRenderer.waveColor(TWO, 2, 0L, 1.0f, 0));
        assertEquals(0xFF800080, HitBubblesRenderer.waveColor(TWO, 2, 8L * 90L, 1.0f, 0));
        assertEquals(0xFF0000FF, HitBubblesRenderer.waveColor(TWO, 2, 8L * 180L, 1.0f, 0));
    }

    @Test
    void threeColorWaveStepsThroughPalette() {
        assertEquals(0xFFFF0000, HitBubblesRenderer.waveColor(THREE, 3, 0L, 1.0f, 0));
        assertEquals(0xFF00FF00, HitBubblesRenderer.waveColor(THREE, 3, 10L * 360L, 1.0f, 0));
    }

    @Test
    void vertexColorsUseNinetyDegreeOffsets() {
        assertEquals(0xFFFF0000, HitBubblesRenderer.vertexColor(THREE, 3, 0L, 1.0f, 0));
        assertEquals(
            HitBubblesRenderer.vertexColor(THREE, 3, 8L * 90L, 1.0f, 0),
            HitBubblesRenderer.vertexColor(THREE, 3, 0L, 1.0f, 90)
        );
        assertEquals(0x80FFFF00, HitBubblesRenderer.vertexColor(
            new int[]{0xFFFFFF00}, 1, 0L, 0.5f, 270
        ));
    }

    @Test
    void alphaMultiplicationMirrorsSoup() {
        assertEquals(0x1AFF0000, HitBubblesRenderer.multiplyAlpha(0xFFFF0000, 0.1f));
        assertEquals(0x40FF0000, HitBubblesRenderer.multiplyAlpha(0x80FF0000, 0.5f));
        assertEquals(0x00FF0000, HitBubblesRenderer.multiplyAlpha(0xFFFF0000, 0.0f));
        assertEquals(0xFFFF0000, HitBubblesRenderer.multiplyAlpha(0xFFFF0000, 2.0f));
    }

    @Test
    void animationChannelsMatchSoup() {
        assertEquals(0.5f, HitBubblesRenderer.animationAlpha(
            BubbleAnimationType.FADE, 0.5
        ));
        assertEquals(0.5f, HitBubblesRenderer.animationAlpha(
            BubbleAnimationType.BOTH, 0.5
        ));
        assertEquals(1.0f, HitBubblesRenderer.animationAlpha(
            BubbleAnimationType.SCALE, 0.5
        ));
        assertEquals(0.75f, HitBubblesRenderer.animationScale(
            BubbleAnimationType.FADE, 0.75f, 0.5
        ));
        assertEquals(0.375f, HitBubblesRenderer.animationScale(
            BubbleAnimationType.SCALE, 0.75f, 0.5
        ));
        assertEquals(0.375f, HitBubblesRenderer.animationScale(
            BubbleAnimationType.BOTH, 0.75f, 0.5
        ));
    }
}
