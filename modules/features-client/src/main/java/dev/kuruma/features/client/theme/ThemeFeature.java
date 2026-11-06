package dev.kuruma.features.client.theme;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Objects;

/**
 * Theme feature.
 *
 * <p>Owns the Soup-compatible theme settings and publishes the active palette, client colors and
 * fade speed to {@link ThemeService}. Always active; GUI/HUD themes consume the service.</p>
 */
public final class ThemeFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "theme";

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/theme");
    private static final long SYSTEM_CHECK_INTERVAL_MS = 5000L;

    private final ThemeService themeService;
    private final Setting<ThemeMode> themeMode;
    private final Setting<Boolean> softMode;
    private final Setting<ColorMode> colorMode;
    private final Setting<MultiColor> clientColors;
    private final Setting<Float> fadeSpeed;
    private final Setting<Integer> mainGuiColor;
    private final Setting<Integer> guiRectColor;
    private final Setting<Integer> guiRectColor2;
    private final Setting<Integer> rectColor;
    private final Setting<Integer> rectDarkerColor;
    private final Setting<Integer> textColor;
    private final Setting<Integer> descriptionColor;
    private final List<Setting<?>> settings;
    private final Runnable themeListener;

    private long lastSystemCheck;
    private boolean lastSystemDark;
    private String lastLoggedPalette;
    private int lastLoggedColorCount = -1;
    private float lastLoggedFade = Float.NaN;

    /**
     * Creates the theme feature.
     *
     * @param themeService theme state service
     */
    public ThemeFeature(ThemeService themeService) {
        this.themeService = Objects.requireNonNull(themeService, "themeService");
        this.themeMode = Settings.enumValue("thememode", ThemeMode.class, ThemeMode.DARK);
        this.softMode = Settings.bool("soft", false)
            .visibleWhen(() -> themeMode.value() != ThemeMode.CUSTOM);
        this.colorMode = Settings.enumValue("colormode", ColorMode.class, ColorMode.SOLO);
        this.clientColors = Settings.multiColor(
            "clientcolor",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        );
        this.fadeSpeed = Settings.floating("fadespeed", 1.0f, 0.1f, 5.0f)
            .visibleWhen(() -> colorMode.value() != ColorMode.SOLO);
        this.mainGuiColor = customColor("mainguicolor", 0xFF1A1A20);
        this.guiRectColor = customColor("guirectcolor", 0xFF1E1E24);
        this.guiRectColor2 = customColor("guirectcolor2", 0xFF22222A);
        this.rectColor = customColor("rectcolor", 0xFF1C1C22);
        this.rectDarkerColor = customColor("rectdarkercolor", 0xFF181820);
        this.textColor = customColor("textcolor", 0xFFD4D4D8);
        this.descriptionColor = customColor("descriptioncolor", 0xFF878894);
        this.settings = List.of(
            themeMode,
            softMode,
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
        this.themeListener = this::applyTheme;
    }

    private Setting<Integer> customColor(String id, int defaultArgb) {
        return Settings.color(id, defaultArgb)
            .visibleWhen(() -> themeMode.value() == ThemeMode.CUSTOM);
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public boolean isEnabledByDefault() {
        return true;
    }

    @Override
    public boolean showEnable() {
        return false;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings;
    }

    @Override
    public void onEnable() {
        applyTheme();
        for (int i = 0; i < settings.size(); i++) {
            settings.get(i).addChangeListener(themeListener);
        }
    }

    @Override
    public void onDisable() {
        for (int i = 0; i < settings.size(); i++) {
            settings.get(i).removeChangeListener(themeListener);
        }
    }

    @Override
    public void onTick() {
        if (themeMode.value() != ThemeMode.SYSTEM) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastSystemCheck < SYSTEM_CHECK_INTERVAL_MS) {
            return;
        }
        lastSystemCheck = now;
        boolean dark = SystemThemeDetector.isDarkMode();
        if (dark != lastSystemDark) {
            lastSystemDark = dark;
            applyTheme(false);
        }
    }

    private void applyTheme() {
        applyTheme(true);
    }

    private void applyTheme(boolean detectSystem) {
        ThemeMode mode = themeMode.value();
        if (mode == ThemeMode.SYSTEM && detectSystem) {
            lastSystemDark = SystemThemeDetector.isDarkMode();
        }

        boolean soft = softMode.value();
        ThemePalette palette = switch (mode) {
            case SYSTEM -> lastSystemDark
                ? (soft ? ThemePalettes.SOFT_DARK : ThemePalettes.DARK)
                : (soft ? ThemePalettes.SOFT_LIGHT : ThemePalettes.LIGHT);
            case DARK -> soft ? ThemePalettes.SOFT_DARK : ThemePalettes.DARK;
            case LIGHT -> soft ? ThemePalettes.SOFT_LIGHT : ThemePalettes.LIGHT;
            case CUSTOM -> ThemePalettes.custom(
                mainGuiColor.value(),
                guiRectColor.value(),
                guiRectColor2.value(),
                rectColor.value(),
                rectDarkerColor.value(),
                textColor.value(),
                descriptionColor.value()
            );
        };

        MultiColor colors = clientColors.value();
        int[] activeColors = switch (colorMode.value()) {
            case SOLO -> new int[]{colors.color1()};
            case DUO -> new int[]{colors.color1(), colors.color2()};
            case TRIPLE -> new int[]{colors.color1(), colors.color2(), colors.color3()};
            case QUARTET -> colors.toArray();
        };
        themeService.apply(palette, activeColors, fadeSpeed.value());
        float fade = fadeSpeed.value();
        if (!palette.name().equals(lastLoggedPalette)
            || activeColors.length != lastLoggedColorCount
            || Float.compare(fade, lastLoggedFade) != 0) {
            lastLoggedPalette = palette.name();
            lastLoggedColorCount = activeColors.length;
            lastLoggedFade = fade;
            LOGGER.info(
                "Kuruma theme applied: {} ({} color(s), fade {})",
                palette.name(),
                activeColors.length,
                fade
            );
        } else {
            LOGGER.debug(
                "Kuruma theme colors updated: {} ({} color(s))",
                palette.name(),
                activeColors.length
            );
        }
    }
}
