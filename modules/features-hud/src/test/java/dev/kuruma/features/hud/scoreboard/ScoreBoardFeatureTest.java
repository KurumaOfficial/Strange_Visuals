package dev.kuruma.features.hud.scoreboard;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.api.hud.VanillaHudService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScoreBoardFeatureTest {
    @Test
    void featureRegistersAndUnregistersElement() {
        TestHud hud = new TestHud();
        TestVanillaHud vanillaHud = new TestVanillaHud();
        ScoreBoardFeature feature = newFeature(hud, new TestPositions(), vanillaHud);

        assertFalse(feature.isEnabledByDefault());
        assertEquals("scoreboard", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(2, feature.settings().size());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(ScoreBoardHudElement.ID, hud.elements.get(0).id());
        assertTrue(vanillaHud.isHidden(VanillaHudElement.SCOREBOARD));

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
        assertFalse(vanillaHud.isHidden(VanillaHudElement.SCOREBOARD));
    }

    @Test
    void defaultPositionMatchesSoup() {
        TestPositions positions = new TestPositions();
        ScoreBoardRenderer renderer = new ScoreBoardRenderer(
            new ScoreBoardSettings(),
            new ScoreBoardState(),
            new TestTheme()
        );
        ScoreBoardHudElement element = new ScoreBoardHudElement(positions, renderer);

        element.reloadPosition();

        assertEquals(10, element.x());
        assertEquals(100, element.y());
        assertEquals(10, positions.lastDefaultX);
        assertEquals(100, positions.lastDefaultY);
    }

    private static ScoreBoardFeature newFeature(
        TestHud hud,
        TestPositions positions,
        TestVanillaHud vanillaHud
    ) {
        return new ScoreBoardFeature(hud, positions, vanillaHud, new TestTheme());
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

    private static final class TestVanillaHud implements VanillaHudService {
        private final Set<VanillaHudElement> hidden = EnumSet.noneOf(VanillaHudElement.class);

        @Override
        public void setHidden(VanillaHudElement element, boolean value) {
            if (value) {
                hidden.add(element);
            } else {
                hidden.remove(element);
            }
        }

        @Override
        public boolean isHidden(VanillaHudElement element) {
            return hidden.contains(element);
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
