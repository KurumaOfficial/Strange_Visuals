/**
 * Реализация ServiceRegistry.
 *
 * <p>Thread-safe реализация реестра сервисов.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.service;

import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public final class ServiceRegistryImpl implements ServiceRegistry {

    private final Map<Class<?>, Object> services = new ConcurrentHashMap<>();
    private final Map<Class<?>, Supplier<?>> lazyServices = new ConcurrentHashMap<>();

    @Override
    public <T> void register(@NotNull Class<T> serviceType, @NotNull T implementation) {
        Objects.requireNonNull(serviceType, "serviceType cannot be null");
        Objects.requireNonNull(implementation, "implementation cannot be null");

        if (services.containsKey(serviceType) || lazyServices.containsKey(serviceType)) {
            throw new IllegalStateException("Service already registered: " + serviceType.getName());
        }

        services.put(serviceType, implementation);
        HoloLogger.debug("Service registered: {}", serviceType.getSimpleName());
    }

    @Override
    public <T> void registerLazy(@NotNull Class<T> serviceType, @NotNull Supplier<T> supplier) {
        Objects.requireNonNull(serviceType, "serviceType cannot be null");
        Objects.requireNonNull(supplier, "supplier cannot be null");

        if (services.containsKey(serviceType) || lazyServices.containsKey(serviceType)) {
            throw new IllegalStateException("Service already registered: " + serviceType.getName());
        }

        lazyServices.put(serviceType, supplier);
        HoloLogger.debug("Lazy service registered: {}", serviceType.getSimpleName());
    }

    @Override
    @NotNull
    public <T> Optional<T> get(@NotNull Class<T> serviceType) {
        Objects.requireNonNull(serviceType, "serviceType cannot be null");

        // Сначала проверяем готовые сервисы
        Object service = services.get(serviceType);
        if (service != null) {
            return Optional.of(serviceType.cast(service));
        }

        // Проверяем ленивые сервисы
        Supplier<?> supplier = lazyServices.get(serviceType);
        if (supplier == null) {
            return Optional.empty();
        }

        synchronized (lazyServices) {
            service = services.get(serviceType);
            if (service != null) {
                return Optional.of(serviceType.cast(service));
            }

            supplier = lazyServices.remove(serviceType);
            if (supplier == null) {
                service = services.get(serviceType);
                return service != null ? Optional.of(serviceType.cast(service)) : Optional.empty();
            }

            T impl = serviceType.cast(Objects.requireNonNull(
                supplier.get(),
                () -> "Lazy service supplier returned null for " + serviceType.getName()
            ));
            services.put(serviceType, impl);
            HoloLogger.debug("Lazy service initialized: {}", serviceType.getSimpleName());
            return Optional.of(impl);
        }
    }

    @Override
    public boolean isRegistered(@NotNull Class<?> serviceType) {
        Objects.requireNonNull(serviceType, "serviceType cannot be null");
        return services.containsKey(serviceType) || lazyServices.containsKey(serviceType);
    }

    @Override
    public <T> boolean unregister(@NotNull Class<T> serviceType) {
        Objects.requireNonNull(serviceType, "serviceType cannot be null");

        boolean removed = services.remove(serviceType) != null;
        removed |= lazyServices.remove(serviceType) != null;

        if (removed) {
            HoloLogger.debug("Service unregistered: {}", serviceType.getSimpleName());
        }

        return removed;
    }
}
