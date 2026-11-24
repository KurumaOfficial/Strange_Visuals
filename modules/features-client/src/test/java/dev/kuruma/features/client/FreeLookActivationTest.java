package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Free look's hold and toggle activation. */
final class FreeLookActivationTest {

    @Test
    void holdFollowsTheKeyAndToggleFlipsOnEachPress() {
        FreeLookFeature feature = new FreeLookFeature();
        assertEquals(FreeLookFeature.Activation.HOLD, feature.setting("activation").orElseThrow().value());
        assertEquals(true, feature.setting("steer").orElseThrow().value());
        assertTrue(feature.active(FreeLookFeature.Activation.HOLD, true, false));
        assertFalse(feature.active(FreeLookFeature.Activation.HOLD, false, true));
        assertTrue(feature.active(FreeLookFeature.Activation.TOGGLE, true, false));
        assertTrue(feature.active(FreeLookFeature.Activation.TOGGLE, true, true));
        assertTrue(feature.active(FreeLookFeature.Activation.TOGGLE, false, true));
        assertFalse(feature.active(FreeLookFeature.Activation.TOGGLE, true, false));
        assertFalse(feature.active(FreeLookFeature.Activation.TOGGLE, false, true));
    }
}
