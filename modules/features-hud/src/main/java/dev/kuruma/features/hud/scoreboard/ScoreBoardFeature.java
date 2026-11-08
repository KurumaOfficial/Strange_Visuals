package dev.kuruma.features.hud.scoreboard;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.api.hud.VanillaHudService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.minecraft.client.Minecraft;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible ScoreBoard feature.
 *
 * <p>Disabled by default. Enabling registers the draggable sidebar replacement and suppresses the
 * vanilla sidebar; disabling restores it. Rows refresh once per client tick.</p>
 */
public final class ScoreBoardFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "scoreboard";

    private final HudRenderService hud;
    private final VanillaHudService vanillaHud;
    private final ScoreBoardSettings settings;
    private final ScoreBoardState state;
    private final ScoreBoardHudElement element;

    /**
     * Creates the ScoreBoard feature.
     *
     * @param hud       HUD registration service
     * @param positions persisted HUD position service
     * @param vanillaHud vanilla HUD layer suppression service
     * @param theme     active theme service
     */
    public ScoreBoardFeature(
        HudRenderService hud,
        HudPositionService positions,
        VanillaHudService vanillaHud,
        ThemeService theme
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        this.vanillaHud = Objects.requireNonNull(vanillaHud, "vanillaHud");
        Objects.requireNonNull(positions, "positions");
        this.settings = new ScoreBoardSettings();
        this.state = new ScoreBoardState();
        ScoreBoardRenderer renderer = new ScoreBoardRenderer(
            settings,
            state,
            Objects.requireNonNull(theme, "theme")
        );
        this.element = new ScoreBoardHudElement(positions, renderer);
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
        vanillaHud.setHidden(VanillaHudElement.SCOREBOARD, true);
    }

    @Override
    public void onTick() {
        state.tick(Minecraft.getInstance().level);
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
        vanillaHud.setHidden(VanillaHudElement.SCOREBOARD, false);
    }
}
