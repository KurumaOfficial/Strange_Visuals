package dev.kuruma.api.client;

import java.util.Locale;

/**
 * The symbol a local point is drawn with. One set serves the editor and every HUD layout, so a
 * chosen symbol means the same everywhere. The id is what the config stores.
 */
public enum WaypointIcon {
    HOME,
    REPAIR,
    FAST,
    SHIELD,
    DEATH,
    DIAMOND,
    LOCKED,
    MOUNTAIN,
    CALENDAR;

    /** The stored id. */
    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    /** The icon stored as {@code id}, or {@code null} for an unknown id. */
    public static WaypointIcon byId(String id) {
        for (WaypointIcon icon : values()) {
            if (icon.id().equals(id)) {
                return icon;
            }
        }
        return null;
    }
}
