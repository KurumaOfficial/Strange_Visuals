package dev.kuruma.features.hud.bossbars;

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
 * Soup-compatible BossBars feature.
 *
 * <p>Disabled by default and has no settings. Enabling registers the centred bar element and
 * suppresses the vanilla boss-bar overlay; disabling restores it.</p>
 */
public final class BossBarsFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "bossbars";

    private final HudRenderService hud;
    private final VanillaHudService vanillaHud;
    private final BossBarsHudElement element;

    /**
     * Creates the BossBars feature.
     *
     * @param hud        HUD registration service
     * @param vanillaHud vanilla HUD layer suppression service
     * @param theme      active theme service
     */
    public BossBarsFeature(
        HudRenderService hud,
        VanillaHudService vanillaHud,
        ThemeService theme
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        this.vanillaHud = Objects.requireNonNull(vanillaHud, "vanillaHud");
        this.element = new BossBarsHudElement(
            new BossBarsRenderer(Objects.requireNonNull(theme, "theme"))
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
        return List.of();
    }

    @Override
    public void onEnable() {
        hud.register(element);
        vanillaHud.setHidden(VanillaHudElement.BOSS_BARS, true);
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
        vanillaHud.setHidden(VanillaHudElement.BOSS_BARS, false);
    }
}
