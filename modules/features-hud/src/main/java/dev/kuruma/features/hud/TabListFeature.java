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
 */
public final class TabListFeature extends Feature {

    public enum ColorMode { SYNC, CUSTOM }

    public enum Variant { STANDARD, SYSTEM }

    private static final int OPACITY = 0xAA000000;

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STANDARD);
    private final GroupSetting friendsGroup = settings().when(() -> !system()).group("friends");
    private final EnumSetting<ColorMode> colorMode = settings().in(friendsGroup)
        .enumValue("friendcolormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting friendColor = settings().in(friendsGroup).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("friendcolor", 0xAA2ECC71);
    private final BooleanSetting highlight = settings().when(this::system).bool("systemhighlight", true);
    private final BooleanSetting animation = settings().when(this::system).bool("systemanimation", true);
    private final FloatSetting animationSpeed = settings().when(() -> system() && animation.get())
        .floating("systemanimationspeed", 2.2f, 1, 10, 1);
    private final BooleanSetting hideDecoration = settings().when(this::system).bool("hidedecoration", false);
    private final BooleanSetting numericPing = settings().when(this::system).bool("numericping", false);
    private final BooleanSetting customColumns = settings().when(this::system).bool("customcolumns", false);
    private final IntSetting columns = settings().when(() -> system() && customColumns.get()).integer("columns", 4, 1, 10);
    private Overrides overrides;
    private ClientTheme theme;

    public TabListFeature() {
        super("tablist", FeatureCategory.HUD);
    }

    private boolean system() {
        return variant.value() == Variant.SYSTEM;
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
        }
        overrides = null;
        theme = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (system()) {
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
