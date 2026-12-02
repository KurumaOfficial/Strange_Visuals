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

    private static WorldFogBlur.Look look(float focusDistance, boolean rainbow) {
        return new WorldFogBlur.Look(6.0f, 50.0f, true, 0xFF336699, rainbow, 0.5f, 0.8f, 0.9f,
            new WorldFogBlur.Focus(focusDistance, 4.0f, 16.0f, true));
    }

    @Test
    void aMaskTheSameByValueIsNotWrittenAgain() {
        // Depth of field makes a new look and focus every frame; a thousand frames that came out alike write nothing.
        WorldFogBlur.Look held = look(12.0f, false);
        int writes = 0;
        int before = 0;
        for (int frame = 0; frame < 1000; frame++) {
            WorldFogBlur.Look made = look(12.0f, false);
            if (WorldFogBlur.maskStale(made, held, 256.0f, 256.0f)) {
                writes++;
                held = made;
            }
            if (made != held) {
                before++;
            }
        }
        assertEquals(0, writes);
        // What the check by identity did with the same frames: it wrote every one of them.
        assertEquals(1000, before);
    }

    @Test
    void aMaskThatChangedIsWritten() {
        WorldFogBlur.Look held = look(12.0f, false);
        assertTrue(WorldFogBlur.maskStale(look(12.5f, false), held, 256.0f, 256.0f), "focus moved");
        assertTrue(WorldFogBlur.maskStale(look(12.0f, false), held, 128.0f, 256.0f), "far plane changed");
        assertTrue(WorldFogBlur.maskStale(look(12.0f, false), null, 256.0f, 256.0f), "nothing held yet");
        assertTrue(WorldFogBlur.maskStale(held.withFocus(null), held, 256.0f, 256.0f), "depth of field turned off");
        WorldFogBlur.Look rainbow = look(12.0f, true);
        assertTrue(WorldFogBlur.maskStale(rainbow, rainbow, 256.0f, 256.0f), "a rainbow moves with the clock");
    }
}
