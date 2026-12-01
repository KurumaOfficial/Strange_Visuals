package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import net.minecraft.world.entity.EquipmentSlot;
import org.junit.jupiter.api.Test;

/** Armor Color: the wear colours, the gradient along the body, and how strongly the colour is pulled in. */
final class ArmorColorFeatureTest {

    @Test
    void wearGoesFromGreenThroughYellowToRed() {
        assertEquals(0x55FF55, ArmorColorFeature.wearColor(1.0f));
        assertEquals(0xFFFF55, ArmorColorFeature.wearColor(0.5f));
        assertEquals(0xFF5555, ArmorColorFeature.wearColor(0.0f));
        assertEquals(0xFF5555, ArmorColorFeature.wearColor(-0.4f));
        assertEquals(0x55FF55, ArmorColorFeature.wearColor(3.0f));
        // A quarter left sits halfway between red and yellow.
        assertEquals(0xFFAA55, ArmorColorFeature.wearColor(0.25f));
    }

    @Test
    void theGradientRunsFromTheHelmetToTheBoots() {
        int from = 0x000000;
        int to = 0xFFFFFF;
        assertEquals(from, ArmorColorFeature.gradient(EquipmentSlot.HEAD, 12.3, 0.0f, from, to));
        assertEquals(to, ArmorColorFeature.gradient(EquipmentSlot.FEET, 12.3, 0.0f, from, to));
        assertEquals(0x555555, ArmorColorFeature.gradient(EquipmentSlot.CHEST, 0.0, 0.0f, from, to));
        assertEquals(0xAAAAAA, ArmorColorFeature.gradient(EquipmentSlot.LEGS, 0.0, 0.0f, from, to));
    }

    @Test
    void aShimmeringGradientRunsBackAndForthAndKeepsTheSlotsApart() {
        int earlier = ArmorColorFeature.gradient(EquipmentSlot.CHEST, 0.0, 1.0f, 0x000000, 0xFFFFFF);
        int later = ArmorColorFeature.gradient(EquipmentSlot.CHEST, 0.5, 1.0f, 0x000000, 0xFFFFFF);
        assertTrue(later != earlier);
        // After a full out-and-back cycle (two seconds at speed one) the colour is the same again.
        assertEquals(earlier, ArmorColorFeature.gradient(EquipmentSlot.CHEST, 2.0, 1.0f, 0x000000, 0xFFFFFF));
        assertTrue(ArmorColorFeature.gradient(EquipmentSlot.HEAD, 0.3, 1.0f, 0x000000, 0xFFFFFF)
            != ArmorColorFeature.gradient(EquipmentSlot.FEET, 0.3, 1.0f, 0x000000, 0xFFFFFF));
    }

    @Test
    void strengthPullsTheColourInAndKeepsTheAlpha() {
        assertEquals(0xFFFFFFFF, ArmorColorFeature.strengthen(0xFFFFFFFF, 0x336699, 0.0f));
        assertEquals(0xFF336699, ArmorColorFeature.strengthen(0xFFFFFFFF, 0x336699, 1.0f));
        assertEquals(0x80336699, ArmorColorFeature.strengthen(0x80FFFFFF, 0x336699, 1.0f));
        // Half way between white and the colour, multiplied into a grey base.
        int half = ArmorColorFeature.strengthen(0xFF808080, 0x000000, 0.5f);
        assertEquals(0xFF404040, half);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theModeDecidesWhichSettingsShow() {
        ArmorColorFeature feature = new ArmorColorFeature();
        var mode = (EnumSetting<ArmorColorFeature.Mode>) feature.setting("mode").orElseThrow();
        assertEquals(ArmorColorFeature.Mode.STATIC, mode.value());
        assertTrue(feature.setting("color").orElseThrow().isVisible());
        assertFalse(feature.setting("endcolor").orElseThrow().isVisible());
        assertFalse(feature.setting("shimmerspeed").orElseThrow().isVisible());
        mode.set(ArmorColorFeature.Mode.GRADIENT);
        assertTrue(feature.setting("endcolor").orElseThrow().isVisible());
        assertTrue(feature.setting("shimmer").orElseThrow().isVisible());
        mode.set(ArmorColorFeature.Mode.DURABILITY);
        assertFalse(feature.setting("color").orElseThrow().isVisible());
        assertFalse(feature.setting("whose").orElseThrow().isVisible());
        assertTrue(feature.setting("strength").orElseThrow().isVisible());
    }
}
