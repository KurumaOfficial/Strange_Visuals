package dev.kuruma.features.hud;

import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.feature.FeatureRegistry;

/** The HUD feature pack: a provider only lists features. */
public final class HudFeatureProvider implements FeatureProvider {

    @Override
    public void registerFeatures(FeatureRegistry registry) {
        registry.register(new WatermarkFeature());
    }
}
