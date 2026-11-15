package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FireValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;

/**
 * No fire: hides the flames of a burning player or lowers and fades them.
 *
 * <p>The reference's {@code NoFire} module: {@code hidefire} (off), otherwise a vertical offset of
 * -0.5 to 0 (default -0.2) and an opacity of 0 to 1 (default 0.5). The overlay is described by the
 * {@link OverrideSlots#FIRE_OVERLAY} slot.
 */
public final class NoFireFeature extends Feature {

    private final BooleanSetting hide = settings().bool("hidefire", false);
    private final FloatSetting offsetY = settings().when(() -> !hide.get()).floating("yoffset", -0.2f, -0.5f, 0.0f);
    private final FloatSetting alpha = settings().when(() -> !hide.get()).floating("firealpha", 0.5f, 0.0f, 1.0f);
    private final Consumer<Object> applyListener = value -> apply();
    private Overrides overrides;

    public NoFireFeature() {
        super("nofire", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        hide.addListener(applyListener);
        offsetY.addListener(applyListener);
        alpha.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        hide.removeListener(applyListener);
        offsetY.removeListener(applyListener);
        alpha.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.FIRE_OVERLAY);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.FIRE_OVERLAY, new FireValue(hide.get(), offsetY.get(), alpha.get()));
        }
    }
}
