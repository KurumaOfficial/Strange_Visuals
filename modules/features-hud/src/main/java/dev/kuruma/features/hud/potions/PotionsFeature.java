package dev.kuruma.features.hud.potions;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.icons.IconStyle;
import net.minecraft.client.Minecraft;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Potions feature.
 *
 * <p>Disabled by default. Enabling registers the draggable effect list and starts the 150 ms row
 * animations; disabling removes the element and clears cached effect rows.</p>
 */
public final class PotionsFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "potions";

    private final HudRenderService hud;
    private final PotionsSettings settings;
    private final PotionsState state;
    private final PotionsHudElement element;

    /**
     * Creates the Potions feature.
     *
     * @param hud          HUD registration service
     * @param positions    persisted HUD position service
     * @param theme        active theme service
     * @param localization client localization service
     */
    public PotionsFeature(
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        Objects.requireNonNull(positions, "positions");
        this.settings = new PotionsSettings();
        this.state = new PotionsState();
        PotionsRenderer renderer = new PotionsRenderer(
            settings,
            state,
            Objects.requireNonNull(theme, "theme"),
            Objects.requireNonNull(localization, "localization"),
            Objects.requireNonNull(iconStyle, "iconStyle")
        );
        this.element = new PotionsHudElement(positions, renderer);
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
        if (Minecraft.getInstance().player != null) {
            state.tick(Minecraft.getInstance().player, settings, System.currentTimeMillis());
        }
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
