package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class Style4TargetEspTest {

    @Test
    void hitFlashStartsFromTheLastValueAndFadesAtTheConfiguredTime() {
        float previous = 0.6f;
        assertEquals(previous, Style4TargetEsp.flashFactor(0, 800, 0.5f, previous));
        assertTrue(Style4TargetEsp.flashFactor(100, 800, 0.5f, 0f) > 0f);
        assertEquals(1f, Style4TargetEsp.flashFactor(400, 800, 0.5f, 0f));
        assertEquals(0.875f, Style4TargetEsp.flashFactor(600, 800, 0.5f, 0f));
        assertEquals(0f, Style4TargetEsp.flashFactor(800, 800, 0.5f, 0f));
        assertEquals(1f, Style4TargetEsp.flashFactor(160, 800, 0.2f, 0f));
    }
}
