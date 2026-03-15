/**
 * ItemOverlay Feature — кастомные overlay-элементы на предметах.
 *
 * <h2>Маппинг 1:1 с оригиналом (ItemOverlay.java) — 15 настроек в 6 группах:</h2>
 * <pre>
 * [general]        enableItemScale, itemScale
 * [durability]     customDurabilityBar, durabilityBarShadow
 * [durColor]       barColorMode, customBarColorsCount, customBarColors, barColorAnimation
 * [stackCount]     customStackCount, useCustomFont, addPrefix, enableCustomColor, stackCountColor
 * [cooldown]       customCooldown, cooldownStyle, showCooldownNumber
 * [cooldownColor]  cooldownColorMode, cooldownColor, cooldownAlpha
 * </pre>
 *
 * <h2>Категория: HUD_STATIC (оригинал: ModuleCategory.HUD)</h2>
 *
 * <h2>Интеграция:</h2>
 * <p>Регистрирует себя как {@link ItemOverlaySettings} в ServiceRegistry.
 * {@code MixinDrawContext} перехватывает drawItem/drawItemBar/drawStackCount/drawCooldownProgress
 * и делегирует в {@code ItemOverlayRenderer}, который читает настройки через ServiceRegistry.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.ColorSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.ValueSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.ColorSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiColorSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.ItemOverlaySettings;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class ItemOverlayFeature implements Feature, ItemOverlaySettings {

    private final ItemOverlayFeatureSettings settings = new ItemOverlayFeatureSettings();

    /** ThemeColorService для Sync-режима цвета. */
    @Nullable
    private ThemeColorService colorService;
    private boolean colorServiceWarned;

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "item_overlay";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Item Overlay";
    }

    @Override
    @NotNull
    public String description() {
        return "Custom durability bar, stack count and cooldown overlays";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.HUD;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        ctx.services().register(ItemOverlaySettings.class, this);
        colorService = ctx.services().get(ThemeColorService.class).orElse(null);
        if (colorService == null) {
            HoloLogger.warn("[ItemOverlayFeature] ThemeColorService not found — accent color will be white");
        }
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {}

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {}

    @Override
    public void onTick(@NotNull FeatureContext ctx) {}

    @Override
    public void onRender(@NotNull RenderContext ctx) {}

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ITEM OVERLAY SETTINGS INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public boolean isEnabled() {
        return settings.enabled().isEnabled();
    }

    @Override
    public int getClientAccentColor() {
        if (colorService == null) {
            if (!colorServiceWarned) {
                colorServiceWarned = true;
                HoloLogger.warn("[ItemOverlayFeature] ThemeColorService unavailable — using white (0xFFFFFFFF)");
            }
            return 0xFFFFFFFF;
        }
        return colorService.getClientColor(ThemeType.HUD, "theme1");
    }

    // ─── General ──────────────────────────────────────────────────────────────────

    @Override
    public boolean isEnableItemScale() {
        return settings.enableItemScale().isEnabled();
    }

    @Override
    public float getItemScale() {
        return settings.itemScale().value();
    }

    // ─── Durability ───────────────────────────────────────────────────────────────

    @Override
    public boolean isCustomDurabilityBar() {
        return settings.customDurabilityBar().isEnabled();
    }

    @Override
    public boolean isDurabilityBarShadow() {
        return settings.durabilityBarShadow().isEnabled();
    }

    // ─── Durability Color ─────────────────────────────────────────────────────────

    @Override
    public String getBarColorMode() {
        return settings.barColorMode().value();
    }

    @Override
    public String getCustomBarColorsCount() {
        return settings.customBarColorsCount().value();
    }

    @Override
    public int[] getRawBarColors() {
        MultiColorSetting mc = settings.customBarColors();
        int count = mc.colorCount();
        int[] result = new int[count];
        for (int i = 0; i < count; i++) result[i] = mc.getColor(i);
        return result;
    }

    @Override
    public String getBarColorAnimation() {
        return settings.barColorAnimation().value();
    }

    /**
     * {@inheritDoc}
     *
     * <h3>Алгоритм (1:1 с оригинальным getCustomBarColors()):</h3>
     * <ol>
     *   <li>barColorMode != "Custom" → null</li>
     *   <li>"Solo"    → int[1] = colors[0]</li>
     *   <li>"Duo"     → int[2] = colors[0..1]</li>
     *   <li>"Triple"  → int[3] = colors[0..2]</li>
     *   <li>"Quartet" → int[4] = colors[0..3]</li>
     * </ol>
     */
    @Override
    @Nullable
    public int[] getCustomBarColors() {
        if (!"Custom".equals(settings.barColorMode().value())) {
            return null;
        }
        MultiColorSetting mc = settings.customBarColors();
        return switch (settings.customBarColorsCount().value()) {
            case "Solo"    -> new int[]{ mc.getColor(0) };
            case "Duo"     -> new int[]{ mc.getColor(0), mc.getColor(1) };
            case "Triple"  -> new int[]{ mc.getColor(0), mc.getColor(1), mc.getColor(2) };
            case "Quartet" -> new int[]{ mc.getColor(0), mc.getColor(1), mc.getColor(2), mc.getColor(3) };
            default        -> new int[]{ mc.getColor(0) };
        };
    }

    // ─── Stack Count ──────────────────────────────────────────────────────────────

    @Override
    public boolean isCustomStackCount() {
        return settings.customStackCount().isEnabled();
    }

    @Override
    public boolean isUseCustomFont() {
        return settings.useCustomFont().isEnabled();
    }

    @Override
    public boolean isAddPrefix() {
        return settings.addPrefix().isEnabled();
    }

    @Override
    public boolean isEnableCustomColor() {
        return settings.enableCustomColor().isEnabled();
    }

    @Override
    public int getStackCountColor() {
        return settings.stackCountColor().value();
    }

    // ─── Cooldown ─────────────────────────────────────────────────────────────────

    @Override
    public boolean isCustomCooldown() {
        return settings.customCooldown().isEnabled();
    }

    @Override
    public String getCooldownStyle() {
        return settings.cooldownStyle().value();
    }

    @Override
    public boolean isShowCooldownNumber() {
        return settings.showCooldownNumber().isEnabled();
    }

    // ─── Cooldown Color ───────────────────────────────────────────────────────────

    @Override
    public String getCooldownColorMode() {
        return settings.cooldownColorMode().value();
    }

    @Override
    public int getCooldownColor() {
        return settings.cooldownColor().value();
    }

    @Override
    public float getCooldownAlpha() {
        return settings.cooldownAlpha().value();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки модуля ItemOverlay (1:1 с оригиналом — 15 настроек в 6 группах).
     */
    public static final class ItemOverlayFeatureSettings extends AbstractFeatureSettings {

        // ─── GROUP: General ───────────────────────────────────────────────────────
        private final BooleanSetting enableItemScale;
        private final ValueSetting<Float> itemScale;

        // ─── GROUP: Durability ────────────────────────────────────────────────────
        private final BooleanSetting customDurabilityBar;
        private final BooleanSetting durabilityBarShadow;

        // ─── GROUP: Durability Color ──────────────────────────────────────────────
        private final SelectSetting<String> barColorMode;
        private final SelectSetting<String> customBarColorsCount;
        private final MultiColorSetting     customBarColors;
        private final SelectSetting<String> barColorAnimation;

        // ─── GROUP: Stack Count ───────────────────────────────────────────────────
        private final BooleanSetting customStackCount;
        private final BooleanSetting useCustomFont;
        private final BooleanSetting addPrefix;
        private final BooleanSetting enableCustomColor;
        private final ColorSetting   stackCountColor;

        // ─── GROUP: Cooldown ──────────────────────────────────────────────────────
        private final BooleanSetting customCooldown;
        private final SelectSetting<String> cooldownStyle;
        private final BooleanSetting showCooldownNumber;

        // ─── GROUP: Cooldown Color ────────────────────────────────────────────────
        private final SelectSetting<String> cooldownColorMode;
        private final ColorSetting   cooldownColor;
        private final ValueSetting<Float> cooldownAlpha;

        public ItemOverlayFeatureSettings() {
            super(false); // 1:1: оригинал Module по умолчанию выключен

            // ─── General ─────────────────────────────────────────────────────────
            this.enableItemScale = register(new BooleanSettingImpl(
                "enable_item_scale",
                "Enable Item Scale",
                "Enable custom item scale",
                false // 1:1
            ));
            this.itemScale = register(new FloatSettingImpl(
                "item_scale",
                "Item Scale",
                1.0F, 0.5F, 2.0F // 1:1
            ));

            // ─── Durability ───────────────────────────────────────────────────────
            this.customDurabilityBar = register(new BooleanSettingImpl(
                "custom_durability_bar",
                "Custom Durability Bar",
                "Replace vanilla durability bar with custom one",
                true // 1:1
            ));
            this.durabilityBarShadow = register(new BooleanSettingImpl(
                "durability_bar_shadow",
                "Durability Bar Shadow",
                "Show shadow behind durability bar",
                true // 1:1
            ));

            // ─── Durability Color ─────────────────────────────────────────────────
            this.barColorMode = register(new SelectSettingImpl<>(
                "bar_color_mode",
                "Bar Color Mode",
                "Sync with theme or use custom colors",
                "Sync", // 1:1 default
                List.of("Sync", "Custom")
            ));
            this.customBarColorsCount = register(new SelectSettingImpl<>(
                "custom_bar_colors_count",
                "Colors Count",
                "Number of custom colors for animation",
                "Solo", // 1:1 default
                List.of("Solo", "Duo", "Triple", "Quartet")
            ));
            // 1:1: multicolor default = [-1499549, -13273872, -6596170, -409301]
            this.customBarColors = register(new MultiColorSettingImpl(
                "custom_bar_colors",
                "Custom Bar Colors",
                "Custom colors for durability bar",
                new int[]{ -1499549, -13273872, -6596170, -409301 },
                new String[]{ "Color 1", "Color 2", "Color 3", "Color 4" },
                true
            ));
            this.barColorAnimation = register(new SelectSettingImpl<>(
                "bar_color_animation",
                "Bar Color Animation",
                "Animation style for multi-color bar",
                "Wave", // 1:1 default
                List.of("Wave", "Static")
            ));

            // ─── Stack Count ──────────────────────────────────────────────────────
            this.customStackCount = register(new BooleanSettingImpl(
                "custom_stack_count",
                "Custom Stack Count",
                "Replace vanilla stack count with custom one",
                true // 1:1
            ));
            this.useCustomFont = register(new BooleanSettingImpl(
                "use_custom_font",
                "Use Custom Font",
                "Use client font for stack count",
                true // 1:1
            ));
            this.addPrefix = register(new BooleanSettingImpl(
                "add_prefix",
                "Add Prefix",
                "Add 'x' prefix before stack count",
                true // 1:1
            ));
            this.enableCustomColor = register(new BooleanSettingImpl(
                "enable_custom_color",
                "Enable Custom Color",
                "Use custom color for stack count",
                false // 1:1
            ));
            // 1:1: default = -1 = 0xFFFFFFFF (white)
            this.stackCountColor = register(new ColorSettingImpl(
                "stack_count_color",
                "Stack Count Color",
                0xFFFFFFFF // 1:1: -1 = white
            ));

            // ─── Cooldown ─────────────────────────────────────────────────────────
            this.customCooldown = register(new BooleanSettingImpl(
                "custom_cooldown",
                "Custom Cooldown",
                "Replace vanilla cooldown overlay",
                true // 1:1
            ));
            this.cooldownStyle = register(new SelectSettingImpl<>(
                "cooldown_style",
                "Cooldown Style",
                "Visual style for cooldown overlay",
                "Bar", // 1:1 default
                List.of("Bar", "Ring")
            ));
            this.showCooldownNumber = register(new BooleanSettingImpl(
                "show_cooldown_number",
                "Show Cooldown Number",
                "Show remaining cooldown time as number",
                false // 1:1
            ));

            // ─── Cooldown Color ───────────────────────────────────────────────────
            this.cooldownColorMode = register(new SelectSettingImpl<>(
                "cooldown_color_mode",
                "Cooldown Color Mode",
                "Sync with theme or use custom color",
                "Sync", // 1:1 default
                List.of("Sync", "Custom")
            ));
            // 1:1: default = -1 = 0xFFFFFFFF (white)
            this.cooldownColor = register(new ColorSettingImpl(
                "cooldown_color",
                "Cooldown Color",
                0xFFFFFFFF // 1:1: -1 = white
            ));
            // 1:1: default = 0.5, range [0..1]
            this.cooldownAlpha = register(new FloatSettingImpl(
                "cooldown_alpha",
                "Cooldown Alpha",
                0.5F, 0.0F, 1.0F // 1:1
            ));
        }

        // ─── Getters ──────────────────────────────────────────────────────────────

        @NotNull public BooleanSetting enableItemScale()        { return enableItemScale; }
        @NotNull public ValueSetting<Float> itemScale()         { return itemScale; }

        @NotNull public BooleanSetting customDurabilityBar()    { return customDurabilityBar; }
        @NotNull public BooleanSetting durabilityBarShadow()    { return durabilityBarShadow; }

        @NotNull public SelectSetting<String> barColorMode()    { return barColorMode; }
        @NotNull public SelectSetting<String> customBarColorsCount() { return customBarColorsCount; }
        @NotNull public MultiColorSetting customBarColors()     { return customBarColors; }
        @NotNull public SelectSetting<String> barColorAnimation(){ return barColorAnimation; }

        @NotNull public BooleanSetting customStackCount()       { return customStackCount; }
        @NotNull public BooleanSetting useCustomFont()          { return useCustomFont; }
        @NotNull public BooleanSetting addPrefix()              { return addPrefix; }
        @NotNull public BooleanSetting enableCustomColor()      { return enableCustomColor; }
        @NotNull public ColorSetting stackCountColor()          { return stackCountColor; }

        @NotNull public BooleanSetting customCooldown()         { return customCooldown; }
        @NotNull public SelectSetting<String> cooldownStyle()   { return cooldownStyle; }
        @NotNull public BooleanSetting showCooldownNumber()     { return showCooldownNumber; }

        @NotNull public SelectSetting<String> cooldownColorMode(){ return cooldownColorMode; }
        @NotNull public ColorSetting cooldownColor()            { return cooldownColor; }
        @NotNull public ValueSetting<Float> cooldownAlpha()     { return cooldownAlpha; }
    }
}
