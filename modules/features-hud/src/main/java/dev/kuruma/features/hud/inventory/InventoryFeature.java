package dev.kuruma.features.hud.inventory;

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
 * Soup-compatible Inventory feature.
 *
 * <p>Disabled by default. Enabling registers the draggable 9×3 preview of the main inventory; the
 * snapshot is refreshed once per client tick.</p>
 */
public final class InventoryFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "inventory";

    private final HudRenderService hud;
    private final InventorySettings settings;
    private final InventoryState state;
    private final InventoryHudElement element;

    /**
     * Creates the Inventory feature.
     *
     * @param hud          HUD registration service
     * @param positions    persisted HUD position service
     * @param theme        active theme service
     * @param localization client localization service
     */
    public InventoryFeature(
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        Objects.requireNonNull(positions, "positions");
        this.settings = new InventorySettings();
        this.state = new InventoryState();
        InventoryRenderer renderer = new InventoryRenderer(
            settings,
            state,
            Objects.requireNonNull(theme, "theme"),
            Objects.requireNonNull(localization, "localization"),
            Objects.requireNonNull(iconStyle, "iconStyle")
        );
        this.element = new InventoryHudElement(positions, renderer);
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
            state.tick(Minecraft.getInstance().player);
        }
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
