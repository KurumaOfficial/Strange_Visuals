package dev.kuruma.features.hud.watermark;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.icons.IconStyle;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Watermark feature.
 *
 * <p>Disabled by default like every Soup dragable module. Enabling registers the HUD element,
 * loads its persisted position and starts the 20 Hz value refresh; disabling removes the element,
 * so a disabled Watermark performs zero per-frame work.</p>
 */
public final class WatermarkFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "watermark";

    private final HudRenderService hud;
    private final WatermarkSettings settings;
    private final WatermarkState state;
    private final WatermarkHudElement element;

    /**
     * Creates the Watermark feature.
     *
     * @param hud       HUD registration service
     * @param positions persisted HUD position service
     * @param theme     active theme service
     */
    public WatermarkFeature(
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        IconStyle iconStyle
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        Objects.requireNonNull(positions, "positions");
        Objects.requireNonNull(theme, "theme");
        this.settings = new WatermarkSettings();
        this.state = new WatermarkState();
        WatermarkRenderer renderer = new WatermarkRenderer(
            settings,
            state,
            theme,
            Objects.requireNonNull(iconStyle, "iconStyle")
        );
        this.element = new WatermarkHudElement(positions, renderer, state);
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.HUD;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        element.reloadPosition();
        hud.register(element);
    }

    @Override
    public void onTick() {
        element.tick();
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
