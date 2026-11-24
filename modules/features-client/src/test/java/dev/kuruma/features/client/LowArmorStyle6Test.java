package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The sixth style's armor warnings: once per fall, re-armed above the threshold, two seconds apart. */
final class LowArmorStyle6Test {

    @Test
    void aPieceWarnsOncePerFallAndWarningsKeepTwoSecondsApart() {
        boolean[] warned = new boolean[4];
        assertEquals(20.0f, LowArmorNotifyFeature.percentLeft(100, 80), 1e-4f);
        assertFalse(LowArmorNotifyFeature.style6Warn(warned, 0, 20.5f, 20, 10_000, 0));
        assertTrue(LowArmorNotifyFeature.style6Warn(warned, 0, 20.0f, 20, 10_000, 0));
        assertFalse(LowArmorNotifyFeature.style6Warn(warned, 0, 10.0f, 20, 20_000, 10_000));
        assertFalse(LowArmorNotifyFeature.style6Warn(warned, 1, 5.0f, 20, 11_000, 10_000));
        assertTrue(LowArmorNotifyFeature.style6Warn(warned, 1, 5.0f, 20, 12_001, 10_000));
        assertFalse(LowArmorNotifyFeature.style6Warn(warned, 0, 50.0f, 20, 30_000, 12_001));
        assertTrue(LowArmorNotifyFeature.style6Warn(warned, 0, 19.0f, 20, 30_000, 12_001));
    }

    @Test
    void theSixthStyleThresholdFollowsTheReference() {
        LowArmorNotifyFeature feature = new LowArmorNotifyFeature();
        var threshold = feature.setting("style6threshold").orElseThrow();
        assertEquals(20, threshold.value());
        assertFalse(threshold.isVisible());
        @SuppressWarnings("unchecked")
        var variant = (dev.kuruma.api.setting.EnumSetting<LowArmorNotifyFeature.Variant>) feature.setting("variant").orElseThrow();
        variant.set(LowArmorNotifyFeature.Variant.STYLE6);
        assertTrue(threshold.isVisible());
        assertFalse(feature.setting("interval").orElseThrow().isVisible());
    }
}
