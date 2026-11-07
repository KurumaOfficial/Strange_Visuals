package dev.kuruma.features.hud.armor;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudElement;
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

class ArmorFeatureTest {
    @Test
    void registersAndUnregistersTheHudElement() {
        FakeHud hud = new FakeHud();
        ArmorFeature feature = new ArmorFeature(new FakeCatalog(), hud, new FakeTheme());

        assertEquals(ArmorFeature.ID, feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.settings().isEmpty());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(ArmorHudElement.ID, hud.elements.get(0).id());

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
    }

    private static final class FakeHud implements HudRenderService {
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

    private static final class FakeCatalog implements FeatureCatalog {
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

    private static final class FakeTheme implements ThemeService {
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
