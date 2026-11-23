package kotakbaz.rain.waypoint;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum WaypointManagerAddResult {
    ADDED,
    ALREADY_EXISTS,
    INVALID_NAME,
    SAVE_FAILED;

    private static final EnumEntries<WaypointManagerAddResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<WaypointManagerAddResult> getEntries() {
        return $ENTRIES;
    }
}
