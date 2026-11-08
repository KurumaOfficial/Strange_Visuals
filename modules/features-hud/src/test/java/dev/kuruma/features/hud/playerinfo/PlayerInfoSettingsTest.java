package dev.kuruma.features.hud.playerinfo;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayerInfoSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        PlayerInfoSettings settings = new PlayerInfoSettings();
        MultiSelect<PlayerInfoComponent> components = setting(settings, 5);

        assertEquals(6, settings.all().size());
        assertEquals(PlayerInfoPosition.HORIZONTAL, settings.position());
        assertEquals(PlayerInfoStyle.SPLIT, settings.style());
        assertTrue(settings.showBackground());
        assertFalse(settings.coloredSeparators());
        assertFalse(settings.separatorGradient());
        assertEquals(List.of(PlayerInfoComponent.BPS, PlayerInfoComponent.TPS, PlayerInfoComponent.XYZ),
            List.copyOf(components.selected()));
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new PlayerInfoSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "position",
                "style",
                "showbackground",
                "coloredseparators",
                "separatorgradient",
                "components"
            ),
            ids
        );
    }

    @Test
    void separatorSettingsOnlyVisibleInHorizontalMono() {
        PlayerInfoSettings settings = new PlayerInfoSettings();
        Setting<?> position = settings.all().get(0);
        Setting<?> style = settings.all().get(1);
        Setting<?> colored = settings.all().get(3);
        Setting<?> gradient = settings.all().get(4);

        assertFalse(colored.isVisible());
        assertFalse(gradient.isVisible());

        set(style, PlayerInfoStyle.MONO);
        assertTrue(colored.isVisible());
        assertFalse(gradient.isVisible());

        set(colored, true);
        assertTrue(gradient.isVisible());

        set(position, PlayerInfoPosition.VERTICAL);
        assertFalse(colored.isVisible());
        assertFalse(gradient.isVisible());
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }

    @SuppressWarnings("unchecked")
    private static <T> T setting(PlayerInfoSettings settings, int index) {
        return (T) settings.all().get(index).value();
    }
}
