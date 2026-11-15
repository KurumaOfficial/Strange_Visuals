package dev.kuruma.features.client;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;

/**
 * Takes the vanilla crosshair over.
 *
 * <p>While the feature is on the vanilla crosshair is not drawn at all; the client will draw its own
 * later, and until then the screen is simply cleaner.
 */
public final class CrosshairFeature extends Feature {

    private VanillaHud hud;

    public CrosshairFeature() {
        super("crosshair", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        hud = services.require(VanillaHud.class);
        hud.hide(VanillaHudElement.CROSSHAIR);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (hud != null) {
            hud.show(VanillaHudElement.CROSSHAIR);
        }
        hud = null;
    }
}
