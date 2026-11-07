package dev.kuruma.features.hud.crosshair;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.api.hud.VanillaHudService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible CrossHair feature.
 *
 * <p>Disabled by default. Enabling registers the crosshair element and suppresses the vanilla
 * crosshair; disabling restores it. The feature owns all 31 Soup settings, including Blob and Ring
 * modes.</p>
 */
public final class CrosshairFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "crosshair";

    private final HudRenderService hud;
    private final VanillaHudService vanillaHud;
    private final CrosshairSettings settings;
    private final CrosshairHudElement element;

    /**
     * Creates the CrossHair feature.
     *
     * @param hud        HUD registration service
     * @param vanillaHud vanilla HUD suppression service
     * @param theme      active theme service
     */
    public CrosshairFeature(
        HudRenderService hud,
        VanillaHudService vanillaHud,
        ThemeService theme
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        this.vanillaHud = Objects.requireNonNull(vanillaHud, "vanillaHud");
        this.settings = new CrosshairSettings();
        CrosshairState state = new CrosshairState();
        this.element = new CrosshairHudElement(
            new CrosshairRenderer(settings, state, Objects.requireNonNull(theme, "theme"))
        );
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
        hud.register(element);
        vanillaHud.setHidden(VanillaHudElement.CROSSHAIR, true);
    }

    @Override
    public void onDisable() {
        vanillaHud.setHidden(VanillaHudElement.CROSSHAIR, false);
        hud.unregister(element.id());
    }
}
