package kotakbaz.rain.account;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum AccountManagerAddResult {
    ADDED,
    UPDATED,
    ALREADY_EXISTS,
    INVALID_NAME,
    SAVE_FAILED;

    private static final EnumEntries<AccountManagerAddResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<AccountManagerAddResult> getEntries() {
        return $ENTRIES;
    }
}
