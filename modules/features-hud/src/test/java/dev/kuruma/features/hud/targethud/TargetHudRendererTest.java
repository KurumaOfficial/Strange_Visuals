package dev.kuruma.features.hud.targethud;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TargetHudRendererTest {
    @Test
    void particleDepthFactorMatchesSoup() {
        assertEquals(1.0f, TargetHudRenderer.particleDepthFactor(0.0f), 1.0e-6);
        assertEquals(0.95f, TargetHudRenderer.particleDepthFactor(0.5f), 1.0e-6);
        assertEquals(0.9f, TargetHudRenderer.particleDepthFactor(1.0f), 1.0e-6);
    }
}
