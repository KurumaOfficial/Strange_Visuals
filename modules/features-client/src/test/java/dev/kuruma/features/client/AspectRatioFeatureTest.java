package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.AspectOverride;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class AspectRatioFeatureTest {

    private static final class StubAspect implements AspectOverride {
        private boolean active;
        private float scale = 1.0f;

        @Override
        public boolean isActive() {
            return active;
        }

        @Override
        public float scale() {
            return scale;
        }

        @Override
        public void set(boolean active, float scale) {
            this.active = active;
            this.scale = scale;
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

    private final StubAspect aspect = new StubAspect();
    private final Registry registry = new Registry();
    private final AspectRatioFeature feature = new AspectRatioFeature();

    private AspectRatioFeature enabled() {
        registry.put(AspectOverride.class, aspect);
        feature.onEnable(registry);
        return feature;
    }

    @Test
    void enablingPublishesTheCurrentScale() {
        enabled();
        assertTrue(aspect.isActive());
        assertEquals(1.0f, aspect.scale(), "the default must be vanilla");

        feature.ratio().set(1.5f);
        assertEquals(1.5f, aspect.scale());
    }

    @Test
    void disablingRestoresTheVanillaMatrix() {
        enabled();
        feature.ratio().set(1.7f);

        feature.onDisable(registry);

        assertFalse(aspect.isActive());
        assertEquals(1.0f, aspect.scale());
    }

    @Test
    void theScaleIsClampedToTheDeclaredRange() {
        enabled();
        feature.ratio().set(10.0f);
        assertEquals(2.0f, aspect.scale());

        feature.ratio().set(0.1f);
        assertEquals(0.5f, aspect.scale());
    }
}
