package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FogBlurFocusTest {

    @Test
    void theFocusFollowsItsTargetSmoothly() {
        assertEquals(10.0f, FogBlurFeature.follow(Float.NaN, 10.0f, 0.016f), 0);
        assertEquals(5.0f, FogBlurFeature.follow(5.0f, 20.0f, 0.0f), 1e-6f);
        float step = FogBlurFeature.follow(5.0f, 20.0f, 0.016f);
        assertTrue(step > 5.0f && step < 20.0f);
        assertEquals(20.0f, FogBlurFeature.follow(5.0f, 20.0f, 10.0f), 1e-3f);
    }
}
