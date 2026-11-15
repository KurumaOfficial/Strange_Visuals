package dev.kuruma.api.feature;

/**
 * A module that contributes features. Such a module declares itself in its {@code fabric.mod.json}
 * under {@link #ENTRYPOINT}; the composition root finds it there and never imports its classes.
 *
 * <p>Providers are called once, on the client thread, while the client starts and before the
 * features are frozen. A provider must not look up services in its constructor and must not keep
 * state besides the features it registers.
 */
public interface FeatureProvider {

    /** Entrypoint key every feature module is declared under. */
    String ENTRYPOINT = "kuruma:features";

    /**
     * Registers this module's features.
     *
     * @throws IllegalArgumentException if a feature id is already taken; the composition root logs
     *     the failure and keeps the features the other modules registered
     */
    void registerFeatures(FeatureRegistry registry);
}
