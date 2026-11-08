package dev.kuruma.features.hud.gps;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GpsRadiusAnimationTest {
    @Test
    void startsAtZero() {
        GpsRadiusAnimation animation = new GpsRadiusAnimation();

        assertEquals(0.0f, animation.value(0L));
        animation.target(false, 0L);
        assertEquals(0.0f, animation.value(0L));
    }

    @Test
    void growsWhileSprinting() {
        GpsRadiusAnimation animation = new GpsRadiusAnimation();
        animation.target(true, 1_000L);

        assertEquals(0.0f, animation.value(1_000L));
        assertEquals(9.0f, animation.value(1_075L), 0.0001f);
        assertEquals(12.0f, animation.value(1_150L), 0.0001f);
        assertEquals(12.0f, animation.value(1_500L), 0.0001f);
    }

    @Test
    void shrinksWhenSprintStops() {
        GpsRadiusAnimation animation = new GpsRadiusAnimation();
        animation.target(true, 0L);
        animation.value(150L);

        animation.target(false, 150L);
        assertEquals(12.0f, animation.value(150L), 0.0001f);
        assertEquals(3.0f, animation.value(225L), 0.0001f);
        assertEquals(0.0f, animation.value(300L), 0.0001f);
    }

    @Test
    void reversedAnimationStartsFromCurrentValue() {
        GpsRadiusAnimation animation = new GpsRadiusAnimation();
        animation.target(true, 0L);
        float midpoint = animation.value(75L);

        animation.target(false, 75L);

        assertEquals(midpoint, animation.value(75L), 0.0001f);
    }
}
