package dev.kuruma.api.client;

import java.util.Locale;

/**
 * The recordings style 9's menu may play on hovering and pressing (ADR-0396), one setting each: the reference's list of
 * sounds, as files of the client's own ({@code sounds.json} events {@code style9/<id>}). {@link #NONE} plays nothing.
 */
public enum Style9Sound {
    NONE, HOVER, CLICK, RCLICK, BLIP, BLIP2, PICKUP, PICKUP2, BODYSPLAT, WARNING, TOOLBOX, HL2, STEAM, WHATSAPP, VK, ICQ,
    STALKER, QUAKE, COD, CSS, KABAN, RISE;

    private final String event = name().equals("NONE") ? null : "style9/" + name().toLowerCase(Locale.ROOT);

    /** The {@code sounds.json} event of the client's namespace, or {@code null} for {@link #NONE}. Built once. */
    public String event() {
        return event;
    }
}
