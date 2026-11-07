package dev.kuruma.features.hud.watermark;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WatermarkSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        WatermarkSettings settings = new WatermarkSettings();

        assertEquals(6, settings.all().size());
        assertEquals(WatermarkStyle.MONO, settings.style());
        assertTrue(settings.showBackground());
        assertFalse(settings.coloredSeparators());
        assertFalse(settings.separatorGradient());
        assertTrue(settings.isEnabled(WatermarkComponent.FPS));
        assertFalse(settings.isEnabled(WatermarkComponent.PING));
        assertFalse(settings.isEnabled(WatermarkComponent.ICON));
        assertFalse(settings.isEnabled(WatermarkComponent.CLIENT_NAME));
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new WatermarkSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of("style", "showbackground", "coloredseparators", "separatorgradient", "clientinfo", "systeminfo"),
            ids
        );
    }

    @Test
    void separatorSettingsFollowStyleVisibility() {
        WatermarkSettings settings = new WatermarkSettings();
        Setting<?> style = settings.all().get(0);
        Setting<?> colored = settings.all().get(2);
        Setting<?> gradient = settings.all().get(3);

        assertTrue(colored.isVisible());
        assertFalse(gradient.isVisible());

        set(style, WatermarkStyle.SPLIT);
        assertFalse(colored.isVisible());
        assertFalse(gradient.isVisible());

        set(style, WatermarkStyle.MONO);
        set(colored, true);
        assertTrue(gradient.isVisible());
    }

    @Test
    void componentGroupsCanBeSelectedTogether() {
        WatermarkSettings settings = new WatermarkSettings();
        Setting<MultiSelect<WatermarkComponent>> clientInfo = multiSelect(settings, 4);
        Setting<MultiSelect<WatermarkComponent>> systemInfo = multiSelect(settings, 5);

        clientInfo.set(MultiSelect.of(
            WatermarkComponent.class,
            WatermarkSettings.CLIENT_COMPONENTS,
            List.of(WatermarkComponent.ROLE)
        ));
        systemInfo.set(MultiSelect.of(
            WatermarkComponent.class,
            WatermarkSettings.SYSTEM_COMPONENTS,
            List.of(WatermarkComponent.FPS, WatermarkComponent.PING)
        ));

        assertTrue(settings.isEnabled(WatermarkComponent.ROLE));
        assertTrue(settings.isEnabled(WatermarkComponent.FPS));
        assertTrue(settings.isEnabled(WatermarkComponent.PING));
        assertFalse(settings.isEnabled(WatermarkComponent.USER));
    }

    @SuppressWarnings("unchecked")
    private static Setting<MultiSelect<WatermarkComponent>> multiSelect(
        WatermarkSettings settings,
        int index
    ) {
        return (Setting<MultiSelect<WatermarkComponent>>) settings.all().get(index);
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
