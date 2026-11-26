package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import dev.kuruma.api.hud.ArmorView.Durability;
import dev.kuruma.api.setting.EnumSetting;
import org.junit.jupiter.api.Test;

final class ArmorStyle6SettingsTest {

    @Test
    void usesTheNormalBarByDefaultAndKeepsTheSelectedMode() {
        ArmorFeature armor = new ArmorFeature(null);
        var setting = armor.setting("style6durability").orElseThrow();
        assertEquals(Durability.BAR, armor.style6Durability());
        assertFalse(setting.isVisible());

        @SuppressWarnings("unchecked")
        var mode = (EnumSetting<Durability>) setting;
        mode.set(Durability.PERCENT);
        assertEquals(Durability.PERCENT, armor.style6Durability());
    }
}
