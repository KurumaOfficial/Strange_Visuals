package dev.kuruma.features.client.jumpcircles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JumpCirclesRendererTest {
    private static final int[] TWO = {0xFFFF0000, 0xFF0000FF};

    @Test
    void waveAndVertexColorsMirrorSoup() {
        assertEquals(0xFFFF0000, JumpCirclesRenderer.waveColor(new int[]{0xFFFF0000}, 1, 123L, 1.0f, 0));
        assertEquals(
            0xFF7F007F,
            JumpCirclesRenderer.waveColor(TWO, 2, 8L * 90L, 1.0f, 0)
        );
        assertEquals(
            JumpCirclesRenderer.vertexColor(TWO, 2, 0L, 1.0f, 90),
            JumpCirclesRenderer.vertexColor(TWO, 2, 8L * 90L, 1.0f, 0)
        );
    }

    @Test
    void alphaAndScaleChannelsMatchSoup() {
        assertEquals(0.5f, JumpCirclesRenderer.animationAlpha(
            JumpCircleAnimationType.FADE, 0.5
        ));
        assertEquals(1.0f, JumpCirclesRenderer.animationAlpha(
            JumpCircleAnimationType.SCALE, 0.5
        ));
        assertEquals(1.5f, JumpCirclesRenderer.animationScale(
            JumpCircleAnimationType.FADE, 1.5f, 0.5
        ));
        assertEquals(0.75f, JumpCirclesRenderer.animationScale(
            JumpCircleAnimationType.BOTH, 1.5f, 0.5
        ));
    }

    @Test
    void alphaMultiplicationMirrorsSoup() {
        assertEquals(0x1AFF0000, JumpCirclesRenderer.multiplyAlpha(0xFFFF0000, 0.1f));
        assertEquals(0x40FF0000, JumpCirclesRenderer.multiplyAlpha(0x80FF0000, 0.5f));
    }
}
