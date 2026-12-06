package dev.kuruma.features.visuals;

import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.feature.FeatureRegistry;

/** The visuals feature pack: a provider only lists features. */
public final class VisualsFeatureProvider implements FeatureProvider {

    @Override
    public void registerFeatures(FeatureRegistry registry) {
        registry.register(new BlockHighlightFeature());
        registry.register(new HitboxesFeature());
        registry.register(new ChinaHatFeature());
        registry.register(new HaloFeature());
        registry.register(new HaloSpritesFeature());
        registry.register(new HaloTorusFeature());
        registry.register(new OrbitSpheresFeature());
        registry.register(new EmotesFeature());
        registry.register(new GraffitiFeature());
        registry.register(new KurumaCapeFeature());
        registry.register(new ShoulderParrotFeature());
        registry.register(new ModelCosmeticsFeature());
        registry.register(new CapesFeature());
        registry.register(new CompanionsFeature());
        registry.register(new WaveCapeFeature());
        registry.register(new NinjaRunFeature());
        registry.register(new RudyCharacterFeature());
        registry.register(new LightwearFeature());
        registry.register(new JumpCirclesFeature());
        registry.register(new TargetRenderFeature());
        registry.register(new FriendsTargetRenderFeature());
        registry.register(new TrailsFeature());
        registry.register(new BordersFeature());
        registry.register(new ParticleTweaksFeature());
        registry.register(new BreakHighlightFeature());
        registry.register(new HitParticlesFeature());
        registry.register(new HitColorFeature());
        registry.register(new DamageNumbersFeature());
        registry.register(new TntTimerFeature());
        registry.register(new ArrowNametagFeature());
        registry.register(new TotemParticlesFeature());
        registry.register(new HitBubblesFeature());
        registry.register(new AmbientParticlesFeature());
        registry.register(new KillEffectFeature());
        registry.register(new EndCrystalFeature());
        registry.register(new TrinketFeature());
        registry.register(new HandsShaderFeature());
        registry.register(new ScreenFiltersFeature());
        registry.register(new GlintFeature());
        registry.register(new ArmorColorFeature());
        registry.register(new FogBlurFeature());
        registry.register(new WorldTintFeature());
        registry.register(new PlayerScalerFeature());
        registry.register(new NameTagsFeature());
        registry.register(new PlayerOutlinesFeature());
        registry.register(new DroppedItemsFeature());
        registry.register(new TrajectoriesFeature());
        registry.register(new ItemRadiusFeature());
        registry.register(new ShulkerPreviewFeature());
        registry.register(new CursorParticlesFeature());
        registry.register(new FlyingCubesFeature());
        registry.register(new DashCubesFeature());
        registry.register(new JumpHitFeature());
        registry.register(new GhostFeature());
        registry.register(new PlayerAnimationsFeature());
        registry.register(new HitWavesFeature());
        registry.register(new HitRangeFeature());
        registry.register(new SkinSwapFeature());
    }
}
