package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.gui.GuiGraphics;
import org.junit.jupiter.api.Test;

class ModulesListFeatureTest {

    /** A feature that can be switched on and off in the catalog stub. */
    private static final class Probe extends Feature {
        private final boolean alwaysOn;

        private Probe(String id, boolean alwaysOn) {
            super(id, FeatureCategory.CLIENT);
            this.alwaysOn = alwaysOn;
        }

        @Override
        public boolean alwaysEnabled() {
            return alwaysOn;
        }
    }

    private static final class StubCatalog implements FeatureCatalog {
        private final Map<String, Feature> features = new LinkedHashMap<>();
        private final Map<String, Boolean> enabled = new HashMap<>();
        private final List<FeatureListener> listeners = new ArrayList<>();

        private void add(Feature feature, boolean on) {
            features.put(feature.id(), feature);
            enabled.put(feature.id(), on);
            for (FeatureListener listener : listeners) {
                listener.onEnabledChanged(feature, on);
            }
        }

        @Override
        public List<Feature> all() {
            return List.copyOf(features.values());
        }

        @Override
        public Optional<Feature> find(String id) {
            return Optional.ofNullable(features.get(id));
        }

        @Override
        public boolean isEnabled(String id) {
            return Boolean.TRUE.equals(enabled.get(id));
        }

        @Override
        public boolean setEnabled(String id, boolean state) {
            enabled.put(id, state);
            for (FeatureListener listener : listeners) {
                listener.onEnabledChanged(features.get(id), state);
            }
            return true;
        }

        @Override
        public boolean toggle(String id) {
            return setEnabled(id, !isEnabled(id));
        }

        @Override
        public int bind(String id) {
            return -1;
        }

        @Override
        public void setBind(String id, int code) {
        }

        @Override
        public void addListener(FeatureListener listener) {
            listeners.add(listener);
        }

        @Override
        public void removeListener(FeatureListener listener) {
            listeners.remove(listener);
        }
    }

    private static final class StubHud implements HudRenderer {
        private final List<HudElement> elements = new ArrayList<>();

        @Override
        public void add(HudElement element) {
            elements.add(element);
        }

        @Override
        public void remove(HudElement element) {
            elements.remove(element);
        }

        @Override
        public void render(GuiGraphics graphics) {
        }
    }

    private static final class Registry implements ServiceRegistry {
        private final Map<Class<?>, Object> services = new HashMap<>();

        private <T> void put(Class<T> type, T value) {
            services.put(type, value);
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T> void register(Class<T> serviceType, T implementation) {
            services.put(serviceType, implementation);
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T> Optional<T> get(Class<T> serviceType) {
            return Optional.ofNullable((T) services.get(serviceType));
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T> T require(Class<T> serviceType) {
            T service = (T) services.get(serviceType);
            if (service == null) {
                throw new IllegalStateException("Service not registered: " + serviceType.getName());
            }
            return service;
        }

        @Override
        public boolean isRegistered(Class<?> serviceType) {
            return services.containsKey(serviceType);
        }

        @Override
        public boolean isFrozen() {
            return false;
        }

        @Override
        public void freeze() {
        }
    }

    private final StubCatalog catalog = new StubCatalog();
    private final StubHud hud = new StubHud();
    private final Registry registry = new Registry();
    private final ModulesListFeature feature = new ModulesListFeature();

    private ModulesListFeature enabled(Feature... features) {
        registry.put(FeatureCatalog.class, catalog);
        registry.put(HudRenderer.class, hud);
        registry.put(LocalizationService.class, new LocalizationService() {
            @Override
            public String get(String key) {
                return "t:" + key;
            }

            @Override
            public boolean has(String key) {
                return true;
            }
        });
        feature.onEnable(registry);
        for (Feature probe : features) {
            catalog.add(probe, true);
        }
        return feature;
    }

    @Test
    void onlySwitchableEnabledFeaturesAreListed() {
        enabled(new Probe("fog", false), new Probe("keybind", true), new Probe("offone", false));
        catalog.setEnabled("offone", false);

        feature.onTick(registry);

        assertEquals(List.of("t:feature.fog.name"), feature.rowsView());
    }

    @Test
    void theListRebuildsWhenAFeatureChangesState() {
        enabled(new Probe("fog", false), new Probe("time", false));
        feature.onTick(registry);
        assertEquals(2, feature.rowsView().size());

        catalog.setEnabled("time", false);
        feature.onTick(registry);

        assertEquals(List.of("t:feature.fog.name"), feature.rowsView());
    }

    @Test
    void disablingClearsTheRows() {
        enabled(new Probe("fog", false));
        feature.onTick(registry);
        assertTrue(!feature.rowsView().isEmpty());

        feature.onDisable(registry);

        assertTrue(feature.rowsView().isEmpty());
        assertTrue(hud.elements.isEmpty());
    }
}
