package dev.kuruma.features.world;

import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.feature.FeatureRegistry;

/** The world feature pack. A provider only lists features: no state, no side effects. */
public final class WorldFeatureProvider implements FeatureProvider {

    @Override
    public void registerFeatures(FeatureRegistry registry) {
        registry.register(new FogFeature());
        registry.register(new TimeFeature());
        registry.register(new SkyColorFeature());
        registry.register(new ItemPhysicsFeature());
        registry.register(new LightFeature());
        registry.register(new BrightFeature());
        registry.register(new GpsFeature());
    }
}
