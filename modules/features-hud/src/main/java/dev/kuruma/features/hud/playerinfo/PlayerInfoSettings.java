package dev.kuruma.features.hud.playerinfo;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the PlayerInfo feature.
 *
 * <p>Identifiers and defaults mirror Soup's {@code PlayerInfo} module: horizontal split layout,
 * background enabled, plain separators and every component selected. The separator color settings
 * are only visible in the horizontal Mono layout, as in the source.</p>
 */
final class PlayerInfoSettings {
    static final List<PlayerInfoComponent> COMPONENTS = List.of(
        PlayerInfoComponent.BPS,
        PlayerInfoComponent.TPS,
        PlayerInfoComponent.XYZ
    );

    private final Setting<PlayerInfoPosition> position;
    private final Setting<PlayerInfoStyle> style;
    private final Setting<Boolean> showBackground;
    private final Setting<Boolean> coloredSeparators;
    private final Setting<Boolean> separatorGradient;
    private final Setting<MultiSelect<PlayerInfoComponent>> components;
    private final List<Setting<?>> all;

    PlayerInfoSettings() {
        this.position = Settings.enumValue(
            "position",
            PlayerInfoPosition.class,
            PlayerInfoPosition.HORIZONTAL
        );
        this.style = Settings.enumValue("style", PlayerInfoStyle.class, PlayerInfoStyle.SPLIT);
        this.showBackground = Settings.bool("showbackground", true);
        this.coloredSeparators = Settings.bool("coloredseparators", false)
            .visibleWhen(
                () -> position.value() == PlayerInfoPosition.HORIZONTAL
                    && style.value() == PlayerInfoStyle.MONO
            );
        this.separatorGradient = Settings.bool("separatorgradient", false)
            .visibleWhen(
                () -> position.value() == PlayerInfoPosition.HORIZONTAL
                    && style.value() == PlayerInfoStyle.MONO
                    && coloredSeparators.value()
            );
        this.components = Settings.multiSelect(
            "components",
            PlayerInfoComponent.class,
            COMPONENTS,
            COMPONENTS
        );
        this.all = List.of(
            position,
            style,
            showBackground,
            coloredSeparators,
            separatorGradient,
            components
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    PlayerInfoPosition position() {
        return position.value();
    }

    PlayerInfoStyle style() {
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

    boolean isEnabled(PlayerInfoComponent component) {
        return components.value().contains(component);
    }
}
