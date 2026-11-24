package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.setting.EnumSetting;
import org.junit.jupiter.api.Test;

/** The sixth style's player list against the reference's settings. */
final class TabListStyle6Test {

    @Test
    @SuppressWarnings("unchecked")
    void theSettingsFollowTheReference() {
        TabListFeature feature = new TabListFeature();
        var variant = (EnumSetting<TabListFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        assertTrue(feature.setting("friends").orElseThrow().isVisible());
        variant.set(TabListFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        assertFalse(feature.setting("friends").orElseThrow().isVisible());
        assertEquals(true, feature.setting("style6self").orElseThrow().value());
        assertEquals(true, feature.setting("style6friends").orElseThrow().value());
        assertEquals(0xFF00E676, feature.setting("style6friendcolor").orElseThrow().value());
        assertEquals(true, feature.setting("style6heads").orElseThrow().value());
        assertEquals(OverrideSlots.TabPing.NUMBERS, feature.setting("style6ping").orElseThrow().value());
        assertEquals(true, feature.setting("style6friendsfirst").orElseThrow().value());
        assertEquals(false, feature.setting("style6hideheader").orElseThrow().value());
        assertEquals(false, feature.setting("style6hidefooter").orElseThrow().value());
        assertEquals(0x4800E676, TabListFeature.background(0xFF00E676));
    }
}
