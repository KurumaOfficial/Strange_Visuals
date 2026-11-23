package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.setting.BooleanSetting;
import org.junit.jupiter.api.Test;

final class ThemeInventoryBlurTest {

    @Test
    void inventoryBlurIsOptInAndIndependentOfClickMenuBlur() {
        var theme = new ThemeFeature();
        var setting = (BooleanSetting) theme.setting("inventoryblur").orElseThrow();
        assertFalse(theme.inventoryBlur());
        setting.set(true);
        assertTrue(theme.inventoryBlur());
        assertEquals(MenuBlur.STYLE, theme.menuBlur());
        setting.set(false);
        assertFalse(theme.inventoryBlur());
    }
}
