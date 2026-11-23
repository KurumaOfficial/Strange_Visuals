package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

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

    @SuppressWarnings("unchecked")
    private static void choose(ThemeFeature theme, String id, DesignPreset design) {
        ((EnumSetting<DesignPreset>) theme.setting(id).orElseThrow()).set(design);
    }
}
