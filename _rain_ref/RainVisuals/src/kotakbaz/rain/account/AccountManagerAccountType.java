package kotakbaz.rain.account;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum AccountManagerAccountType {
    OFFLINE,
    MICROSOFT;

    private static final EnumEntries<AccountManagerAccountType> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<AccountManagerAccountType> getEntries() {
        return $ENTRIES;
    }
}
