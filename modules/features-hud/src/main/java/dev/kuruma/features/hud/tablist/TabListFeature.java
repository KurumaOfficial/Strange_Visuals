package dev.kuruma.features.hud.tablist;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import net.minecraft.client.multiplayer.PlayerInfo;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible TabList feature.
 *
 * <p>Soup only changes the background color of friend entries. The feature keeps the two Soup
 * settings and binds a lightweight static holder that the {@code PlayerTabOverlay} mixin reads
 * while rendering rows. Client-user badges need a badge source and remain a separate parity item.</p>
 */
public final class TabListFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "tablist";

    private static final int DEFAULT_FRIEND_COLOR = 0xAA2ECC71;

    private final FriendService friends;
    private final TabListSettings settings;

    /**
     * Creates the feature.
     *
     * @param friends friend lookup
     */
    public TabListFeature(FriendService friends) {
        this.friends = Objects.requireNonNull(friends, "friends");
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

    int friendBackgroundColor() {
        return settings.friendColorMode() == TabListColorMode.CUSTOM
            ? settings.friendColor()
            : DEFAULT_FRIEND_COLOR;
    }
}
