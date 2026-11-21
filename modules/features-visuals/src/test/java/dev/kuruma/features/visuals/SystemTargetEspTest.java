package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class SystemTargetEspTest {

    @Test
    void hitFlashStartsFromTheLastValueAndFadesAtTheConfiguredTime() {
        float previous = 0.6f;
        assertEquals(previous, SystemTargetEsp.flashFactor(0, 800, 0.5f, previous));
        assertTrue(SystemTargetEsp.flashFactor(100, 800, 0.5f, 0f) > 0f);
        assertEquals(1f, SystemTargetEsp.flashFactor(400, 800, 0.5f, 0f));
        assertEquals(0.875f, SystemTargetEsp.flashFactor(600, 800, 0.5f, 0f));
        assertEquals(0f, SystemTargetEsp.flashFactor(800, 800, 0.5f, 0f));
        assertEquals(1f, SystemTargetEsp.flashFactor(160, 800, 0.2f, 0f));
    }
}
