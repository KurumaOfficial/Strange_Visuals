package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.IntSetting;
import org.junit.jupiter.api.Test;

/** The seventh style's hurt flash against the reference's numbers and settings (ADR-0434). */
final class Style7HitColorTest {

    @Test
    void theFlashRisesAtFifteenAndFallsAtEightASecond() {
        assertEquals(0.15f, HitColorFeature.hurtStep(0.0f, true, 0.01f), 1e-6f);
        assertEquals(0.92f, HitColorFeature.hurtStep(1.0f, false, 0.01f), 1e-6f);
        assertEquals(1.0f, HitColorFeature.hurtStep(0.2f, true, 0.5f), 1e-6f);
        assertEquals(0.0f, HitColorFeature.hurtStep(0.2f, false, 2.0f), 1e-6f);
        assertEquals(0.4f, HitColorFeature.hurtStep(0.4f, true, -1.0f), 1e-6f);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSettingsFollowTheReference() {
        HitColorFeature feature = new HitColorFeature();
        var variant = (EnumSetting<HitColorFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style7").orElseThrow();
        var client = (BooleanSetting) feature.setting("style7clientcolor").orElseThrow();
        var color = (ColorSetting) feature.setting("style7color").orElseThrow();
        var alpha = (IntSetting) feature.setting("style7alpha").orElseThrow();
        var smooth = (BooleanSetting) feature.setting("style7smooth").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(HitColorFeature.Variant.STYLE7);
        assertTrue(group.isVisible());
        assertFalse(client.get());
        assertEquals(0xFFFF0000, color.get());
        assertEquals(255, alpha.get());
        assertFalse(smooth.get());
        assertEquals(0xFFFF0000, feature.color());
        alpha.set(128);
        assertEquals(0x80FF0000, feature.color());
        assertFalse(feature.smooth());
        smooth.set(true);
        assertTrue(feature.smooth());
        client.set(true);
        assertFalse(color.isVisible());
        // the flash is the overlay's: no fading tint after one's own hits
        assertNull(feature.forEntity(null));
    }
}
