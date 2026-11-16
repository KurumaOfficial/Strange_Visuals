package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.GroupSetting;

/** The reference's Icons: whether HUD elements draw icons, and in which colour. Always on. */
public final class IconsFeature extends Feature implements HudIconStyle {

    private final GroupSetting general = settings().group("general");
    private final BooleanSetting show = settings().in(general).bool("showicons", true);
    private final BooleanSetting colored = settings().in(general).bool("coloredicons", true);
    private final BooleanSetting gradient = settings().in(general).when(() -> colored.get()).bool("icongradient", true);

    public IconsFeature() {
        super("icons", FeatureCategory.HUD);
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public boolean visible() {
        return show.get();
    }

    @Override
    public boolean colored() {
        return colored.get();
    }

    @Override
    public boolean gradient() {
        return gradient.get();
    }
}
