package dev.kuruma.features.client;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.Style9Colors;
import dev.kuruma.api.client.Style9HudColor;
import dev.kuruma.api.client.Style9Sound;
import dev.kuruma.api.client.Style9Sounds;
import dev.kuruma.api.client.PanelTheme;
import dev.kuruma.api.client.Themes;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.DynamicSelectSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.api.setting.StyleVariants;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.api.style.StyleService;
import java.util.List;

/**
 * The client's theme, as the reference's Theme: a dark, light or custom palette, optionally soft,
 * and an accent that uses a custom palette or an animated preset.
 *
 * <p>It is always on and puts itself into effect through {@link Themes}; every style and feature
 * that reads {@link ClientTheme} sees the user's choice.
 */
public final class ThemeFeature extends Feature implements ClientTheme {

    /**
     * Style 1's modes, then the six themes of the style 2 style (their names as there: its
     * "pink" is lavender and its "purple" pink). New modes go at the end, so configs keep working.
     */
    public enum Mode { OS, DARK, LIGHT, CUSTOM, WHITE, BLACK, TRANSPARENT_WHITE, TRANSPARENT_BLACK, PINK, PURPLE, NEON }

    public enum ColorCount {
        SOLO(1), DUO(2), TRIPLE(3), QUARTET(4), ASTOLFO(0), RAINBOW(0);

        private final int slots;

        ColorCount(int slots) {
            this.slots = slots;
        }
    }

    /** The style 4 style's panel themes: its own ("Стандарт"), silver ("Сильвер") and custom. */
    public enum PanelPreset { STANDARD, SILVER, CUSTOM }

    /** How the style 4 style draws its panels: shaded ("Обычный") or as liquid glass ("LiquidGlass"). */
    public enum PanelRender { NORMAL, LIQUID_GLASS }

    /** Style 4's silver theme: fill, border, then the colours of its light controls. */
    static final float[] SILVER_PANELS = PanelTheme.rgba(
        0xFFABADB0, 0xFF767673, 0xFF434445, 0xFF212121,
        0xFFACAEB0, 0xFFBCBDBB, 0x00FFFFFF, 0x00FFFFFF,
        0xFFABADB0, 0xFF767673, 0xFF434445, 0xFF212121);

    static final Palette DARK = new Palette(0xFF1A1A20, 0xFF1E1E24, 0xFF22222A, 0xFF1C1C22, 0xFF181820,
        0xFFD4D4D8, 0xFF878894, 0xFF3A3A42, 0xFF4ADE80, true);
    static final Palette LIGHT = new Palette(0xFFF5F5F7, 0xFFFFFFFF, 0xFFE8E8EA, 0xFFC7C7CC, 0xFFC7C7CC,
        0xFF1D1D1F, 0xFF86868B, 0xFFD1D1D6, 0xFF22C55E, false);
    static final Palette SOFT_DARK = new Palette(0xFF262624, 0xFF30302E, 0xFF1F1E1D, 0xFF41413E, 0xFF41413E,
        0xFF98968E, 0xFF98968E, 0xFF41413E, 0xFF4ADE80, true);
    static final Palette SOFT_LIGHT = new Palette(0xFFFAF9F5, 0xFFFFFFFF, 0xFFF0EEE6, 0xFFDAD9D4, 0xFFDAD9D4,
        0xFF30302F, 0xFF615F57, 0xFFDAD9D4, 0xFF22C55E, false);
    // Style 2 themes: the window and card colour is mainGui, the bar and control colour is
    // guiRect, each with the reference's alpha; the style reads those two and the text.
    static final Palette STYLE2_WHITE = style2(0xFFFFFFFF, 0xFFF7F8FA, 0xFF000000, false);
    static final Palette STYLE2_BLACK = style2(0xFF171717, 0xFF141414, 0xFFFFFFFF, true);
    static final Palette STYLE2_TRANSPARENT_WHITE = style2(0xFFFFFFFF, 0x80F7F8FA, 0xFF000000, false);
    static final Palette STYLE2_TRANSPARENT_BLACK = style2(0xFF171717, 0x80141414, 0xFFFFFFFF, true);
    // Style 2's menu swapped the colours of pink and purple against their names and preview
    // images; style 2 corrected it, and so do these.
    static final Palette STYLE2_PINK = style2(0x80FFD9E9, 0xFFFFCCE2, 0xFF000000, false);
    static final Palette STYLE2_PURPLE = style2(0x80C6BCFF, 0xFFB2A4FF, 0xFF000000, false);
    /** Style 2's neon theme. */
    static final Palette STYLE2_NEON = style2(0xFF0D0018, 0xFF2A0040, 0xFFD090FF, true);
    private static final int CUSTOM_OUTLINE = 0xFF3A3A42;
    private static final int CUSTOM_FRIEND = 0xFF4ADE80;

