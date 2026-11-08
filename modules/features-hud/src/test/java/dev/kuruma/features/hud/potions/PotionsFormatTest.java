package dev.kuruma.features.hud.potions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PotionsFormatTest {
    @Test
    void durationMatchesSoupFormatting() {
        assertEquals("0:00", PotionsRow.formatDuration(0, false));
        assertEquals("0:01", PotionsRow.formatDuration(20, false));
        assertEquals("0:59", PotionsRow.formatDuration(1199, false));
        assertEquals("1:00", PotionsRow.formatDuration(1200, false));
        assertEquals("19:58", PotionsRow.formatDuration(23960, false));
        assertEquals("60:00", PotionsRow.formatDuration(72000, false));
        assertEquals("60:59", PotionsRow.formatDuration(73199, false));
        assertEquals("**:**", PotionsRow.formatDuration(73200, false));
        assertEquals("**:**", PotionsRow.formatDuration(600, true));
    }

    @Test
    void romanNumeralsMatchSoup() {
        assertEquals("", PotionsRow.toRoman(0));
        assertEquals("I", PotionsRow.toRoman(1));
        assertEquals("II", PotionsRow.toRoman(2));
        assertEquals("III", PotionsRow.toRoman(3));
        assertEquals("IV", PotionsRow.toRoman(4));
        assertEquals("V", PotionsRow.toRoman(5));
        assertEquals("VI", PotionsRow.toRoman(6));
        assertEquals("VII", PotionsRow.toRoman(7));
        assertEquals("VIII", PotionsRow.toRoman(8));
        assertEquals("IX", PotionsRow.toRoman(9));
        assertEquals("X", PotionsRow.toRoman(10));
        assertEquals("X", PotionsRow.toRoman(255));
    }

    @Test
    void durationBlinkUsesSoupTriangleWave() {
        assertEquals(0.0f, PotionsRenderer.blinkFactor(0L), 0.0001f);
        assertEquals(0.5f, PotionsRenderer.blinkFactor(62L), 0.01f);
        assertEquals(1.0f, PotionsRenderer.blinkFactor(125L), 0.0001f);
        assertEquals(1.0f, PotionsRenderer.blinkFactor(500L), 0.0001f);
        assertEquals(1.0f, PotionsRenderer.blinkFactor(875L), 0.0001f);
        assertEquals(0.5f, PotionsRenderer.blinkFactor(937L), 0.01f);
        assertEquals(0.0f, PotionsRenderer.blinkFactor(1000L), 0.0001f);
    }
}
