package dev.kuruma.features.hud.inventory;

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
import dev.kuruma.features.hud.icons.IconStyle;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InventoryFeatureTest {
    @Test
    void featureRegistersAndUnregistersElement() {
        TestHud hud = new TestHud();
        InventoryFeature feature = newFeature(hud, new TestPositions());

        assertFalse(feature.isEnabledByDefault());
        assertEquals("inventory", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(2, feature.settings().size());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(InventoryHudElement.ID, hud.elements.get(0).id());

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
    }

    @Test
    void defaultPositionMatchesSoup() {
        TestPositions positions = new TestPositions();
        InventoryRenderer renderer = new InventoryRenderer(
            new InventorySettings(),
            new InventoryState(),
            new TestTheme(),
            new TestLocalization(),
            new IconStyle()
        );
        InventoryHudElement element = new InventoryHudElement(positions, renderer);

        element.reloadPosition();

        assertEquals(390, element.x());
        assertEquals(10, element.y());
        assertEquals(390, positions.lastDefaultX);
        assertEquals(10, positions.lastDefaultY);
    }

    private static InventoryFeature newFeature(TestHud hud, TestPositions positions) {
        return new InventoryFeature(
            hud,
            positions,
            new TestTheme(),
            new TestLocalization(),
            new IconStyle()
        );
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
