package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The sixth style's kill effect timing (ADR-0123). */
final class Style6KillEffectTest {

    @Test
    void aStrikeRunsOneAndAHalfSeconds() {
        Style6KillEffect.Strike strike = new Style6KillEffect.Strike(Style6KillEffect.Effect.LIGHTNING, 0, 64, 0, 1.8, 1000);
        assertEquals(0.0f, strike.progress(1000));
        assertEquals(0.5f, strike.progress(1750), 1e-6f);
        assertEquals(1.0f, strike.progress(5000));
    }
}
