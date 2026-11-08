package dev.kuruma.features.hud.cooldowns;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.api.world.CooldownFeedService;
import dev.kuruma.features.hud.icons.IconStyle;
import net.minecraft.client.Minecraft;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible CoolDowns feature.
 *
 * <p>Disabled by default. Enabling registers the draggable cooldown list and drains the shared
 * cooldown packet feed every client tick.</p>
 */
public final class CoolDownsFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "cooldowns";

    private final HudRenderService hud;
    private final CooldownFeedService cooldowns;
    private final CoolDownsSettings settings;
    private final CoolDownState state;
    private final CoolDownsHudElement element;

    /**
     * Creates the CoolDowns feature.
     *
     * @param hud          HUD registration service
     * @param positions    persisted HUD position service
     * @param theme        active theme service
     * @param iconStyle    shared icon settings
     * @param localization client localization service
     * @param cooldowns    cooldown packet feed
     */
    public CoolDownsFeature(
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        IconStyle iconStyle,
        LocalizationService localization,
        CooldownFeedService cooldowns
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        this.cooldowns = Objects.requireNonNull(cooldowns, "cooldowns");
        Objects.requireNonNull(positions, "positions");
        this.settings = new CoolDownsSettings();
        this.state = new CoolDownState();
        CoolDownsRenderer renderer = new CoolDownsRenderer(
            settings,
            state,
            Objects.requireNonNull(theme, "theme"),
            Objects.requireNonNull(iconStyle, "iconStyle"),
            Objects.requireNonNull(localization, "localization")
        );
        this.element = new CoolDownsHudElement(positions, renderer);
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
        cooldowns.clear();
        element.reset();
        element.reloadPosition();
        hud.register(element);
    }

    @Override
    public void onTick() {
        state.tick(Minecraft.getInstance().player, cooldowns, System.currentTimeMillis());
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
