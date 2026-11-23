package kotakbaz.rain.waypoint;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum WaypointManagerRemoveResult {
    REMOVED,
    NOT_FOUND,
    INVALID_NAME,
    SAVE_FAILED;

    private static final EnumEntries<WaypointManagerRemoveResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<WaypointManagerRemoveResult> getEntries() {
        return $ENTRIES;
    }
}
