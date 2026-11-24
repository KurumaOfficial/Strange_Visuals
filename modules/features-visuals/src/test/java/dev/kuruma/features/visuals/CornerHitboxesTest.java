package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

/** The sixth style's hitbox view against the reference's strokes, arrow and settings. */
final class CornerHitboxesTest {

    @Test
    void cornerStrokesAreAQuarterOfTheSettingAndTheArrowHeadATenth() {
        assertEquals(0.125f, CornerHitboxes.cornerStroke(0.5f), 1e-6f);
        assertEquals(0.25f, CornerHitboxes.cornerStroke(1.0f), 1e-6f);
        assertEquals(0.2f, CornerHitboxes.headSize(CornerHitboxes.ARROW_LENGTH), 1e-6f);
        assertEquals(0.1f, CornerHitboxes.headSize(0.3), 1e-6f);
        assertEquals(1.0f, CornerHitboxes.headSize(40), 1e-6f);
        assertEquals(0x40, CornerHitboxes.FILL_ALPHA);
        assertEquals(2.0f, CornerHitboxes.WIDTH);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSixthStyleSettingsFollowTheReference() {
        HitboxesFeature feature = new HitboxesFeature();
        var variant = (EnumSetting<HitboxesFeature.Variant>) feature.setting("variant").orElseThrow();
        var mode = (EnumSetting<HitboxesFeature.OutlineMode>) feature.setting("style6mode").orElseThrow();
        var corner = (FloatSetting) feature.setting("style6cornerlength").orElseThrow();
        var look = (BooleanSetting) feature.setting("style6looklines").orElseThrow();
        var fill = (BooleanSetting) feature.setting("style6fill").orElseThrow();
        var client = (BooleanSetting) feature.setting("style6clientcolor").orElseThrow();
        var color = (ColorSetting) feature.setting("style6color").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(HitboxesFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        assertEquals(HitboxesFeature.OutlineMode.NORMAL, mode.value());
        assertFalse(corner.isVisible());
        mode.set(HitboxesFeature.OutlineMode.CORNERS);
        assertTrue(corner.isVisible());
        assertEquals(0.5f, corner.get());
        corner.set(0.03f);
        assertEquals(0.1f, corner.get(), 1e-6f);
        assertFalse(look.get());
        assertTrue(fill.get());
        assertTrue(client.get());
        assertFalse(color.isVisible());
        client.set(false);
        assertTrue(color.isVisible());
        assertEquals(0xFFFFFFFF, color.get());
    }
}
