package kotakbaz.rain.waypoint;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum WaypointManagerPutResult {
    ADDED,
    REPLACED,
    UNCHANGED,
    INVALID_NAME,
    SAVE_FAILED;

    private static final EnumEntries<WaypointManagerPutResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<WaypointManagerPutResult> getEntries() {
        return $ENTRIES;
    }
}
