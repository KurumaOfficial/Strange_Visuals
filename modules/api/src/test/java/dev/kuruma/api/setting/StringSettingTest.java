package dev.kuruma.api.setting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StringSettingTest {
    @Test
    void unlimitedStringKeepsLongValues() {
        Setting<String> setting = Settings.string("name", "Protect");

        setting.set("ABCDEFGHIJKLMNOPQRSTUV");

        assertEquals("ABCDEFGHIJKLMNOPQRSTUV", setting.value());
    }

    @Test
    void limitedStringTruncatesToMaximumLength() {
        Setting<String> setting = Settings.string("name", "abc", 5);

        setting.set("abcdefgh");

        assertEquals("abcde", setting.value());
    }

    @Test
    void maximumLengthMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> Settings.string("name", "abc", 0));
        assertThrows(IllegalArgumentException.class, () -> Settings.string("name", "abc", -1));
    }

    @Test
    void maximumLengthIsExposedToSettingsEditors() {
        assertEquals(Integer.MAX_VALUE, Settings.string("name", "abc").maxLength());
        assertEquals(16, Settings.string("name", "abc", 16).maxLength());
    }
}
