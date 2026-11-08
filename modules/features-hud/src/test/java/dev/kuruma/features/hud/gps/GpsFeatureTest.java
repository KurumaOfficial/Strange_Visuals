package dev.kuruma.features.hud.gps;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GpsFeatureTest {
    @Test
    void featureRegistersDisabledWithSoupSettings() {
        GpsFeature feature = new GpsFeature(new TestHud(), new TestTheme(), new TestLocalization());

        assertEquals("gps", feature.id());
        assertEquals(FeatureCategory.WORLD, feature.category());
        assertEquals(12, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void enableRegistersOverlayAndDisableRemovesIt() {
        TestHud hud = new TestHud();
        GpsFeature feature = new GpsFeature(hud, new TestTheme(), new TestLocalization());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(GpsHudElement.ID, hud.elements.get(0).id());

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
    }

    @Test
    void tickWithoutPlayerIsSafe() {
        GpsFeature feature = new GpsFeature(new TestHud(), new TestTheme(), new TestLocalization());

        feature.onTick();

        assertFalse(feature.isEnabledByDefault());
    }

    private static final class TestHud implements HudRenderService {
        private final List<HudElement> elements = new ArrayList<>();

        @Override
        public void register(HudElement element) {
            elements.add(element);
        }

        @Override
        public void unregister(String id) {
            elements.removeIf(element -> element.id().equals(id));
        }

        @Override
        public List<HudElement> elements() {
            return List.copyOf(elements);
        }
    }

    private static final class TestLocalization implements LocalizationService {
        @Override
        public KurumaLocale locale() {
            return KurumaLocale.EN_US;
        }

        @Override
        public void setLocale(KurumaLocale locale) {
        }

        @Override
        public String get(String key, Object... args) {
            return key;
        }

        @Override
        public String get(KurumaLocale locale, String key, Object... args) {
            return key;
        }

        @Override
        public boolean hasTranslation(String key) {
            return true;
        }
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
