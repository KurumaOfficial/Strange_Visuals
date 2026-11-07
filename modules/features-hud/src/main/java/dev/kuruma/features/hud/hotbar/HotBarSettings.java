package dev.kuruma.features.hud.hotbar;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the HotBar feature.
 *
 * <p>Identifiers and defaults mirror Soup's {@code HotBar} module: {@code statusbarsmode=Default},
 * {@code showbinds=false}, {@code barsglow=true}, {@code barstext=true},
 * {@code experiencebar=false}.</p>
 */
final class HotBarSettings {
    private final Setting<HotBarStatusMode> statusBarsMode;
    private final Setting<Boolean> showBinds;
    private final Setting<Boolean> barsGlow;
    private final Setting<Boolean> barsText;
    private final Setting<Boolean> experienceBar;
    private final List<Setting<?>> all;

    HotBarSettings() {
        this.statusBarsMode = Settings.enumValue(
            "statusbarsmode",
            HotBarStatusMode.class,
            HotBarStatusMode.DEFAULT
        );
        this.showBinds = Settings.bool("showbinds", false);
        this.barsGlow = Settings.bool("barsglow", true)
            .visibleWhen(() -> statusBarsMode.value() == HotBarStatusMode.BARS);
        this.barsText = Settings.bool("barstext", true)
            .visibleWhen(() -> statusBarsMode.value() == HotBarStatusMode.BARS);
        this.experienceBar = Settings.bool("experiencebar", false)
            .visibleWhen(() -> statusBarsMode.value() == HotBarStatusMode.BARS);
        this.all = List.of(statusBarsMode, showBinds, barsGlow, barsText, experienceBar);
    }

    List<Setting<?>> all() {
        return all;
    }

    HotBarStatusMode statusBarsMode() {
        return statusBarsMode.value();
    }

    boolean barsMode() {
        return statusBarsMode() == HotBarStatusMode.BARS;
    }

    boolean showBinds() {
        return showBinds.value();
    }

    boolean barsGlow() {
        return barsGlow.value();
    }

    boolean barsText() {
        return barsText.value();
    }

    boolean experienceBar() {
        return experienceBar.value();
    }

    Setting<HotBarStatusMode> statusBarsModeSetting() {
        return statusBarsMode;
    }
}
