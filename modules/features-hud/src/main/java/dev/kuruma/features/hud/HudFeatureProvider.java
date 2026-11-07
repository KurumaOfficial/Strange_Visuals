package dev.kuruma.features.hud;

import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureContext;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.armor.ArmorFeature;

/**
 * Feature provider for the HUD feature module.
 */
public final class HudFeatureProvider implements FeatureProvider {
    @Override
    public void registerFeatures(FeatureContext context) {
        FeatureCatalog catalog = context.service(FeatureCatalog.class);
        HudRenderService hud = context.service(HudRenderService.class);
        ThemeService theme = context.service(ThemeService.class);
        context.features().register(new ArmorFeature(catalog, hud, theme));
    }
}
