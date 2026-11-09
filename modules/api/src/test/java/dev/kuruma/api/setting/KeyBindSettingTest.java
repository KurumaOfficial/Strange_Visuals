package dev.kuruma.api.setting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KeyBindSettingTest {
    @Test
    void storesGlfwKeyCodes() {
        Setting<Integer> setting = Settings.keyBind("openmenu", 0);

        assertEquals(SettingType.KEYBIND, setting.type());
        assertEquals(0, setting.value());

        setting.set(80);
        assertEquals(80, setting.value());
    }

    @Test
    void clampsOutsideTheGlfwRange() {
        Setting<Integer> setting = Settings.keyBind("fakekey", 80);

        setting.set(-100);
        assertEquals(-1, setting.value());

        setting.set(999);
        assertEquals(348, setting.value());
    }
}
