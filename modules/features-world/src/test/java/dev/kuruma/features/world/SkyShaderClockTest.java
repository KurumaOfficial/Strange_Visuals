package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SkyShaderClockTest {

    @Test
    void firstFrameHoldsThenTimeFollowsTheWallClockTimesSpeed() {
        SkyShaderClock clock = new SkyShaderClock();
        assertEquals(0.0f, clock.advance(10_000, 1.0f, SkyShaderClock.MAX_STEP));
        assertEquals(0.05f, clock.advance(10_050, 1.0f, SkyShaderClock.MAX_STEP));
        float expected = (0.05f + 0.016f * 2.5f) % 100000.0f;
        assertEquals(expected, clock.advance(10_066, 2.5f, SkyShaderClock.MAX_STEP));
        assertEquals(expected, clock.advance(10_100, 0.0f, SkyShaderClock.MAX_STEP));
    }

    @Test
    void aFrameMovesAtMostATenthOfASecondAndNeverBack() {
        SkyShaderClock clock = new SkyShaderClock();
        clock.advance(1_000, 1.0f, SkyShaderClock.MAX_STEP);
        assertEquals(0.1f, clock.advance(61_000, 1.0f, SkyShaderClock.MAX_STEP));
        assertEquals(0.1f, clock.advance(60_000, 1.0f, SkyShaderClock.MAX_STEP));
        assertEquals(0.1f + 0.1f * 5.0f, clock.advance(70_000, 5.0f, SkyShaderClock.MAX_STEP));
    }

    @Test
    void restartKeepsTheTimeAndWrapsAtOneHundredThousand() {
        SkyShaderClock clock = new SkyShaderClock();
        clock.advance(1_000, 1.0f, SkyShaderClock.MAX_STEP);
        float time = clock.advance(1_100, 1.0f, SkyShaderClock.MAX_STEP);
        clock.restart();
        assertEquals(time, clock.advance(500_000, 1.0f, SkyShaderClock.MAX_STEP));
        SkyShaderClock wrapping = new SkyShaderClock();
        long now = 1L;
        wrapping.advance(now, 5.0f, SkyShaderClock.MAX_STEP);
        float last = 0.0f;
        for (int i = 0; i < 200_001; i++) {
            now += 100;
            last = wrapping.advance(now, 5.0f, SkyShaderClock.MAX_STEP);
        }
        float reference = 0.0f;
        for (int i = 0; i < 200_001; i++) {
            reference = (reference + 0.1f * 5.0f) % 100000.0f;
        }
        assertEquals(reference, last);
        assertEquals(true, last < 100000.0f);
    }
}
