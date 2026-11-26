package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class HotBarHighlightsTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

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

    @Test
    void individualTintsRequireBothTogglesAndPreserveEachItemsColor() {
        var feature = new HotBarFeature();
        var master = (BooleanSetting) feature.setting("highlightitems").orElseThrow();
        var group = (GroupSetting) feature.setting("highlightindividual").orElseThrow();
        var eye = (BooleanSetting) feature.setting("highlightitem.ender_eye").orElseThrow();
        var tint = (ColorSetting) feature.setting("highlightitem.ender_eye.color").orElseThrow();
        var stack = new ItemStack(Items.ENDER_EYE);

        assertFalse(group.get());
        assertFalse(group.isVisible());
        master.set(true);
        assertTrue(group.isVisible());
        assertFalse(eye.isVisible());
        group.set(true);
        assertTrue(eye.isVisible());
        assertFalse(eye.get());
        assertFalse(tint.isVisible());
        assertEquals(-1L, feature.individualItemHighlight(stack, 0));

        eye.set(true);
        assertTrue(tint.isVisible());
        assertEquals(0xAA64FF64L, feature.individualItemHighlight(stack, 0));
        assertEquals(-1L, feature.individualItemHighlight(new ItemStack(Items.ENDER_PEARL), 0));
        tint.set(0x80123456);
        assertEquals(0x55123456L, feature.individualItemHighlight(stack, 0));
        master.set(false);
        assertEquals(-1L, feature.individualItemHighlight(stack, 0));
        master.set(true);
        assertEquals(0x55123456L, feature.individualItemHighlight(stack, 0));
    }

    @Test
    void itemPulsingUsesItsOwnPeriodAndAlphaBounds() {
        var feature = new HotBarFeature();
        ((BooleanSetting) feature.setting("highlightitems").orElseThrow()).set(true);
        ((GroupSetting) feature.setting("highlightindividual").orElseThrow()).set(true);
        ((BooleanSetting) feature.setting("highlightitem.splash_potion").orElseThrow()).set(true);
        var pulse = (BooleanSetting) feature.setting("highlightitemanimate").orElseThrow();
        var minimum = (IntSetting) feature.setting("highlightitemanimateminimum").orElseThrow();
        var stack = new ItemStack(Items.SPLASH_POTION);

        assertEquals(0xAA70AAFFL, feature.individualItemHighlight(stack, 375));
        assertFalse(minimum.isVisible());
        pulse.set(true);
        assertTrue(minimum.isVisible());
        assertEquals(0xAA70AAFFL, feature.individualItemHighlight(stack, 125));
        assertEquals(0x3370AAFFL, feature.individualItemHighlight(stack, 375));
        minimum.set(0);
        assertEquals(0L, feature.individualItemHighlight(stack, 375) >>> 24);

        var opacity = (IntSetting) feature.setting("highlightitemalpha").orElseThrow();
        var tint = (ColorSetting) feature.setting("highlightitem.splash_potion.color").orElseThrow();
        opacity.set(255);
        tint.set(0xFFFFFFFF);
        assertEquals(0xFFFFFFFFL, feature.individualItemHighlight(stack, 125));
        tint.set(0x00000000);
        assertEquals(0L, feature.individualItemHighlight(stack, 125));
    }
}
