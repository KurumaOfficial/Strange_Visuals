package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModulesListSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        ModulesListSettings settings = new ModulesListSettings();

        assertEquals(6, settings.all().size());
        assertEquals(ModulesListSortMode.LENGTH, settings.sortMode());
        assertTrue(settings.showBackground());
        assertFalse(settings.lowercase());
        assertTrue(settings.gradientText());
        assertTrue(settings.sideLine());
        assertTrue(settings.gradientSideLine());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new ModulesListSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "sortmode",
                "showbackground",
                "lowercase",
                "gradienttext",
                "sideline",
                "gradientsideline"
            ),
            ids
        );
    }

    @Test
    void gradientSideLineOnlyVisibleWithSideLine() {
        ModulesListSettings settings = new ModulesListSettings();
        Setting<?> sideLine = settings.all().get(4);
        Setting<?> gradientSideLine = settings.all().get(5);

        assertTrue(gradientSideLine.isVisible());

        set(sideLine, false);
        assertFalse(gradientSideLine.isVisible());

        set(sideLine, true);
        assertTrue(gradientSideLine.isVisible());
    }

    @Test
    void sortModeIsTranslatable() {
        assertEquals(
            "setting.moduleslist.sortmode.length",
            ModulesListSortMode.LENGTH.translationKey()
        );
        assertEquals(
            "setting.moduleslist.sortmode.settings_count",
            ModulesListSortMode.SETTINGS_COUNT.translationKey()
        );
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
