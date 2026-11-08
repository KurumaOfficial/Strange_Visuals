package dev.kuruma.features.hud.gps;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible GPS feature.
 *
 * <p>Disabled by default. The feature owns the waypoint state, registers the client {@code /gps}
 * command once, renders the arrow/marker through the HUD bridge while enabled and clears the target
 * on the configured auto-delete distance.</p>
 */
public final class GpsFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "gps";

    private final HudRenderService hud;
    private final LocalizationService localization;
    private final GpsSettings settings;
    private final GpsState state = new GpsState();
    private final GpsHudElement element;

    /**
     * Creates the GPS feature.
     *
     * @param hud          HUD registration service
     * @param theme        active theme service
     * @param localization client localization service
     */
    public GpsFeature(
        HudRenderService hud,
        ThemeService theme,
        LocalizationService localization
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        this.localization = Objects.requireNonNull(localization, "localization");
        this.settings = new GpsSettings();
        this.element = new GpsHudElement(
            new GpsRenderer(settings, state, Objects.requireNonNull(theme, "theme"))
        );
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.WORLD;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        GpsCommandRegistrar.register(state, localization);
    }

    @Override
    public void onEnable() {
        hud.register(element);
    }

    @Override
    public void onTick() {
        if (!settings.autoDelete() || state.target() == null) {
            return;
        }
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        if (state.distance(player, 1.0f) <= settings.autoDeleteDistance()) {
            state.clear();
            player.displayClientMessage(
                Component.literal("§a" + localization.get("message.gps.targetreached")),
                false
            );
        }
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
