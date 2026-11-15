package dev.kuruma.features.client;

import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.feature.FeatureRegistry;

/**
 * The client feature pack.
 *
 * <p>A provider only lists features; it holds no state, performs no side effects and is created by
 * the composition root through the {@code kuruma:features} entrypoint.
 */
public final class ClientFeatureProvider implements FeatureProvider {

    @Override
    public void registerFeatures(FeatureRegistry registry) {
        registry.register(new KeyBindFeature());
        registry.register(new AspectRatioFeature());
    }
}
