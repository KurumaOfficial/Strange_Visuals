package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the Strange Legacy HUD style. */
public final class StrangeLegacyHudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        return List.of(new StrangeLegacyHudStyle(
            new Kit(services.require(ClientTheme.class), services.require(LocalizationService.class),
                services.require(Overrides.class))));
    }
}
