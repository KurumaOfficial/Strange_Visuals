/**
 * Theme feature (client) + ThemeColorService implementation.
 *
 * Provides theme palettes, client colors, and per-style overrides.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part1;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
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
import Holo.Project.api.feature.setting.impl.GroupSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiColorSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.theme.SystemThemeService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.theme.palette.ColorPalette;
import Holo.Project.api.theme.palette.CustomPalette;
import Holo.Project.api.theme.palette.DarkPalette;
import Holo.Project.api.theme.palette.LightPalette;
import Holo.Project.api.theme.palette.SoftDarkPalette;
import Holo.Project.api.theme.palette.SoftLightPalette;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public final class ThemeFeature implements Feature, ThemeColorService {

    private static final long THEME_CHECK_INTERVAL = 5000L;

    /** Предвычисленные цвета для палитры — избегаем new Color(int).getRGB() каждый кадр. */
    private static final int OUTLINE_COLOR = 0xFF3A3A42;
    private static final int FRIEND_COLOR  = 0xFF4ADE80;

    /** Кэшированные стандартные палитры — безвстаточные value-объекты, безопасно шарить статиком. */
    private static final ColorPalette PALETTE_DARK       = new DarkPalette();
    private static final ColorPalette PALETTE_LIGHT      = new LightPalette();
    private static final ColorPalette PALETTE_SOFT_DARK  = new SoftDarkPalette();
    private static final ColorPalette PALETTE_SOFT_LIGHT = new SoftLightPalette();

    private static final String MODE_SYSTEM = "System";
    private static final String MODE_DARK = "Dark";
    private static final String MODE_LIGHT = "Light";
    private static final String MODE_CUSTOM = "Custom";

    private static final String COLOR_MODE_SOLO = "Solo";
    private static final String COLOR_MODE_DUO = "Duo";
    private static final String COLOR_MODE_TRIPLE = "Triple";
    private static final String COLOR_MODE_QUARTET = "Quartet";

    private static final String GUI_PREFIX = "GUI: ";
    private static final String HUD_PREFIX = "HUD: ";
    private static final String DEFAULT_GUI_THEME_ID = "holo_gui_theme_1";
    private static final String DEFAULT_HUD_THEME_ID = "holo_hud_theme_1";

    private final ThemeSettings settings = new ThemeSettings();

    private ColorPalette currentPalette = new DarkPalette();

    private int savedMainGuiColor = -15066592;
    private int savedGuiRectColor = -14803420;
    private int savedGuiRectColor2 = -14540246;
    private int savedRectColor = -14935006;
    private int savedRectDarkerColor = -15198176;
    private int savedTextColor = -2829096;
    private int savedDescriptionColor = -7894892;

    private boolean lastSystemDarkMode = false;
    private long lastThemeCheckTime = 0L;
    private String lastThemeMode = MODE_DARK;
    /** Асинхронный запрос определения dark-mode. null = нет активного запроса. */
    private volatile CompletableFuture<Boolean> pendingDarkModeCheck = null;

    private SystemThemeService systemThemeService;
    private ThemeManagerService themeManager;
    private final Map<StyleKey, OverrideBundle> overrides = new LinkedHashMap<>();
    private boolean missingThemeManagerLogged = false;
    private boolean asyncDarkModeFailureLogged = false;

    public ThemeFeature() {
        settings.themeMode().addChangeListener(mode -> applyTheme());
        settings.softMode().addChangeListener(enabled -> applyTheme());

        applyTheme();
    }

    @Override
    @NotNull
    public String id() {
        return "theme";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Theme";
    }

    @Override
    @NotNull
    public String description() {
        return "Appearance and colors";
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
        if (!ctx.services().isRegistered(ThemeColorService.class)) {
            ctx.services().register(ThemeColorService.class, this);
        } else {
            HoloLogger.warn("ThemeColorService already registered, using existing service");
        }

        systemThemeService = ctx.services().require(SystemThemeService.class);
        lastSystemDarkMode = systemThemeService.isSystemDarkMode();
        themeManager = ctx.services().get(ThemeManagerService.class).orElse(null);
        if (themeManager == null) {
            logMissingThemeManager();
        } else {
            missingThemeManagerLogged = false;
        }
        buildOverrides();
        applyTheme();
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        applyTheme();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (themeManager == null) {
            themeManager = ctx.services().get(ThemeManagerService.class).orElse(null);
            if (themeManager == null) {
                logMissingThemeManager();
            } else {
                missingThemeManagerLogged = false;
                buildOverrides();
            }
        }

        if (!MODE_SYSTEM.equals(settings.themeMode().value())) {
            pendingDarkModeCheck = null; // отменяем неактуальный запрос
            return;
        }

        // Забираем результат завершённого асинхронного запроса
        CompletableFuture<Boolean> check = pendingDarkModeCheck;
        if (check != null && check.isDone()) {
            pendingDarkModeCheck = null;
            try {
                boolean isDark = check.getNow(lastSystemDarkMode);
                asyncDarkModeFailureLogged = false;
                if (isDark != lastSystemDarkMode) {
                    lastSystemDarkMode = isDark;
                    applyTheme();
                }
            } catch (Exception e) {
                if (!asyncDarkModeFailureLogged) {
                    HoloLogger.error("ThemeFeature: async dark-mode probe failed", e);
                    asyncDarkModeFailureLogged = true;
                }
            }
        }

        // Планируем следующий запрос (не блокирует MC render-тред)
        long currentTime = System.currentTimeMillis();
        if (pendingDarkModeCheck == null && currentTime - lastThemeCheckTime >= THEME_CHECK_INTERVAL) {
            lastThemeCheckTime = currentTime;
            pendingDarkModeCheck = CompletableFuture.supplyAsync(this::querySystemDarkMode);
        }
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (themeManager == null) {
            return HealthStatus.degraded("ThemeManagerService not available; override surface limited");
        }
        return HealthStatus.ok();
    }

    // ThemeColorService

    @Override
    @NotNull
    public ColorPalette getPalette(@NotNull ThemeType type, @NotNull String themeId) {
        StyleKey key = new StyleKey(type, normalizeThemeId(type, themeId));
        OverrideBundle override = overrides.get(key);
        if (override != null && override.enabled.isEnabled()) {
            return override.palette();
        }
        return getGlobalPalette();
    }

    @Override
    @NotNull
    public int[] getClientColors(@NotNull ThemeType type, @NotNull String themeId) {
        StyleKey key = new StyleKey(type, normalizeThemeId(type, themeId));
        OverrideBundle override = overrides.get(key);

        String mode = override != null && override.enabled.isEnabled()
            ? override.colorMode.value()
            : settings.colorMode().value();

        MultiColorSetting source = override != null && override.enabled.isEnabled()
            ? override.clientColors
            : settings.clientColors();

        int[] all = new int[] {
            source.getColor(0),
            source.getColor(1),
            source.getColor(2),
            source.getColor(3)
        };

        return switch (mode) {
            case COLOR_MODE_DUO -> new int[] { all[0], all[1] };
            case COLOR_MODE_TRIPLE -> new int[] { all[0], all[1], all[2] };
            case COLOR_MODE_QUARTET -> all;
            case COLOR_MODE_SOLO -> new int[] { all[0] };
            default -> new int[] { all[0] };
        };
    }

    @Override
    public int getClientColorFade(@NotNull ThemeType type, @NotNull String themeId, int offset) {
        int[] colors = getClientColors(type, themeId);
        if (colors.length == 0) {
            return 0xFFFFFFFF;
        }
        if (colors.length == 1) {
            return colors[0];
        }
        return multiColorFade(colors, offset, getFadeSpeed(type, themeId));
    }

    @Override
    public float getFadeSpeed(@NotNull ThemeType type, @NotNull String themeId) {
        StyleKey key = new StyleKey(type, normalizeThemeId(type, themeId));
        OverrideBundle override = overrides.get(key);
        if (override != null && override.enabled.isEnabled()) {
            return override.fadeSpeed.value();
        }
        return settings.fadeSpeed().value();
    }

    // Theme logic

    private void applyTheme() {
        String mode = settings.themeMode().value();
        boolean isSoft = settings.softMode().isEnabled();

        if (MODE_CUSTOM.equals(lastThemeMode) && !MODE_CUSTOM.equals(mode)) {
            savedMainGuiColor = settings.mainGuiColor().value();
            savedGuiRectColor = settings.guiRectColor().value();
            savedGuiRectColor2 = settings.guiRectColor2().value();
            savedRectColor = settings.rectColor().value();
            savedRectDarkerColor = settings.rectDarkerColor().value();
            savedTextColor = settings.textColor().value();
            savedDescriptionColor = settings.descriptionColor().value();
        }

        switch (mode) {
            case MODE_SYSTEM -> {
                boolean isDark = querySystemDarkMode();
                applyPalette(isDark ? (isSoft ? PALETTE_SOFT_DARK : PALETTE_DARK)
                                    : (isSoft ? PALETTE_SOFT_LIGHT : PALETTE_LIGHT));
            }
            case MODE_DARK  -> applyPalette(isSoft ? PALETTE_SOFT_DARK  : PALETTE_DARK);
            case MODE_LIGHT -> applyPalette(isSoft ? PALETTE_SOFT_LIGHT : PALETTE_LIGHT);
            case MODE_CUSTOM -> {
                settings.mainGuiColor().setValue(savedMainGuiColor);
                settings.guiRectColor().setValue(savedGuiRectColor);
                settings.guiRectColor2().setValue(savedGuiRectColor2);
                settings.rectColor().setValue(savedRectColor);
                settings.rectDarkerColor().setValue(savedRectDarkerColor);
                settings.textColor().setValue(savedTextColor);
                settings.descriptionColor().setValue(savedDescriptionColor);

                currentPalette = new CustomPalette(
                    savedMainGuiColor,
                    savedGuiRectColor,
                    savedGuiRectColor2,
                    savedRectColor,
                    savedRectDarkerColor,
                    savedTextColor,
                    savedDescriptionColor
                );
            }
            default -> applyPalette(PALETTE_DARK);
        }

        lastThemeMode = mode;
    }

    private void applyPalette(@NotNull ColorPalette palette) {
        currentPalette = palette;
        settings.mainGuiColor().setValue(palette.mainGuiColor());
        settings.guiRectColor().setValue(palette.guiRectColor());
        settings.guiRectColor2().setValue(palette.guiRectColor2());
        settings.rectColor().setValue(palette.rectColor());
        settings.rectDarkerColor().setValue(palette.rectDarkerColor());
        settings.textColor().setValue(palette.textColor());
        settings.descriptionColor().setValue(palette.descriptionColor());
    }

    private ColorPalette getGlobalPalette() {
        if (MODE_CUSTOM.equals(settings.themeMode().value())) {
            return customPaletteFromSettings();
        }
        return currentPalette;
    }

    private ColorPalette customPaletteFromSettings() {
        int mainGui = settings.mainGuiColor().value();
        int guiRect = settings.guiRectColor().value();
        int guiRect2 = settings.guiRectColor2().value();
        int rect = settings.rectColor().value();
        int rectDarker = settings.rectDarkerColor().value();
        int text = settings.textColor().value();
        int description = settings.descriptionColor().value();

        return new ColorPalette() {
            @Override
            public int mainGuiColor() {
                return mainGui;
            }

            @Override
            public int guiRectColor() {
                return guiRect;
            }

            @Override
            public int guiRectColor2() {
                return guiRect2;
            }

            @Override
            public int rectColor() {
                return rect;
            }

            @Override
            public int rectDarkerColor() {
                return rectDarker;
            }

            @Override
            public int textColor() {
                return text;
            }

            @Override
            public int descriptionColor() {
                return description;
            }

            @Override
            public int outlineColor() {
                return OUTLINE_COLOR;
            }

            @Override
            public int friendColor() {
                return FRIEND_COLOR;
            }

            @Override
            public String getName() {
                return "Custom";
            }

            @Override
            public boolean isDark() {
                int r = (mainGui >> 16) & 0xFF;
                int g = (mainGui >> 8) & 0xFF;
                int b = mainGui & 0xFF;
                int brightness = (r + g + b) / 3;
                return brightness < 128;
            }
        };
    }
    private void buildOverrides() {
        List<String> guiThemes = resolveGuiThemes();
        List<String> hudThemes = resolveHudThemes();
        List<String> options = new ArrayList<>();

        for (String theme : guiThemes) {
            options.add(formatStyleOption(ThemeType.GUI, theme));
        }
        for (String theme : hudThemes) {
            options.add(formatStyleOption(ThemeType.HUD, theme));
        }

        if (options.isEmpty()) {
            options.add(formatStyleOption(ThemeType.GUI, DEFAULT_GUI_THEME_ID));
            options.add(formatStyleOption(ThemeType.HUD, DEFAULT_HUD_THEME_ID));
        }

        settings.overrideTargetImpl().setOptions(options);

        GroupSettingImpl overridesGroup = settings.overridesGroupImpl();

        for (String option : options) {
            StyleKey key = parseStyleOption(option);
            if (overrides.containsKey(key)) {
                continue;
            }
            OverrideBundle bundle = createOverrideBundle(option, key);
            overrides.put(key, bundle);
            overridesGroup.addChildren(bundle.settings());
        }
    }

    private OverrideBundle createOverrideBundle(String option, StyleKey key) {
        String suffix = styleSuffix(key);
        BooleanSettingImpl enabled = new BooleanSettingImpl(
            "theme.override.enabled." + suffix,
            "Override Enabled",
            false
        );

        SelectSettingImpl<String> colorMode = new SelectSettingImpl<>(
            "theme.override.colormode." + suffix,
            "Color Mode",
            COLOR_MODE_SOLO,
            List.of(COLOR_MODE_SOLO, COLOR_MODE_DUO, COLOR_MODE_TRIPLE, COLOR_MODE_QUARTET)
        );

        MultiColorSettingImpl clientColors = new MultiColorSettingImpl(
            "theme.override.clientcolor." + suffix,
            "Client Colors",
            new int[] { -1499549, -13273872, -6596170, -409301 },
            new String[] { "Color 1", "Color 2", "Color 3", "Color 4" }
        );

        FloatSettingImpl fadeSpeed = new FloatSettingImpl(
            "theme.override.fadespeed." + suffix,
            "Fade Speed",
            1.0f,
            0.1f,
            5.0f
        );

        ColorSettingImpl mainGuiColor = new ColorSettingImpl(
            "theme.override.mainguicolor." + suffix,
            "Main GUI",
            -15066592
        );
        ColorSettingImpl guiRectColor = new ColorSettingImpl(
            "theme.override.guirectcolor." + suffix,
            "GUI Rect",
            -14803420
        );
        ColorSettingImpl guiRectColor2 = new ColorSettingImpl(
            "theme.override.guirectcolor2." + suffix,
            "GUI Rect 2",
            -14540246
        );
        ColorSettingImpl rectColor = new ColorSettingImpl(
            "theme.override.rectcolor." + suffix,
            "Rect",
            -14935006
        );
        ColorSettingImpl rectDarkerColor = new ColorSettingImpl(
            "theme.override.rectdarkercolor." + suffix,
            "Rect Darker",
            -15198176
        );
        ColorSettingImpl textColor = new ColorSettingImpl(
            "theme.override.textcolor." + suffix,
            "Text",
            -2829096
        );
        ColorSettingImpl descriptionColor = new ColorSettingImpl(
            "theme.override.descriptioncolor." + suffix,
            "Description",
            -7894892
        );

        enabled.visibleWhen(() -> option.equals(settings.overrideTarget().value()));

        colorMode.visibleWhen(() ->
            option.equals(settings.overrideTarget().value()) && enabled.isEnabled()
        );

        clientColors.visibleWhen(() ->
            option.equals(settings.overrideTarget().value()) && enabled.isEnabled()
        );

        fadeSpeed.visibleWhen(() ->
            option.equals(settings.overrideTarget().value())
                && enabled.isEnabled()
                && !COLOR_MODE_SOLO.equals(colorMode.value())
        );

        mainGuiColor.visibleWhen(() -> option.equals(settings.overrideTarget().value()) && enabled.isEnabled());
        guiRectColor.visibleWhen(() -> option.equals(settings.overrideTarget().value()) && enabled.isEnabled());
        guiRectColor2.visibleWhen(() -> option.equals(settings.overrideTarget().value()) && enabled.isEnabled());
        rectColor.visibleWhen(() -> option.equals(settings.overrideTarget().value()) && enabled.isEnabled());
        rectDarkerColor.visibleWhen(() -> option.equals(settings.overrideTarget().value()) && enabled.isEnabled());
        textColor.visibleWhen(() -> option.equals(settings.overrideTarget().value()) && enabled.isEnabled());
        descriptionColor.visibleWhen(() -> option.equals(settings.overrideTarget().value()) && enabled.isEnabled());

        OverrideBundle bundle = new OverrideBundle(
            key,
            enabled,
            colorMode,
            clientColors,
            fadeSpeed,
            mainGuiColor,
            guiRectColor,
            guiRectColor2,
            rectColor,
            rectDarkerColor,
            textColor,
            descriptionColor
        );

        enabled.addChangeListener(on -> {
            if (on) {
                snapshotOverride(bundle);
            }
        });

        return bundle;
    }

    private void snapshotOverride(@NotNull OverrideBundle bundle) {
        bundle.colorMode.setValue(settings.colorMode().value());
        bundle.clientColors.setValue(settings.clientColors().value());
        bundle.fadeSpeed.setValue(settings.fadeSpeed().value());

        bundle.mainGuiColor.setValue(settings.mainGuiColor().value());
        bundle.guiRectColor.setValue(settings.guiRectColor().value());
        bundle.guiRectColor2.setValue(settings.guiRectColor2().value());
        bundle.rectColor.setValue(settings.rectColor().value());
        bundle.rectDarkerColor.setValue(settings.rectDarkerColor().value());
        bundle.textColor.setValue(settings.textColor().value());
        bundle.descriptionColor.setValue(settings.descriptionColor().value());
    }

    private List<String> resolveGuiThemes() {
        if (themeManager != null) {
            List<String> available = themeManager.getAvailableGuiThemes();
            if (!available.isEmpty()) {
                return available;
            }
        }
        return List.of(DEFAULT_GUI_THEME_ID);
    }

    private List<String> resolveHudThemes() {
        if (themeManager != null) {
            List<String> available = themeManager.getAvailableHudThemes();
            if (!available.isEmpty()) {
                return available;
            }
        }
        return List.of(DEFAULT_HUD_THEME_ID);
    }

    private static String formatStyleOption(ThemeType type, String themeId) {
        return (type == ThemeType.GUI ? GUI_PREFIX : HUD_PREFIX) + themeId;
    }

    private static StyleKey parseStyleOption(String option) {
        if (option.startsWith(GUI_PREFIX)) {
            return new StyleKey(ThemeType.GUI, option.substring(GUI_PREFIX.length()));
        }
        if (option.startsWith(HUD_PREFIX)) {
            return new StyleKey(ThemeType.HUD, option.substring(HUD_PREFIX.length()));
        }
        return new StyleKey(ThemeType.GUI, option);
    }

    private static String styleSuffix(StyleKey key) {
        String normalized = key.themeId
            .toLowerCase(Locale.ROOT)
            .replace(" ", "_")
            .replace(":", "_");
        return key.type.name().toLowerCase(Locale.ROOT) + "_" + normalized;
    }

    private static String normalizeThemeId(@NotNull ThemeType type, @NotNull String themeId) {
        String trimmed = themeId.trim();
        if (!trimmed.isEmpty()) return trimmed;
        return type == ThemeType.GUI ? DEFAULT_GUI_THEME_ID : DEFAULT_HUD_THEME_ID;
    }

    private static int multiColorFade(int[] colors, int offset, float speedMultiplier) {
        if (colors.length == 2) {
            double adjustedSpeed = 8.0 / speedMultiplier;
            long currentTime = System.currentTimeMillis();
            int angle = (int) ((currentTime / adjustedSpeed + offset) % 360.0);
            angle = angle >= 180 ? 360 - angle : angle;
            return overCol(colors[0], colors[1], angle / 180.0f);
        }

        double adjustedSpeed = 10.0 / speedMultiplier;
        long currentTime = System.currentTimeMillis();
        float timeProgress = (float) ((currentTime / adjustedSpeed + offset * 100L) % (colors.length * 360L)) / 360.0f;
        int index1 = (int) Math.floor(timeProgress) % colors.length;
        int index2 = (index1 + 1) % colors.length;
        float lerp = timeProgress - (int) Math.floor(timeProgress);
        return overCol(colors[index1], colors[index2], lerp);
    }

    private static int overCol(int color1, int color2, float percent01) {
        float percent = MathHelper.clamp(percent01, 0.0f, 1.0f);

        int r = Math.round(MathHelper.lerp(percent, (color1 >> 16) & 0xFF, (color2 >> 16) & 0xFF));
        int g = Math.round(MathHelper.lerp(percent, (color1 >> 8) & 0xFF, (color2 >> 8) & 0xFF));
        int b = Math.round(MathHelper.lerp(percent, color1 & 0xFF, color2 & 0xFF));
        int a = Math.round(MathHelper.lerp(percent, (color1 >> 24) & 0xFF, (color2 >> 24) & 0xFF));

        return ((a & 0xFF) << 24)
            | ((r & 0xFF) << 16)
            | ((g & 0xFF) << 8)
            | (b & 0xFF);
    }
    private boolean querySystemDarkMode() {
        return systemThemeService != null
            ? systemThemeService.isSystemDarkMode()
            : lastSystemDarkMode;

                // M-14: использован ProcessBuilder вместо устаревшего Runtime.getRuntime().exec(String[])
    }

    private void logMissingThemeManager() {
        if (!missingThemeManagerLogged) {
            HoloLogger.warn("ThemeFeature: ThemeManagerService not available; theme overrides are limited");
            missingThemeManagerLogged = true;
        }
    }

    // Settings container

    private static final class ThemeSettings extends AbstractFeatureSettings {

        private static final List<String> THEME_MODES = List.of(MODE_SYSTEM, MODE_DARK, MODE_LIGHT, MODE_CUSTOM);
        private static final List<String> COLOR_MODES = List.of(COLOR_MODE_SOLO, COLOR_MODE_DUO, COLOR_MODE_TRIPLE, COLOR_MODE_QUARTET);

        private final SelectSettingImpl<String> themeMode;
        private final BooleanSettingImpl softMode;
        private final SelectSettingImpl<String> colorMode;
        private final MultiColorSettingImpl clientColors;
        private final FloatSettingImpl fadeSpeed;

        private final ColorSettingImpl mainGuiColor;
        private final ColorSettingImpl guiRectColor;
        private final ColorSettingImpl guiRectColor2;
        private final ColorSettingImpl rectColor;
        private final ColorSettingImpl rectDarkerColor;
        private final ColorSettingImpl textColor;
        private final ColorSettingImpl descriptionColor;

        private final GroupSettingImpl appearanceGroup;
        private final GroupSettingImpl clientColorsGroup;
        private final GroupSettingImpl customThemeGroup;

        private final SelectSettingImpl<String> overrideTarget;
        private final GroupSettingImpl overridesGroup;

        private ThemeSettings() {
            super(true);

            if (enabled() instanceof BooleanSettingImpl enabledSetting) {
                enabledSetting.visibleWhen(() -> false);
            }

            themeMode = new SelectSettingImpl<>(
                "setting.theme.thememode",
                "Theme Mode",
                "Select theme mode",
                MODE_DARK,
                THEME_MODES
            );

            softMode = new BooleanSettingImpl(
                "setting.theme.soft",
                "Soft Mode",
                "Use soft palettes",
                false
            );

            colorMode = new SelectSettingImpl<>(
                "setting.theme.colormode",
                "Color Mode",
                "Select client color mode",
                COLOR_MODE_SOLO,
                COLOR_MODES
            );

            clientColors = new MultiColorSettingImpl(
                "setting.theme.clientcolor",
                "Client Colors",
                new int[] { -1499549, -13273872, -6596170, -409301 },
                new String[] { "Color 1", "Color 2", "Color 3", "Color 4" }
            );

            fadeSpeed = new FloatSettingImpl(
                "setting.theme.fadespeed",
                "Fade Speed",
                "Client color fade speed",
                1.0f,
                0.1f,
                5.0f,
                0.1f,
                "",
                1
            );

            mainGuiColor = new ColorSettingImpl(
                "setting.theme.mainguicolor",
                "Main GUI",
                -15066592
            );
            guiRectColor = new ColorSettingImpl(
                "setting.theme.guirectcolor",
                "GUI Rect",
                -14803420
            );
            guiRectColor2 = new ColorSettingImpl(
                "setting.theme.guirectcolor2",
                "GUI Rect 2",
                -14540246
            );
            rectColor = new ColorSettingImpl(
                "setting.theme.rectcolor",
                "Rect",
                -14935006
            );
            rectDarkerColor = new ColorSettingImpl(
                "setting.theme.rectdarkercolor",
                "Rect Darker",
                -15198176
            );
            textColor = new ColorSettingImpl(
                "setting.theme.textcolor",
                "Text",
                -2829096
            );
            descriptionColor = new ColorSettingImpl(
                "setting.theme.descriptioncolor",
                "Description",
                -7894892
            );

            softMode.visibleWhen(() -> !MODE_CUSTOM.equals(themeMode.value()));
            fadeSpeed.visibleWhen(() -> !COLOR_MODE_SOLO.equals(colorMode.value()));

            mainGuiColor.visibleWhen(() -> MODE_CUSTOM.equals(themeMode.value()));
            guiRectColor.visibleWhen(() -> MODE_CUSTOM.equals(themeMode.value()));
            guiRectColor2.visibleWhen(() -> MODE_CUSTOM.equals(themeMode.value()));
            rectColor.visibleWhen(() -> MODE_CUSTOM.equals(themeMode.value()));
            rectDarkerColor.visibleWhen(() -> MODE_CUSTOM.equals(themeMode.value()));
            textColor.visibleWhen(() -> MODE_CUSTOM.equals(themeMode.value()));
            descriptionColor.visibleWhen(() -> MODE_CUSTOM.equals(themeMode.value()));

            appearanceGroup = new GroupSettingImpl(
                "group.theme.appearance",
                "Appearance",
                false,
                true,
                List.of(themeMode, softMode)
            );

            clientColorsGroup = new GroupSettingImpl(
                "group.theme.clientcolors",
                "Client Colors",
                false,
                true,
                List.of(colorMode, clientColors, fadeSpeed)
            );

            customThemeGroup = new GroupSettingImpl(
                "group.theme.customtheme",
                "Custom Theme",
                false,
                true,
                List.of(
                    mainGuiColor,
                    guiRectColor,
                    guiRectColor2,
                    rectColor,
                    rectDarkerColor,
                    textColor,
                    descriptionColor
                )
            );
            customThemeGroup.visibleWhen(() -> MODE_CUSTOM.equals(themeMode.value()));

            overrideTarget = new SelectSettingImpl<>(
                "theme.override.target",
                "Override Target",
                "Select style to override",
                GUI_PREFIX + DEFAULT_GUI_THEME_ID,
                List.of(GUI_PREFIX + DEFAULT_GUI_THEME_ID, HUD_PREFIX + DEFAULT_HUD_THEME_ID)
            );

            overridesGroup = new GroupSettingImpl(
                "group.theme.overrides",
                "Overrides",
                false,
                true,
                new ArrayList<>()
            );
            overridesGroup.addChild(overrideTarget);

            register(appearanceGroup);
            register(clientColorsGroup);
            register(customThemeGroup);
            register(overridesGroup);
        }

        public SelectSetting<String> themeMode() {
            return themeMode;
        }

        public BooleanSetting softMode() {
            return softMode;
        }

        public SelectSetting<String> colorMode() {
            return colorMode;
        }

        public MultiColorSetting clientColors() {
            return clientColors;
        }

        public ValueSetting<Float> fadeSpeed() {
            return fadeSpeed;
        }

        public ColorSetting mainGuiColor() {
            return mainGuiColor;
        }

        public ColorSetting guiRectColor() {
            return guiRectColor;
        }

        public ColorSetting guiRectColor2() {
            return guiRectColor2;
        }

        public ColorSetting rectColor() {
            return rectColor;
        }

        public ColorSetting rectDarkerColor() {
            return rectDarkerColor;
        }

        public ColorSetting textColor() {
            return textColor;
        }

        public ColorSetting descriptionColor() {
            return descriptionColor;
        }

        public SelectSetting<String> overrideTarget() {
            return overrideTarget;
        }

        private SelectSettingImpl<String> overrideTargetImpl() {
            return overrideTarget;
        }

        private GroupSettingImpl overridesGroupImpl() {
            return overridesGroup;
        }

        @NotNull
        @Override
        public BooleanSetting enabled() {
            return super.enabled();
        }
    }

    private record StyleKey(ThemeType type, String themeId) {
        private StyleKey {
            Objects.requireNonNull(type, "type cannot be null");
            Objects.requireNonNull(themeId, "themeId cannot be null");
        }
    }

    private static final class OverrideBundle {
        private final StyleKey key;
        private final BooleanSettingImpl enabled;
        private final SelectSettingImpl<String> colorMode;
        private final MultiColorSettingImpl clientColors;
        private final FloatSettingImpl fadeSpeed;
        private final ColorSettingImpl mainGuiColor;
        private final ColorSettingImpl guiRectColor;
        private final ColorSettingImpl guiRectColor2;
        private final ColorSettingImpl rectColor;
        private final ColorSettingImpl rectDarkerColor;
        private final ColorSettingImpl textColor;
        private final ColorSettingImpl descriptionColor;

        private OverrideBundle(
            StyleKey key,
            BooleanSettingImpl enabled,
            SelectSettingImpl<String> colorMode,
            MultiColorSettingImpl clientColors,
            FloatSettingImpl fadeSpeed,
            ColorSettingImpl mainGuiColor,
            ColorSettingImpl guiRectColor,
            ColorSettingImpl guiRectColor2,
            ColorSettingImpl rectColor,
            ColorSettingImpl rectDarkerColor,
            ColorSettingImpl textColor,
            ColorSettingImpl descriptionColor
        ) {
            this.key = key;
            this.enabled = enabled;
            this.colorMode = colorMode;
            this.clientColors = clientColors;
            this.fadeSpeed = fadeSpeed;
            this.mainGuiColor = mainGuiColor;
            this.guiRectColor = guiRectColor;
            this.guiRectColor2 = guiRectColor2;
            this.rectColor = rectColor;
            this.rectDarkerColor = rectDarkerColor;
            this.textColor = textColor;
            this.descriptionColor = descriptionColor;
        }

        private List<Holo.Project.api.feature.setting.Setting<?>> settings() {
            return List.of(
                enabled,
                colorMode,
                clientColors,
                fadeSpeed,
                mainGuiColor,
                guiRectColor,
                guiRectColor2,
                rectColor,
                rectDarkerColor,
                textColor,
                descriptionColor
            );
        }

        private ColorPalette palette() {
            int mainGui = mainGuiColor.value();
            int guiRect = guiRectColor.value();
            int guiRect2 = guiRectColor2.value();
            int rect = rectColor.value();
            int rectDarker = rectDarkerColor.value();
            int text = textColor.value();
            int description = descriptionColor.value();

            return new ColorPalette() {
                @Override
                public int mainGuiColor() {
                    return mainGui;
                }

                @Override
                public int guiRectColor() {
                    return guiRect;
                }

                @Override
                public int guiRectColor2() {
                    return guiRect2;
                }

                @Override
                public int rectColor() {
                    return rect;
                }

                @Override
                public int rectDarkerColor() {
                    return rectDarker;
                }

                @Override
                public int textColor() {
                    return text;
                }

                @Override
                public int descriptionColor() {
                    return description;
                }

                @Override
                public int outlineColor() {
                    return OUTLINE_COLOR;
                }

                @Override
                public int friendColor() {
                    return FRIEND_COLOR;
                }

                @Override
                public String getName() {
                    return "Override";
                }

                @Override
                public boolean isDark() {
                    int r = (mainGui >> 16) & 0xFF;
                    int g = (mainGui >> 8) & 0xFF;
                    int b = mainGui & 0xFF;
                    int brightness = (r + g + b) / 3;
                    return brightness < 128;
                }
            };
        }
    }
}
