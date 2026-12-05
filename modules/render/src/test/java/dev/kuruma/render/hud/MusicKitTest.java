package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MusicKitTest {

    @Test
    void barsStayInTheirRangeAndMove() {
        float min = 1;
        float max = 0;
        for (long ms = 0; ms < 20_000; ms += 7) {
            for (int bar = 0; bar < 6; bar++) {
                float energy = MusicKit.energy(ms * 1_000_000L, bar);
                assertTrue(energy >= 0.18f && energy <= 1, "energy " + energy);
                min = Math.min(min, energy);
                max = Math.max(max, energy);
            }
        }
        assertTrue(max - min > 0.5f, "the bars should swing, not sit still");
        assertNotEquals(MusicKit.energy(1_000_000_000L, 0), MusicKit.energy(1_000_000_000L, 1));
    }

    @Test
    void pausedBarsAreLowAndFixed() {
        assertEquals(0.18f, MusicKit.rest(0), 1e-6f);
        assertTrue(MusicKit.rest(3) > MusicKit.rest(0));
        assertTrue(MusicKit.rest(5) < 0.5f);
    }

    @Test
    void transportAndNoteWidths() {
        assertEquals(9 * 3 + 7 * 2, MusicKit.transportWidth(9, 7), 1e-6f);
        assertEquals(7 * 0.62f, MusicKit.noteWidth(7), 1e-6f);
    }
}
