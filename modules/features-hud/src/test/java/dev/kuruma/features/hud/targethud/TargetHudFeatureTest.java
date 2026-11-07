package dev.kuruma.features.hud.targethud;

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

class TargetHudFeatureTest {
    @Test
    void featureRegistersAndUnregistersElement() {
        TestHud hud = new TestHud();
        TargetHudFeature feature = new TargetHudFeature(hud, new TestPositions(), new TestTheme());

        assertFalse(feature.isEnabledByDefault());
        assertEquals("targethud", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(24, feature.settings().size());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(TargetHudHudElement.ID, hud.elements.get(0).id());

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
    }

    @Test
    void defaultPositionMatchesSoup() {
        TestPositions positions = new TestPositions();
        TargetHudRenderer renderer = new TargetHudRenderer(
            new TargetHudSettings(),
            new TargetHudState(),
            new TestTheme()
        );
        TargetHudHudElement element = new TargetHudHudElement(positions, renderer);

        element.reloadPosition();

        assertEquals(10, element.x());
        assertEquals(40, element.y());
        assertEquals(10, positions.lastDefaultX);
        assertEquals(40, positions.lastDefaultY);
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
