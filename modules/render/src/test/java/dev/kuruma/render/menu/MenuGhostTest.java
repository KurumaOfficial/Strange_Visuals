package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The closed menu's fade (ADR-0399): whole for the hold time, then a smoothstep down to nothing. */
final class MenuGhostTest {

    @Test
    void staysWholeDuringTheHold() {
        assertEquals(1.0f, MenuGhost.alpha(0, 2.5f, 1.0f));
        assertEquals(1.0f, MenuGhost.alpha(2.5f, 2.5f, 1.0f));
    }

    @Test
    void fadesAlongASmoothstep() {
        assertEquals(0.5f, MenuGhost.alpha(3.0f, 2.5f, 1.0f), 1.0e-6f);
        assertEquals(0.84375f, MenuGhost.alpha(2.75f, 2.5f, 1.0f), 1.0e-6f);
        assertEquals(0.0f, MenuGhost.alpha(3.5f, 2.5f, 1.0f), 1.0e-6f);
        assertEquals(0.0f, MenuGhost.alpha(9.0f, 2.5f, 1.0f), 1.0e-6f);
    }

    @Test
    void neverRisesAgain() {
        float last = 1;
        for (float time = 0; time < 5; time += 0.05f) {
            float alpha = MenuGhost.alpha(time, 1.0f, 2.0f);
            assertTrue(alpha <= last + 1.0e-6f);
            last = alpha;
        }
    }
}
