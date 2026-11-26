package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import org.junit.jupiter.api.Test;

class ThemeDesignTest {

    @Test
    void menuAndHudDesignsChangeIndependentlyOfTheClientPalette() {
        ThemeFeature theme = new ThemeFeature();
        var palette = theme.palette();

        assertEquals(DesignPreset.NATIVE, theme.guiDesign());
        assertEquals(DesignPreset.NATIVE, theme.hudDesign());
        choose(theme, "guidesign", DesignPreset.STYLE4);
        choose(theme, "huddesign", DesignPreset.STYLE2);

        assertEquals(DesignPreset.STYLE4, theme.guiDesign());
        assertEquals(DesignPreset.STYLE2, theme.hudDesign());
        assertSame(palette, theme.palette());
    }

    @Test
    @SuppressWarnings("unchecked")
    void style5HudLookShowsForTheStyle5DesignAndKeepsItsChoice() {
        ThemeFeature theme = new ThemeFeature();
        assertEquals(ClientTheme.Style5HudVariant.CARD, theme.style5HudVariant());
        assertEquals(ClientTheme.Style5HudShape.ROUNDED, theme.style5HudShape());
        assertFalse(theme.setting("style5hud").orElseThrow().isVisible());

        choose(theme, "huddesign", DesignPreset.STYLE5);
        assertTrue(theme.setting("style5hud").orElseThrow().isVisible());
        ((EnumSetting<ClientTheme.Style5HudVariant>) theme.setting("style5hudstyle").orElseThrow())
            .set(ClientTheme.Style5HudVariant.NEON);
        ((EnumSetting<ClientTheme.Style5HudShape>) theme.setting("style5hudshape").orElseThrow())
            .set(ClientTheme.Style5HudShape.PILL);

        assertEquals(ClientTheme.Style5HudVariant.NEON, theme.style5HudVariant());
        assertEquals(ClientTheme.Style5HudShape.PILL, theme.style5HudShape());
    }

    @Test
    @SuppressWarnings("unchecked")
    void style7HasItsOwnPresetsAndRetainsTheCustomColor() {
        ThemeFeature theme = new ThemeFeature();
        var basePalette = theme.palette();
        var group = theme.setting("style7colors").orElseThrow();
        var preset = (EnumSetting<ThemeFeature.Style7Preset>) theme.setting("style7preset").orElseThrow();
        var custom = (ColorSetting) theme.setting("style7customcolor").orElseThrow();

        assertEquals(0xFFFFFFFF, theme.style7Color());
        assertFalse(group.isVisible());
        choose(theme, "guidesign", DesignPreset.STYLE7);
        assertTrue(group.isVisible());
        assertFalse(custom.isVisible());
        preset.set(ThemeFeature.Style7Preset.BLUE);
        assertEquals(0xFF3C80FF, theme.style7Color());
        preset.set(ThemeFeature.Style7Preset.CUSTOM);
        assertTrue(custom.isVisible());
        custom.set(0x52345678);
        assertEquals(0xFF345678, theme.style7Color());
        assertSame(basePalette, theme.palette());

        choose(theme, "guidesign", DesignPreset.STYLE4);
        assertFalse(group.isVisible());
        choose(theme, "huddesign", DesignPreset.STYLE7);
        assertTrue(group.isVisible());
        preset.set(ThemeFeature.Style7Preset.AMBER);
        assertEquals(0xFFFFB52E, theme.style7Color());
        preset.set(ThemeFeature.Style7Preset.CUSTOM);
        assertEquals(0xFF345678, theme.style7Color());
    }

    @SuppressWarnings("unchecked")
    private static void choose(ThemeFeature theme, String id, DesignPreset design) {
        ((EnumSetting<DesignPreset>) theme.setting(id).orElseThrow()).set(design);
    }
}
