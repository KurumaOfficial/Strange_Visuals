package dev.kuruma.features.hud.playerinfo;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.api.world.ServerTpsService;
import dev.kuruma.features.hud.icons.IconStyle;
import net.minecraft.client.Minecraft;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible PlayerInfo feature.
 *
 * <p>Disabled by default. Enabling registers the screen-anchored BPS/TPS/XYZ element; values are
 * refreshed once per client tick and TPS eases towards the shared server estimate.</p>
 */
public final class PlayerInfoFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "playerinfo";

    private final HudRenderService hud;
    private final ServerTpsService serverTps;
    private final IconStyle iconStyle;
    private final PlayerInfoSettings settings;
    private final PlayerInfoState state;
    private final PlayerInfoHudElement element;

    /**
     * Creates the PlayerInfo feature.
     *
     * @param hud       HUD registration service
     * @param theme     active theme service
     * @param serverTps server TPS estimate
     */
    public PlayerInfoFeature(
        HudRenderService hud,
        ThemeService theme,
        ServerTpsService serverTps,
        IconStyle iconStyle
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        this.serverTps = Objects.requireNonNull(serverTps, "serverTps");
        this.iconStyle = Objects.requireNonNull(iconStyle, "iconStyle");
        this.settings = new PlayerInfoSettings();
        this.state = new PlayerInfoState();
        PlayerInfoRenderer renderer = new PlayerInfoRenderer(
            settings,
            state,
            Objects.requireNonNull(theme, "theme"),
            iconStyle
        );
        this.element = new PlayerInfoHudElement(renderer);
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
        hud.register(element);
    }

    @Override
    public void onTick() {
        state.tick(Minecraft.getInstance().player, serverTps.tps(), iconStyle.showIcons());
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
