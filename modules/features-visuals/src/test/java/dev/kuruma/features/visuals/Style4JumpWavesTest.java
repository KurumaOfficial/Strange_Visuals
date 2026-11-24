package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Style4JumpWavesTest {

    @Test
    void waveAppliesBothOpacityRampsAtTheConfiguredTimes() {
        assertEquals(0f, Style4JumpWaves.opacity(0f, 1000f, 150f, 300f));
        assertEquals(0.5f * (float) Math.pow(0.925, 0.6), Style4JumpWaves.opacity(75f, 1000f, 150f, 300f), 1e-6f);
        assertEquals(0.5f * (float) Math.pow(0.15, 0.6), Style4JumpWaves.opacity(850f, 1000f, 150f, 300f), 1e-6f);
        assertEquals(0f, Style4JumpWaves.opacity(1000f, 1000f, 150f, 300f));
        assertTrue(Style4JumpWaves.opacity(300f, 600f, 500f, 400f) < Style4JumpWaves.opacity(300f, 600f, 200f, 300f));
    }
}
