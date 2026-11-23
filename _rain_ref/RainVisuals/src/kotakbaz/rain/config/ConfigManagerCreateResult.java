package kotakbaz.rain.config;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum ConfigManagerCreateResult {
    CREATED,
    ALREADY_EXISTS,
    INVALID_NAME,
    CLOUD_SOURCE,
    SAVE_FAILED;

    private static final EnumEntries<ConfigManagerCreateResult> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ConfigManagerCreateResult> getEntries() {
        return $ENTRIES;
    }
}
