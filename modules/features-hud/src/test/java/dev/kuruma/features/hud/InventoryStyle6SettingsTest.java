package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class InventoryStyle6SettingsTest {

    @Test
    void thePanelAndSlotsAreIndependentAndKeepTheReferenceDefaults() {
        InventoryFeature inventory = new InventoryFeature(null);
        assertTrue(inventory.showHeader());
        assertTrue(inventory.style6Background());
        assertFalse(inventory.style6SlotBackground());

        booleanSetting(inventory, "style6slotbackground").set(true);
        assertTrue(inventory.style6Background());
        assertTrue(inventory.style6SlotBackground());

        booleanSetting(inventory, "style6background").set(false);
        assertFalse(inventory.style6Background());
        assertTrue(inventory.style6SlotBackground());
    }

    @Test
    void inventoryScaleUsesFiniteStepsWithinTheStyle6Range() {
        InventoryFeature inventory = new InventoryFeature(null);
        var scale = (FloatSetting) inventory.setting("style6scale").orElseThrow();
        assertEquals(1.0f, inventory.style6Scale());
        assertFalse(scale.isVisible());

        scale.set(1.63f);
        assertEquals(1.6f, inventory.style6Scale());
        scale.set(0.5f);
        assertEquals(0.8f, inventory.style6Scale());
        scale.set(3.0f);
        assertEquals(2.0f, inventory.style6Scale());
    }

    private static BooleanSetting booleanSetting(InventoryFeature inventory, String id) {
        return (BooleanSetting) inventory.setting(id).orElseThrow();
    }
}
