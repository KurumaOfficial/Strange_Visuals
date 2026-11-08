package dev.kuruma.features.hud.cooldowns;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CoolDownsLayoutTest {
    @Test
    void panelMatchesSoupFormula() {
        assertEquals(80, CoolDownsRenderer.panelWidth(0.0f));
        assertEquals(80, CoolDownsRenderer.panelWidth(50.0f));
        assertEquals(90, CoolDownsRenderer.panelWidth(60.0f));
        assertEquals(23, CoolDownsRenderer.panelHeight(0, true));
        assertEquals(7, CoolDownsRenderer.panelHeight(0, false));
        assertEquals(34, CoolDownsRenderer.panelHeight(1, true));
        assertEquals(45, CoolDownsRenderer.panelHeight(2, true));
        assertEquals(18, CoolDownsRenderer.panelHeight(1, false));
    }

    @Test
    void durationUsesClockFormat() {
        assertEquals("0:00", CoolDownsRenderer.formatDuration(0L));
        assertEquals("0:01", CoolDownsRenderer.formatDuration(1_999L));
        assertEquals("0:59", CoolDownsRenderer.formatDuration(59_999L));
        assertEquals("1:00", CoolDownsRenderer.formatDuration(60_000L));
        assertEquals("1:05", CoolDownsRenderer.formatDuration(65_000L));
        assertEquals("12:34", CoolDownsRenderer.formatDuration(754_000L));
    }

    @Test
    void blinkUsesSoupTriangleWave() {
        assertEquals(0.0f, CoolDownsRenderer.blinkFactor(0L), 0.0001f);
        assertEquals(1.0f, CoolDownsRenderer.blinkFactor(125L), 0.0001f);
        assertEquals(1.0f, CoolDownsRenderer.blinkFactor(500L), 0.0001f);
        assertEquals(1.0f, CoolDownsRenderer.blinkFactor(875L), 0.0001f);
        assertEquals(0.0f, CoolDownsRenderer.blinkFactor(1000L), 0.0001f);
    }
}
