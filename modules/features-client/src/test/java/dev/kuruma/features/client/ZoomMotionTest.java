package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

final class ZoomMotionTest {

    private static final float SPEED = 4.0f;
    private static final long START = 1_000_000_000L;

    @Test
    void holdAndReleaseUseTheSameCubicCurve() {
        var zoom = new ZoomMotion();
        zoom.reset(30);
        zoom.advance(START, true, SPEED);
        assertEquals(1.0f, zoom.factor());
        zoom.advance(START + 125_000_000L, true, SPEED);
        assertEquals(5.0f / 7, zoom.factor(), 0.000_001f);
        zoom.advance(START + 250_000_000L, true, SPEED);
        assertEquals(3.0f / 7, zoom.factor(), 0.000_001f);
        zoom.advance(START + 375_000_000L, false, SPEED);
        assertEquals(5.0f / 7, zoom.factor(), 0.000_001f);
        zoom.advance(START + 500_000_000L, false, SPEED);
        assertEquals(1.0f, zoom.factor());
    }

    @Test
    void wheelResponseDependsOnElapsedTimeAndClampsToOpticalLimits() {
        var slow = new ZoomMotion();
        var fast = new ZoomMotion();
        slow.reset(30);
        fast.reset(30);
        slow.advance(START, true, SPEED);
        fast.advance(START, true, SPEED);
        slow.scroll(10.0, 5);
        fast.scroll(10.0, 5);

        for (int i = 1; i <= 24; i++) {
            fast.advance(START + i * 15_000_000L, true, SPEED);
            if (i % 4 == 0) {
                slow.advance(START + i * 15_000_000L, true, SPEED);
            }
        }
        assertEquals(slow.factor(), fast.factor(), 0.000_001f);
        slow.advance(START + 910_000_000L, true, SPEED);
        slow.advance(START + 1_060_000_000L, true, SPEED);
        assertEquals(0.1f, slow.factor(), 0.000_001f);
        slow.scroll(-20, 5);
        slow.advance(START + 1_960_000_000L, true, SPEED);
        slow.advance(START + 2_260_000_000L, true, SPEED);
        assertEquals(1.0f, slow.factor(), 0.000_001f);
        slow.clearTransition();
        assertEquals(1.0f, slow.factor());
    }
}
