package dev.kuruma.features.client;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.Themes;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;

/**
 * The client's theme, as the reference's Theme: a dark, light or custom palette, optionally soft,
 * and up to four client colours that the accent cycles through.
 *
 * <p>It is always on and puts itself into effect through {@link Themes}; every style and feature
 * that reads {@link ClientTheme} sees the user's choice.
 */
public final class ThemeFeature extends Feature implements ClientTheme {

    public enum Mode { SYSTEM, DARK, LIGHT, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    static final Palette DARK = new Palette(0xFF1A1A20, 0xFF1E1E24, 0xFF22222A, 0xFF1C1C22, 0xFF181820,
        0xFFD4D4D8, 0xFF878894, 0xFF3A3A42, 0xFF4ADE80, true);
    static final Palette LIGHT = new Palette(0xFFF5F5F7, 0xFFFFFFFF, 0xFFE8E8EA, 0xFFC7C7CC, 0xFFC7C7CC,
        0xFF1D1D1F, 0xFF86868B, 0xFFD1D1D6, 0xFF22C55E, false);
    static final Palette SOFT_DARK = new Palette(0xFF262624, 0xFF30302E, 0xFF1F1E1D, 0xFF41413E, 0xFF41413E,
        0xFF98968E, 0xFF98968E, 0xFF41413E, 0xFF4ADE80, true);
    static final Palette SOFT_LIGHT = new Palette(0xFFFAF9F5, 0xFFFFFFFF, 0xFFF0EEE6, 0xFFDAD9D4, 0xFFDAD9D4,
        0xFF30302F, 0xFF615F57, 0xFFDAD9D4, 0xFF22C55E, false);
    private static final int CUSTOM_OUTLINE = 0xFF3A3A42;
    private static final int CUSTOM_FRIEND = 0xFF4ADE80;

    private final GroupSetting appearance = settings().group("appearance");
    private final EnumSetting<Mode> mode = settings().in(appearance).enumValue("thememode", Mode.class, Mode.DARK);
    private final BooleanSetting soft = settings().in(appearance).when(() -> mode.value() != Mode.CUSTOM)
        .bool("soft", false);
    private final GroupSetting clientColors = settings().group("clientcolors");
    private final EnumSetting<ColorCount> colorCount =
        settings().in(clientColors).enumValue("colormode", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting colors = settings().in(clientColors)
        .multiColor("clientcolor", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final FloatSetting fadeSpeed = settings().in(clientColors).when(() -> colorCount.value() != ColorCount.SOLO)
        .floating("fadespeed", 1.0f, 0.1f, 5.0f);
    private final GroupSetting custom = settings().when(() -> mode.value() == Mode.CUSTOM).group("customtheme");
    private final ColorSetting mainGui = settings().in(custom).color("mainguicolor", DARK.mainGui());
    private final ColorSetting guiRect = settings().in(custom).color("guirectcolor", DARK.guiRect());
    private final ColorSetting guiRect2 = settings().in(custom).color("guirectcolor2", DARK.guiRect2());
    private final ColorSetting rect = settings().in(custom).color("rectcolor", DARK.rect());
    private final ColorSetting rectDarker = settings().in(custom).color("rectdarkercolor", DARK.rectDarker());
    private final ColorSetting text = settings().in(custom).color("textcolor", DARK.text());
    private final ColorSetting description = settings().in(custom).color("descriptioncolor", DARK.description());

    private final SystemDarkMode system = new SystemDarkMode();
    private final int[] cycle = new int[MultiColor.SLOTS];
    private Palette customPalette;

    public ThemeFeature() {
        super("theme", FeatureCategory.CLIENT);
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        system.refresh(System.currentTimeMillis());
        services.require(Themes.class).use(this);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (mode.value() == Mode.SYSTEM) {
            system.refresh(System.currentTimeMillis());
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Themes.class).release(this);
    }

    @Override
    public int accent(int offset) {
        MultiColor value = colors.value();
        for (int i = 0; i < cycle.length; i++) {
            cycle[i] = value.get(i);
        }
        return ThemeColors.fade(cycle, colorCount.value().ordinal() + 1, fadeSpeed.get(),
            System.currentTimeMillis(), offset);
    }

    @Override
    public Palette palette() {
        boolean soft = this.soft.get();
        return switch (mode.value()) {
            case DARK -> soft ? SOFT_DARK : DARK;
            case LIGHT -> soft ? SOFT_LIGHT : LIGHT;
            case SYSTEM -> system.dark() ? (soft ? SOFT_DARK : DARK) : (soft ? SOFT_LIGHT : LIGHT);
            case CUSTOM -> custom();
        };
    }

    /** The custom palette, rebuilt only when one of its colours changed. */
    private Palette custom() {
        Palette cached = customPalette;
        if (cached == null || cached.mainGui() != mainGui.get() || cached.guiRect() != guiRect.get()
            || cached.guiRect2() != guiRect2.get() || cached.rect() != rect.get()
            || cached.rectDarker() != rectDarker.get() || cached.text() != text.get()
            || cached.description() != description.get()) {
            customPalette = new Palette(mainGui.get(), guiRect.get(), guiRect2.get(), rect.get(), rectDarker.get(),
                text.get(), description.get(), CUSTOM_OUTLINE, CUSTOM_FRIEND, ThemeColors.dark(mainGui.get()));
        }
        return customPalette;
    }
}
