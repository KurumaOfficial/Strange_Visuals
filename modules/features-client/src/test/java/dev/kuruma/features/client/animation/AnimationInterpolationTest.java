package dev.kuruma.features.client.animation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnimationInterpolationTest {
    @Test
    void paletteMatchesSoup() {
        assertEquals(11, AnimationInterpolation.values().length);
        assertEquals("setting.hitbubbles.interpolation.bounce.name",
            AnimationInterpolation.BOUNCE.translationKey());
    }

    @Test
    void coreCurvesMatchSoup() {
        assertEquals(0.5, AnimationInterpolation.LINEAR.apply(0.5));
        assertEquals(0.25, AnimationInterpolation.SMOOTH.apply(0.5));
        assertEquals(0.75, AnimationInterpolation.FAST.apply(0.5));
        assertEquals(0.5, AnimationInterpolation.BALANCED.apply(0.5));
        assertEquals(0.75, AnimationInterpolation.DECELERATE.apply(0.5));
        assertEquals(0.0, AnimationInterpolation.BACK.apply(0.0), 1.0e-9);
        assertEquals(1.0, AnimationInterpolation.BACK.apply(1.0), 1.0e-9);
        assertEquals(0.0, AnimationInterpolation.OVERSHOOT.apply(0.0), 1.0e-9);
        assertEquals(1.0, AnimationInterpolation.OVERSHOOT.apply(1.0), 1.0e-9);
        assertEquals(0.0, AnimationInterpolation.ELASTIC.apply(0.0));
        assertEquals(1.0, AnimationInterpolation.ELASTIC.apply(1.0));
    }

    @Test
    void bounceStaysInRange() {
        double value = AnimationInterpolation.BOUNCE.apply(0.5);
        assertTrue(value > 0.0);
        assertTrue(value < 1.0);
        assertFalse(Double.isNaN(value));
    }
}
