package kotakbaz.rain.friend;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum FriendManagerAddResult {
    ADDED,
    ALREADY_ADDED,
    INVALID_NAME,
    SAVE_FAILED;

    private static final EnumEntries<FriendManagerAddResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<FriendManagerAddResult> getEntries() {
        return $ENTRIES;
    }
}
