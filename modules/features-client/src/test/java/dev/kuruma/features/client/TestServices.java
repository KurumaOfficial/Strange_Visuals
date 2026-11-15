package dev.kuruma.features.client;

import dev.kuruma.api.service.ServiceRegistry;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Minimal service registry for feature tests: no freezing, no lifecycle. */
final class TestServices implements ServiceRegistry {

    private final Map<Class<?>, Object> services = new HashMap<>();

    <T> void put(Class<T> type, T value) {
        services.put(type, value);
    }

    @Override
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
