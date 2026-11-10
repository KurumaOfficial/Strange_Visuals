package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.icons.IconStyle;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HotKeysFeatureTest {
    @Test
    void featureRegistersAndListsModuleBinds() {
        TestHud hud = new TestHud();
        TestCatalog catalog = new TestCatalog();
        catalog.enabled = true;
        TestBindings bindings = new TestBindings(catalog);
        bindings.setBind("totempop", GLFW.GLFW_KEY_P);
        HotKeysFeature feature = feature(hud, new TestPositions(), catalog, bindings);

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
    void unboundAndNonBindableFeaturesAreHidden() {
        TestHud hud = new TestHud();
        TestCatalog catalog = new TestCatalog();
        catalog.enabled = true;
        TestBindings bindings = new TestBindings(catalog);
        HotKeysFeature feature = feature(hud, new TestPositions(), catalog, bindings);

        feature.onEnable();
        assertTrue(feature.entries().isEmpty());

        bindings.setBind("totempop", GLFW.GLFW_KEY_G);
        feature.onTick();
        assertEquals(1, feature.entries().size());

        bindings.setBind("totempop", FeatureBindings.UNBOUND);
        feature.onTick();
        assertTrue(feature.entries().isEmpty());
    }

    @Test
    void activeModeFiltersDisabledFeatures() {
        TestHud hud = new TestHud();
        TestCatalog catalog = new TestCatalog();
        catalog.enabled = false;
        TestBindings bindings = new TestBindings(catalog);
        bindings.setBind("totempop", GLFW.GLFW_KEY_P);
        HotKeysFeature feature = feature(hud, new TestPositions(), catalog, bindings);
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
        TestCatalog catalog,
        FeatureBindings bindings
    ) {
        return new HotKeysFeature(
            catalog,
            bindings,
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

    private static final class ModuleFeature implements Feature {
        private final String id;
        private final FeatureCategory category;
        private final boolean bindable;

        private ModuleFeature(String id, FeatureCategory category, boolean bindable) {
            this.id = id;
            this.category = category;
            this.bindable = bindable;
        }

        @Override
        public String id() {
            return id;
        }

        @Override
        public FeatureCategory category() {
            return category;
        }

        @Override
        public String nameKey() {
            return "module." + id + ".name";
        }

        @Override
        public boolean bindable() {
            return bindable;
        }
    }

    private static final class TestCatalog implements FeatureCatalog {
        private final List<Feature> features = List.of(
            new ModuleFeature("totempop", FeatureCategory.HUD, true),
            new ModuleFeature("targetrender", FeatureCategory.VISUALS, false)
        );
        private boolean enabled;

        @Override
        public List<Feature> features() {
            return features;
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

    private static final class TestBindings implements FeatureBindings {
        private final TestCatalog catalog;
        private final Map<String, Integer> binds = new HashMap<>();

        private TestBindings(TestCatalog catalog) {
            this.catalog = catalog;
        }

        @Override
        public int bind(String featureId) {
            return binds.getOrDefault(featureId, UNBOUND);
        }

        @Override
        public boolean bindable(String featureId) {
            for (Feature feature : catalog.features()) {
                if (feature.id().equals(featureId)) {
                    return feature.bindable();
                }
            }
            throw new IllegalArgumentException("Unknown feature id: " + featureId);
        }

        @Override
        public void setBind(String featureId, int key) {
            binds.put(featureId, key);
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
                case "module.targetrender.name" -> "Target Render";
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
