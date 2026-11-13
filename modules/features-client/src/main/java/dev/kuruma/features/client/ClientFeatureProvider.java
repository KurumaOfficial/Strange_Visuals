package dev.kuruma.features.client;

import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureContext;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.gui.MenuService;
import dev.kuruma.api.input.KeyInputService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.render.AspectRatioService;
import dev.kuruma.api.render.BlockHighlightService;
import dev.kuruma.api.render.BrightService;
import dev.kuruma.api.render.EndCrystalService;
import dev.kuruma.api.render.FogService;
import dev.kuruma.api.render.HandShaderService;
import dev.kuruma.api.render.HandTweakService;
import dev.kuruma.api.render.JumpService;
import dev.kuruma.api.render.LightService;
import dev.kuruma.api.render.TimeService;
import dev.kuruma.api.render.TotemParticleService;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.sound.HitSoundService;
import dev.kuruma.api.text.NameProtectionService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.ambientparticles.AmbientParticlesFeature;
import dev.kuruma.features.client.aspectratio.AspectRatioFeature;
import dev.kuruma.features.client.balancer.BalancerFeature;
import dev.kuruma.features.client.blockhighlight.BlockHighLightFeature;
import dev.kuruma.features.client.bright.BrightFeature;
import dev.kuruma.features.client.chinahat.ChinaHatFeature;
import dev.kuruma.features.client.endcrystal.EndCrystalFeature;
import dev.kuruma.features.client.fog.FogFeature;
import dev.kuruma.features.client.fakeplayer.FakePlayerFeature;
import dev.kuruma.features.client.handsshader.HandShaderFeature;
import dev.kuruma.features.client.hitboxes.HitboxesFeature;
import dev.kuruma.features.client.hitbubbles.HitBubblesFeature;
import dev.kuruma.features.client.hitparticles.HitParticlesFeature;
import dev.kuruma.features.client.handtweaks.HandTweaksFeature;
import dev.kuruma.features.client.hitsounds.HitSoundsFeature;
import dev.kuruma.features.client.jumpcircles.JumpCirclesFeature;
import dev.kuruma.features.client.keybind.KeyBindFeature;
import dev.kuruma.features.client.killeffect.KillEffectFeature;
import dev.kuruma.features.client.light.LightFeature;
import dev.kuruma.features.client.language.LanguageFeature;
import dev.kuruma.features.client.nameprotect.NameProtectFeature;
import dev.kuruma.features.client.targetrender.FriendsTargetRenderFeature;
import dev.kuruma.features.client.targetrender.TargetRenderFeature;
import dev.kuruma.features.client.theme.ThemeFeature;
import dev.kuruma.features.client.time.TimeFeature;
import dev.kuruma.features.client.totemparticles.TotemParticlesFeature;
import dev.kuruma.features.client.totempop.TotemPopFeature;
import dev.kuruma.features.client.trails.TrailsFeature;

/**
 * Feature provider for the client feature module.
 */
public final class ClientFeatureProvider implements FeatureProvider {
    @Override
    public void registerFeatures(FeatureContext context) {
        LocalizationService localization = context.service(LocalizationService.class);
        ThemeService theme = context.service(ThemeService.class);
        FeatureCatalog catalog = context.service(FeatureCatalog.class);
        FogService fog = context.service(FogService.class);
        AspectRatioService aspectRatio = context.service(AspectRatioService.class);
        BrightService bright = context.service(BrightService.class);
        LightService light = context.service(LightService.class);
        TimeService time = context.service(TimeService.class);
        FriendService friends = context.service(FriendService.class);
        JumpService jumps = context.service(JumpService.class);
        KeyInputService keyInput = context.service(KeyInputService.class);
        MenuService menus = context.service(MenuService.class);
        context.features().register(new KeyBindFeature(keyInput, menus));
        TotemParticlesFeature totemParticles = new TotemParticlesFeature(theme);
        context.features().register(totemParticles);
        context.services().register(TotemParticleService.class, totemParticles);
        context.features().register(new TotemPopFeature(keyInput, totemParticles));
        context.features().register(new LanguageFeature(localization));
        context.features().register(new ThemeFeature(theme));
        context.features().register(new FogFeature(fog, theme));
        context.features().register(new AspectRatioFeature(aspectRatio));
        context.features().register(new BalancerFeature());
        context.features().register(new BrightFeature(bright));
        context.features().register(new LightFeature(light, theme));
        context.features().register(new TimeFeature(time));
        BlockHighLightFeature blockHighlight = new BlockHighLightFeature(theme);
        context.features().register(blockHighlight);
        context.services().register(BlockHighlightService.class, blockHighlight);
        context.features().register(new HitboxesFeature(theme, friends));
        context.features().register(new AmbientParticlesFeature(theme));
        context.features().register(new HitParticlesFeature(theme));
        context.features().register(new KillEffectFeature(theme, friends));
        context.features().register(new FakePlayerFeature(catalog));
        context.features().register(new HitBubblesFeature(theme));
        context.features().register(new JumpCirclesFeature(theme, jumps));
        context.features().register(new ChinaHatFeature(theme, friends));
        context.features().register(new TrailsFeature(theme, friends));
        TargetRenderFeature targetRender = new TargetRenderFeature(theme);
        context.features().register(targetRender);
        context.features().register(
            new FriendsTargetRenderFeature(theme, friends, targetRender)
        );
        NameProtectFeature nameProtect = new NameProtectFeature(friends);
        context.features().register(nameProtect);
        context.services().register(NameProtectionService.class, nameProtect);
        HandTweaksFeature handTweaks = new HandTweaksFeature();
        context.features().register(handTweaks);
        context.services().register(HandTweakService.class, handTweaks);
        HandShaderFeature handShader = new HandShaderFeature();
        context.features().register(handShader);
        context.services().register(HandShaderService.class, handShader);
        HitSoundsFeature hitSounds = new HitSoundsFeature();
        context.features().register(hitSounds);
        context.services().register(HitSoundService.class, hitSounds);
        EndCrystalFeature endCrystal = new EndCrystalFeature(theme);
        context.features().register(endCrystal);
        context.services().register(EndCrystalService.class, endCrystal.bridge());
    }
}
