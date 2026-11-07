package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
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

class ModulesListFeatureTest {
    @Test
    void featureRegistersAndUnregistersElement() {
        TestHud hud = new TestHud();
        ModulesListFeature feature = newFeature(hud, new TestPositions());

        assertFalse(feature.isEnabledByDefault());
        assertEquals(6, feature.settings().size());
        assertEquals("moduleslist", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(ModulesListHudElement.ID, hud.elements.get(0).id());

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
    }

    @Test
    void defaultPositionIsAnchoredToRightEdge() {
        TestPositions positions = new TestPositions();
        ModulesListHudElement element = newElement(positions);

        element.reloadPosition();

        assertEquals(ModulesListHudElement.DEFAULT_X, element.x());
        assertEquals(ModulesListHudElement.DEFAULT_Y, element.y());
        assertTrue(element.anchoredRight());
        assertEquals(695, ModulesListHudElement.defaultX(800));
        assertEquals(-1, positions.lastDefaultX);
        assertEquals(3, positions.lastDefaultY);
    }

    @Test
    void storedPositionDisablesRightAnchor() {
        TestPositions positions = new TestPositions();
        positions.stored = new HudPosition(20, 40);
        ModulesListHudElement element = newElement(positions);

        element.reloadPosition();

        assertEquals(20, element.x());
        assertEquals(40, element.y());
        assertFalse(element.anchoredRight());
    }

    @Test
    void excludedModulesMatchSoupClassFilter() {
        assertTrue(ModulesListRenderer.isExcluded("language"));
        assertTrue(ModulesListRenderer.isExcluded("bright"));
        assertTrue(ModulesListRenderer.isExcluded("fog"));
        assertTrue(ModulesListRenderer.isExcluded("time"));
        assertTrue(ModulesListRenderer.isExcluded("light"));
        assertFalse(ModulesListRenderer.isExcluded("theme"));
        assertFalse(ModulesListRenderer.isExcluded("watermark"));
    }

    private static ModulesListFeature newFeature(TestHud hud, TestPositions positions) {
        return new ModulesListFeature(
            new TestCatalog(),
            hud,
            positions,
            new TestTheme(),
            new TestLocalization()
        );
    }

    private static ModulesListHudElement newElement(TestPositions positions) {
        ModulesListRenderer renderer = new ModulesListRenderer(
            new ModulesListSettings(),
            new TestTheme(),
            new TestCatalog(),
            new TestLocalization()
        );
        return new ModulesListHudElement(positions, renderer);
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

    private static final class TestCatalog implements FeatureCatalog {
        @Override
        public List<Feature> features() {
            return List.of();
        }

        @Override
        public boolean isEnabled(String id) {
            return false;
        }

        @Override
        public boolean setEnabled(String id, boolean enabled) {
            return false;
        }
    }

    private static final class TestPositions implements HudPositionService {
        private HudPosition stored;
        private int lastDefaultX;
        private int lastDefaultY;

        @Override
        public HudPosition position(String elementId, int defaultX, int defaultY) {
            lastDefaultX = defaultX;
            lastDefaultY = defaultY;
            return stored == null ? new HudPosition(defaultX, defaultY) : stored;
        }

        @Override
        public void setPosition(String elementId, int x, int y) {
            stored = new HudPosition(x, y);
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
