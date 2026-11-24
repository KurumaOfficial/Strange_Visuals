package dev.kuruma.api.setting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

class SettingTypesTest {

    private enum Mode { SOLO, DUO, TRIPLE }

    private final Settings settings = Settings.of("test");

    @Test
    void booleanTogglesResetsAndRejectsNull() {
        BooleanSetting setting = settings.bool("flag", true);

        setting.toggle();
        assertFalse(setting.get());
        assertFalse(setting.isDefault());
        setting.reset();
        assertTrue(setting.get());
        assertTrue(setting.isDefault());
        assertThrows(NullPointerException.class, () -> setting.set((Boolean) null));
    }

    @Test
    void listenersFireOnlyOnChangeAndCanBeRemoved() {
        IntSetting setting = settings.integer("count", 2, 1, 5);
        List<Integer> seen = new ArrayList<>();
        setting.addListener(seen::add);
        setting.addListener(seen::add);

        setting.set(2);
        setting.set(4);
        setting.set(99);
        setting.set(5);
        assertEquals(List.of(4, 4, 5, 5), seen);

        IntSetting other = settings.integer("other", 1, 0, 9);
        List<Integer> otherSeen = new ArrayList<>();
        java.util.function.Consumer<Integer> listener = otherSeen::add;
        other.addListener(listener);
        other.addListener(listener);
        other.set(3);
        other.removeListener(listener);
        other.set(4);
        assertEquals(List.of(3), otherSeen);
    }

    @Test
    void failingListenerDoesNotStopTheOthersOrTheWrite() {
        BooleanSetting setting = settings.bool("flag", false);
        List<Boolean> seen = new ArrayList<>();
        setting.addListener(value -> {
            throw new IllegalStateException("listener under test");
        });
        setting.addListener(seen::add);

        setting.set(true);

        assertTrue(setting.get());
        assertEquals(List.of(true), seen);
    }

    @Test
    void integerClampsAndValidatesItsDeclaration() {
        IntSetting setting = settings.integer("amount", 30, 10, 70);

        setting.set(5);
        assertEquals(10, setting.get());
        setting.set(Integer.MAX_VALUE);
        assertEquals(70, setting.get());
        assertEquals(Integer.valueOf(70), setting.value());
        assertEquals(10, setting.min());
        assertEquals(70, setting.max());
        assertThrows(IllegalArgumentException.class, () -> settings.integer("inverted", 1, 5, 2));
        assertThrows(IllegalArgumentException.class, () -> settings.integer("outside", 9, 1, 5));
    }

    @Test
    void floatClampsRejectsNonFiniteAndKeepsBoxedValueStable() {
        FloatSetting setting = settings.floating("alpha", 0.5f, 0.0f, 1.0f);

        setting.set(2.0f);
        assertEquals(1.0f, setting.get());
        setting.set(-3.0f);
        assertEquals(0.0f, setting.get());
        assertSame(setting.value(), setting.value());
        assertThrows(IllegalArgumentException.class, () -> setting.set(Float.NaN));
        assertThrows(IllegalArgumentException.class, () -> setting.set(Float.POSITIVE_INFINITY));
        assertEquals(0.0f, setting.get());
        assertThrows(IllegalArgumentException.class, () -> settings.floating("nan", Float.NaN, 0.0f, 1.0f));
        assertThrows(IllegalArgumentException.class, () -> settings.floating("range", 0.0f, 0.0f, Float.NaN));
    }

    @Test
    void negativeZeroIsTheSameValueAsZero() {
        FloatSetting setting = settings.floating("offset", 0.0f, -1.0f, 1.0f);
        List<Float> seen = new ArrayList<>();
        setting.addListener(seen::add);

        setting.set(-0.0f);

        assertTrue(setting.isDefault());
        assertTrue(seen.isEmpty());
    }

    @Test
    void stringDropsControlCharactersAndCutsByCodePoint() {
        StringSetting setting = settings.string("name", "Protect", 16);

        setting.set("Ku\u0000ru\nma\t!");
        assertEquals("Kuruma!", setting.value());
        setting.set("0123456789abcdefXYZ");
        assertEquals("0123456789abcdef", setting.value());
        setting.set("😀".repeat(20));
        assertEquals(16, setting.value().codePointCount(0, setting.value().length()));
        assertEquals(16, setting.maxLength());
        assertThrows(NullPointerException.class, () -> setting.set(null));
        assertThrows(IllegalArgumentException.class, () -> settings.string("long", "seventeen chars!!", 16));
        assertThrows(IllegalArgumentException.class, () -> settings.string("empty", "", 0));
    }

    @Test
    void enumExposesItsConstantsAndRejectsNull() {
        EnumSetting<Mode> setting = settings.enumValue("mode", Mode.class, Mode.SOLO);

        assertEquals(List.of(Mode.SOLO, Mode.DUO, Mode.TRIPLE), setting.options());
        assertSame(Mode.class, setting.enumType());
        setting.set(Mode.TRIPLE);
        assertSame(Mode.TRIPLE, setting.value());
        assertFalse(setting.isDefault());
        assertThrows(NullPointerException.class, () -> setting.set(null));
    }

