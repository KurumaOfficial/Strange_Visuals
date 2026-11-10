package dev.kuruma.features.hud.tablist;

import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.resources.Identifier;

/**
 * Mutable bridge between the TabList feature and the tab-list mixin.
 *
 * <p>Only one TabList feature is registered; the holder lets the mixin read the current state
 * without routing every frame through a service lookup.</p>
 */
public final class TabListColors {
    private static final Identifier BADGE_TEXTURE = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/tablist/badge.png"
    );
    private static volatile TabListFeature feature;

    private TabListColors() {
    }

    static void bind(TabListFeature tabList) {
        feature = tabList;
    }

    static void unbind(TabListFeature tabList) {
        if (feature == tabList) {
            feature = null;
        }
    }

    /**
     * Returns whether the entry belongs to a friend.
     *
     * @param info player-list entry
     * @return {@code true} when the feature is active and the player is a friend
     */
    public static boolean isFriend(PlayerInfo info) {
        TabListFeature current = feature;
        return current != null && current.isFriend(info);
    }

    /**
     * Returns the active friend row color.
     *
     * @return ARGB color, or {@code 0} while the feature is inactive
     */
    public static int color() {
        TabListFeature current = feature;
        return current == null ? 0 : current.friendBackgroundColor();
    }

    /**
     * Returns whether the entry belongs to a Kuruma client user.
     *
     * @param info player-list entry
     * @return {@code true} when the badge should be drawn
     */
    public static boolean isClientUser(PlayerInfo info) {
        TabListFeature current = feature;
        return current != null && current.isClientUser(info);
    }

    /**
     * Returns the badge tint.
     *
     * @return ARGB color
     */
    public static int badgeColor() {
        TabListFeature current = feature;
        return current == null ? 0xFFFFFFFF : current.badgeColor();
    }

    /**
     * Returns the badge texture.
     *
     * @return badge texture identifier
     */
    public static Identifier badgeTexture() {
        return BADGE_TEXTURE;
    }
}
