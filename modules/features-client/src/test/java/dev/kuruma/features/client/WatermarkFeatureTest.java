package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.gui.GuiGraphics;
import org.junit.jupiter.api.Test;

class WatermarkFeatureTest {

    /** Records what the feature registers, without drawing anything. */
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

    private final StubHud hud = new StubHud();
    private final Registry registry = new Registry();
    private final WatermarkFeature feature = new WatermarkFeature();

    private WatermarkFeature enabled() {
        registry.put(HudRenderer.class, hud);
        feature.onEnable(registry);
        return feature;
    }

    @Test
    void theElementIsRegisteredWhileTheFeatureIsOnAndRemovedWhenItIsOff() {
        enabled();
        assertEquals(1, hud.elements.size());
        assertEquals("watermark", hud.elements.get(0).id());

        feature.onDisable(registry);
        assertTrue(hud.elements.isEmpty());
    }

    @Test
    void theFeatureIsOnByDefaultAndDrawsItsOwnElement() {
        assertTrue(feature.enabledByDefault());
        assertFalse(feature.alwaysEnabled(), "the user can switch the watermark off");
        assertTrue(feature.bindable());
        assertEquals("watermark", feature.id());
        assertEquals("feature.watermark.name", feature.nameKey());
    }

}
