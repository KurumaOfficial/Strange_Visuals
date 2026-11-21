package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SystemJumpWavesTest {

    @Test
    void waveAppliesBothOpacityRampsAtTheConfiguredTimes() {
        assertEquals(0f, SystemJumpWaves.opacity(0f, 1000f, 150f, 300f));
        assertEquals(0.5f * (float) Math.pow(0.925, 0.6), SystemJumpWaves.opacity(75f, 1000f, 150f, 300f), 1e-6f);
        assertEquals(0.5f * (float) Math.pow(0.15, 0.6), SystemJumpWaves.opacity(850f, 1000f, 150f, 300f), 1e-6f);
        assertEquals(0f, SystemJumpWaves.opacity(1000f, 1000f, 150f, 300f));
        assertTrue(SystemJumpWaves.opacity(300f, 600f, 500f, 400f) < SystemJumpWaves.opacity(300f, 600f, 200f, 300f));
    }
}