    private ClientBranding branding;
    private StyleService styles;
    private final DynamicSelectSetting clientName = settings().unpersisted().when(() -> branding != null)
        .dynamicSelect("clientname", ClientBranding.DEFAULT_ID, () -> branding == null ? List.of() : branding.options());
    private StartScreens startScreens;
    /** The main and pause menus: vanilla's or an installed start screen style (ADR-0170). */
    private final DynamicSelectSetting startScreen = settings().unpersisted().when(() -> startScreens != null)
        .dynamicSelect("startscreen", StartScreens.VANILLA, () -> startScreens == null ? List.of() : startScreens.options());
    /** The background of the chosen start screen style's menus, when the style offers a choice (ADR-0289). */
    private final DynamicSelectSetting startScreenBackground = settings().unpersisted()
        .when(() -> startScreens != null && !startScreens.backgroundOptions().isEmpty())
        .dynamicSelect("startscreenbackground", "default", () -> startScreens == null ? List.of() : startScreens.backgroundOptions());
    /**
     * The designs of the menu and of the HUD: the palette of one style on the layout in use. The options are
     * styles, so a build that offers only some styles offers only those designs (ADR-0378); with one left,
     * the surface's own, there is nothing to choose and the row is not shown.
     */
    private final EnumSetting<DesignPreset> guiDesign = settings()
        .when(() -> styles != null && styles.activeGuiSupportsDesign() && this.guiDesign.options().size() > 1)
        .enumValue("guidesign", DesignPreset.class, DesignPreset.NATIVE)
        .styleVariants(StyleVariants.GUI, DesignPreset::styleId);
    private final EnumSetting<DesignPreset> hudDesign = settings()
        .when(() -> styles != null && styles.activeHudSupportsDesign() && this.hudDesign.options().size() > 1)
        .enumValue("huddesign", DesignPreset.class, DesignPreset.NATIVE)
        .styleVariants(StyleVariants.HUD, DesignPreset::styleId);
    /** Style 5's HUD style and shape, for HUD panels drawn in the style 5 design. */
    private final GroupSetting style5Hud = settings().when(this::style5HudDesign).group("style5hud");
    private final EnumSetting<Style5HudVariant> style5HudVariant = settings().in(style5Hud)
        .enumValue("style5hudstyle", Style5HudVariant.class, Style5HudVariant.CARD);
    private final EnumSetting<Style5HudShape> style5HudShape = settings().in(style5Hud)
        .enumValue("style5hudshape", Style5HudShape.class, Style5HudShape.ROUNDED);
    /**
     * Style 5's UI module outside the HUD panels (ADR-0445): the interface scale and the GUI transparency
     * of the click menu, and the custom scoreboard and player list. Shown while a style 5 surface is on.
     */
    private final GroupSetting style5Ui = settings().when(() -> style5HudDesign() || style5GuiDesign()).group("style5ui");
    private final FloatSetting style5Scale = settings().in(style5Ui)
        .floating("style5scale", Style5Ui.SCALE_DEFAULT, Style5Ui.SCALE_MIN, Style5Ui.SCALE_MAX, 2);
    private final IntSetting style5Transparency = settings().in(style5Ui).when(this::style5GuiDesign)
        .integer("style5transparency", Style5Ui.TRANSPARENCY_MAX, Style5Ui.TRANSPARENCY_MIN, Style5Ui.TRANSPARENCY_MAX);
    private final BooleanSetting style5CustomScoreboard = settings().in(style5Ui).when(this::style5HudDesign)
        .bool("style5customscoreboard", false);
    private final FloatSetting style5ScoreboardRadius = settings().in(style5Ui)
        .when(() -> style5HudDesign() && style5CustomScoreboard.get())
        .steppedFloat("style5scoreboardradius", Style5Ui.RADIUS_DEFAULT, 0, Style5Ui.RADIUS_MAX, 0.5f);
    private final ColorSetting style5ScoreboardBackground = settings().in(style5Ui)
        .when(() -> style5HudDesign() && style5CustomScoreboard.get())
        .color("style5scoreboardbackground", Style5Ui.SCOREBOARD_BACKGROUND);
    private final BooleanSetting style5CustomTab = settings().in(style5Ui).when(this::style5HudDesign)
        .bool("style5customtab", false);
    private final ColorSetting style5TabColor = settings().in(style5Ui)
        .when(() -> style5HudDesign() && style5CustomTab.get())
        .color("style5tabcolor", Style5Ui.TAB_COLOR);
    private final Style5Ui.Smoother style5Smoother = new Style5Ui.Smoother();
    private final GroupSetting style7Colors = settings().when(this::style7Design).group("style7colors");
    private final EnumSetting<Style7Preset> style7Preset = settings().in(style7Colors)
        .enumValue("style7preset", Style7Preset.class, Style7Preset.CLASSIC);
    private final ColorSetting style7CustomColor = settings().in(style7Colors)
        .when(() -> style7Preset.value() == Style7Preset.CUSTOM).color("style7customcolor", 0xFFFFFFFF);
    private final BooleanSetting style7Glow = settings().in(style7Colors).bool("style7glow", false);
    private final IntSetting style7GlowStrength = settings().in(style7Colors).when(style7Glow::get)
        .integer("style7glowlevel", 1, 1, 3);
    /**
     * The colours of the ninth style's menu and HUD text (ADR-0395) and the sounds of its menu (ADR-0396). They are
     * shown while a surface of that style is chosen; the defaults are the colours the style has always had.
     */
    private final GroupSetting style9Colors = settings().when(this::style9Design).group("style9colors");
    private final ColorSetting style9Header = settings().in(style9Colors).color("style9header", Style9Colors.DEFAULT.header());
    private final ColorSetting style9Body = settings().in(style9Colors).color("style9body", Style9Colors.DEFAULT.body());
    private final ColorSetting style9Button = settings().in(style9Colors).color("style9button", Style9Colors.DEFAULT.button());
    private final ColorSetting style9Enabled = settings().in(style9Colors).color("style9enabled", Style9Colors.DEFAULT.enabled());
    private final ColorSetting style9Gradient = settings().in(style9Colors).color("style9gradient", Style9Colors.DEFAULT.gradient());
    private final EnumSetting<Style9HudColor.Mode> style9ColorMode = settings().in(style9Colors)
        .enumValue("style9colormode", Style9HudColor.Mode.class, Style9HudColor.DEFAULT.mode());
    private final ColorSetting style9HudText = settings().in(style9Colors)
        .when(() -> this.style9ColorMode.value() != Style9HudColor.Mode.RAW)
        .color("style9hudtext", Style9Colors.DEFAULT.hudText());
    private final ColorSetting style9SecondColor = settings().in(style9Colors)
        .when(() -> this.style9ColorMode.value() == Style9HudColor.Mode.BREATHE)
        .color("style9secondcolor", Style9HudColor.DEFAULT.second());
    private final IntSetting style9FadeOffset = settings().in(style9Colors)
        .when(() -> this.style9ColorMode.value() != Style9HudColor.Mode.NONE)
        .integer("style9fadeoffset", Style9HudColor.DEFAULT.steps(), 1, 30);
    private final IntSetting style9FadeSpeed = settings().in(style9Colors)
        .when(() -> this.style9ColorMode.value() == Style9HudColor.Mode.RAW)
        .integer("style9fadespeed", Style9HudColor.DEFAULT.speed(), 20, 100);
    private final IntSetting style9ColorAmount = settings().in(style9Colors)
        .when(() -> this.style9ColorMode.value() == Style9HudColor.Mode.RAW)
        .integer("style9coloramount", Style9HudColor.DEFAULT.amount(), 2, Style9HudColor.MAX_COLORS);
    private final BooleanSetting style9MixColors = settings().in(style9Colors)
        .when(() -> this.style9ColorMode.value() == Style9HudColor.Mode.RAW)
        .bool("style9mixcolors", Style9HudColor.DEFAULT.mix());
    private final ColorSetting[] style9RawColors = new ColorSetting[Style9HudColor.MAX_COLORS];
    private Style9HudColor style9HudColorNow = Style9HudColor.DEFAULT;

