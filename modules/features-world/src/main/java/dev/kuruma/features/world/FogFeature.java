package dev.kuruma.features.world;

import dev.kuruma.api.client.FogTint;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.Setting;
import java.util.function.Consumer;

/**
 * Fog: tints the distance fog with a colour of the user's choice.
 *
 * <p>Only the colour is replaced. Distance, shape and density stay vanilla's, so with
 * {@code customfogcolor} off the hook calls vanilla with vanilla values and the frame is identical
 * to one without the mod. The colour itself lives in the setting, not in the hook.
 */
public final class FogFeature extends Feature {

    private final BooleanSetting customColor = settings().bool("customfogcolor", false);
    private final ColorSetting color = settings().when(customColor::get).color("fogcolor", 0xFF8AA6C8);
    private final Consumer<Object> applyListener = value -> apply();
    private FogTint tint;

    public FogFeature() {
        super("fog", FeatureCategory.WORLD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        tint = services.require(FogTint.class);
        customColor.addListener(applyListener);
        color.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        customColor.removeListener(applyListener);
        color.removeListener(applyListener);
        if (tint != null) {
            tint.set(false, 0);
        }
    }

    /** Whether the user asked for a custom colour. */
    public BooleanSetting customColor() {
        return customColor;
    }

    /** The colour the fog is tinted with. */
    public ColorSetting color() {
        return color;
    }

    private void apply() {

        if (tint != null) {
            tint.set(customColor.get(), color.get());
        }
    }
}
