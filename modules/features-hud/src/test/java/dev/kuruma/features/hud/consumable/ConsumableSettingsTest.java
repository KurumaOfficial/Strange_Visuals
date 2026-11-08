package dev.kuruma.features.hud.consumable;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsumableSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        ConsumableSettings settings = new ConsumableSettings();
        MultiSelect<ConsumableItem> selected = setting(settings, 0);

        assertEquals(5, settings.all().size());
        assertEquals(
            List.of(
                ConsumableItem.GOLDEN_APPLE,
                ConsumableItem.ENCHANTED_GOLDEN_APPLE,
                ConsumableItem.TOTEM,
                ConsumableItem.ENDER_PEARL
            ),
            List.copyOf(selected.selected())
        );
        assertEquals(ConsumableLayout.LINE, settings.layout());
        assertTrue(settings.showCount());
        assertEquals(1.0f, settings.scale(), 0.0001f);
        assertTrue(settings.showBackground());
        assertEquals(13, ConsumableSettings.ITEMS.size());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new ConsumableSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of("itemtypes", "layout", "showcount", "scale", "showbackground"),
            ids
        );
    }

    @SuppressWarnings("unchecked")
    private static <T> T setting(ConsumableSettings settings, int index) {
        return (T) settings.all().get(index).value();
    }
}
