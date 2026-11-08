package dev.kuruma.features.hud.consumable;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.minecraft.client.Minecraft;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Consumable feature.
 *
 * <p>Disabled by default. Enabling registers the draggable selected-item counter; counts refresh
 * once per client tick from the player inventory.</p>
 */
public final class ConsumableFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "consumable";

    private final HudRenderService hud;
    private final ConsumableSettings settings;
    private final ConsumableState state;
    private final ConsumableHudElement element;

    /**
     * Creates the Consumable feature.
     *
     * @param hud       HUD registration service
     * @param positions persisted HUD position service
     * @param theme     active theme service
     */
    public ConsumableFeature(
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        Objects.requireNonNull(positions, "positions");
        this.settings = new ConsumableSettings();
        this.state = new ConsumableState();
        ConsumableRenderer renderer = new ConsumableRenderer(
            settings,
            state,
            Objects.requireNonNull(theme, "theme")
        );
        this.element = new ConsumableHudElement(positions, renderer);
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
        state.tick(Minecraft.getInstance().player, settings.itemTypes());
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
