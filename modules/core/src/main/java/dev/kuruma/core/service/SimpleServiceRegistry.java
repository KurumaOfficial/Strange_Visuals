package dev.kuruma.core.service;

import dev.kuruma.api.service.ServiceRegistry;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Startup-only typed service registry.
 *
 * <p>Registration happens on the client thread during initialization; resolution is read-only
 * afterwards.</p>
 */
public final class SimpleServiceRegistry implements ServiceRegistry {
    private final Map<Class<?>, Object> services = new LinkedHashMap<>();

    @Override
    public <T> void register(Class<T> type, T service) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(service, "service");
        Object previous = services.putIfAbsent(type, service);
        if (previous != null) {
            throw new IllegalStateException("Service already registered: " + type.getName());
        }
    }

    @Override
    public <T> T get(Class<T> type) {
        Objects.requireNonNull(type, "type");
        Object service = services.get(type);
        if (service == null) {
            throw new IllegalStateException("Service not registered: " + type.getName());
        }
        return type.cast(service);
    }

    /**
     * Resolves an optional service.
     *
     * @param type service contract
     * @param <T>  service type
     * @return registered service, or {@code null} when absent
     */
    public <T> T find(Class<T> type) {
        Objects.requireNonNull(type, "type");
        Object service = services.get(type);
        return service == null ? null : type.cast(service);
    }
}
