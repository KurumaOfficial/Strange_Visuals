package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots.AutumnRain;
import org.junit.jupiter.api.Test;

/** The rain of an autumn (ADR-0407): spells, no rain, rain all the time, and the smooth coming and going. */
final class AutumnRainCycleTest {

    @Test
    void anIntermittentAutumnStartsDryRainsInSpellsAndHasDryOnesBetween() {
        AutumnRainCycle cycle = new AutumnRainCycle(11);
        cycle.mode(AutumnRain.INTERMITTENT);
        assertEquals(0.0f, cycle.precipitation());
        int wet = 0;
        int dry = 0;
        int changes = 0;
        boolean was = false;
        for (int tick = 0; tick < 24_000 * 3; tick++) {
            cycle.tick();
            boolean now = cycle.precipitation() > 0.3f;
            if (now) {
                wet++;
            } else if (cycle.precipitation() == 0.0f) {
                dry++;
            }
            if (now != was) {
                changes++;
                was = now;
            }
            assertTrue(cycle.precipitation() >= 0.0f && cycle.precipitation() <= AutumnRainCycle.RAIN);
            assertEquals(cycle.precipitation(), cycle.rain());
            assertEquals(0.0f, cycle.thunder());
            assertFalse(cycle.snow());
        }
        assertTrue(wet > 3000 && dry > 3000, "wet " + wet + " dry " + dry);
        assertTrue(changes >= 4, "spells: " + changes);
    }

    @Test
    void theRainComesAndGoesOverTwelveSeconds() {
        AutumnRainCycle cycle = new AutumnRainCycle(1);
        cycle.mode(AutumnRain.CONTINUOUS);
        for (int tick = 0; tick < 120; tick++) {
            cycle.tick();
        }
        assertEquals(AutumnRainCycle.RAIN / 2, cycle.precipitation(), 0.02f);
        for (int tick = 0; tick < 130; tick++) {
            cycle.tick();
        }
        assertEquals(AutumnRainCycle.RAIN, cycle.precipitation(), 1.0e-6f);
        cycle.mode(AutumnRain.NONE);
        for (int tick = 0; tick < 250; tick++) {
            cycle.tick();
        }
        assertEquals(0.0f, cycle.precipitation(), 1.0e-6f);
    }

    @Test
    void restartingMakesItDryAgain() {
        AutumnRainCycle cycle = new AutumnRainCycle(2);
        cycle.mode(AutumnRain.CONTINUOUS);
        for (int tick = 0; tick < 300; tick++) {
            cycle.tick();
        }
        cycle.restart();
        assertEquals(0.0f, cycle.precipitation());
    }
}
