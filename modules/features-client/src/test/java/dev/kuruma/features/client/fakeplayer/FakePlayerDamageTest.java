package dev.kuruma.features.client.fakeplayer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FakePlayerDamageTest {
    @Test
    void appliesStrengthAndWeakness() {
        assertEquals(8.0f, FakePlayerDamage.applyBonuses(8.0f, -1, -1, false));
        assertEquals(11.0f, FakePlayerDamage.applyBonuses(8.0f, 0, -1, false));
        assertEquals(14.0f, FakePlayerDamage.applyBonuses(8.0f, 1, -1, false));
        assertEquals(4.0f, FakePlayerDamage.applyBonuses(8.0f, -1, 0, false));
        assertEquals(6.0f, FakePlayerDamage.applyBonuses(8.0f, 1, 1, false));
    }

    @Test
    void appliesCriticalMultiplier() {
        assertEquals(12.0f, FakePlayerDamage.applyBonuses(8.0f, -1, -1, true));
        assertEquals(3.75f, FakePlayerDamage.applyBonuses(2.5f, -1, -1, true));
    }

    @Test
    void clampsAtZeroBeforeCrit() {
        assertEquals(0.0f, FakePlayerDamage.applyBonuses(1.0f, -1, 1, false));
        assertEquals(0.0f, FakePlayerDamage.applyBonuses(1.0f, -1, 1, true));
    }
}
