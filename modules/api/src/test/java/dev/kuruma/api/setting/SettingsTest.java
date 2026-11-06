package dev.kuruma.api.setting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SettingsTest {
    private enum Mode {
        FIRST,
        SECOND
    }

    @Test
    void booleanSettingTracksDefaultAndListener() {
        Setting<Boolean> setting = Settings.bool("enabled", true);
        int[] changes = {0};
        setting.addChangeListener(() -> changes[0]++);

        assertTrue(setting.isDefault());
        setting.set(false);
        assertFalse(setting.value());
        assertEquals(1, changes[0]);

        setting.set(false);
        assertEquals(1, changes[0]);

        setting.reset();
        assertTrue(setting.value());
        assertEquals(2, changes[0]);
    }

    @Test
    void multipleListenersCanBeRemoved() {
        Setting<Boolean> setting = Settings.bool("flag", false);
        int[] firstChanges = {0};
        int[] secondChanges = {0};
        Runnable firstListener = () -> firstChanges[0]++;
        Runnable secondListener = () -> secondChanges[0]++;

        setting.addChangeListener(firstListener);
        setting.addChangeListener(secondListener);
        setting.set(true);
        assertEquals(1, firstChanges[0]);
        assertEquals(1, secondChanges[0]);

        setting.removeChangeListener(firstListener);
        setting.set(false);
        assertEquals(1, firstChanges[0]);
        assertEquals(2, secondChanges[0]);
    }

    @Test
    void multiColorSettingStoresFourColors() {
        Setting<MultiColor> setting = Settings.multiColor("colors", 1, 2, 3, 4);

        assertEquals(new MultiColor(1, 2, 3, 4), setting.value());
        setting.set(new MultiColor(5, 6, 7, 8));
        assertEquals(new MultiColor(5, 6, 7, 8), setting.value());
        assertThrows(IllegalArgumentException.class, () -> MultiColor.of(1, 2, 3));
    }

    @Test
    void visibilityConditionControlsSettingVisibility() {
        Setting<Boolean> setting = Settings.bool("flag", false);

        assertTrue(setting.isVisible());
        setting.visibleWhen(() -> false);
        assertFalse(setting.isVisible());
        setting.visibleWhen(() -> true);
        assertTrue(setting.isVisible());
    }

    @Test
    void integerSettingValidatesBounds() {
        Setting<Integer> setting = Settings.integer("count", 3, 0, 10);

        assertEquals(0.0, setting.minimum(), 0.0);
        assertEquals(10.0, setting.maximum(), 0.0);
        setting.set(10);
        assertEquals(10, setting.value());

        assertThrows(IllegalArgumentException.class, () -> setting.set(11));
        assertThrows(IllegalArgumentException.class, () -> setting.set(-1));
        assertThrows(IllegalArgumentException.class, () -> Settings.integer("bad", 11, 0, 10));
    }

    @Test
    void floatingSettingRejectsNonFiniteValues() {
        Setting<Float> setting = Settings.floating("scale", 1.0f, 0.0f, 2.0f);

        assertThrows(IllegalArgumentException.class, () -> setting.set(Float.NaN));
        assertThrows(IllegalArgumentException.class, () -> setting.set(Float.POSITIVE_INFINITY));
        assertThrows(IllegalArgumentException.class, () -> setting.set(2.1f));
    }

    @Test
    void enumSettingKeepsType() {
        Setting<Mode> setting = Settings.enumValue("mode", Mode.class, Mode.FIRST);

        setting.set(Mode.SECOND);

        assertEquals(Mode.SECOND, setting.value());
        assertEquals(Mode.class, setting.valueType());
        assertEquals(SettingType.ENUM, setting.type());
    }

    @Test
    void colorSettingStoresArgb() {
        Setting<Integer> setting = Settings.color("accent", 0xFF112233);

        assertEquals(0xFF112233, setting.value());
        setting.set(0x80445566);
        assertEquals(0x80445566, setting.value());
        assertEquals(SettingType.COLOR, setting.type());
    }

    @Test
    void settingIdRejectsWhitespace() {
        assertThrows(IllegalArgumentException.class, () -> Settings.bool("bad id", true));
    }
}
