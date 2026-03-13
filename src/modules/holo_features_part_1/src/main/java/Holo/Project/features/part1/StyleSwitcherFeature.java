/**
 * Style Switcher — переключатель GUI/HUD стилей.
 *
 * <p>Хранит выбор в настройках и синхронизирует с ThemeManager.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part1;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class StyleSwitcherFeature implements Feature {

    private static final String DEFAULT_GUI_ID = "holo_gui_theme_1";
    private static final String DEFAULT_HUD_ID = "holo_hud_theme_1";
    private static final List<String> DEFAULT_GUI_OPTIONS = List.of("holo_gui_theme_1");
    private static final List<String> DEFAULT_HUD_OPTIONS = List.of("holo_hud_theme_1");

    private final StyleSwitcherSettings settings = new StyleSwitcherSettings();

    private ThemeManagerService themeManager;
    private boolean suppressSettingChange = false;
    private int lastGuiThemeCount = -1;
    private int lastHudThemeCount = -1;
    private boolean missingThemeManagerLogged = false;

    @Override
    @NotNull
    public String id() {
        return "style_switcher";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Style Switcher";
    }

    @Override
    @NotNull
    public String description() {
        return "Switch between different GUI and HUD styles";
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
        themeManager = ctx.services().get(ThemeManagerService.class).orElse(null);
        if (themeManager == null) {
            logMissingThemeManager();
        } else {
            missingThemeManagerLogged = false;
        }

        settings.guiStyle().addChangeListener(this::applyGuiStyle);
        settings.hudStyle().addChangeListener(this::applyHudStyle);

        refreshAvailableStyles();
        applyGuiStyle(settings.guiStyle().value());
        applyHudStyle(settings.hudStyle().value());
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        applyGuiStyle(settings.guiStyle().value());
        applyHudStyle(settings.hudStyle().value());
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (themeManager == null) {
            themeManager = ctx.services().get(ThemeManagerService.class).orElse(null);
            if (themeManager == null) {
                logMissingThemeManager();
                return;
            }
            missingThemeManagerLogged = false;
            refreshAvailableStyles();
            applyGuiStyle(settings.guiStyle().value());
            applyHudStyle(settings.hudStyle().value());
        }

        int guiCount = themeManager.getGuiThemeCount();
        int hudCount = themeManager.getHudThemeCount();

        if (guiCount != lastGuiThemeCount || hudCount != lastHudThemeCount) {
            refreshAvailableStyles();
            applyGuiStyle(settings.guiStyle().value());
            applyHudStyle(settings.hudStyle().value());
        }
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (themeManager == null) {
            return HealthStatus.failed("ThemeManagerService not available");
        }
        return HealthStatus.ok();
    }

    private void refreshAvailableStyles() {
        if (themeManager == null) {
            logMissingThemeManager();
            return;
        }

        List<String> availableGui = themeManager.getAvailableGuiThemes();
        List<String> availableHud = themeManager.getAvailableHudThemes();

        if (!availableGui.isEmpty()) {
            settings.guiStyleImpl().setOptions(new ArrayList<>(availableGui));
        } else {
            settings.guiStyleImpl().setOptions(new ArrayList<>(DEFAULT_GUI_OPTIONS));
        }

        if (!availableHud.isEmpty()) {
            settings.hudStyleImpl().setOptions(new ArrayList<>(availableHud));
        } else {
            settings.hudStyleImpl().setOptions(new ArrayList<>(DEFAULT_HUD_OPTIONS));
        }

        ensureValidGuiSelection(availableGui);
        ensureValidHudSelection(availableHud);

        lastGuiThemeCount = themeManager.getGuiThemeCount();
        lastHudThemeCount = themeManager.getHudThemeCount();
    }

    private void applyGuiStyle(@NotNull String option) {
        if (suppressSettingChange) {
            return;
        }

        if (!settings.enabled().isEnabled()) {
            return;
        }

        if (themeManager == null) {
            logMissingThemeManager();
            return;
        }


        boolean applied = themeManager.setActiveGuiTheme(option);
        if (!applied) {
            HoloLogger.warn("GUI theme not available: {}", option);
            fallbackGuiStyle();
        }
    }

    private void applyHudStyle(@NotNull String option) {
        if (suppressSettingChange) {
            return;
        }

        if (!settings.enabled().isEnabled()) {
            return;
        }

        if (themeManager == null) {
            logMissingThemeManager();
            return;
        }

        boolean applied = themeManager.setActiveHudTheme(option);
        if (!applied) {
            HoloLogger.warn("HUD theme not available: {}", option);
            fallbackHudStyle();
        }
    }

    private void ensureValidGuiSelection(List<String> availableGui) {
        if (themeManager == null || availableGui.isEmpty()) {
            return;
        }

        String current = settings.guiStyle().value();
        if (!availableGui.contains(current)) {
            String defaultId = resolveDefaultGuiId();
            HoloLogger.warn("Invalid stored GUI theme: {}, resetting to {}", current, defaultId);
            suppressSettingChange = true;
            try {
                settings.guiStyle().setValue(defaultId);
            } finally {
                suppressSettingChange = false;
            }
            themeManager.setActiveGuiTheme(defaultId);
            return;
        }

        if (!settings.guiStyle().isModified()) {
            String defaultId = resolveDefaultGuiId();
            if (!defaultId.equals(current)) {
                suppressSettingChange = true;
                try {
                    settings.guiStyle().setValue(defaultId);
                } finally {
                    suppressSettingChange = false;
                }
                themeManager.setActiveGuiTheme(defaultId);
            }
        }
    }

    private void ensureValidHudSelection(List<String> availableHud) {
        if (themeManager == null || availableHud.isEmpty()) {
            return;
        }

        String current = settings.hudStyle().value();
        if (!availableHud.contains(current)) {
            String defaultId = resolveDefaultHudId();
            HoloLogger.warn("Invalid stored HUD theme: {}, resetting to {}", current, defaultId);
            suppressSettingChange = true;
            try {
                settings.hudStyle().setValue(defaultId);
            } finally {
                suppressSettingChange = false;
            }
            themeManager.setActiveHudTheme(defaultId);
            return;
        }

        if (!settings.hudStyle().isModified()) {
            String defaultId = resolveDefaultHudId();
            if (!defaultId.equals(current)) {
                suppressSettingChange = true;
                try {
                    settings.hudStyle().setValue(defaultId);
                } finally {
                    suppressSettingChange = false;
                }
                themeManager.setActiveHudTheme(defaultId);
            }
        }
    }

    private String resolveDefaultGuiId() {
        if (themeManager != null) {
            String defaultId = themeManager.getDefaultGuiThemeId();
            if (defaultId != null) {
                return defaultId;
            }
            List<String> available = themeManager.getAvailableGuiThemes();
            if (!available.isEmpty()) {
                return available.get(0);
            }
        }
        return DEFAULT_GUI_ID;
    }

    private String resolveDefaultHudId() {
        if (themeManager != null) {
            String defaultId = themeManager.getDefaultHudThemeId();
            if (defaultId != null) {
                return defaultId;
            }
            List<String> available = themeManager.getAvailableHudThemes();
            if (!available.isEmpty()) {
                return available.get(0);
            }
        }
        return DEFAULT_HUD_ID;
    }

    private void fallbackGuiStyle() {
        if (themeManager == null) {
            return;
        }

        suppressSettingChange = true;
        try {
            String defaultId = resolveDefaultGuiId();
            settings.guiStyle().setValue(defaultId);
            themeManager.setActiveGuiTheme(defaultId);
        } finally {
            suppressSettingChange = false;
        }
    }

    private void fallbackHudStyle() {
        if (themeManager == null) {
            return;
        }

        suppressSettingChange = true;
        try {
            String defaultId = resolveDefaultHudId();
            settings.hudStyle().setValue(defaultId);
            themeManager.setActiveHudTheme(defaultId);
        } finally {
            suppressSettingChange = false;
        }
    }

    private void logMissingThemeManager() {
        if (!missingThemeManagerLogged) {
            HoloLogger.warn("StyleSwitcherFeature: ThemeManagerService not available; style switching is disabled");
            missingThemeManagerLogged = true;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS
    // ═══════════════════════════════════════════════════════════════════════════════

    public static final class StyleSwitcherSettings extends AbstractFeatureSettings {

        private final SelectSettingImpl<String> guiStyle;
        private final SelectSettingImpl<String> hudStyle;

        public StyleSwitcherSettings() {
            super(true);

            this.guiStyle = register(new SelectSettingImpl<>(
                "gui_style",
                "GUI Style",
                "Select GUI theme",
                DEFAULT_GUI_ID,
                DEFAULT_GUI_OPTIONS
            ));

            this.hudStyle = register(new SelectSettingImpl<>(
                "hud_style",
                "HUD Style",
                "Select HUD theme",
                DEFAULT_HUD_ID,
                DEFAULT_HUD_OPTIONS
            ));
        }

        public SelectSetting<String> guiStyle() {
            return guiStyle;
        }

        public SelectSetting<String> hudStyle() {
            return hudStyle;
        }

        private SelectSettingImpl<String> guiStyleImpl() {
            return guiStyle;
        }

        private SelectSettingImpl<String> hudStyleImpl() {
            return hudStyle;
        }
    }
}
