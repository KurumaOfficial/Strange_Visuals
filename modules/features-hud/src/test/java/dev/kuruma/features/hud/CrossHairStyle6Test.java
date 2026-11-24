package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.CrossHairView;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

/** The sixth style's cross against the reference's settings. */
final class CrossHairStyle6Test {

    @Test
    void theSixthStyleIsNeitherSoupNorStrange() {
        assertFalse(CrossHairView.Style.STYLE6.strange());
        assertTrue(CrossHairView.Style.LINES.strange());
        assertTrue(CrossHairView.Style.BRACKETS.strange());
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSettingsFollowTheReferenceAndTheValueIsReused() {
        CrossHairFeature feature = new CrossHairFeature();
        var style = (EnumSetting<CrossHairView.Style>) feature.setting("style").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        assertTrue(feature.setting("attackindent").orElseThrow().isVisible());
        style.set(CrossHairView.Style.STYLE6);
        assertTrue(group.isVisible());
        assertFalse(feature.setting("attackindent").orElseThrow().isVisible());
        assertFalse(feature.setting("colormode").orElseThrow().isVisible());
        var length = (FloatSetting) feature.setting("style6length").orElseThrow();
        CrossHairView.PlainCross cross = feature.plainCross();
        assertEquals(new CrossHairView.PlainCross(3, 1, 0, true, false, true, false, 0xFFFFFFFF), cross);
        assertSame(cross, feature.plainCross());
        length.set(7.4f);
        assertEquals(7.0f, feature.plainCross().length());
        length.set(40);
        assertEquals(15.0f, feature.plainCross().length());
        var thickness = (FloatSetting) feature.setting("style6thickness").orElseThrow();
        thickness.set(0);
        assertEquals(1.0f, feature.plainCross().thickness());
        assertTrue(feature.setting("style6color").orElseThrow().isVisible());
    }
}
