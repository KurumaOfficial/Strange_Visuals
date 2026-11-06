package dev.kuruma.api.feature;

/**
 * Registration sink passed to feature providers.
 */
@FunctionalInterface
public interface FeatureRegistry {
    /**
     * Registers a feature.
     *
     * @param feature feature to register
     * @throws IllegalArgumentException when the identifier is blank or already registered
     * @throws IllegalStateException    when registration has already been closed
     */
    void register(Feature feature);
}
