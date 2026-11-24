package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Style 6's TNT timer: no danger above four seconds, full red at the blast, one decimal of seconds. */
class TntTimerFeatureTest {

    @Test
    void dangerAndColourFollowPulse() {
        assertEquals(0f, TntTimerFeature.danger(4f));
        assertEquals(0f, TntTimerFeature.danger(10f));
        assertEquals(0.5f, TntTimerFeature.danger(2f));
        assertEquals(1f, TntTimerFeature.danger(-1f));
        assertEquals(0xFFFFFFFF, TntTimerFeature.color(0f));
        assertEquals(0xFFFF0000, TntTimerFeature.color(1f));
        assertEquals(0xFFFF8080, TntTimerFeature.color(0.5f));
        assertEquals("3.5s", TntTimerFeature.label(3.5f));
        assertEquals("0.0s", TntTimerFeature.label(-0.2f));
    }
}
