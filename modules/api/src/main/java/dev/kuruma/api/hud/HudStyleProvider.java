package dev.kuruma.api.hud;

import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Fabric entrypoint of a HUD style module. */
public interface HudStyleProvider {

    /** Entrypoint key under which style modules list their provider. */
    String ENTRYPOINT = "kuruma:hud_style";

    /**
     * The styles the module contributes; called once while the client starts.
     *
     * @param services the client's services; a style keeps what it needs, such as the theme
     */
    List<HudStyle> provideStyles(ServiceRegistry services);
}
