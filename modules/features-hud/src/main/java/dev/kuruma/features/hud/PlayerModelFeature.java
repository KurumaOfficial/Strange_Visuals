package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.PlayerModelView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;

/**
 * The player's own model in a card on the screen, as the inventory screen draws it (ADR-0230). It
 * shows the skin, the armour and the held items the player already wears; "follow" turns the model
 * with the way the player looks.
 */
public final class PlayerModelFeature extends Feature implements PlayerModelView {

    private final FloatSetting scale = settings().steppedFloat("scale", 1.0f, 0.6f, 2.0f, 0.1f);
    private final BooleanSetting background = settings().bool("background", true);
    private final BooleanSetting follow = settings().bool("follow", true);

    public PlayerModelFeature() {
        super("playermodel", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Hud.class).show(HudElements.PLAYER_MODEL, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.PLAYER_MODEL);
    }

    @Override
    public float scale() {
        return scale.get();
    }

    @Override
    public boolean background() {
        return background.get();
    }

    @Override
    public boolean follow() {
        return follow.get();
    }
}
