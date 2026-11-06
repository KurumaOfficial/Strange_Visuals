package dev.kuruma.core;

import dev.kuruma.api.feature.FeatureContext;
import dev.kuruma.api.feature.FeatureRegistry;
import dev.kuruma.api.service.ServiceRegistry;

/**
 * Core implementation of the feature runtime context.
 */
final class CoreFeatureContext implements FeatureContext {
    private final FeatureManager features;
    private final ServiceRegistry services;

    CoreFeatureContext(FeatureManager features, ServiceRegistry services) {
        this.features = features;
        this.services = services;
    }

    @Override
    public FeatureRegistry features() {
        return features;
    }

    @Override
    public ServiceRegistry services() {
        return services;
    }
}
