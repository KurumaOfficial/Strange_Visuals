package kotakbaz.rain.config;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum ConfigManagerRenameResult {
    RENAMED,
    UNCHANGED,
    NOT_FOUND,
    ALREADY_EXISTS,
    INVALID_NAME,
    SAVE_FAILED;

    private static final EnumEntries<ConfigManagerRenameResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ConfigManagerRenameResult> getEntries() {
        return $ENTRIES;
    }
}
