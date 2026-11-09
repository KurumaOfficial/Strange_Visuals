package dev.kuruma.features.client.fakeplayer;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FakePlayerSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        FakePlayerSettings settings = new FakePlayerSettings();

        assertEquals(4, settings.all().size());
        assertFalse(settings.autoTotem());
        assertTrue(settings.regeneration());
        assertFalse(settings.invisibility());
        assertFalse(settings.armorPiece(FakeArmorPiece.HELMET));
        assertFalse(settings.armorPiece(FakeArmorPiece.CHESTPLATE));
        assertFalse(settings.armorPiece(FakeArmorPiece.LEGGINGS));
        assertFalse(settings.armorPiece(FakeArmorPiece.BOOTS));
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new FakePlayerSettings().all().stream().map(Setting::id).toList();

        assertEquals(List.of("autototem", "regen", "invisibility", "armor"), ids);
    }

    @Test
    void armorSelectionFollowsMultiSelect() {
        FakePlayerSettings settings = new FakePlayerSettings();
        Setting<?> armor = setting(settings, "armor");
        set(armor, MultiSelect.of(
            FakeArmorPiece.class,
            List.of(FakeArmorPiece.values()),
            List.of(FakeArmorPiece.HELMET, FakeArmorPiece.BOOTS)
        ));

        assertTrue(settings.armorPiece(FakeArmorPiece.HELMET));
        assertFalse(settings.armorPiece(FakeArmorPiece.CHESTPLATE));
        assertFalse(settings.armorPiece(FakeArmorPiece.LEGGINGS));
        assertTrue(settings.armorPiece(FakeArmorPiece.BOOTS));
    }

    private static Setting<?> setting(FakePlayerSettings settings, String id) {
        return settings.all().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
