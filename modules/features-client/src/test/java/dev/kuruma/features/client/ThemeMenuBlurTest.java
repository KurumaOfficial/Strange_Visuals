package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.setting.EnumSetting;
import org.junit.jupiter.api.Test;

final class ThemeMenuBlurTest {

    @Test
    @SuppressWarnings("unchecked")
    void menuUsesTheStyleDefaultUnlessExplicitlyChanged() {
        var feature = new ThemeFeature();
        assertEquals(MenuBlur.STYLE, feature.menuBlur());
        var setting = (EnumSetting<MenuBlur>) feature.setting("menublur").orElseThrow();
        setting.set(MenuBlur.ENABLED);
        assertEquals(MenuBlur.ENABLED, feature.menuBlur());
        setting.set(MenuBlur.DISABLED);
        assertEquals(MenuBlur.DISABLED, feature.menuBlur());
        setting.reset();
        assertEquals(MenuBlur.STYLE, feature.menuBlur());
    }
}
