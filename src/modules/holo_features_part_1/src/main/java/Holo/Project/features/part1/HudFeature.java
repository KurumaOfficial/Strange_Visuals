/**
 * Centralized feature-level settings provider for HUD elements.
 */
package Holo.Project.features.part1;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.hud.HudElementSettingsProvider;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class HudFeature implements Feature, HudElementSettingsProvider {

    private static final String STYLE_NONE = "None";
    private static final String STYLE_THEME_1 = "holo_hud_theme_1";

    private final HudSettings settings = new HudSettings();
    private final Set<String> unknownElementIdsLogged = ConcurrentHashMap.newKeySet();

    private HudManagerService hudManager;
    private ThemeManagerService themeManager;

    @Override
    @NotNull
    public String id() {
        return "hud";
    }

    @Override
    @NotNull
    public String displayName() {
        return "HUD";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.CLIENT;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        themeManager = ctx.services().get(ThemeManagerService.class).orElse(null);

        if (hudManager != null) {
            hudManager.setSettingsProvider(this);
            HoloLogger.debug("HudFeature: settings provider registered in HudManager");
        } else {
            HoloLogger.error("HudFeature: HudManagerService not found - per-element settings won't work");
        }

        refreshStyleOptions();
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        refreshStyleOptions();
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Settings stay registered; the manager decides visibility per element.
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // No-op.
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // HUD rendering is delegated to HudManager.
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (hudManager == null) {
            return HealthStatus.failed("HudManagerService not available");
        }
        return HealthStatus.ok();
    }

    @Override
    public boolean isEnabled(@NotNull String elementId) {
        return switch (elementId) {
            case "armor" -> settings.armorEnabled.isEnabled();
            case "potions" -> settings.potionsEnabled.isEnabled();
            default -> {
                logUnknownElementFallback(elementId);
                yield true;
            }
        };
    }

    @Override
    @NotNull
    public String getStyle(@NotNull String elementId) {
        return switch (elementId) {
            case "armor" -> settings.armorStyle.value();
            case "potions" -> settings.potionsStyle.value();
            default -> {
                logUnknownElementFallback(elementId);
                yield "";
            }
        };
    }

    private void refreshStyleOptions() {
        List<String> options = new ArrayList<>();

        if (themeManager != null) {
            List<String> themes = themeManager.getAvailableHudThemes();
            if (!themes.isEmpty()) {
                options.addAll(themes);
            }
        }

        if (options.isEmpty()) {
            options.add(STYLE_THEME_1);
        }

        options.add(STYLE_NONE);

        settings.armorStyle.setOptions(new ArrayList<>(options));
        settings.potionsStyle.setOptions(new ArrayList<>(options));
    }

    private void logUnknownElementFallback(@NotNull String elementId) {
        if (unknownElementIdsLogged.add(elementId)) {
            HoloLogger.warn(
                "[HudFeature] unknown elementId='{}' requested settings fallback: enabled=true, style=<global>",
                elementId
            );
        }
    }

    public static final class HudSettings extends AbstractFeatureSettings {
        final BooleanSettingImpl armorEnabled;
        final SelectSettingImpl<String> armorStyle;
        final BooleanSettingImpl potionsEnabled;
        final SelectSettingImpl<String> potionsStyle;

        public HudSettings() {
            super(true);

            armorEnabled = register(new BooleanSettingImpl(
                "armor_enabled",
                "Armor",
                "Show armor status HUD element",
                true
            ));

            armorStyle = register(new SelectSettingImpl<>(
                "armor_style",
                "Armor Style",
                "Visual style for the Armor HUD element",
                STYLE_THEME_1,
                List.of(STYLE_THEME_1, STYLE_NONE)
            ));

            potionsEnabled = register(new BooleanSettingImpl(
                "potions_enabled",
                "Potions",
                "Show active potion effects HUD element",
                true
            ));

            potionsStyle = register(new SelectSettingImpl<>(
                "potions_style",
                "Potions Style",
                "Visual style for the Potions HUD element",
                STYLE_THEME_1,
                List.of(STYLE_THEME_1, STYLE_NONE)
            ));
        }
    }
}
