package dev.kuruma.features.visuals.cape;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The waving cape's cloth chain (ADR-0473) and the turn of its strips. */
final class CapeRopeTest {

    @Test
    void aNewChainHangsStraightDownFromThePinAtOnce() {
        CapeRope rope = new CapeRope();
        assertFalse(rope.built());
        rope.tick(0.0, 64.0, false);
        assertTrue(rope.built());
        for (int i = 0; i < CapeRope.LINKS; i++) {
            assertEquals(0.0f, rope.ahead(i, 1.0f), 1.0e-3f, "point " + i);
            assertEquals(0.0f, rope.lifted(i, 1.0f), 1.0e-3f, "point " + i);
        }
        assertEquals(64.0f * 6.0f, rope.up(0), 1.0e-3f);
    }

    @Test
    void everyLinkStaysOneUnitLongWhateverThePlayerDoes() {
        CapeRope rope = new CapeRope();
        double y = 70.0;
        for (int t = 0; t < 400; t++) {
            double lag = t % 50 < 25 ? 0.3 : -0.1;
            y += t % 40 < 5 ? 0.4 : t % 40 < 12 ? -0.3 : 0.0;
            rope.tick(lag, y, t % 90 > 70);
            for (int i = 0; i < CapeRope.LINKS - 1; i++) {
                assertEquals(1.0f, rope.linkLength(i), 1.0e-3f, "tick " + t + " link " + i);
            }
        }
    }

    @Test
    void runningForwardLeavesTheClothBehindAndLiftsIt() {
        CapeRope rope = new CapeRope();
        for (int t = 0; t < 40; t++) {
            rope.tick(0.25, 64.0, false);
        }
        float hemAhead = rope.ahead(CapeRope.LINKS - 1, 1.0f);
        assertTrue(hemAhead < -2.0f, "the hem trails behind: " + hemAhead);
        assertTrue(rope.lifted(CapeRope.LINKS - 1, 1.0f) > 0.2f, "the hem is lifted");
        for (int i = 1; i < CapeRope.LINKS; i++) {
            assertTrue(rope.ahead(i, 1.0f) <= 0.0f, "never in front of the pin: " + i);
        }
        // Standing still again, it falls back to hanging straight.
        for (int t = 0; t < 200; t++) {
            rope.tick(0.0, 64.0, false);
        }
        assertEquals(0.0f, rope.ahead(CapeRope.LINKS - 1, 1.0f), 0.05f);
    }

    @Test
    void crouchingLowersThePinAndALongRunKeepsNumbersSmall() {
        CapeRope rope = new CapeRope();
        rope.tick(0.0, 10.0, false);
        float standing = rope.up(0);
        rope.tick(0.0, 10.0, true);
        assertEquals(standing - CapeRope.CROUCH_DROP, rope.up(0), 1.0e-4f);
        for (int t = 0; t < 100_000; t++) {
            rope.tick(0.3, 10.0, false);
        }
        assertEquals(0.0f, rope.along(0), 0.0f, "the pin is kept at zero along the facing");
        assertTrue(Math.abs(rope.along(CapeRope.LINKS - 1)) <= CapeRope.LINKS);
    }

    @Test
    void positionsBetweenTicksAreBlended() {
        CapeRope rope = new CapeRope();
        rope.tick(0.0, 64.0, false);
        rope.tick(0.6, 64.0, false);
        float before = rope.ahead(CapeRope.LINKS - 1, 0.0f);
        float after = rope.ahead(CapeRope.LINKS - 1, 1.0f);
        float half = rope.ahead(CapeRope.LINKS - 1, 0.5f);
        assertEquals((before + after) / 2.0f, half, 1.0e-4f);
        assertTrue(after < before);
    }

    @Test
    void aStripTurnsOnlyWhenItsPointSwingsBackAndUp() {
        assertEquals(0.0f, WaveCapeMesh.stripTurn(0.0f, 0.0f), 0.0f);
        // A point straight below the pin hanging lower (not lifted) does not turn the strip.
        assertEquals(0.0f, WaveCapeMesh.stripTurn(0.0f, -0.5f), 0.0f);
        float small = WaveCapeMesh.stripTurn(-1.0f, 0.1f);
        float large = WaveCapeMesh.stripTurn(-1.0f, 0.8f);
        assertTrue(small > 0.0f && large > small, small + " " + large);
        // Swung fully back to the horizontal, the strip is turned by twice 90 degrees at most.
        assertTrue(WaveCapeMesh.stripTurn(-5.0f, 5.0f) <= 180.0f);
    }

    @Test
    void theWindIsASmallWaveRunningDownTheCape() {
        float max = 0.0f;
        for (int strip = 0; strip < CapeRope.LINKS; strip++) {
            for (int step = 0; step < 20; step++) {
                max = Math.max(max, Math.abs(WaveCapeMesh.wind(strip, step / 20.0f)));
            }
        }
        assertTrue(max <= WaveCapeMesh.WIND_DEGREES + 1.0e-4f && max > 2.5f);
        // The same strip a quarter round later has the tilt the strip a quarter of the cape higher had.
        assertEquals(WaveCapeMesh.wind(3, 0.0f), WaveCapeMesh.wind(7, 0.25f), 1.0e-4f);
    }
}
