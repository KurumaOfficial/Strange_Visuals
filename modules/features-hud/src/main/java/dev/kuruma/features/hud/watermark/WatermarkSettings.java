package dev.kuruma.features.hud.watermark;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Watermark feature.
 *
 * <p>Identifiers and defaults mirror Soup's {@code Watermark} module: {@code style=Mono},
 * {@code showbackground=true}, {@code coloredseparators=false},
 * {@code separatorgradient=false}, empty client info and {@code FPS} in system info.</p>
 */
final class WatermarkSettings {
    static final List<WatermarkComponent> CLIENT_COMPONENTS = List.of(
        WatermarkComponent.ICON,
        WatermarkComponent.CLIENT_NAME,
        WatermarkComponent.ROLE,
        WatermarkComponent.USER
    );
    static final List<WatermarkComponent> SYSTEM_COMPONENTS = List.of(
        WatermarkComponent.FPS,
        WatermarkComponent.SERVER_IP,
        WatermarkComponent.PING,
        WatermarkComponent.MEMORY,
        WatermarkComponent.CPU
    );

    private final Setting<WatermarkStyle> style;
    private final Setting<Boolean> showBackground;
    private final Setting<Boolean> coloredSeparators;
    private final Setting<Boolean> separatorGradient;
    private final Setting<MultiSelect<WatermarkComponent>> clientInfo;
    private final Setting<MultiSelect<WatermarkComponent>> systemInfo;
    private final List<Setting<?>> all;

    WatermarkSettings() {
        this.style = Settings.enumValue("style", WatermarkStyle.class, WatermarkStyle.MONO);
        this.showBackground = Settings.bool("showbackground", true);
        this.coloredSeparators = Settings.bool("coloredseparators", false)
            .visibleWhen(() -> style.value() == WatermarkStyle.MONO);
        this.separatorGradient = Settings.bool("separatorgradient", false)
            .visibleWhen(() -> style.value() == WatermarkStyle.MONO && coloredSeparators.value());
        this.clientInfo = Settings.multiSelect(
            "clientinfo",
            WatermarkComponent.class,
            CLIENT_COMPONENTS,
            List.of()
        );
        this.systemInfo = Settings.multiSelect(
            "systeminfo",
            WatermarkComponent.class,
            SYSTEM_COMPONENTS,
            List.of(WatermarkComponent.FPS)
        );
        this.all = List.of(
            style,
            showBackground,
            coloredSeparators,
            separatorGradient,
            clientInfo,
            systemInfo
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    WatermarkStyle style() {
        return style.value();
    }

    boolean showBackground() {
        return showBackground.value();
    }

    boolean coloredSeparators() {
        return coloredSeparators.value();
    }

    boolean separatorGradient() {
        return separatorGradient.value();
    }

    boolean isEnabled(WatermarkComponent component) {
        MultiSelect<WatermarkComponent> selection = component.group() == WatermarkComponent.Group.CLIENT
            ? clientInfo.value()
            : systemInfo.value();
        return selection.contains(component);
    }
}
