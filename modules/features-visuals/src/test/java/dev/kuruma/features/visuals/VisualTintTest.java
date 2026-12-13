package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.Settings;
import org.junit.jupiter.api.Test;

class VisualTintTest {
    @Test
    void choosingAColourIsReversibleAcrossVariants() {
        Settings settings = Settings.of("example");
        VisualTint tint = new VisualTint(settings);
        BooleanSetting active = (BooleanSetting) settings.list().get(0);
        ColorSetting color = (ColorSetting) settings.list().get(1);
        assertFalse(tint.active());
        assertEquals(0xFF123456, tint.apply(0xFF123456));
        color.set(0xFF00AABB);
        active.set(true);
        assertTrue(tint.active());
        assertEquals(0xFF00AABB, tint.apply(0xFF123456));
        assertEquals(0xFF00AABB, tint.apply(0xFFFFFFFF));
        active.set(false);
        assertEquals(0xFFFFFFFF, tint.apply(0xFFFFFFFF));
    }
}
