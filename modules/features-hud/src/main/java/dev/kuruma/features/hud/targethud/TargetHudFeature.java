package dev.kuruma.features.hud.targethud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible TargetHud feature.
 *
 * <p>Disabled by default. Enabling registers the draggable element and starts target tracking;
 * disabling clears the retained target, particles and animation state.</p>
 */
public final class TargetHudFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "targethud";

    private final HudRenderService hud;
    private final TargetHudSettings settings;
    private final TargetHudHudElement element;

    /**
     * Creates the TargetHud feature.
     *
     * @param hud       HUD registration service
     * @param positions persisted HUD position service
     * @param theme     active theme service
     */
    public TargetHudFeature(
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        Objects.requireNonNull(positions, "positions");
        this.settings = new TargetHudSettings();
        TargetHudState state = new TargetHudState();
        TargetHudRenderer renderer = new TargetHudRenderer(
            settings,
            state,
            Objects.requireNonNull(theme, "theme")
        );
        this.element = new TargetHudHudElement(positions, renderer);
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
        element.reset();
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
