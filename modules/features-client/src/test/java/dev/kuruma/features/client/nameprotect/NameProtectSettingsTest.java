package dev.kuruma.features.client.nameprotect;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NameProtectSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        NameProtectSettings settings = new NameProtectSettings();

        assertEquals(2, settings.all().size());
        assertEquals("Protect", settings.name());
        assertTrue(settings.friends());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new NameProtectSettings().all().stream().map(Setting::id).toList();

        assertEquals(List.of("name", "friends"), ids);
    }
}
