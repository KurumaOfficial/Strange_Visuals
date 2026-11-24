package dev.kuruma.hud.style4;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the style 4 HUD style. */
public final class Style4HudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        return List.of(new Style4HudStyle(
            new Look(services.require(ClientTheme.class), services.require(LocalizationService.class))));
    }
}
