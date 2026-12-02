package dev.kuruma.api.anim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

final class SmoothstepTest {

    @Test
    void itIsZeroBeforeTheWindowOneAfterAndHalfInTheMiddle() {
        assertEquals(0.0f, Smoothstep.smooth(1.0f, 3.0f, 0.0f));
        assertEquals(0.0f, Smoothstep.smooth(1.0f, 3.0f, 1.0f));
        assertEquals(0.5f, Smoothstep.smooth(1.0f, 3.0f, 2.0f));
        assertEquals(1.0f, Smoothstep.smooth(1.0f, 3.0f, 3.0f));
        assertEquals(1.0f, Smoothstep.smooth(1.0f, 3.0f, 9.0f));
    }

    @Test
    void itIsTheCubicHermiteStepToTheLastBit() {
        for (float x = -0.5f; x <= 1.5f; x += 0.0625f) {
            float t = Math.clamp(x, 0.0f, 1.0f);
            assertEquals(t * t * (3.0f - 2.0f * t), Smoothstep.smooth(0.0f, 1.0f, x));
        }
    }
}
