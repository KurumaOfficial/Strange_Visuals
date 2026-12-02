package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WorldFogBlurFocusTest {

    @Test
    void storedDepthMapsBackToBlocks() {
        float near = 0.05f;
        float far = 256.0f;
        assertEquals(near, WorldFogBlur.viewDepth(0.0f, near, far), 1e-6f);
        assertEquals(far, WorldFogBlur.viewDepth(1.0f, near, far), 1e-3f);
        // The projection stores f / (f - n) * (1 - n / z): the mapping inverts it.
        float z = 20.0f;
        float stored = far / (far - near) * (1.0f - near / z);
        assertEquals(z, WorldFogBlur.viewDepth(stored, near, far), 1e-3f);
    }

    @Test
    void theFocusKeepsItsZoneSharpAndBlursOutside() {
        var focus = new WorldFogBlur.Focus(10, 2, 8, true);
        assertEquals(0.0f, WorldFogBlur.focusCoverage(focus, 10), 0);
        assertEquals(0.0f, WorldFogBlur.focusCoverage(focus, 12), 0);
        assertEquals(0.5f, WorldFogBlur.focusCoverage(focus, 16), 1e-6f);
        assertEquals(1.0f, WorldFogBlur.focusCoverage(focus, 100), 0);
        assertEquals(0.5f, WorldFogBlur.focusCoverage(focus, 4), 1e-6f);
        var farOnly = new WorldFogBlur.Focus(10, 2, 8, false);
        assertEquals(0.0f, WorldFogBlur.focusCoverage(farOnly, 1), 0);
        assertTrue(WorldFogBlur.focusCoverage(farOnly, 30) > 0.99f);
    }
}
