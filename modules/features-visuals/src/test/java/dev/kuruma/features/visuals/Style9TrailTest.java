package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Style9TrailTest {

    @Test
    void pointIsOpaqueForTheHoldThenFadesLinearly() {
        assertEquals(255, Style9Trail.alpha(0, 1000, 1000));
        assertEquals(255, Style9Trail.alpha(1000, 1000, 1000));
        assertEquals(128, Style9Trail.alpha(1500, 1000, 1000));
        assertEquals(0, Style9Trail.alpha(2000, 1000, 1000));
        assertEquals(0, Style9Trail.alpha(5000, 1000, 1000));
    }

    @Test
    void zeroFadeEndsAtTheHold() {
        assertEquals(255, Style9Trail.alpha(900, 1000, 0));
        assertEquals(0, Style9Trail.alpha(1001, 1000, 0));
    }

    @Test
    void hueGoesRoundOncePerPeriodInSteps() {
        assertEquals(0.0f, Style9Trail.hue(0, 3000), 1e-6f);
        assertEquals(0.0f, Style9Trail.hue(3000, 3000), 1e-6f);
        assertEquals(0.5f, Style9Trail.hue(1500, 3000), 1e-6f);
        assertEquals(Style9Trail.hue(100, 3000), Style9Trail.hue(100 + 3000 * 7, 3000), 1e-6f);
        assertTrue(Style9Trail.hue(2999, 3000) < 1.0f);
    }

    @Test
    void chosenColourKeepsItsOwnAlpha() {
        var look = new Style9Trail.Look(true, true, 2.0f, 1000, 1000, false, 3000, 0x80336699);
        assertEquals(0x40336699, Style9Trail.color(look, 0, 128));
        var rainbow = new Style9Trail.Look(true, true, 2.0f, 1000, 1000, true, 3000, 0);
        assertEquals(0xFF, Style9Trail.color(rainbow, 0, 255) >>> 24);
    }
}
