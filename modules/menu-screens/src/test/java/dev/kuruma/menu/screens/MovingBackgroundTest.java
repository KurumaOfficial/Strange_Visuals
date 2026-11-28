package dev.kuruma.menu.screens;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The timing of a moving background: each frame's own delay, at least 20 ms, 100 ms without timing. */
class MovingBackgroundTest {

    @Test
    void framesShowForTheirDelay() {
        assertEquals(30, MovingBackground.frameMillis(3));
        assertEquals(100, MovingBackground.frameMillis(10));
        assertEquals(20, MovingBackground.frameMillis(1));
        assertEquals(20, MovingBackground.frameMillis(0));
        assertEquals(100, MovingBackground.frameMillis(-1));
    }

    @Test
    void theFrameDueFollowsTheEnds() {
        int[] ends = {30, 70, 100};
        assertEquals(0, MovingBackground.frameAt(ends, 0));
        assertEquals(0, MovingBackground.frameAt(ends, 29));
        assertEquals(1, MovingBackground.frameAt(ends, 30));
        assertEquals(1, MovingBackground.frameAt(ends, 69));
        assertEquals(2, MovingBackground.frameAt(ends, 70));
        assertEquals(2, MovingBackground.frameAt(ends, 99));
    }
}
