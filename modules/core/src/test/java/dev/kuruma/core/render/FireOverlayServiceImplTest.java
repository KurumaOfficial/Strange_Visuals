package dev.kuruma.core.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FireOverlayServiceImplTest {
    @Test
    void appliesAndClampsState() {
        FireOverlayServiceImpl fire = new FireOverlayServiceImpl();

        fire.apply(true, false, -0.3f, 1.5f);

        assertTrue(fire.active());
        assertFalse(fire.hidden());
        assertEquals(-0.3f, fire.yOffset(), 0.0001f);
        assertEquals(1.0f, fire.alpha(), 0.0001f);

        fire.apply(true, true, -0.4f, -1.0f);
        assertEquals(0.0f, fire.alpha(), 0.0001f);
    }

    @Test
    void resetRestoresVanillaRendering() {
        FireOverlayServiceImpl fire = new FireOverlayServiceImpl();
        fire.apply(true, true, -0.5f, 0.0f);

        fire.reset();

        assertFalse(fire.active());
        assertFalse(fire.hidden());
        assertEquals(0.0f, fire.yOffset(), 0.0001f);
        assertEquals(1.0f, fire.alpha(), 0.0001f);
    }
}