    {
        for (int i = 0; i < Style9HudColor.MAX_COLORS; i++) {
            int shown = i + 1;
            style9RawColors[i] = settings().in(style9Colors)
                .when(() -> this.style9ColorMode.value() == Style9HudColor.Mode.RAW && shown <= this.style9ColorAmount.get())
                .color("style9color" + shown, Style9HudColor.DEFAULT.colorAt(i));
        }
    }
    private final GroupSetting style9SoundGroup = settings().when(this::style9Gui).group("style9sounds");
    private final EnumSetting<Style9Sound> style9Hover = settings().in(style9SoundGroup)
        .enumValue("style9hover", Style9Sound.class, Style9Sound.NONE);
    private final FloatSetting style9HoverVolume = settings().in(style9SoundGroup).when(() -> style9Hover.value() != Style9Sound.NONE)
        .steppedFloat("style9hovervolume", 0.5f, 0f, 1f, 0.05f);
    private final EnumSetting<Style9Sound> style9Click = settings().in(style9SoundGroup)
        .enumValue("style9click", Style9Sound.class, Style9Sound.NONE);
    private final FloatSetting style9ClickVolume = settings().in(style9SoundGroup).when(() -> style9Click.value() != Style9Sound.NONE)
        .steppedFloat("style9clickvolume", 0.5f, 0f, 1f, 0.05f);
    private final EnumSetting<Style9Sound> style9RightClick = settings().in(style9SoundGroup)
        .enumValue("style9rightclick", Style9Sound.class, Style9Sound.NONE);
    private final FloatSetting style9RightClickVolume = settings().in(style9SoundGroup).when(() -> style9RightClick.value() != Style9Sound.NONE)
        .steppedFloat("style9rightclickvolume", 0.5f, 0f, 1f, 0.05f);
    private Style9Colors style9ColorsNow = Style9Colors.DEFAULT;
    private Style9Sounds style9SoundsNow = Style9Sounds.OFF;

