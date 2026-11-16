package dev.kuruma.features.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;

/**
 * The reference's TabList: friends stand out in the player list on a background of the friend
 * colour - the theme's (with the reference's two-thirds opacity) or one of the player's choosing.
 * The reference's "Sync" was a fixed green; here it follows the theme's friend colour. Badges for
 * the client's own users wait for the roles decision (B-HUD-1).
 */
public final class TabListFeature extends Feature {

    public enum ColorMode { SYNC, CUSTOM }

    private static final int OPACITY = 0xAA000000;

    private final GroupSetting friendsGroup = settings().group("friends");
    private final EnumSetting<ColorMode> colorMode = settings().in(friendsGroup)
        .enumValue("friendcolormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting friendColor = settings().in(friendsGroup).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("friendcolor", 0xAA2ECC71);
    private Overrides overrides;
    private ClientTheme theme;

    public TabListFeature() {
        super("tablist", FeatureCategory.HUD);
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
        }
        overrides = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        int color = colorMode.value() == ColorMode.CUSTOM ? friendColor.value()
            : theme.palette().friend() & 0x00FFFFFF | OPACITY;
        overrides.set(OverrideSlots.TAB_FRIEND_BACKGROUND, color);
    }
}
