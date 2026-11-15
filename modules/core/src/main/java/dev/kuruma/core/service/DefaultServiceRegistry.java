package dev.kuruma.core.service;

import dev.kuruma.api.service.ServiceRegistry;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Map-backed {@link ServiceRegistry}. Registration is serialised; lookups are lock-free so that a
 * frozen registry can be read from the render path without contention.
 */
public final class DefaultServiceRegistry implements ServiceRegistry {

    private final ConcurrentHashMap<Class<?>, Object> services = new ConcurrentHashMap<>();
    private volatile boolean frozen;

    @Override
    public synchronized <T> void register(Class<T> serviceType, T implementation) {
        Objects.requireNonNull(serviceType, "serviceType");
        Objects.requireNonNull(implementation, "implementation");
        if (frozen) {
            throw new IllegalStateException("Service registry is frozen, cannot register " + serviceType.getName());
        }
        if (!serviceType.isInstance(implementation)) {
            throw new IllegalArgumentException(
                implementation.getClass().getName() + " does not implement " + serviceType.getName());
        }
        if (services.putIfAbsent(serviceType, implementation) != null) {
            throw new IllegalArgumentException("Service already registered: " + serviceType.getName());
        }
    }

    @Override
    public <T> Optional<T> get(Class<T> serviceType) {
        return Optional.ofNullable(serviceType.cast(services.get(Objects.requireNonNull(serviceType, "serviceType"))));
    }

    @Override
    public <T> T require(Class<T> serviceType) {
        Object service = services.get(Objects.requireNonNull(serviceType, "serviceType"));
        if (service == null) {
            throw new IllegalStateException("Service not registered: " + serviceType.getName());
        }
        return serviceType.cast(service);
    }

    @Override
    public boolean isRegistered(Class<?> serviceType) {
        return services.containsKey(Objects.requireNonNull(serviceType, "serviceType"));
    }

    @Override
    public boolean isFrozen() {
        return frozen;
    }

    @Override
    public synchronized void freeze() {
        frozen = true;
    }
}
