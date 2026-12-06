package dev.kuruma.features.hud;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import java.util.List;

/**
 * Watermark: client and system information in the corner of the screen.
 *
 * <p>The reference's {@code Watermark} module, setting for setting: layout Mono or Split (Mono);
 * background (on); coloured separators (off, Mono only) and their gradient (off, coloured only);
 * client parts - icon, client name, role, user - icon and user by default; system parts - FPS, server
 * address, ping, memory, CPU - FPS, ping and server by default, as style 8's reference shows them (ADR-0488). The feature samples the values on the tick into
 * {@link WatermarkData}; the HUD style draws them.
 */
public final class WatermarkFeature extends Feature {

    /** Client information the user can add, in the reference's order. */
    public enum ClientPart {
        ICON, CLIENT_NAME, ROLE, USER
    }

    /** Style 4 information the user can add, in the reference's order. */
    public enum Style4Part {
        FPS, SERVER_IP, PING, MEMORY, CPU, TIME
    }

    private final GroupSetting appearance = settings().group("appearance");
    private final EnumSetting<WatermarkView.Layout> layout =
        settings().in(appearance).enumValue("style", WatermarkView.Layout.class, WatermarkView.Layout.MONO);
    private final BooleanSetting background = settings().in(appearance).bool("showbackground", true);
    private final GroupSetting colors =
        settings().when(() -> layout.value() == WatermarkView.Layout.MONO).group("colors");
    private final BooleanSetting coloredSeparators =
        settings().in(colors).when(() -> layout.value() == WatermarkView.Layout.MONO).bool("coloredseparators", false);
    private final BooleanSetting separatorGradient =
        settings().in(colors).when(() -> coloredSeparators.get()).bool("separatorgradient", false);
    private final MultiSelectSetting<ClientPart> clientParts = settings().multiSelect(
        "clientinfo", ClientPart.class, List.of(ClientPart.values()), List.of(ClientPart.ICON, ClientPart.USER));
    private final MultiSelectSetting<Style4Part> style4Parts = settings().multiSelect(
        "systeminfo", Style4Part.class, List.of(Style4Part.values()), List.of(Style4Part.FPS, Style4Part.PING, Style4Part.SERVER_IP));
    private final WatermarkData data = new WatermarkData(this);
    private final HudIconStyle icons;
    private ClientBranding branding;

    public WatermarkFeature(HudIconStyle icons) {
        super("watermark", FeatureCategory.HUD);
        this.icons = icons;
    }

    HudIconStyle icons() {
        return icons;
    }

    String clientName() {
        return branding == null ? ClientBranding.DEFAULT_NAME : branding.name();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        branding = services.require(ClientBranding.class);
        data.sample();
        services.require(Hud.class).show(HudElements.WATERMARK, data);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        data.sample();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        data.pauseCpuSampling();
        services.require(Hud.class).hide(HudElements.WATERMARK);
    }

    WatermarkView.Layout layout() {
        return layout.value();
    }

    boolean background() {
        return background.get();
    }

    boolean coloredSeparators() {
        return coloredSeparators.get();
    }

    boolean separatorGradient() {
        return separatorGradient.get();
    }

    boolean shows(WatermarkView.Part part) {
        return switch (part) {
            case ICON -> clientParts.contains(ClientPart.ICON);
            case CLIENT_NAME -> clientParts.contains(ClientPart.CLIENT_NAME);
            case ROLE -> clientParts.contains(ClientPart.ROLE);
            case USER -> clientParts.contains(ClientPart.USER);
            case FPS -> style4Parts.contains(Style4Part.FPS);
            case SERVER_IP -> style4Parts.contains(Style4Part.SERVER_IP);
            case PING -> style4Parts.contains(Style4Part.PING);
            case MEMORY -> style4Parts.contains(Style4Part.MEMORY);
            case CPU -> style4Parts.contains(Style4Part.CPU);
            case TIME -> style4Parts.contains(Style4Part.TIME);
        };
    }
}
