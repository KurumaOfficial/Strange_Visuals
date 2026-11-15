package dev.kuruma.api.setting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SettingsScopeTest {

    @Test
    void keysAreDerivedFromOwnerAndSettingId() {
        BooleanSetting setting = Settings.of("watermark").bool("showbackground", true);

        assertEquals("showbackground", setting.id());
        assertEquals("setting.watermark.showbackground.name", setting.nameKey());
        assertEquals("setting.watermark.showbackground.desc", setting.descriptionKey());
    }

    @Test
    void listKeepsDeclarationOrderAcrossViewsAndIsReadOnly() {
        Settings settings = Settings.of("theme");
        Setting<?> first = settings.bool("soft", false);
        Setting<?> second = settings.when(() -> true).floating("fadespeed", 1.0f, 0.1f, 5.0f);
        Setting<?> third = settings.unpersisted().color("textcolor", 0xFFD4D4D8);

        assertEquals(List.of(first, second, third), settings.list());
        assertThrows(UnsupportedOperationException.class, () -> settings.list().clear());
    }

    @Test
    void malformedOwnerAndSettingIdsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> Settings.of("Watermark"));
        assertThrows(IllegalArgumentException.class, () -> Settings.of(""));
        Settings settings = Settings.of("watermark");
        assertThrows(IllegalArgumentException.class, () -> settings.bool("showBackground", true));
        assertThrows(IllegalArgumentException.class, () -> settings.bool("show background", true));
        assertThrows(IllegalArgumentException.class, () -> settings.bool(".leading", true));
        assertEquals("firefly.traillength", settings.integer("firefly.traillength", 20, 5, 60).id());
    }

    @Test
    void duplicateIdIsRejectedEvenThroughAView() {
        Settings settings = Settings.of("watermark");
        settings.bool("style", true);

        assertThrows(IllegalArgumentException.class, () -> settings.when(() -> true).color("style", 0));
        assertEquals(1, settings.list().size());
    }

    @Test
    void rejectedDeclarationLeavesNoTraceAndItsIdStaysFree() {
        Settings settings = Settings.of("fog");

        assertThrows(IllegalArgumentException.class, () -> settings.floating("fogdistance", 500.0f, 20.0f, 200.0f));
        assertTrue(settings.list().isEmpty());
        assertEquals(100.0f, settings.floating("fogdistance", 100.0f, 20.0f, 200.0f).get());
    }

    @Test
    void visibilityConditionsOfNestedViewsAreCombined() {
        boolean[] flags = {true, true};
        Settings settings = Settings.of("crosshair");
        BooleanSetting always = settings.bool("dynamic", false);
        BooleanSetting nested = settings.when(() -> flags[0]).when(() -> flags[1]).bool("dynamicinvert", true);

        assertTrue(always.isVisible());
        assertTrue(nested.isVisible());
        flags[1] = false;
        assertFalse(nested.isVisible());
        flags[1] = true;
        flags[0] = false;
        assertFalse(nested.isVisible());
        assertTrue(always.isVisible());
    }

    @Test
    void settingsArePersistentUnlessDeclaredThroughAnUnpersistedView() {
        Settings settings = Settings.of("style");

        assertTrue(settings.bool("stored", true).isPersistent());
        assertFalse(settings.unpersisted().bool("view", true).isPersistent());
        assertFalse(settings.unpersisted().when(() -> true).bool("conditionalview", true).isPersistent());
    }
}
