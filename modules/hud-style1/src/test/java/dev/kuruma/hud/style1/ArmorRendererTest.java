package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

final class ArmorRendererTest {

    @Test
    void roundsRemainingDurabilityAndClampsItToAValidPercentage() {
        assertEquals(100, ArmorRenderer.remainingPercent(3, 0));
        assertEquals(67, ArmorRenderer.remainingPercent(3, 1));
        assertEquals(33, ArmorRenderer.remainingPercent(3, 2));
        assertEquals(0, ArmorRenderer.remainingPercent(3, 4));
        assertEquals(100, ArmorRenderer.remainingPercent(3, -1));
    }

    @Test
    void countsTheUsesLeftAndClampsThem() {
        assertEquals(592, ArmorRenderer.remainingPoints(592, 0));
        assertEquals(312, ArmorRenderer.remainingPoints(592, 280));
        assertEquals(0, ArmorRenderer.remainingPoints(592, 700));
        assertEquals(592, ArmorRenderer.remainingPoints(592, -5));
    }

    @Test
    void matchesTheStyle6ColorThresholds() {
        assertEquals(0xFF55FF55, ArmorRenderer.percentColor(51));
        assertEquals(0xFFFFFF55, ArmorRenderer.percentColor(50));
        assertEquals(0xFFFFFF55, ArmorRenderer.percentColor(26));
        assertEquals(0xFFFF5555, ArmorRenderer.percentColor(25));
    }
}