    /**
     * The style 7 menu left hanging in the world when it closes (ADR-0399): off at first, as in its reference; shown
     * while the style 7 click menu is the active one.
     */
    private final GroupSetting style7World = settings().when(this::style7Menu).group("style7world");
    private final BooleanSetting style7WorldMenu = settings().in(style7World).bool("style7menu3d", false);
    private final FloatSetting style7WorldHold = settings().in(style7World).when(style7WorldMenu::get)
        .floating("style7menu3dhold", 2.5f, 0.5f, 5.0f);
    private final FloatSetting style7WorldFade = settings().in(style7World).when(style7WorldMenu::get)
        .floating("style7menu3dfade", 1.0f, 0.25f, 3.0f);
    private final FloatSetting style7WorldDistance = settings().in(style7World).when(style7WorldMenu::get)
        .floating("style7menu3ddistance", 2.0f, 1.0f, 4.0f);
    /**
     * The eighth style's corner rounding and glass tints (its ClickGUI module, ADR-0217): shown while
     * a surface of that style is on screen, the style 3 menu or the style 8 HUD layouts.
     */
    private final GroupSetting style8Surfaces = settings().when(this::style8Surfaces).group("style8surfaces");
    private final IntSetting cornerRounding = settings().in(style8Surfaces)
        .integer("cornerrounding", CORNER_LEVEL_DEFAULT, 0, 10);
    private final BooleanSetting tintWatermark = settings().in(style8Surfaces).bool("tintwatermark", true);
    private final BooleanSetting tintHotbar = settings().in(style8Surfaces).bool("tinthotbar", true);
    private final BooleanSetting tintPotions = settings().in(style8Surfaces).bool("tintpotions", true);
    private final BooleanSetting tintKeybinds = settings().in(style8Surfaces).bool("tintkeybinds", true);
    private final GroupSetting appearance = settings().group("appearance");
    private final EnumSetting<Mode> mode = settings().in(appearance).enumValue("thememode", Mode.class, Mode.DARK);
    private final BooleanSetting soft = settings().in(appearance).when(() -> mode.value().ordinal() <= Mode.LIGHT.ordinal())
        .bool("soft", false);
    private final EnumSetting<MenuBlur> menuBlur = settings().in(appearance)
        .enumValue("menublur", MenuBlur.class, MenuBlur.STYLE);
    private final EnumSetting<MenuClose> menuClose = settings().in(appearance)
        .when(() -> styles != null && "style3".equals(styles.activeGuiTheme()))
        .enumValue("style3menuclose", MenuClose.class, MenuClose.ZOOM_OUT);
    private final BooleanSetting inventoryBlur = settings().in(appearance).bool("inventoryblur", false);
    private final EnumSetting<UnitScale> unitScale = settings().in(appearance)
        .enumValue("unitscale", UnitScale.class, UnitScale.STYLE);
    private final GroupSetting clientColors = settings().group("clientcolors");
    private final EnumSetting<ColorCount> colorMode =
        settings().in(clientColors).enumValue("colormode", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting colors = settings().in(clientColors).when(() -> colorMode.value().slots > 0)
        .multiColor("clientcolor", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final FloatSetting fadeSpeed = settings().in(clientColors).when(() -> colorMode.value().slots > 1)
        .floating("fadespeed", 1.0f, 0.1f, 5.0f);
    private final GroupSetting custom = settings().when(() -> mode.value() == Mode.CUSTOM).group("customtheme");
    private final ColorSetting mainGui = settings().in(custom).color("mainguicolor", DARK.mainGui());
    private final ColorSetting guiRect = settings().in(custom).color("guirectcolor", DARK.guiRect());
    private final ColorSetting guiRect2 = settings().in(custom).color("guirectcolor2", DARK.guiRect2());
    private final ColorSetting rect = settings().in(custom).color("rectcolor", DARK.rect());
    private final ColorSetting rectDarker = settings().in(custom).color("rectdarkercolor", DARK.rectDarker());
    private final ColorSetting text = settings().in(custom).color("textcolor", DARK.text());
    private final ColorSetting description = settings().in(custom).color("descriptioncolor", DARK.description());

    private final GroupSetting panels = settings().group("style4panels");
    private final EnumSetting<PanelRender> panelRender =
        settings().in(panels).enumValue("panelrender", PanelRender.class, PanelRender.NORMAL);
    /** Shaded panels only: the reference hides the colours, gradient and grain in LiquidGlass. */
    private final Settings shaded = settings().in(panels).when(() -> panelRender.value() == PanelRender.NORMAL);
    private final EnumSetting<PanelPreset> panelPreset =
        shaded.enumValue("panelpreset", PanelPreset.class, PanelPreset.STANDARD);
    private final FloatSetting panelScaleX = shaded.floating("panelscalex", 0.7f, -10.0f, 10.0f);
    private final FloatSetting panelScaleY = shaded.floating("panelscaley", -0.4f, -10.0f, 10.0f);
    private final FloatSetting panelRadius = shaded.floating("panelradius", 1.9f, 0.0f, 10.0f);
    private final FloatSetting panelCenterX = shaded.floating("panelcenterx", 1.0f, 0.0f, 1.0f);
    private final FloatSetting panelCenterY = shaded.floating("panelcentery", 0.0f, -10.0f, 10.0f);
    private final FloatSetting panelNoise = shaded.floating("panelnoise", 1.0f, 0.0f, 10.0f);
    private final BooleanSetting panelTextShadow = settings().in(panels).bool("paneltextshadow", true);
    /** Glass only. */
    private final Settings glass = settings().in(panels).when(() -> panelRender.value() == PanelRender.LIQUID_GLASS);
    private final FloatSetting panelFresnel = glass.floating("panelfresnel", PanelTheme.FRESNEL, 1.0f, 100.0f);
    private final FloatSetting panelBrightness = glass.floating("panelbrightness", PanelTheme.BRIGHTNESS, 0.1f, 3.0f);
    private final GroupSetting panelCustom = settings()
        .when(() -> panelRender.value() == PanelRender.NORMAL && panelPreset.value() == PanelPreset.CUSTOM)
        .group("style4panelcustom");
    private final ColorSetting[] panelColors = {
        settings().in(panelCustom).color("panelfill1", 0xFF2B2E32),
        settings().in(panelCustom).color("panelfill2", 0xFF191A1D),
        settings().in(panelCustom).color("panelfill3", 0xFF0F0F11),
        settings().in(panelCustom).color("panelfill4", 0xFF040404),
        settings().in(panelCustom).color("panelborder1", 0xFF484C53),
        settings().in(panelCustom).color("panelborder2", 0xFF262626),
        settings().in(panelCustom).color("panelborder3", 0x00101010),
        settings().in(panelCustom).color("panelborder4", 0x00000000),
    };

    private final PanelBlend panelBlend = new PanelBlend();
    private final float[] panelTarget = new float[PanelTheme.SLOTS * 4];
    private PanelTheme panelTheme = PanelTheme.STANDARD;
    private long panelMillis = Long.MIN_VALUE;

    private final OsDarkMode os = new OsDarkMode();
    private Palette customPalette;

    public ThemeFeature() {
        super("theme", FeatureCategory.CLIENT);
        shaded.action("panelresetposition", () -> {
            panelScaleX.reset();
            panelScaleY.reset();
            panelRadius.reset();
            panelCenterX.reset();
            panelCenterY.reset();
            panelNoise.reset();
        });
        Settings customPanels = settings().in(panelCustom).when(panelCustom::isVisible);
        customPanels.action("panelresetfill", () -> resetPanelColors(PanelTheme.FILL, PanelTheme.BORDER));
        customPanels.action("panelresetborder", () -> resetPanelColors(PanelTheme.BORDER, panelColors.length));
        glass.action("panelresetglass", () -> {
            panelFresnel.reset();
            // The style 4 reset uses 0.7, while the initial brightness is 0.8.
            panelBrightness.set(0.7f);
        });
    }

    private void resetPanelColors(int from, int to) {
        for (int i = from; i < to; i++) {
            panelColors[i].reset();
        }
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
    public void onInstalled(ServiceRegistry services) {
        branding = services.require(ClientBranding.class);
        styles = services.require(StyleService.class);
        clientName.set(branding.selectedId());
        clientName.addListener(branding::select);
        startScreens = services.get(StartScreens.class).orElse(null);
        if (startScreens != null) {
            startScreen.set(startScreens.selectedId());
            startScreen.addListener(startScreens::select);
            startScreens.addListener(startScreen::set);
            showBackground();
            startScreenBackground.addListener(id -> {
                if (!id.isEmpty() && !id.equals(startScreens.backgroundId())) {
                    startScreens.selectBackground(id);
                }
            });
            startScreens.addBackgroundListener(this::showBackground);
        }
    }

    /** Shows the chosen style's background in the setting, when the style offers any. */
    private void showBackground() {
        String id = startScreens.backgroundId();
        if (!id.isEmpty()) {
            startScreenBackground.set(id);
        }
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        os.refresh(System.currentTimeMillis());
        services.require(Themes.class).use(this);
    }

    @Override
    public DesignPreset guiDesign() {
        return guiDesign.value();
    }

    @Override
    public DesignPreset hudDesign() {
        return hudDesign.value();
    }

    @Override
    public Style5HudVariant style5HudVariant() {
        return style5HudVariant.value();
    }

    @Override
    public Style5HudShape style5HudShape() {
        return style5HudShape.value();
    }

    @Override
    public float style5MenuScale() {
        return style5GuiDesign() ? style5Smoother.follow(style5Scale.get(), System.nanoTime()) : 1;
    }

    @Override
    public float style5HudScale() {
        return style5HudDesign() ? style5Smoother.follow(style5Scale.get(), System.nanoTime()) : 1;
    }

    @Override
    public float style5MenuOpacity() {
        return style5GuiDesign() ? Style5Ui.opacity(style5Transparency.get()) : 1;
    }

    @Override
    public boolean style5CustomScoreboard() {
        return style5HudDesign() && style5CustomScoreboard.get();
    }

    @Override
    public float style5ScoreboardRadius() {
        return style5ScoreboardRadius.get();
    }

    @Override
    public int style5ScoreboardBackground() {
        return style5ScoreboardBackground.get();
    }

    @Override
    public boolean style5CustomTab() {
        return style5HudDesign() && style5CustomTab.get();
    }

    @Override
    public int style5TabColor() {
        return style5TabColor.get();
    }

    @Override
    public int style7Color() {
        Style7Preset preset = style7Preset.value();
        return preset == Style7Preset.CUSTOM ? style7CustomColor.get() | 0xFF000000 : preset.color();
    }

    @Override
    public int style7GlowLevel() {
        return style7Glow.get() ? style7GlowStrength.get() : 0;
    }

    @Override
    public Style9Colors style9Colors() {
        Style9Colors now = style9ColorsNow;
        if (now.header() != style9Header.get() || now.body() != style9Body.get() || now.button() != style9Button.get()
            || now.enabled() != style9Enabled.get() || now.gradient() != style9Gradient.get()
            || now.hudText() != style9HudText.get()) {
            now = new Style9Colors(style9Header.get(), style9Body.get(), style9Button.get(), style9Enabled.get(),
                style9Gradient.get(), style9HudText.get());
            style9ColorsNow = now;
        }
        return now;
    }

    @Override
    public Style9HudColor style9HudColor() {
        Style9HudColor now = style9HudColorNow;
        int amount = style9ColorAmount.get();
        boolean same = now.mode() == style9ColorMode.value() && now.second() == style9SecondColor.get()
            && now.steps() == style9FadeOffset.get() && now.speed() == style9FadeSpeed.get() && now.amount() == amount
            && now.mix() == style9MixColors.get();
        for (int i = 0; same && i < Style9HudColor.MAX_COLORS; i++) {
            same = now.colorAt(i) == style9RawColors[i].get();
        }
        if (!same) {
            int[] colors = new int[Style9HudColor.MAX_COLORS];
            for (int i = 0; i < colors.length; i++) {
                colors[i] = style9RawColors[i].get();
            }
            now = new Style9HudColor(style9ColorMode.value(), style9SecondColor.get(), style9FadeOffset.get(),
                style9FadeSpeed.get(), amount, style9MixColors.get(), colors);
            style9HudColorNow = now;
        }
        return now;
    }

    @Override
    public Style9Sounds style9Sounds() {
        Style9Sounds now = style9SoundsNow;
        if (now.hover() != style9Hover.value() || now.hoverVolume() != style9HoverVolume.get()
            || now.leftClick() != style9Click.value() || now.leftClickVolume() != style9ClickVolume.get()
            || now.rightClick() != style9RightClick.value() || now.rightClickVolume() != style9RightClickVolume.get()) {
            now = new Style9Sounds(style9Hover.value(), style9HoverVolume.get(), style9Click.value(),
                style9ClickVolume.get(), style9RightClick.value(), style9RightClickVolume.get());
            style9SoundsNow = now;
        }
        return now;
    }

    /** Whether a surface of the ninth style is chosen: its menu or HUD layout, or its design on another layout. */
    private boolean style9Design() {
        return style9Gui() || usesStyle9(hudDesign.value(), styles == null ? null : styles.activeHudTheme());
    }

    private boolean style9Gui() {
        return usesStyle9(guiDesign.value(), styles == null ? null : styles.activeGuiTheme());
    }

    private static boolean usesStyle9(DesignPreset design, String layout) {
        return design == DesignPreset.STYLE9 || design == DesignPreset.NATIVE && "style9".equals(layout);
    }

    private boolean style7Menu() {
        return styles != null && "style7".equals(styles.activeGuiTheme());
    }

    private boolean style7Design() {
        return usesStyle7(guiDesign.value(), styles == null ? null : styles.activeGuiTheme())
            || usesStyle7(hudDesign.value(), styles == null ? null : styles.activeHudTheme());
    }

    private static boolean usesStyle7(DesignPreset design, String layout) {
        return design == DesignPreset.STYLE7 || design == DesignPreset.NATIVE && "style7".equals(layout);
    }

    /** Whether a surface of the eighth style is in use: the style 3 menu or a style 8 HUD layout. */
    private boolean style8Surfaces() {
        if (styles == null) {
            return false;
        }
        String hud = styles.activeHudTheme();
        return "style3".equals(styles.activeGuiTheme()) || "style8".equals(hud) || "style8_classic".equals(hud);
    }

    @Override
    public int cornerLevel() {
        return cornerRounding.get();
    }

    @Override
    public boolean tintsPanel(TintedPanel panel) {
        return switch (panel) {
            case WATERMARK -> tintWatermark.get();
            case HOTBAR -> tintHotbar.get();
            case POTIONS -> tintPotions.get();
            case KEYBINDS -> tintKeybinds.get();
        };
    }

    /** Whether the active HUD draws in the style 5 design: chosen, or the style 5 layout's own. */
    private boolean style5HudDesign() {
        DesignPreset design = hudDesign.value();
        return design == DesignPreset.STYLE5
            || design == DesignPreset.NATIVE && styles != null && "style5".equals(styles.activeHudTheme());
    }

    /** Whether the click menu draws in the style 5 design: chosen, or the style 5 layouts' own. */
    private boolean style5GuiDesign() {
        DesignPreset design = guiDesign.value();
        return design == DesignPreset.STYLE5
            || design == DesignPreset.NATIVE && styles != null
            && ("style5".equals(styles.activeGuiTheme()) || "style5_panel".equals(styles.activeGuiTheme()));
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (mode.value() == Mode.OS) {
            os.refresh(System.currentTimeMillis());
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Themes.class).release(this);
    }

    @Override
    public int accent(int offset) {
        return accentAt(System.currentTimeMillis(), offset);
    }

    int accentAt(long millis, int offset) {
        ColorCount selected = colorMode.value();
        return switch (selected) {
            case SOLO, DUO, TRIPLE, QUARTET -> ThemeColors.fade(colors.value(), selected.slots, fadeSpeed.get(), millis, offset);
            case ASTOLFO -> ThemeColors.astolfo(millis, offset);
            case RAINBOW -> ThemeColors.rainbow(millis, offset);
        };
    }

    @Override
    public Palette palette() {
        boolean soft = this.soft.get();
        return switch (mode.value()) {
            case DARK -> soft ? SOFT_DARK : DARK;
            case LIGHT -> soft ? SOFT_LIGHT : LIGHT;
            case OS -> os.dark() ? (soft ? SOFT_DARK : DARK) : (soft ? SOFT_LIGHT : LIGHT);
            case CUSTOM -> custom();
            case WHITE -> STYLE2_WHITE;
            case BLACK -> STYLE2_BLACK;
            case TRANSPARENT_WHITE -> STYLE2_TRANSPARENT_WHITE;
            case TRANSPARENT_BLACK -> STYLE2_TRANSPARENT_BLACK;
            case PINK -> STYLE2_PINK;
            case PURPLE -> STYLE2_PURPLE;
            case NEON -> STYLE2_NEON;
        };
    }

    @Override
    public MenuBlur menuBlur() {
        return menuBlur.value();
    }

    @Override
    public MenuClose menuClose() {
        return menuClose.value();
    }

    @Override
    public MenuGhost menuGhost() {
        return style7WorldMenu.get()
            ? new MenuGhost(style7WorldHold.get(), style7WorldFade.get(), style7WorldDistance.get()) : null;
    }

    @Override
    public boolean inventoryBlur() {
        return inventoryBlur.get();
    }

    @Override
    public UnitScale unitScale() {
        return unitScale.value();
    }

    /**
     * The panel look now. The colours of the picked theme are blended in as {@link PanelBlend}
     * describes; the gradient's placement, the grain and the text shadow apply at once.
     */
    @Override
    public synchronized PanelTheme panel() {
        long now = System.currentTimeMillis();
        PanelTheme cached = panelTheme;
        if (now == panelMillis && cached.centerX() == panelCenterX.get() && cached.centerY() == panelCenterY.get()
            && cached.scaleX() == panelScaleX.get() && cached.scaleY() == panelScaleY.get()
            && cached.radius() == panelRadius.get() && cached.noise() == panelNoise.get()
            && cached.textShadow() == panelTextShadow.get()
            && cached.liquidGlass() == (panelRender.value() == PanelRender.LIQUID_GLASS)
            && cached.fresnel() == panelFresnel.get() && cached.brightness() == panelBrightness.get()) {
            return cached;
        }
        panelMillis = now;
        PanelPreset preset = panelPreset.value();
        switch (preset) {
            case STANDARD -> System.arraycopy(PanelTheme.STANDARD.colors(), 0, panelTarget, 0, panelTarget.length);
            case SILVER -> System.arraycopy(SILVER_PANELS, 0, panelTarget, 0, panelTarget.length);
            case CUSTOM -> {
                for (int i = 0; i < panelColors.length; i++) {
                    put(panelTarget, i, panelColors[i].get());
                }
                // The light controls take the custom fill, as in the reference.
                for (int i = 0; i < 4; i++) {
                    put(panelTarget, PanelTheme.KNOB + i, panelColors[i].get());
                }
            }
        }
        float[] colors = panelBlend.step(now, preset, panelTarget);
        PanelTheme next = new PanelTheme(colors, panelCenterX.get(), panelCenterY.get(), panelScaleX.get(),
            panelScaleY.get(), panelRadius.get(), panelNoise.get(), panelTextShadow.get(),
            panelRender.value() == PanelRender.LIQUID_GLASS, panelFresnel.get(), panelBrightness.get());
        panelTheme = next.equals(cached) ? cached : next;
        return panelTheme;
    }

    private static void put(float[] colors, int slot, int argb) {
        colors[slot * 4] = (argb >>> 16 & 0xFF) / 255.0f;
        colors[slot * 4 + 1] = (argb >>> 8 & 0xFF) / 255.0f;
        colors[slot * 4 + 2] = (argb & 0xFF) / 255.0f;
        colors[slot * 4 + 3] = (argb >>> 24) / 255.0f;
    }

    /** A style 2 palette: the other roles take the bar colour, made opaque. */
    private static Palette style2(int window, int bar, int text, boolean dark) {
        int opaqueBar = bar | 0xFF000000;
        int description = text & 0xFFFFFF | 0x80000000;
        int outline = dark ? 0x50FFFFFF : 0x50000000;
        return new Palette(window, bar, opaqueBar, opaqueBar, opaqueBar, text, description, outline,
            dark ? 0xFF4ADE80 : 0xFF22C55E, dark);
    }

    @Override
    public java.util.List<Choice> choices() {
        java.util.List<Choice> choices = new java.util.ArrayList<>();
        for (Mode choice : Mode.values()) {
            if (choice != Mode.OS && choice != Mode.CUSTOM) {
                String key = "setting.theme.thememode.option." + choice.name().toLowerCase(java.util.Locale.ROOT);
                choices.add(new Choice(choice.name().toLowerCase(java.util.Locale.ROOT), key, paletteOf(choice)));
            }
        }
        return choices;
    }

    private Palette paletteOf(Mode choice) {
        Mode current = mode.value();
        if (choice == current) {
            return palette();
        }
        return switch (choice) {
            case DARK -> DARK;
            case LIGHT -> LIGHT;
            case WHITE -> STYLE2_WHITE;
            case BLACK -> STYLE2_BLACK;
            case TRANSPARENT_WHITE -> STYLE2_TRANSPARENT_WHITE;
            case TRANSPARENT_BLACK -> STYLE2_TRANSPARENT_BLACK;
            case PINK -> STYLE2_PINK;
            case PURPLE -> STYLE2_PURPLE;
            case NEON -> STYLE2_NEON;
            default -> palette();
        };
    }

    @Override
    public String chosen() {
        return mode.value().name().toLowerCase(java.util.Locale.ROOT);
    }

    @Override
    public void choose(String id) {
        for (Mode choice : Mode.values()) {
            if (choice.name().equalsIgnoreCase(id)) {
                mode.set(choice);
            }
        }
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
