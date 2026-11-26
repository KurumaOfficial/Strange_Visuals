package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HitWavesFeatureTest {

    @Test
    void waveLivesUntilItsBandReachesTheRadius() {
        assertEquals(10.0f / 18.0f, HitWavesFeature.duration(10.0f, 18.0f), 1e-7f);
        assertEquals(0.5f, HitWavesFeature.duration(8.0f, 16.0f), 1e-7f);
        assertEquals(9.0f, HitWavesFeature.front(0.5f, 18.0f, 10.0f), 1e-6f);
        assertEquals(10.0f, HitWavesFeature.front(0.9f, 18.0f, 10.0f), 1e-6f);
    }

    @Test
    void waveFadesOverTheLastThirtyFivePercent() {
        float duration = 1.0f;
        assertEquals(1.0f, HitWavesFeature.fadeOut(0.65f, duration), 1e-6f);
        assertEquals(0.5f, HitWavesFeature.fadeOut(0.825f, duration), 1e-6f);
        assertEquals(0.0f, HitWavesFeature.fadeOut(1.0f, duration), 1e-6f);
        assertEquals(1.0f, HitWavesFeature.fadeOut(0.0f, duration), 1e-6f);
    }

    @Test
    void blockLightsWithinOneBlockOfTheBandAndOpaqueColoursCountAsEightTenths() {
        assertEquals(0.8f, HitWavesFeature.blockStrength(255, 4.0f, 4.0f), 1e-6f);
        assertEquals(0.4f, HitWavesFeature.blockStrength(255, 4.5f, 4.0f), 1e-6f);
        assertEquals(0.0f, HitWavesFeature.blockStrength(255, 5.01f, 4.0f), 1e-6f);
        assertEquals(128 / 255.0f * 0.25f, HitWavesFeature.blockStrength(128, 3.25f, 4.0f), 1e-6f);
    }

    @Test
    void fillAndEdgeOpacitiesAndEdgeColour() {
        assertEquals(42, HitWavesFeature.fillAlpha(0.8f));
        assertEquals(204, HitWavesFeature.edgeAlpha(0.8f));
        assertEquals(0xFFFFFF, HitWavesFeature.edgeRgb(0xFFFFFFFF));
        assertEquals(0x50FF3A, HitWavesFeature.edgeRgb(0xFF28E012));
    }
}
