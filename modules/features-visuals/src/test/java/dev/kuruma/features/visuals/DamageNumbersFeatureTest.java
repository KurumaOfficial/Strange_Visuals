package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class DamageNumbersFeatureTest {

    @Test
    void displaysOnlyObservedHealthLossFromConfirmedHits() {
        assertEquals(4, DamageNumbersFeature.damage(true, false, false, 20.0f, 15.6f));
        assertEquals(1, DamageNumbersFeature.damage(true, false, true, 10.0f, 9.75f));
        assertEquals(2, DamageNumbersFeature.damage(true, true, false, 2.0f, 0.0f));
        assertEquals(0, DamageNumbersFeature.damage(true, true, true, 20.0f, 0.0f));
        assertEquals(0, DamageNumbersFeature.damage(false, false, false, 20.0f, 18.0f));
        assertEquals(0, DamageNumbersFeature.damage(true, false, false, 20.0f, 20.0f));
        assertEquals(0, DamageNumbersFeature.damage(true, false, false, 20.0f, Float.NaN));
    }

    @Test
    void clearsProtrudingModelsAndPreservesHalfTheNearDistance() {
        assertEquals(0.56, DamageNumbersFeature.surfaceOffset(2.25) * 1.5, 1.0e-9);
        assertEquals(0.56, DamageNumbersFeature.surfaceOffset(9.0) * 3.0, 1.0e-9);
        assertEquals(0.5, DamageNumbersFeature.surfaceOffset(0.25));
        assertEquals(0.5, DamageNumbersFeature.surfaceOffset(0.0));
    }

    @Test
    void usesTheReferenceFadeAndOvershootingScale() {
        assertEquals(0.0f, DamageNumbersFeature.opacity(0.0f));
        assertEquals(0.875f, DamageNumbersFeature.opacity(0.06f), 1.0e-6f);
        assertEquals(1.0f, DamageNumbersFeature.opacity(0.12f));
        assertEquals(1.0f, DamageNumbersFeature.opacity(0.72f));
        assertEquals(0.125f, DamageNumbersFeature.opacity(0.86f), 1.0e-6f);
        assertEquals(0.0f, DamageNumbersFeature.opacity(1.0f), 1.0e-6f);
        assertEquals(0.45f, DamageNumbersFeature.scaleAt(0.0f));
        assertTrue(DamageNumbersFeature.scaleAt(0.10f) > 1.0f);
        assertEquals(1.0f, DamageNumbersFeature.scaleAt(0.18f));
    }

    @Test
    void startsDisabledWithTheReferenceVisualDefaults() {
        var feature = new DamageNumbersFeature();
        var duration = (FloatSetting) feature.setting("duration").orElseThrow();
        var theme = (BooleanSetting) feature.setting("themecolor").orElseThrow();
        var color = feature.setting("color").orElseThrow();
        assertFalse(feature.enabledByDefault());
        assertEquals(0.032f, feature.setting("size").orElseThrow().value());
        assertEquals(850.0f, duration.get());
        assertEquals(0.42f, feature.setting("rise").orElseThrow().value());
        assertEquals(0xFFFFFFFF, color.value());
        assertEquals(true, feature.setting("criticalcolor").orElseThrow().value());
        duration.set(866.0f);
        assertEquals(850.0f, duration.get());
        theme.set(true);
        assertFalse(color.isVisible());
    }
}
