package dev.kuruma.features.hud.consumable;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsumableFeatureTest {
    @Test
    void featureRegistersAndUnregistersElement() {
        TestHud hud = new TestHud();
        ConsumableFeature feature = new ConsumableFeature(hud, new TestPositions(), new TestTheme());

        assertFalse(feature.isEnabledByDefault());
        assertEquals("consumable", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(5, feature.settings().size());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(ConsumableHudElement.ID, hud.elements.get(0).id());

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
    }

    @Test
    void defaultPositionMatchesSoup() {
        TestPositions positions = new TestPositions();
        ConsumableRenderer renderer = new ConsumableRenderer(
            new ConsumableSettings(),
            new ConsumableState(),
            new TestTheme()
        );
        ConsumableHudElement element = new ConsumableHudElement(positions, renderer);

        element.reloadPosition();

        assertEquals(400, element.x());
        assertEquals(200, element.y());
        assertEquals(400, positions.lastDefaultX);
        assertEquals(200, positions.lastDefaultY);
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
