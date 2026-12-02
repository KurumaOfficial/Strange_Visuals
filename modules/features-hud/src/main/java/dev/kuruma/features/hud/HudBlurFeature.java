package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Style6BlurMaster;
import dev.kuruma.api.setting.BooleanSetting;

/**
 * The reference's "element blur" interface setting: whether HUD cards blur the frame under them at all, over the
 * "background blur" each card has of its own (ADR-0382). Always on as a feature; only its setting matters.
 */
public final class HudBlurFeature extends Feature implements Style6BlurMaster {

    private final BooleanSetting elements = settings().bool("elements", true);

    public HudBlurFeature() {
        super("elementblur", FeatureCategory.HUD);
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
    public boolean elementBlur() {
        return elements.get();
    }
}
