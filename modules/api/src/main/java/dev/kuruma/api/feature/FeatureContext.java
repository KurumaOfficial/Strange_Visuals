package dev.kuruma.api.feature;

import dev.kuruma.api.service.ServiceRegistry;

/**
 * Runtime context passed to feature providers.
 */
public interface FeatureContext {
    /**
     * Returns the feature registration sink.
     *
     * @return feature registry
     */
    FeatureRegistry features();

    /**
     * Returns the service registry.
     *
     * @return service registry
     */
    ServiceRegistry services();

    /**
     * Resolves a required service.
     *
     * @param type service contract
     * @param <T>  service type
     * @return registered service
     */
    default <T> T service(Class<T> type) {
        return services().get(type);
    }
}
