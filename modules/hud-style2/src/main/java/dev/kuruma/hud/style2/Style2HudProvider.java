package dev.kuruma.hud.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the style 2 HUD layouts. */
public final class Style2HudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        ClientTheme theme = services.require(ClientTheme.class);
        LocalizationService localization = services.require(LocalizationService.class);
        Overrides overrides = services.require(Overrides.class);
        return List.of(
            new Style2HudStyle(new Kit(Style2HudLayout.LEGACY, theme, localization, overrides)),
            new Style2HudStyle(new Kit(Style2HudLayout.MODERN, theme, localization, overrides)),
            new Style2HudStyle(new Kit(Style2HudLayout.CLASSIC, theme, localization, overrides))
        );
    }
}
