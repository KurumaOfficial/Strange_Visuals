package dev.kuruma.features.client;

import dev.kuruma.api.feature.FeatureContext;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.features.client.language.LanguageFeature;

/**
 * Feature provider for the client feature module.
 */
public final class ClientFeatureProvider implements FeatureProvider {
    @Override
    public void registerFeatures(FeatureContext context) {
        LocalizationService localization = context.service(LocalizationService.class);
        context.features().register(new LanguageFeature(localization));
    }
}
