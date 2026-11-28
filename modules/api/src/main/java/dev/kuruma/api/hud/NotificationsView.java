package dev.kuruma.api.hud;

import net.minecraft.network.chat.Component;

/** The notification stack, newest on top; read it on the render thread. */
public interface NotificationsView extends HudView {

    /** How the notices are shown. */
    enum Look {
        /** The layout's own stack of messages. */
        STACK,
        /**
         * One pill at the top centre in the layout's design (ADR-0186): the player's face and name
         * while nothing happens, the newest notice in place of them, the server's PvP boss bar as a
         * red timer; the clock on its left and the connection on its right.
         */
        ISLAND
    }

    HudIconStyle icons();

    /** How the user chose to show the notices. */
    Look look();

    /** The name the island shows while idle: the player's, or the alias when names are protected. */
    CharSequence playerName();

    /** The local time for the island's left side, {@code HH:mm}. */
    CharSequence clock();

    /** Whether the island shows the connection as good: a latency under 150 ms. */
    boolean connected();

    /** Whether a boss bar on screen says the player is in PvP. */
    boolean inPvp();

    /** The digits of that boss bar's text, for the island's timer; empty when it has none. */
    CharSequence pvpTimer();

    /** The island's line while the player is in PvP, localised. */
    CharSequence pvpText();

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
