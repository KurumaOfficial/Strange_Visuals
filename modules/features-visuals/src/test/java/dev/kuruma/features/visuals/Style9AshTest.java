package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Style9AshTest {

    @Test
    void halfTheAshIsWhite() {
        assertTrue(Style9Ash.white(0.0));
        assertTrue(Style9Ash.white(0.49));
        assertFalse(Style9Ash.white(0.5));
        assertFalse(Style9Ash.white(0.99));
    }

    @Test
    void ashFliesOutwardAndRises() {
        double[] up = Style9Ash.velocity(0.0, 1.0, 0.1);
        assertEquals(0.0, up[0], 1e-9);
        assertTrue(up[1] > 0.1);
        double[] side = Style9Ash.velocity(Math.PI / 2, 0.0, 0.1);
        assertEquals(0.0, side[0], 1e-9);
        assertEquals(0.1, side[2], 1e-9);
        assertEquals(0.04, side[1], 1e-9);
    }

    @Test
    void theAmountStaysInItsBand() {
        assertTrue(Style9Ash.MIN_AMOUNT >= 10 && Style9Ash.MAX_AMOUNT <= 80);
    }
}
