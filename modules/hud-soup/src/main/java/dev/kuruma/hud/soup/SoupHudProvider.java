package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the Soup HUD style. */
public final class SoupHudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        return List.of(new SoupHudStyle(services.require(ClientTheme.class)));
    }
}
