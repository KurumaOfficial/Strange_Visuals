package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class CameraTweaksFeatureTest {

    @Test
    void positionDelayDependsOnElapsedTimeAndSupportsBothEndpoints() {
        assertEquals(0.04f, CameraTweaksFeature.frameWeight(0.04f, 1.0 / 60), 0.000001f);
        assertEquals(0.0f, CameraTweaksFeature.frameWeight(0.0f, 0.05));
        assertEquals(1.0f, CameraTweaksFeature.frameWeight(1.0f, 0.001));
        float one = CameraTweaksFeature.frameWeight(0.6f, 1.0 / 60);
        float half = CameraTweaksFeature.frameWeight(0.6f, 1.0 / 120);
        assertEquals(one, half + (1.0f - half) * half, 0.000001f);
    }

    @Test
    void thirdPersonDistanceSettlesWithoutOvershooting() {
        float shortFrame = CameraTweaksFeature.soften(0.0f, 6.0f, 0.3f, 0.01);
        assertTrue(shortFrame > 0 && shortFrame < 6);
        float twoFrames = CameraTweaksFeature.soften(shortFrame, 6.0f, 0.3f, 0.01);
        assertEquals(CameraTweaksFeature.soften(0.0f, 6.0f, 0.3f, 0.02), twoFrames, 0.000001f);
        assertEquals(-1.0f, CameraTweaksFeature.soften(6.0f, -1.0f, 0.3f, 2.0));
    }
}
