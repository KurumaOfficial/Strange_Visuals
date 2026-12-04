package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

/** The seventh style's hitbox view against the reference's numbers and settings (ADR-0431). */
final class Style7BoxesTest {

    @Test
    void theFillIsAQuarterOfTheOpacityAndNeverNothingFromSomething() {
        assertEquals(0x40FFFFFF, Style7Boxes.fillColor(0xFFFFFFFF));
        assertEquals(0x40123456, Style7Boxes.fillColor(0xFE123456));
        assertEquals(0x01123456, Style7Boxes.fillColor(0x01123456));
        assertEquals(0x01123456, Style7Boxes.fillColor(0x02123456));
        assertEquals(0x00123456, Style7Boxes.fillColor(0x00123456));
    }

    @Test
    void theDamageEffectEasesInFasterThanOut() {
        assertEquals(0.14f, Style7Boxes.step(0.0f, true, 0.01f), 1e-6f);
        assertEquals(0.89f, Style7Boxes.step(1.0f, false, 0.01f), 1e-6f);
        assertEquals(1.0f, Style7Boxes.step(0.5f, true, 0.2f), 1e-6f);
        assertEquals(0.0f, Style7Boxes.step(0.5f, false, 1.0f), 1e-6f);
        assertEquals(0.5f, Style7Boxes.step(0.5f, true, -1.0f), 1e-6f);
        assertEquals(0.78f, Style7Boxes.DAMAGE_STRENGTH);
        assertEquals(14.0f, Style7Boxes.FADE_IN_SPEED);
        assertEquals(11.0f, Style7Boxes.FADE_OUT_SPEED);
    }

    @Test
    void theDashesAreSpreadEvenlyAndTheShortEdgeIsWhole() {
        assertEquals(1, Style7Boxes.dashCount(0.3f, 0.2f));
        assertEquals(1, Style7Boxes.dashCount(0.4f, 0.2f));
        // two dashes at least, then one more for every two dash lengths
        assertEquals(2, Style7Boxes.dashCount(0.45f, 0.2f));
        assertEquals(2, Style7Boxes.dashCount(0.7f, 0.2f));
        assertEquals(3, Style7Boxes.dashCount(1.0f, 0.2f));
        assertEquals(5, Style7Boxes.dashCount(1.9f, 0.2f));
        // a dash under a hundredth is a hundredth
        assertEquals(Style7Boxes.dashCount(1.0f, 0.01f), Style7Boxes.dashCount(1.0f, 0.001f));
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSeventhStyleSettingsFollowTheReference() {
        HitboxesFeature feature = new HitboxesFeature();
        var variant = (EnumSetting<HitboxesFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style7").orElseThrow();
        var client = (BooleanSetting) feature.setting("style7clientcolor").orElseThrow();
        var color = (ColorSetting) feature.setting("style7color").orElseThrow();
        var onlyPlayers = (BooleanSetting) feature.setting("style7onlyplayers").orElseThrow();
        var damage = (BooleanSetting) feature.setting("style7damage").orElseThrow();
        var fill = (BooleanSetting) feature.setting("style7fill").orElseThrow();
        var outline = (EnumSetting<Style7Boxes.Outline>) feature.setting("style7outline").orElseThrow();
        var width = (FloatSetting) feature.setting("style7width").orElseThrow();
        var gap = (FloatSetting) feature.setting("style7gap").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(HitboxesFeature.Variant.STYLE7);
        assertTrue(group.isVisible());
        assertFalse(client.get());
        assertEquals(0xFFFFFFFF, color.get());
        assertTrue(onlyPlayers.get());
        assertFalse(damage.get());
        assertFalse(fill.get());
        assertEquals(Style7Boxes.Outline.SOLID, outline.value());
        assertEquals(1.0f, width.get());
        assertEquals(0.2f, gap.get(), 1e-6f);
        assertTrue(width.isVisible());
        assertFalse(gap.isVisible());
        outline.set(Style7Boxes.Outline.DASHED);
        assertTrue(gap.isVisible());
        gap.set(0.5f);
        assertEquals(0.35f, gap.get(), 1e-6f);
        gap.set(0.0f);
        assertEquals(0.1f, gap.get(), 1e-6f);
        width.set(9f);
        assertEquals(3.5f, width.get(), 1e-6f);
        outline.set(Style7Boxes.Outline.OFF);
        assertFalse(width.isVisible());
        assertFalse(gap.isVisible());
        client.set(true);
        assertFalse(color.isVisible());
    }
}
