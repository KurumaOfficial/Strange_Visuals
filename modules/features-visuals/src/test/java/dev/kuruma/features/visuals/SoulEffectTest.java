package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SoulEffectTest {

    @Test
    void soulRisesEasingOut() {
        assertEquals(0.0f, SoulEffect.easeOutCubic(0.0f), 1e-6f);
        assertEquals(0.875f, SoulEffect.easeOutCubic(0.5f), 1e-6f);
        assertEquals(1.0f, SoulEffect.easeOutCubic(1.0f), 1e-6f);
    }

    @Test
    void soulHoldsItsOpacityThenFadesBetweenSixtyTwoAndNinetyFourPercent() {
        assertEquals(0.65f, SoulEffect.opacity(0.0f), 1e-6f);
        assertEquals(0.65f, SoulEffect.opacity(0.62f), 1e-6f);
        assertEquals(0.325f, SoulEffect.opacity(0.78f), 1e-5f);
        assertEquals(0.0f, SoulEffect.opacity(0.94f), 1e-6f);
        assertEquals(0.0f, SoulEffect.opacity(1.0f), 1e-6f);
        assertEquals(0.5f, SoulEffect.smootherStep(0.5f), 1e-6f);
    }
}
