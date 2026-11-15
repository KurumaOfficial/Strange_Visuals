package dev.kuruma.features.client;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;

/**
 * No fire: the flame overlay no longer covers the screen while the player burns.
 *
 * <p>Only the fire overlay is taken over; water, the block overlay and the item activation stay
 * vanilla.
 */
public final class NoFireFeature extends Feature {

    private VanillaHud hud;

    public NoFireFeature() {
        super("nofire", FeatureCategory.VISUALS);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        hud = services.require(VanillaHud.class);
        hud.hide(VanillaHudElement.FIRE_OVERLAY);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (hud != null) {
            hud.show(VanillaHudElement.FIRE_OVERLAY);
            hud = null;
        }
    }
}
