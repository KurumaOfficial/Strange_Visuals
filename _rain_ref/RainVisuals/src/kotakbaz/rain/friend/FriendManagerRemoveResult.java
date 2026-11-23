package kotakbaz.rain.friend;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum FriendManagerRemoveResult {
    REMOVED,
    NOT_FOUND,
    INVALID_NAME,
    SAVE_FAILED;

    private static final EnumEntries<FriendManagerRemoveResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<FriendManagerRemoveResult> getEntries() {
        return $ENTRIES;
    }
}
