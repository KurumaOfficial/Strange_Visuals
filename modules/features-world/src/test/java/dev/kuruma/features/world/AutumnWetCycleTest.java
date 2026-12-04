package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots.AutumnWet;
import org.junit.jupiter.api.Test;

/** The shower of an autumn (ADR-0407): spells, no shower, shower all the time, and the smooth coming and going. */
final class AutumnWetCycleTest {

    @Test
    void anIntermittentAutumnStartsDryIsWetInSpellsAndHasDryOnesBetween() {
        AutumnWetCycle cycle = new AutumnWetCycle(11);
        cycle.mode(AutumnWet.INTERMITTENT);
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
            assertTrue(cycle.precipitation() >= 0.0f && cycle.precipitation() <= AutumnWetCycle.RAIN);
            assertEquals(cycle.precipitation(), cycle.rain());
            assertEquals(0.0f, cycle.thunder());
            assertFalse(cycle.snow());
        }
        assertTrue(wet > 3000 && dry > 3000, "wet " + wet + " dry " + dry);
        assertTrue(changes >= 4, "spells: " + changes);
    }

    @Test
    void theWetSpellComesAndGoesOverTwelveSeconds() {
        AutumnWetCycle cycle = new AutumnWetCycle(1);
        cycle.mode(AutumnWet.CONTINUOUS);
        for (int tick = 0; tick < 120; tick++) {
            cycle.tick();
        }
        assertEquals(AutumnWetCycle.RAIN / 2, cycle.precipitation(), 0.02f);
        for (int tick = 0; tick < 130; tick++) {
            cycle.tick();
        }
        assertEquals(AutumnWetCycle.RAIN, cycle.precipitation(), 1.0e-6f);
        cycle.mode(AutumnWet.NONE);
        for (int tick = 0; tick < 250; tick++) {
            cycle.tick();
        }
        assertEquals(0.0f, cycle.precipitation(), 1.0e-6f);
    }

    @Test
    void restartingMakesItDryAgain() {
        AutumnWetCycle cycle = new AutumnWetCycle(2);
        cycle.mode(AutumnWet.CONTINUOUS);
        for (int tick = 0; tick < 300; tick++) {
            cycle.tick();
        }
        cycle.restart();
        assertEquals(0.0f, cycle.precipitation());
    }
}
