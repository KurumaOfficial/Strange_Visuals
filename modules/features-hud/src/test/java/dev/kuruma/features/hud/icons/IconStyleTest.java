package dev.kuruma.features.hud.icons;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IconStyleTest {
    @Test
    void mirrorsSoupDefaults() {
        IconStyle style = new IconStyle();

        assertEquals(3, style.all().size());
        assertTrue(style.showIcons());
        assertTrue(style.coloredIcons());
        assertTrue(style.iconGradient());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new IconStyle().all().stream().map(Setting::id).toList();

        assertEquals(List.of("showicons", "coloredicons", "icongradient"), ids);
    }

    @Test
    void gradientOnlyVisibleWithColoredIcons() {
        IconStyle style = new IconStyle();
        Setting<?> colored = style.all().get(1);
        Setting<?> gradient = style.all().get(2);

        assertTrue(gradient.isVisible());

        set(colored, false);
        assertFalse(gradient.isVisible());

        set(colored, true);
        assertTrue(gradient.isVisible());
    }

    @Test
    void staticColorFallsBackToThemeText() {
        IconStyle style = new IconStyle();
        set(style.all().get(1), false);

        assertEquals(ThemePalettes.DARK.textColor(), style.color(new TestTheme()));
    }

    @Test
    void staticColorUsesClientColorWithoutGradient() {
        IconStyle style = new IconStyle();
        set(style.all().get(2), false);

        assertEquals(0xFFE91E63, style.color(new TestTheme()));
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }

    private static final class TestTheme implements ThemeService {
        @Override
        public ThemePalette palette() {
            return ThemePalettes.DARK;
        }

        @Override
        public int[] clientColors() {
            return new int[]{0xFFE91E63};
        }

        @Override
        public int primaryClientColor() {
            return 0xFFE91E63;
        }

        @Override
        public float fadeSpeed() {
            return 1.0f;
        }

        @Override
        public void apply(ThemePalette palette, int[] clientColors, float fadeSpeed) {
        }
    }
}
