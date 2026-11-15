package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TargetHudFeatureTest {

    @Test
    void healthIsShownWithOneDecimal() {
        assertEquals("20.0", TargetHudFeature.health(20.0f));
        assertEquals("7.5", TargetHudFeature.health(7.5f));
        assertEquals("0.0", TargetHudFeature.health(0.0f));
        assertEquals("19.9", TargetHudFeature.health(19.94f));
    }

    @Test
    void aFractionBelowOneKeepsItsZero() {
        assertEquals("0.1", TargetHudFeature.health(0.05f));
        assertEquals("1.0", TargetHudFeature.health(0.95f));
    }
}
