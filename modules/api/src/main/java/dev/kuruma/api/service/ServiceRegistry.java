package dev.kuruma.api.service;

/**
 * Typed service registry exposed to feature providers.
 */
public interface ServiceRegistry {
    /**
     * Registers a service.
     *
     * @param type    service contract
     * @param service implementation
     * @param <T>     service type
     * @throws IllegalStateException when the service is already registered
     */
    <T> void register(Class<T> type, T service);

    /**
     * Resolves a required service.
     *
     * @param type service contract
     * @param <T>  service type
     * @return registered service
     * @throws IllegalStateException when the service is not registered
     */
    <T> T get(Class<T> type);
}
