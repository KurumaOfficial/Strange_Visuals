package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.GroupSetting;
import org.junit.jupiter.api.Test;

final class PearlTrailTest {

    @Test
    void pearlTrailStartsOffAndHasItsOwnAppearanceSettings() {
        var feature = new TrailsFeature();
        var pearls = (GroupSetting) feature.setting("style4pearls").orElseThrow();
        var rainbow = (BooleanSetting) feature.setting("pearlrainbow").orElseThrow();
        var color = (ColorSetting) feature.setting("pearlcolor").orElseThrow();
        assertTrue(pearls.hasToggle());
        assertFalse(pearls.get());
        assertEquals(8, pearls.children().size());
        assertEquals(0xFF78B3FF, color.get());
        assertEquals(pearls, color.group().orElseThrow());
        assertTrue(color.isVisible());
        rainbow.set(true);
        assertFalse(color.isVisible());
        assertFalse(pearls.get());
    }
}
