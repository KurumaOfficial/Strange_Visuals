package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the ItemOverlay feature.
 *
 * <p>Mirrors Soup's {@code ItemOverlay} module: item scaling off, custom durability bar, stack
 * count and cooldown overlay on, Soup's four preset gradient colors and half-opacity cooldown.</p>
 */
final class ItemOverlaySettings {
    private final Setting<Boolean> enableItemScale;
    private final Setting<Float> itemScale;
    private final Setting<Boolean> customDurabilityBar;
    private final Setting<Boolean> durabilityBarShadow;
    private final Setting<BarColorMode> barColorMode;
    private final Setting<BarColorCount> customBarColorsCount;
    private final Setting<MultiColor> customBarColors;
    private final Setting<BarColorAnimation> barColorAnimation;
    private final Setting<Boolean> customStackCount;
    private final Setting<Boolean> useCustomFont;
    private final Setting<Boolean> addPrefix;
    private final Setting<Boolean> enableCustomColor;
    private final Setting<Integer> stackCountColor;
    private final Setting<Boolean> customCooldown;
    private final Setting<CooldownStyle> cooldownStyle;
    private final Setting<Boolean> showCooldownNumber;
    private final Setting<CooldownColorMode> cooldownColorMode;
    private final Setting<Integer> cooldownColor;
    private final Setting<Float> cooldownAlpha;
    private final List<Setting<?>> all;

    ItemOverlaySettings() {
        this.enableItemScale = Settings.bool("enableitemscale", false);
        this.itemScale = Settings.floating("itemscale", 1.0f, 0.5f, 2.0f)
            .visibleWhen(enableItemScale::value);
        this.customDurabilityBar = Settings.bool("customdurabilitybar", true);
        this.durabilityBarShadow = Settings.bool("durabilitybarshadow", true)
            .visibleWhen(customDurabilityBar::value);
        this.barColorMode = Settings.enumValue(
            "barcolormode",
            BarColorMode.class,
            BarColorMode.SYNC
        ).visibleWhen(customDurabilityBar::value);
        this.customBarColorsCount = Settings.enumValue(
            "barcolorcount",
            BarColorCount.class,
            BarColorCount.SOLO
        ).visibleWhen(this::customBarColorsVisible);
        this.customBarColors = Settings.multiColor(
            "bargradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(this::customBarColorsVisible);
        this.barColorAnimation = Settings.enumValue(
            "barcoloranimation",
            BarColorAnimation.class,
            BarColorAnimation.WAVE
        ).visibleWhen(this::customBarColorsVisible);
        this.customStackCount = Settings.bool("customstackcount", true);
        this.useCustomFont = Settings.bool("usecustomfont", true)
            .visibleWhen(customStackCount::value);
        this.addPrefix = Settings.bool("addprefix", true)
            .visibleWhen(customStackCount::value);
        this.enableCustomColor = Settings.bool("enablecustomcolor", false)
            .visibleWhen(customStackCount::value);
        this.stackCountColor = Settings.color("stackcountcolor", 0xFFFFFFFF)
            .visibleWhen(() -> customStackCount.value() && enableCustomColor.value());
        this.customCooldown = Settings.bool("customcooldown", true);
        this.cooldownStyle = Settings.enumValue(
            "cooldownstyle",
            CooldownStyle.class,
            CooldownStyle.BAR
        ).visibleWhen(customCooldown::value);
        this.showCooldownNumber = Settings.bool("showcooldownnumber", false)
            .visibleWhen(customCooldown::value);
        this.cooldownColorMode = Settings.enumValue(
            "cooldowncolormode",
            CooldownColorMode.class,
            CooldownColorMode.SYNC
        ).visibleWhen(customCooldown::value);
        this.cooldownColor = Settings.color("cooldowncolor", 0xFFFFFFFF)
            .visibleWhen(
                () -> customCooldown.value() && cooldownColorMode.value() == CooldownColorMode.CUSTOM
            );
        this.cooldownAlpha = Settings.floating("cooldownalpha", 0.5f, 0.0f, 1.0f)
            .visibleWhen(customCooldown::value);
        this.all = List.of(
            enableItemScale,
            itemScale,
            customDurabilityBar,
            durabilityBarShadow,
            barColorMode,
            customBarColorsCount,
            customBarColors,
            barColorAnimation,
            customStackCount,
            useCustomFont,
            addPrefix,
            enableCustomColor,
            stackCountColor,
            customCooldown,
            cooldownStyle,
            showCooldownNumber,
            cooldownColorMode,
            cooldownColor,
            cooldownAlpha
        );
    }

    private boolean customBarColorsVisible() {
        return customDurabilityBar.value() && barColorMode.value() == BarColorMode.CUSTOM;
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean enableItemScale() {
        return enableItemScale.value();
    }

    float itemScale() {
        return itemScale.value();
    }

    boolean customDurabilityBar() {
        return customDurabilityBar.value();
    }

    boolean durabilityBarShadow() {
        return durabilityBarShadow.value();
    }

    BarColorMode barColorMode() {
        return barColorMode.value();
    }

    BarColorCount customBarColorsCount() {
        return customBarColorsCount.value();
    }

    MultiColor customBarColors() {
        return customBarColors.value();
    }

    BarColorAnimation barColorAnimation() {
        return barColorAnimation.value();
    }

    boolean customStackCount() {
        return customStackCount.value();
    }

    boolean useCustomFont() {
        return useCustomFont.value();
    }

    boolean addPrefix() {
        return addPrefix.value();
    }

    boolean enableCustomColor() {
        return enableCustomColor.value();
    }

    int stackCountColor() {
        return stackCountColor.value();
    }

    boolean customCooldown() {
        return customCooldown.value();
    }

    CooldownStyle cooldownStyle() {
        return cooldownStyle.value();
    }

    boolean showCooldownNumber() {
        return showCooldownNumber.value();
    }

    CooldownColorMode cooldownColorMode() {
        return cooldownColorMode.value();
    }

    int cooldownColor() {
        return cooldownColor.value();
    }

    float cooldownAlpha() {
        return cooldownAlpha.value();
    }
}
