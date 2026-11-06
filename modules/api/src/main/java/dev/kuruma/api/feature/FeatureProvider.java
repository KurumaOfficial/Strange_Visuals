package dev.kuruma.api.feature;

/**
 * Fabric entrypoint contract for a module that contributes features.
 *
 * <p>Providers are discovered through the {@code kuruma:features} entrypoint. They must only
 * register features and must not perform heavy work during registration.</p>
 */
@FunctionalInterface
public interface FeatureProvider {
    /**
     * Registers all features contributed by this provider.
     *
     * @param context runtime context with the feature registry and services
     */
    void registerFeatures(FeatureContext context);
}
