package dev.kuruma.features.client;

import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.feature.FeatureRegistry;

/** The client feature pack: a provider only lists features. */
public final class ClientFeatureProvider implements FeatureProvider {

    @Override
    public void registerFeatures(FeatureRegistry registry) {
        registry.register(new KeyBindFeature());
        registry.register(new LanguageFeature());
        registry.register(new AspectRatioFeature());
        registry.register(new WatermarkFeature());
        registry.register(new ModulesListFeature());
        registry.register(new PotionsFeature());
        registry.register(new ArmorFeature());
        registry.register(new ConsumableFeature());
        registry.register(new CooldownsFeature());
        registry.register(new TargetHudFeature());
        registry.register(new NotificationsFeature());
        registry.register(new HotkeysFeature());
        registry.register(new PlayerInfoFeature());
        registry.register(new CrosshairFeature());
        registry.register(new NoFireFeature());
    }
}
