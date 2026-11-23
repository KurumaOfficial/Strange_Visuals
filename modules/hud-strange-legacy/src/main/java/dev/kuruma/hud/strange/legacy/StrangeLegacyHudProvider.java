package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the Strange HUD layouts. */
public final class StrangeLegacyHudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        ClientTheme theme = services.require(ClientTheme.class);
        LocalizationService localization = services.require(LocalizationService.class);
        Overrides overrides = services.require(Overrides.class);
        return List.of(
            new StrangeLegacyHudStyle(new Kit(StrangeHudLayout.LEGACY, theme, localization, overrides)),
            new StrangeLegacyHudStyle(new Kit(StrangeHudLayout.MODERN, theme, localization, overrides)),
            new StrangeLegacyHudStyle(new Kit(StrangeHudLayout.CLASSIC, theme, localization, overrides))
        );
    }
}
