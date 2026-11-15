package dev.kuruma.api.feature;

/** Where feature modules hand their features to the runtime while the client starts. */
public interface FeatureRegistry {

    /**
     * @throws IllegalArgumentException if another feature already uses the id
     * @throws IllegalStateException if registration is over
     */
    void register(Feature feature);
}
