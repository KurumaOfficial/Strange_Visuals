package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** When the saturation row stands where vanilla's air bubbles do, so that they ride a row higher (ADR-0434). */
final class SaturationRowTest {

    @Test
    void theRowIsThereWhenThereIsSomethingToDrawAndVanillaIconsAreShown() {
        assertTrue(SaturationFeature.rowShown(true, false, true, 0.0f));
        assertTrue(SaturationFeature.rowShown(true, false, false, 0.1f));
        assertFalse(SaturationFeature.rowShown(true, false, false, 0.0f));
        // not drawn: a creative player, or bars of a layout standing in for vanilla's
        assertFalse(SaturationFeature.rowShown(false, false, true, 5.0f));
        assertFalse(SaturationFeature.rowShown(true, true, true, 5.0f));
    }
}
