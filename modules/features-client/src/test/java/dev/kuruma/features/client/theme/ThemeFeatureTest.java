package dev.kuruma.features.client.theme;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ThemeFeatureTest {
    @Test
    void exposesTwelveSettingsWithDefaults() {
        ThemeFeature feature = new ThemeFeature(new RecordingThemeService());

        assertEquals(ThemeFeature.ID, feature.id());
        assertTrue(feature.isEnabledByDefault());
        assertEquals(12, feature.settings().size());
        assertEquals(ThemeMode.DARK, setting(feature, "thememode").defaultValue());
        assertEquals(Boolean.FALSE, setting(feature, "soft").defaultValue());
        assertEquals(ColorMode.SOLO, setting(feature, "colormode").defaultValue());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            setting(feature, "clientcolor").defaultValue()
        );
        assertEquals(1.0f, setting(feature, "fadespeed").defaultValue());
    }

    @Test
    void appliesDarkAndSoftPalettes() {
        RecordingThemeService service = new RecordingThemeService();
        ThemeFeature feature = new ThemeFeature(service);
        feature.onEnable();

        assertEquals(ThemePalettes.DARK, service.palette());
        assertEquals(1, service.clientColors().length);
        assertEquals(0xFFE91E63, service.clientColors()[0]);

        set(feature, "soft", true);
        assertEquals(ThemePalettes.SOFT_DARK, service.palette());

        set(feature, "thememode", ThemeMode.LIGHT);
        assertEquals(ThemePalettes.SOFT_LIGHT, service.palette());

        feature.onDisable();
    }

    @Test
    void colorModeControlsClientColors() {
        RecordingThemeService service = new RecordingThemeService();
        ThemeFeature feature = new ThemeFeature(service);
        feature.onEnable();

        set(feature, "colormode", ColorMode.DUO);
        assertEquals(2, service.clientColors().length);

        set(feature, "colormode", ColorMode.QUARTET);
        assertEquals(4, service.clientColors().length);

        feature.onDisable();
    }

    @Test
    void customThemeUsesCustomColors() {
        RecordingThemeService service = new RecordingThemeService();
        ThemeFeature feature = new ThemeFeature(service);
        feature.onEnable();

        set(feature, "thememode", ThemeMode.CUSTOM);
        set(feature, "mainguicolor", 0xFFF5F5F7);
        set(feature, "textcolor", 0xFF101010);

        ThemePalette palette = service.palette();
        assertEquals("Custom", palette.name());
        assertEquals(0xFFF5F5F7, palette.mainGuiColor());
        assertEquals(0xFF101010, palette.textColor());
        assertFalse(palette.dark());

        feature.onDisable();
    }

    @Test
    void visibilityFollowsThemeAndColorMode() {
        ThemeFeature feature = new ThemeFeature(new RecordingThemeService());

        assertTrue(setting(feature, "soft").isVisible());
        assertFalse(setting(feature, "fadespeed").isVisible());
        assertFalse(setting(feature, "mainguicolor").isVisible());

        set(feature, "thememode", ThemeMode.CUSTOM);
        assertFalse(setting(feature, "soft").isVisible());
        assertTrue(setting(feature, "mainguicolor").isVisible());

        set(feature, "colormode", ColorMode.DUO);
        assertTrue(setting(feature, "fadespeed").isVisible());
    }

    @Test
    void disableRemovesListeners() {
        RecordingThemeService service = new RecordingThemeService();
        ThemeFeature feature = new ThemeFeature(service);
        feature.onEnable();
        feature.onDisable();

        set(feature, "thememode", ThemeMode.LIGHT);

        assertEquals(ThemePalettes.DARK, service.palette());
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(ThemeFeature feature, String id) {
        for (Setting<?> setting : feature.settings()) {
            if (setting.id().equals(id)) {
                return (Setting<T>) setting;
            }
        }
        throw new IllegalArgumentException("Unknown setting: " + id);
    }

    private static <T> void set(ThemeFeature feature, String id, T value) {
        setting(feature, id).set(value);
    }

    private static final class RecordingThemeService implements ThemeService {
        private ThemePalette palette = ThemePalettes.DARK;
        private int[] clientColors = {0xFFE91E63};
        private float fadeSpeed = 1.0f;

        @Override
        public ThemePalette palette() {
            return palette;
        }

        @Override
        public int[] clientColors() {
            return clientColors.clone();
        }

        @Override
        public int primaryClientColor() {
            return clientColors[0];
        }

        @Override
        public float fadeSpeed() {
            return fadeSpeed;
        }

        @Override
        public void apply(ThemePalette palette, int[] clientColors, float fadeSpeed) {
            this.palette = palette;
            this.clientColors = clientColors.clone();
            this.fadeSpeed = fadeSpeed;
        }
    }
}