    @Test
    void keyBindAcceptsUnboundMouseButtonsAndKeysOnly() {
        KeyBindSetting setting = settings.keyBind("openmenu", GLFW.GLFW_KEY_0);

        assertEquals(48, setting.get());
        assertTrue(setting.isBound());
        setting.set(KeyBindSetting.UNBOUND);
        assertFalse(setting.isBound());
        setting.set(GLFW.GLFW_MOUSE_BUTTON_LAST);
        assertEquals(7, setting.get());
        setting.set(GLFW.GLFW_KEY_LAST);
        assertThrows(IllegalArgumentException.class, () -> setting.set(-2));
        assertThrows(IllegalArgumentException.class, () -> setting.set(8));
        assertThrows(IllegalArgumentException.class, () -> setting.set(31));
        assertThrows(IllegalArgumentException.class, () -> setting.set(GLFW.GLFW_KEY_LAST + 1));
        assertEquals(GLFW.GLFW_KEY_LAST, setting.get());
        assertThrows(IllegalArgumentException.class, () -> settings.keyBind("bad", 20));
    }

    @Test
    void colorKeepsEveryBitIncludingAlpha() {
        ColorSetting setting = settings.color("friendcolor", 0xAA2ECC71);

        assertEquals(0xAA2ECC71, setting.get());
        setting.set(0x00000000);
        assertEquals(0, setting.get());
        setting.set(0xFFFFFFFF);
        assertEquals(-1, setting.get());
        setting.reset();
        assertTrue(setting.isDefault());
    }

    @Test
    void multiColorReplacesOneSlotAtATime() {
        MultiColor defaults = new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B);
        MultiColorSetting setting = settings.multiColor("clientcolor", defaults);

        setting.set(2, 0xFF000000);

        assertEquals(new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF000000, 0xFFF9C12B), setting.value());
        assertEquals(0xFF000000, setting.value().get(2));
        assertEquals(defaults, setting.defaultValue());
        assertFalse(setting.isDefault());
        assertThrows(IndexOutOfBoundsException.class, () -> setting.set(MultiColor.SLOTS, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> defaults.get(-1));
    }

    @Test
    void multiSelectKeepsSelectionOrderAndStaysWithinAllowedOptions() {
        MultiSelectSetting<Mode> setting =
            settings.multiSelect("modes", Mode.class, List.of(Mode.SOLO, Mode.DUO), List.of(Mode.DUO));

        setting.toggle(Mode.SOLO);
        assertEquals(List.of(Mode.DUO, Mode.SOLO), setting.value().selected());
        assertTrue(setting.contains(Mode.SOLO));
        setting.toggle(Mode.DUO);
        assertEquals(List.of(Mode.SOLO), setting.value().selected());
        assertFalse(setting.contains(Mode.DUO));
        assertThrows(IllegalArgumentException.class, () -> setting.toggle(Mode.TRIPLE));
        assertThrows(IllegalArgumentException.class,
            () -> setting.set(MultiSelect.of(Mode.class, List.of(Mode.SOLO, Mode.DUO, Mode.TRIPLE), List.of())));
        assertEquals(List.of(Mode.SOLO), setting.value().selected());
    }

    @Test
    void multiSelectValueIsImmutableAndValidated() {
        MultiSelect<Mode> value = MultiSelect.of(Mode.class, List.of(Mode.SOLO, Mode.DUO), List.of(Mode.SOLO));

        assertThrows(UnsupportedOperationException.class, () -> value.selected().add(Mode.DUO));
        assertEquals(List.of(Mode.SOLO), value.selected());
        assertEquals(value, value.toggle(Mode.DUO).toggle(Mode.DUO));
        assertEquals(value.hashCode(), value.with(List.of(Mode.SOLO)).hashCode());
        assertThrows(IllegalArgumentException.class,
            () -> MultiSelect.of(Mode.class, List.of(Mode.SOLO, Mode.SOLO), List.of()));
        assertThrows(IllegalArgumentException.class,
            () -> MultiSelect.of(Mode.class, List.of(Mode.SOLO), List.of(Mode.DUO)));
        assertThrows(IllegalArgumentException.class, () -> value.with(List.of(Mode.SOLO, Mode.SOLO)));
    }

    @Test
    void dynamicSelectDefersItsSourceAndRejectsUnknownOptions() {
        List<SelectOption> available = new ArrayList<>();
        DynamicSelectSetting setting = settings.dynamicSelect("guistyle", "style1", () -> available);

        assertEquals("style1", setting.value());
        assertTrue(setting.options().isEmpty());

        available.add(new SelectOption("style1", "gui.style.style1.name"));
        available.add(new SelectOption("minimal", "gui.style.minimal.name"));
        setting.set("minimal");
        assertEquals("minimal", setting.value());
        assertEquals(2, setting.options().size());
        assertTrue(setting.hasOption("style1"));

        setting.set("missing");
        assertEquals("minimal", setting.value());

        available.remove(1);
        setting.refresh();
        assertFalse(setting.hasOption("minimal"));
        assertEquals("minimal", setting.value());
        setting.reset();
        assertEquals("style1", setting.value());
    }

    @Test
    void dynamicSelectRejectsDuplicateOptionIdsAndBlankDeclarations() {
        DynamicSelectSetting setting = settings.dynamicSelect("hudstyle", "style1",
            () -> List.of(new SelectOption("style1", "a"), new SelectOption("style1", "b")));

        assertThrows(IllegalStateException.class, setting::refresh);
        assertThrows(IllegalArgumentException.class, () -> settings.dynamicSelect("blank", " ", List::of));
        assertThrows(IllegalArgumentException.class, () -> new SelectOption("", "label"));
        assertThrows(IllegalArgumentException.class, () -> new SelectOption("id", " "));
    }
}
