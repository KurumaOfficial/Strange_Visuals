package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FireValue;
import dev.kuruma.api.client.OverrideSlots.HiddenOverlays;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import java.util.List;
import java.util.function.Consumer;

/**
 * No render: hides the flames of a burning player or lowers and fades them, and hides other vanilla
 * overlays and effects.
 *
 * <p>The fire part is the SOUP reference's {@code NoFire}: {@code hidefire} (off), otherwise a
 * vertical offset of -0.5 to 0 (default -0.2) and an opacity of 0 to 1 (default 0.5), through the
 * {@link OverrideSlots#FIRE_OVERLAY} slot. The rest is Strange Visuals' "Без рендера", with its
 * defaults: the block overlay, the hurt tilt, the pumpkin view and the portal swirl hidden, the
 * scoreboard kept; through the {@link OverrideSlots#HIDDEN_OVERLAYS} slot. (Strange's fire and block
 * overlay switches never took effect - their names were compared in a broken encoding; here they
 * do.) The feature keeps its id {@code nofire} so saved settings stay.
 */
public final class NoRenderFeature extends Feature {

    private final BooleanSetting hide = settings().bool("hidefire", false);
    private final FloatSetting offsetY = settings().when(() -> !hide.get()).floating("yoffset", -0.2f, -0.5f, 0.0f);
    private final FloatSetting alpha = settings().when(() -> !hide.get()).floating("firealpha", 0.5f, 0.0f, 1.0f);
    private final BooleanSetting blockOverlay = settings().bool("blockoverlay", true);
    private final BooleanSetting hurtTilt = settings().bool("hurttilt", true);
    private final BooleanSetting pumpkin = settings().bool("pumpkin", true);
    private final BooleanSetting portal = settings().bool("portal", true);
    private final BooleanSetting scoreboard = settings().bool("scoreboard", false);
    private final List<Setting<?>> watched = List.of(hide, offsetY, alpha, blockOverlay, hurtTilt, pumpkin, portal, scoreboard);
    private final Consumer<Object> applyListener = value -> apply();
    private Overrides overrides;

    public NoRenderFeature() {
        super("nofire", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        watched.forEach(setting -> setting.addListener(applyListener));
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        watched.forEach(setting -> setting.removeListener(applyListener));
        if (overrides != null) {
            overrides.clear(OverrideSlots.FIRE_OVERLAY);
            overrides.clear(OverrideSlots.HIDDEN_OVERLAYS);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.FIRE_OVERLAY, new FireValue(hide.get(), offsetY.get(), alpha.get()));
            overrides.set(OverrideSlots.HIDDEN_OVERLAYS, new HiddenOverlays(blockOverlay.get(), hurtTilt.get(), pumpkin.get(),
                portal.get(), scoreboard.get()));
        }
    }
}
