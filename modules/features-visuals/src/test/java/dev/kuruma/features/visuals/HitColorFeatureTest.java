package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.IntSetting;
import org.junit.jupiter.api.Test;

final class HitColorFeatureTest {

    @Test
    void startsAtTheReferenceStrengthAndFadesAfterTheHold() {
        assertEquals(0.85f, HitColorFeature.strength(0));
        assertEquals(1.0f, HitColorFeature.strength(250_000_000L));
        assertEquals(0.82f, HitColorFeature.strength(266_666_667L), 1.0e-6f);
        assertTrue(HitColorFeature.strength(500_000_000L) < HitColorFeature.strength(450_000_000L));
        assertEquals(0.0f, HitColorFeature.strength(850_000_000L));
    }

    @Test
    void preservesModelAlphaAndUsesTheConfiguredColorAlphaAndOpacity() {
        assertEquals(0x7F808000, HitColorFeature.tint(0x7FFF0000, 0xFF00FF00, 0.5f));
        assertEquals(0x00123456, HitColorFeature.tint(0x00123456, 0xFFFFFFFF, 1.0f));
        assertEquals(0x7F123456, HitColorFeature.tint(0x7F123456, 0xFFFFFFFF, 0.0f));
        assertEquals(0.0f, HitColorFeature.factor(250_000_000L, 0x005FDA8B, 255));
        assertEquals(0.0f, HitColorFeature.factor(250_000_000L, 0xFF5FDA8B, 0));
        assertEquals(128.0f / 255.0f, HitColorFeature.factor(250_000_000L, 0x805FDA8B, 1_000));
        assertEquals(140.0f / 255.0f, HitColorFeature.factor(250_000_000L, 0xFF5FDA8B, 140));
    }

    @Test
    void addsAnOptInFeatureWithTheReferenceDefaults() {
        var feature = new HitColorFeature();
        assertFalse(feature.enabledByDefault());
        assertEquals(0xFF5FDA8B, feature.setting("color").orElseThrow().value());
        assertEquals(false, feature.setting("colorarmor").orElseThrow().value());
        var opacity = (IntSetting) feature.setting("opacity").orElseThrow();
        assertEquals(140, opacity.get());
        assertEquals(0, opacity.min());
        assertEquals(1_000, opacity.max());
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSixthStyleFlattensEveryHurtEntityInItsColour() {
        HitColorFeature feature = new HitColorFeature();
        var variant = (dev.kuruma.api.setting.EnumSetting<HitColorFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertEquals(HitColorFeature.Variant.STANDARD, variant.value());
        assertEquals(false, group.isVisible());
        assertEquals(true, feature.setting("color").orElseThrow().isVisible());
        variant.set(HitColorFeature.Variant.STYLE6);
        assertEquals(true, group.isVisible());
        assertEquals(false, feature.setting("color").orElseThrow().isVisible());
        assertEquals(HitColorFeature.Style6Mode.WHOLE, feature.setting("style6mode").orElseThrow().value());
        assertEquals(true, feature.setting("style6clientcolor").orElseThrow().value());
        var custom = feature.setting("style6color").orElseThrow();
        assertEquals(false, custom.isVisible());
        assertEquals(0xFFFF0000, custom.value());
        assertEquals(true, HitColorFeature.hurtFlash(10, 0));
        assertEquals(true, HitColorFeature.hurtFlash(0, 3));
        assertEquals(false, HitColorFeature.hurtFlash(0, 0));
        assertEquals(0xFF123456, HitColorFeature.silhouetteColor(0x00123456));
        assertEquals(0xFF123456, HitColorFeature.silhouetteColor(0x80123456));
    }
}
