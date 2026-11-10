package dev.kuruma.features.hud.hotbar;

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
 * Soup-compatible HotBar feature.
 *
 * <p>Disabled by default like every Soup HUD module. Enabling registers the element and suppresses
 * only the vanilla layers this feature redraws: the item hotbar, experience-level number and, in
 * {@code Bars} mode, the vanilla status rows. Disabling restores all three.</p>
 */
public final class HotBarFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "hotbar";

    private final HudRenderService hud;
    private final VanillaHudService vanillaHud;
    private final HotBarSettings settings;
    private final HotBarState state;
    private final HotBarHudElement element;
    private final Runnable statusModeListener = this::updateStatusBars;

    /**
     * Creates the HotBar feature.
     *
     * @param hud       HUD registration service
     * @param vanillaHud vanilla HUD suppression service
     * @param theme     active theme service
     */
    public HotBarFeature(
        HudRenderService hud,
        VanillaHudService vanillaHud,
        ThemeService theme
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        this.vanillaHud = Objects.requireNonNull(vanillaHud, "vanillaHud");
        this.settings = new HotBarSettings();
        this.state = new HotBarState();
        this.element = new HotBarHudElement(
            state,
            new HotBarRenderer(settings, state, Objects.requireNonNull(theme, "theme"))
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
        vanillaHud.setHidden(VanillaHudElement.HOTBAR, true);
        vanillaHud.setHidden(VanillaHudElement.EXPERIENCE_LEVEL, true);
        vanillaHud.setHidden(VanillaHudElement.SELECTED_ITEM_NAME, true);
        vanillaHud.setHidden(VanillaHudElement.OVERLAY_MESSAGE, true);
        updateStatusBars();
        settings.statusBarsModeSetting().addChangeListener(statusModeListener);
    }

    @Override
    public void onTick() {
        element.tick();
    }

    @Override
    public void onDisable() {
        settings.statusBarsModeSetting().removeChangeListener(statusModeListener);
        vanillaHud.setHidden(VanillaHudElement.HOTBAR, false);
        vanillaHud.setHidden(VanillaHudElement.EXPERIENCE_LEVEL, false);
        vanillaHud.setHidden(VanillaHudElement.SELECTED_ITEM_NAME, false);
        vanillaHud.setHidden(VanillaHudElement.OVERLAY_MESSAGE, false);
        vanillaHud.setHidden(VanillaHudElement.STATUS_BARS, false);
        hud.unregister(element.id());
    }

    private void updateStatusBars() {
        vanillaHud.setHidden(VanillaHudElement.STATUS_BARS, settings.barsMode());
    }
}
