package dev.kuruma.features.hud.tablist;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.ClientUserService;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import net.minecraft.client.multiplayer.PlayerInfo;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible TabList feature.
 *
 * <p>Soup changes the background color of friend entries and draws a client-user badge before
 * names. The feature keeps the two Soup settings and binds a lightweight static holder that the
 * {@code PlayerTabOverlay} mixin reads while rendering rows. The badge list is a local persisted
 * repository; a presence backend can replace it later.</p>
 */
public final class TabListFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "tablist";

    private static final int DEFAULT_FRIEND_COLOR = 0xAA2ECC71;

    private final FriendService friends;
    private final ClientUserService clientUsers;
    private final ThemeService theme;
    private final TabListSettings settings;

    /**
     * Creates the feature.
     *
     * @param friends     friend lookup
     * @param clientUsers client-user badge lookup
     * @param theme       active theme service
     */
    public TabListFeature(
        FriendService friends,
        ClientUserService clientUsers,
        ThemeService theme
    ) {
        this.friends = Objects.requireNonNull(friends, "friends");
        this.clientUsers = Objects.requireNonNull(clientUsers, "clientUsers");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.settings = new TabListSettings();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.HUD;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        TabListColors.bind(this);
    }

    @Override
    public void onDisable() {
        TabListColors.unbind(this);
    }

    boolean isFriend(PlayerInfo info) {
        return info != null && friends.isFriend(info.getProfile().id());
    }

    boolean isClientUser(PlayerInfo info) {
        return info != null && clientUsers.isClientUser(info.getProfile().name());
    }

    int badgeColor() {
        return theme.primaryClientColor();
    }

    int friendBackgroundColor() {
        return settings.friendColorMode() == TabListColorMode.CUSTOM
            ? settings.friendColor()
            : DEFAULT_FRIEND_COLOR;
    }
}
