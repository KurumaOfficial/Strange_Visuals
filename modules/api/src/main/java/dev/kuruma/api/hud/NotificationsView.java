package dev.kuruma.api.hud;

import net.minecraft.network.chat.Component;

/** The notification stack, newest on top; read it on the render thread. */
public interface NotificationsView extends HudView {

    HudIconStyle icons();

    /** Refreshes the list for {@code nowMillis}; call once per frame before reading it. */
    void refresh(long nowMillis);

    int size();

    Component text(int index);

    /** Same notice with optional presentation metadata, if the view exposes it. */
    default dev.kuruma.api.client.Notifications.Notice notice(int index) {
        return null;
    }

    /** Fade of the message, 0..1: in for its first 300 ms, out for 300 ms after it expires. */
    float appear(int index, long nowMillis);

    /** A message to show while the layout is edited and nothing else is on screen. */
    Component example();
}
