package dev.kuruma.features.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.TabView;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;

/**
 * The reference's TabList: friends stand out in the player list on a background of the friend
 * colour - the theme's (with the reference's two-thirds opacity) or one of the player's choosing.
 * The reference's "Sync" was a fixed green; here it follows the theme's friend colour. Badges for
 * the client's own users wait for the roles decision (B-HUD-1).
 *
 * <p>The sixth style's variant (ADR-0100) marks the player's own row in the client colour and
 * friends' in theirs, lists them first, and chooses heads, latency numbers and decorations.
 */
public final class TabListFeature extends Feature {

    public enum ColorMode { SYNC, CUSTOM }

    public enum Variant { STANDARD, STYLE4, STYLE6 }

    /** The sixth style's row backgrounds keep this opacity. */
    static final int STYLE6_OPACITY = 0x48000000;

    private static final int OPACITY = 0xAA000000;

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STANDARD);
    private final GroupSetting friendsGroup = settings().when(() -> variant.value() == Variant.STANDARD).group("friends");
    private final EnumSetting<ColorMode> colorMode = settings().in(friendsGroup)
        .enumValue("friendcolormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting friendColor = settings().in(friendsGroup).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("friendcolor", 0xAA2ECC71);
    private final BooleanSetting highlight = settings().when(this::style4).bool("style4highlight", true);
    private final BooleanSetting animation = settings().when(this::style4).bool("style4animation", true);
    private final FloatSetting animationSpeed = settings().when(() -> style4() && animation.get())
        .floating("style4animationspeed", 2.2f, 1, 10, 1);
    private final BooleanSetting hideDecoration = settings().when(this::style4).bool("hidedecoration", false);
    private final BooleanSetting numericPing = settings().when(this::style4).bool("numericping", false);
    private final BooleanSetting customColumns = settings().when(this::style4).bool("customcolumns", false);
    private final IntSetting columns = settings().when(() -> style4() && customColumns.get()).integer("columns", 4, 1, 10);
    // The sixth style's player list, with its defaults.
    private final GroupSetting style6Group = settings().when(() -> variant.value() == Variant.STYLE6).group("style6");
    private final BooleanSetting style6Self = settings().in(style6Group).bool("style6self", true);
    private final BooleanSetting style6Friends = settings().in(style6Group).bool("style6friends", true);
    private final ColorSetting style6FriendColor = settings().in(style6Group).when(style6Friends::get)
        .color("style6friendcolor", 0xFF00E676);
    private final BooleanSetting style6Heads = settings().in(style6Group).bool("style6heads", true);
    private final EnumSetting<OverrideSlots.TabPing> style6Ping = settings().in(style6Group)
        .enumValue("style6ping", OverrideSlots.TabPing.class, OverrideSlots.TabPing.NUMBERS);
    private final BooleanSetting style6FriendsFirst = settings().in(style6Group).bool("style6friendsfirst", true);
    private final BooleanSetting style6HideHeader = settings().in(style6Group).bool("style6hideheader", false);
    private final BooleanSetting style6HideFooter = settings().in(style6Group).bool("style6hidefooter", false);
    private OverrideSlots.TabLook look;
    private Overrides overrides;
    private ClientTheme theme;

    public TabListFeature() {
        super("tablist", FeatureCategory.HUD);
    }

    /** A row background in {@code rgb} at the sixth style's opacity. */
    static int background(int rgb) {
        return STYLE6_OPACITY | rgb & 0xFFFFFF;
    }

    private boolean style4() {
        return variant.value() == Variant.STYLE4;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        theme = services.require(ClientTheme.class);
        onTick(services);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.TAB_FRIEND_BACKGROUND);
            overrides.clear(OverrideSlots.TAB_VIEW);
            overrides.clear(OverrideSlots.TAB_LOOK);
        }
        look = null;
        overrides = null;
        theme = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (variant.value() == Variant.STYLE6) {
            overrides.clear(OverrideSlots.TAB_VIEW);
            overrides.set(OverrideSlots.TAB_FRIEND_BACKGROUND, style6Friends.get() ? background(style6FriendColor.get()) : 0);
            var next = new OverrideSlots.TabLook(style6Self.get() ? background(theme.accent()) : 0, style6FriendsFirst.get(),
                style6Heads.get(), style6Ping.value(), style6HideHeader.get(), style6HideFooter.get());
            if (!next.equals(look)) {
                look = next;
                overrides.set(OverrideSlots.TAB_LOOK, next);
            }
            return;
        }
        if (look != null) {
            look = null;
            overrides.clear(OverrideSlots.TAB_LOOK);
        }
        if (style4()) {
            overrides.set(OverrideSlots.TAB_FRIEND_BACKGROUND, highlight.get() ? 0x5000FFEA : 0);
            overrides.set(OverrideSlots.TAB_VIEW, new TabView(numericPing.get(), hideDecoration.get(),
                customColumns.get() ? columns.get() : 0, animation.get() ? animationSpeed.get() : 0));
            return;
        }
        overrides.clear(OverrideSlots.TAB_VIEW);
        int color = colorMode.value() == ColorMode.CUSTOM ? friendColor.value()
            : theme.palette().friend() & 0x00FFFFFF | OPACITY;
        overrides.set(OverrideSlots.TAB_FRIEND_BACKGROUND, color);
    }
}
