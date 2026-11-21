package dev.kuruma.hud.system;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the System HUD style. */
public final class SystemHudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        return List.of(new SystemHudStyle(
            new Look(services.require(ClientTheme.class), services.require(LocalizationService.class))));
    }
}
