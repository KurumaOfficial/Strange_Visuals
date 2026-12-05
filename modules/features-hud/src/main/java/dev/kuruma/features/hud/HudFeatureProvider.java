package dev.kuruma.features.hud;

import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.feature.FeatureRegistry;

/** The HUD feature pack: a provider only lists features. */
public final class HudFeatureProvider implements FeatureProvider {

    @Override
    public void registerFeatures(FeatureRegistry registry) {
        IconsFeature icons = new IconsFeature();
        registry.register(icons);
        registry.register(new HudBlurFeature());
        registry.register(new WatermarkFeature(icons));
        registry.register(new PotionsFeature(icons));
        HotBarFeature hotBar = new HotBarFeature();
        registry.register(hotBar);
        registry.register(new ArmorFeature(hotBar));
        registry.register(new BossBarsFeature());
        registry.register(new ScoreboardFeature());
        registry.register(new NotificationsFeature(icons));
        registry.register(new KillStreakFeature());
        registry.register(new PlayerBadgeFeature());
        registry.register(new HotKeysFeature(icons));
        registry.register(new CooldownsFeature(icons));
        registry.register(new InventoryFeature(icons));
        registry.register(new ConsumableFeature());
        registry.register(new ModulesListFeature());
        registry.register(new PlayerInfoFeature(icons));
        registry.register(new TargetHudFeature());
        SaturationFeature saturation = new SaturationFeature();
        registry.register(saturation);
        registry.register(new LowHpFeature());
        registry.register(new HitCounterFeature());
        registry.register(new TotemBarFeature(saturation));
        registry.register(new UseProgressFeature());
        registry.register(new KeystrokesFeature());
        registry.register(new MusicFeature());
        registry.register(new DirectionFeature());
        registry.register(new MetricsFeature());
        registry.register(new GraphFeature());
        registry.register(new IndicatorFeature());
        registry.register(new LagMeterFeature());
        registry.register(new WelcomerFeature());
        registry.register(new PlayerModelFeature());
        registry.register(new FallDamageFeature());
        registry.register(new CrossHairFeature());
        registry.register(new TotemPopFeature());
        registry.register(new ItemOverlayFeature());
        registry.register(new TabListFeature());
    }
}
