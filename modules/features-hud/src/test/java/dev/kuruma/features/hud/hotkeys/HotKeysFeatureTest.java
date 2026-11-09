package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.icons.IconStyle;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HotKeysFeatureTest {
    @Test
    void featureRegistersAndListsKeybinds() {
        TestHud hud = new TestHud();
        TestCatalog catalog = new TestCatalog();
        catalog.enabled = true;
        HotKeysFeature feature = feature(hud, new TestPositions(), catalog);

        assertEquals("hotkeys", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(3, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(HotKeysHudElement.ID, hud.elements.get(0).id());
        assertEquals(300, feature.x());
        assertEquals(10, feature.y());
        assertEquals(1, feature.entries().size());
        assertEquals("Totem Pop", feature.entries().get(0).name());
        assertEquals("P", feature.entries().get(0).key());
        assertTrue(feature.entries().get(0).active());

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
        assertTrue(feature.entries().isEmpty());
    }

    @Test
    void activeModeFiltersDisabledFeatures() {
        TestHud hud = new TestHud();
        TestCatalog catalog = new TestCatalog();
        catalog.enabled = false;
        HotKeysFeature feature = feature(hud, new TestPositions(), catalog);
        feature.onEnable();
        assertEquals(1, feature.entries().size());

        setMode(feature, HotKeysMode.ACTIVE);
        feature.onTick();
        assertTrue(feature.entries().isEmpty());

        catalog.enabled = true;
        feature.onTick();
        assertEquals(1, feature.entries().size());
    }

    private static HotKeysFeature feature(
        TestHud hud,
        TestPositions positions,
        TestCatalog catalog
    ) {
        return new HotKeysFeature(
            catalog,
            hud,
            positions,
            new TestTheme(),
            new TestLocalization(),
            new IconStyle()
        );
    }

    private static void setMode(HotKeysFeature feature, HotKeysMode mode) {
        feature.settings()
            .stream()
            .filter(setting -> setting.id().equals("mode"))
            .findFirst()
            .ifPresent(setting -> set(setting, mode));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }

    private static final class KeyFeature implements Feature {
        private final Setting<Integer> key = Settings.keyBind(
            "fakekey",
            GLFW.GLFW_KEY_P
        );

        @Override
        public String id() {
            return "totempop";
        }

        @Override
        public String nameKey() {
            return "module.totempop.name";
        }

        @Override
        public List<Setting<?>> settings() {
            return List.of(key);
        }
    }

    private static final class TestCatalog implements FeatureCatalog {
        private final Feature feature = new KeyFeature();
        private boolean enabled;

        @Override
        public List<Feature> features() {
            return List.of(feature);
        }

        @Override
        public boolean isEnabled(String id) {
            return enabled;
        }

        @Override
        public boolean setEnabled(String id, boolean enabled) {
            this.enabled = enabled;
            return true;
        }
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
        @Override
        public HudPosition position(String elementId, int defaultX, int defaultY) {
            return new HudPosition(defaultX, defaultY);
        }

        @Override
        public void setPosition(String elementId, int x, int y) {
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
            return switch (key) {
                case "module.totempop.name" -> "Totem Pop";
                case "module.hotkeys.name" -> "Hotkeys";
                default -> key;
            };
        }

        @Override
        public String get(KurumaLocale locale, String key, Object... args) {
            return get(key, args);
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
        public void apply(
            ThemePalette palette,
            int[] clientColors,
            float fadeSpeed
        ) {
        }
    }
}
