package dev.kuruma.features.client;

import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.feature.FeatureRegistry;
import dev.kuruma.features.client.intro.StartIntroFeature;

/** The client feature pack: a provider only lists features. */
public final class ClientFeatureProvider implements FeatureProvider {

    @Override
    public void registerFeatures(FeatureRegistry registry) {
        registry.register(new ThemeFeature());
        registry.register(new KeyBindFeature());
        registry.register(new LanguageFeature());
        registry.register(new AspectRatioFeature());
        registry.register(new ZoomFeature());
        registry.register(new NoRenderFeature());
        registry.register(new NameProtectFeature());
        registry.register(new HitSoundsFeature());
        registry.register(new HandTweaksFeature());
        registry.register(new FakePlayerFeature());
        registry.register(new AutoRunFeature());
        registry.register(new AutoRespawnFeature());
        registry.register(new ChatHelperFeature());
        registry.register(new FreeLookFeature());
        registry.register(new AddFriendFeature());
        registry.register(new SmoothCameraFeature());
        registry.register(new CameraTweaksFeature());
        registry.register(new SmoothInterfaceFeature());
        registry.register(new OptimizationFeature());
        registry.register(new ModuleSoundsFeature());
        registry.register(new LowArmorNotifyFeature());
        registry.register(new PotionTrackerFeature());
        registry.register(new UseTrackerFeature());
        registry.register(new ItemPickupFeature());
        registry.register(new PvpSafeFeature());
        registry.register(new PlayTimeFeature());
        registry.register(new HeldItemFadeFeature());
        registry.register(new EmojiFeature());
        registry.register(new DiscordPresenceFeature());
        registry.register(new StartIntroFeature());
    }
}
