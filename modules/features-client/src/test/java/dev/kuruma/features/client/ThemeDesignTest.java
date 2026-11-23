package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.setting.EnumSetting;
import org.junit.jupiter.api.Test;

class ThemeDesignTest {

    @Test
    void menuAndHudDesignsChangeIndependentlyOfTheClientPalette() {
        ThemeFeature theme = new ThemeFeature();
        var palette = theme.palette();

        assertEquals(DesignPreset.NATIVE, theme.guiDesign());
        assertEquals(DesignPreset.NATIVE, theme.hudDesign());
        choose(theme, "guidesign", DesignPreset.SYSTEM);
        choose(theme, "huddesign", DesignPreset.STRANGE);

        assertEquals(DesignPreset.SYSTEM, theme.guiDesign());
        assertEquals(DesignPreset.STRANGE, theme.hudDesign());
        assertSame(palette, theme.palette());
    }

    @Test
    @SuppressWarnings("unchecked")
    void linkenHudLookShowsForTheLinkenDesignAndKeepsItsChoice() {
        ThemeFeature theme = new ThemeFeature();
        assertEquals(ClientTheme.LinkenHudVariant.CARD, theme.linkenHudVariant());
        assertEquals(ClientTheme.LinkenHudShape.ROUNDED, theme.linkenHudShape());
        assertFalse(theme.setting("linkenhud").orElseThrow().isVisible());

        choose(theme, "huddesign", DesignPreset.LINKEN);
        assertTrue(theme.setting("linkenhud").orElseThrow().isVisible());
        ((EnumSetting<ClientTheme.LinkenHudVariant>) theme.setting("linkenhudstyle").orElseThrow())
            .set(ClientTheme.LinkenHudVariant.NEON);
        ((EnumSetting<ClientTheme.LinkenHudShape>) theme.setting("linkenhudshape").orElseThrow())
            .set(ClientTheme.LinkenHudShape.PILL);

        assertEquals(ClientTheme.LinkenHudVariant.NEON, theme.linkenHudVariant());
        assertEquals(ClientTheme.LinkenHudShape.PILL, theme.linkenHudShape());
    }

    @SuppressWarnings("unchecked")
    private static void choose(ThemeFeature theme, String id, DesignPreset design) {
        ((EnumSetting<DesignPreset>) theme.setting(id).orElseThrow()).set(design);
    }
}
