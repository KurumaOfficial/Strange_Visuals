package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlayerAuraTest {

    @Test
    void auraFitsAStandingPlayerAndHasAFloorForSmallBodies() {
        assertEquals(1.59f, PlayerAura.outerWidth(0.6f), 1e-6f);
        assertEquals(1.8f * 1.42f, PlayerAura.outerHeight(1.8f), 1e-6f);
        assertEquals(1.8f * 0.46f, PlayerAura.centerHeight(1.8f), 1e-6f);
        assertEquals(1.55f, PlayerAura.outerWidth(0.2f), 1e-6f);
        assertEquals(2.55f, PlayerAura.outerHeight(0.5f), 1e-6f);
        assertEquals(1.2f * 0.46f, PlayerAura.centerHeight(0.5f), 1e-6f);
    }

    @Test
    void auraBreathesBetweenEightyEightHundredthsAndFull() {
        assertEquals(0.94f, PlayerAura.pulse(0L), 1e-6f);
        long quarter = (long) (Math.PI / 2 / 1.8e-9);
        assertEquals(1.0f, PlayerAura.pulse(quarter), 1e-5f);
        assertEquals(0.88f, PlayerAura.pulse(3 * quarter), 1e-5f);
    }
}
