package dev.kuruma.api.setting;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MultiSelectSettingTest {
    private enum Option {
        ICON,
        NAME,
        FPS,
        PING
    }

    private static final List<Option> OPTIONS = List.of(
        Option.ICON,
        Option.NAME,
        Option.FPS
    );

    @Test
    void defaultsAreAnOrderedSubset() {
        Setting<MultiSelect<Option>> setting = Settings.multiSelect(
            "components",
            Option.class,
            OPTIONS,
            List.of(Option.FPS)
        );

        MultiSelect<Option> value = setting.value();
        assertEquals(List.of(Option.FPS), value.selected());
        assertTrue(value.contains(Option.FPS));
        assertFalse(value.contains(Option.NAME));
        assertFalse(value.contains(Option.PING));
        assertEquals(OPTIONS, value.options());
        assertEquals(SettingType.MULTI_SELECT, setting.type());
        assertEquals(MultiSelect.class, setting.valueType());
    }

    @Test
    void selectionKeepsEnumOrderAndRejectsForeignOptions() {
        Setting<MultiSelect<Option>> setting = Settings.multiSelect(
            "components",
            Option.class,
            OPTIONS,
            List.of()
        );

        setting.set(MultiSelect.of(Option.class, OPTIONS, List.of(Option.FPS, Option.ICON)));
        assertEquals(List.of(Option.ICON, Option.FPS), setting.value().selected());

        assertThrows(
            IllegalArgumentException.class,
            () -> setting.set(MultiSelect.of(Option.class, OPTIONS, List.of(Option.PING)))
        );
        assertThrows(
            IllegalArgumentException.class,
            () -> MultiSelect.of(Option.class, List.of(Option.ICON, Option.ICON), List.of())
        );
    }

    @Test
    void selectionOfParsesPersistedNames() {
        MultiSelectSetting<Option> setting = new MultiSelectSetting<>(
            "components",
            Option.class,
            OPTIONS,
            List.of(Option.FPS)
        );

        MultiSelect<Option> parsed = setting.selectionOf(List.of("NAME", "FPS"));
        assertEquals(List.of(Option.NAME, Option.FPS), parsed.selected());
        assertThrows(IllegalArgumentException.class, () -> setting.selectionOf(List.of("UNKNOWN")));
    }

    @Test
    void equalityIgnoresSelectionOrder() {
        MultiSelect<Option> first = MultiSelect.of(Option.class, OPTIONS, List.of(Option.FPS, Option.NAME));
        MultiSelect<Option> second = MultiSelect.of(Option.class, OPTIONS, List.of(Option.NAME, Option.FPS));

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }
}
