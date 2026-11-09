package dev.kuruma.features.hud.notifications;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;
import java.util.Objects;

/**
 * Centered notification stack; only the vertical position is stored.
 */
final class NotificationsHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:notifications";
    static final int DEFAULT_X = 0;
    static final int DEFAULT_Y = 50;

    private final HudPositionService positions;
    private final NotificationsRenderer renderer;
    private final List<NotificationItem> notifications;
    private int y = DEFAULT_Y;

    NotificationsHudElement(
        HudPositionService positions,
        NotificationsRenderer renderer,
        List<NotificationItem> notifications
    ) {
        this.positions = Objects.requireNonNull(positions, "positions");
        this.renderer = Objects.requireNonNull(renderer, "renderer");
        this.notifications = Objects.requireNonNull(notifications, "notifications");
    }

    void reloadPosition() {
        HudPosition position = positions.position(ID, DEFAULT_X, DEFAULT_Y);
        y = position.y();
    }

    int y() {
        return y;
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        renderer.render(graphics, notifications, y);
    }
}
