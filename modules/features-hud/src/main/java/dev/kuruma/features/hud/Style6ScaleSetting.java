package dev.kuruma.features.hud;

import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.api.style.StyleService;

/** The local scale available to Style 6's HUD cards. */
final class Style6ScaleSetting {

    private final FloatSetting setting;
    private StyleService styles;

    Style6ScaleSetting(Settings settings) {
        setting = settings.when(this::style6Active).steppedFloat("style6scale", 1.0f, 0.8f, 2.0f, 0.1f);
    }

    void install(ServiceRegistry services) {
        styles = services.require(StyleService.class);
    }

    float get() {
        return setting.get();
    }

    private boolean style6Active() {
        return styles != null && "style6".equals(styles.activeHudTheme());
    }
}
