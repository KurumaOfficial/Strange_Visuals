package kotakbaz.rain.waypoint;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum WaypointManagerRenameResult {
    RENAMED,
    UNCHANGED,
    ALREADY_EXISTS,
    NOT_FOUND,
    INVALID_NAME,
    SAVE_FAILED;

    private static final EnumEntries<WaypointManagerRenameResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<WaypointManagerRenameResult> getEntries() {
        return $ENTRIES;
    }
}
