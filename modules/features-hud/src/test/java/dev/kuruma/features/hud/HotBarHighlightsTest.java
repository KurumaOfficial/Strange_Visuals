package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.IntSetting;
import org.junit.jupiter.api.Test;

class HotBarHighlightsTest {

    @Test
    void potionHighlightsAreOptInAndHaveIndependentColors() {
        var feature = new HotBarFeature();
        var highlight = (BooleanSetting) feature.setting("highlightitems").orElseThrow();
        var beneficial = (BooleanSetting) feature.setting("highlightbeneficialpotions").orElseThrow();
        var harmful = (BooleanSetting) feature.setting("highlightharmfulpotions").orElseThrow();
        var beneficialColor = (ColorSetting) feature.setting("highlightbeneficialcolor").orElseThrow();
        var harmfulColor = (ColorSetting) feature.setting("highlightharmfulcolor").orElseThrow();
        var opacity = (IntSetting) feature.setting("highlightpotionalpha").orElseThrow();

        assertFalse(feature.highlightItems());
        assertFalse(beneficial.isVisible());
        highlight.set(true);
        assertTrue(beneficial.isVisible());
        assertTrue(harmful.isVisible());
        assertFalse(beneficialColor.isVisible());
        assertFalse(harmfulColor.isVisible());
        assertFalse(opacity.isVisible());
        assertEquals(-1, feature.beneficialPotionColor());
        assertEquals(-1, feature.harmfulPotionColor());

        beneficial.set(true);
        assertTrue(beneficialColor.isVisible());
        assertFalse(harmfulColor.isVisible());
        assertTrue(opacity.isVisible());
        assertEquals(0x64FF64, feature.beneficialPotionColor());
        harmful.set(true);
        assertTrue(harmfulColor.isVisible());
        assertEquals(0xFF6464, feature.harmfulPotionColor());
        harmfulColor.set(0xFF563412);
        assertEquals(0x563412, feature.harmfulPotionColor());
        assertEquals(0x64FF64, feature.beneficialPotionColor());
    }

    @Test
    void opacityIsConstantByDefaultAndAnimationStaysWithinItsBounds() {
        var feature = new HotBarFeature();
        var opacity = (IntSetting) feature.setting("highlightpotionalpha").orElseThrow();
        var pulse = (BooleanSetting) feature.setting("highlightpotionanimate").orElseThrow();
        assertFalse(pulse.get());
        assertEquals(170, feature.potionHighlightAlpha(157));

        opacity.set(120);
        assertEquals(120, feature.potionHighlightAlpha(157));
        pulse.set(true);
        assertEquals(60, feature.potionHighlightAlpha(471));
        assertEquals(179, feature.potionHighlightAlpha(157));
        opacity.set(0);
        assertEquals(0, feature.potionHighlightAlpha(157));
    }
}
