package dev.kuruma.menu.screens.style8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Style8SpringTest {

    @Test
    void startsAtZeroAndSettlesExactlyOnItsTarget() {
        Style8Spring spring = new Style8Spring(280.0, 22.0);
        assertEquals(0.0f, spring.get());
        for (int frame = 0; frame < 600; frame++) {
            spring.step(1.0, 1.0 / 60.0);
        }
        assertEquals(1.0f, spring.get(), "the spring rests on its target, not near it");
    }

    @Test
    void overshootsLessThanAQuarterAndComesBack() {
        Style8Spring spring = new Style8Spring(280.0, 22.0);
        float highest = 0.0f;
        for (int frame = 0; frame < 120; frame++) {
            spring.step(1.0, 1.0 / 60.0);
            highest = Math.max(highest, spring.get());
        }
        assertTrue(highest > 0.9f && highest < 1.25f, "peak " + highest);
        for (int frame = 0; frame < 240; frame++) {
            spring.step(0.0, 1.0 / 60.0);
        }
        assertEquals(0.0f, spring.get());
    }
}
