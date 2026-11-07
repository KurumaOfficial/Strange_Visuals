package dev.kuruma.features.hud.watermark;

import dev.kuruma.api.localization.Translatable;

/**
 * Watermark components in Soup render order.
 *
 * <p>The order is fixed: client information first, system information second. It is used both by
 * the multi-select option lists and by the layout, so reordering constants changes the default
 * visual.</p>
 */
enum WatermarkComponent implements Translatable {
    ICON(Group.CLIENT, "textures/hud/watermark/client_icon.png", true),
    CLIENT_NAME(Group.CLIENT, null, false),
    ROLE(Group.CLIENT, "textures/hud/watermark/role_user.png", false),
    USER(Group.CLIENT, "textures/hud/watermark/user.png", false),
    FPS(Group.SYSTEM, "textures/hud/watermark/frame.png", false),
    SERVER_IP(Group.SYSTEM, "textures/hud/watermark/server.png", false),
    PING(Group.SYSTEM, "textures/hud/watermark/ping.png", false),
    MEMORY(Group.SYSTEM, "textures/hud/watermark/ram.png", false),
    CPU(Group.SYSTEM, "textures/hud/watermark/cpu.png", false);

    private final Group group;
    private final String iconTexture;
    private final boolean standalonePanel;
    private final String translationKey;

    WatermarkComponent(Group group, String iconTexture, boolean standalonePanel) {
        this.group = group;
        this.iconTexture = iconTexture;
        this.standalonePanel = standalonePanel;
        this.translationKey = "setting.watermark.component."
            + name().toLowerCase(java.util.Locale.ROOT) + ".name";
    }

    Group group() {
        return group;
    }

    /**
     * Returns the optional texture path relative to {@code assets/kuruma_features_hud}.
     *
     * @return texture path or {@code null}
     */
    String iconTexture() {
        return iconTexture;
    }

    /**
     * Returns whether the component owns a full 16x16 panel in Mono layout.
     *
     * @return {@code true} for the client icon
     */
    boolean standalonePanel() {
        return standalonePanel;
    }

    @Override
    public String translationKey() {
        return translationKey;
    }

    /** Component groups mirrored by the two Soup multi-select settings. */
    enum Group {
        CLIENT,
        SYSTEM
    }
}
