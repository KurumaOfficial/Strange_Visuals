package kotakbaz.rain.ui.menu;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum ConfigStorageTab {
    LOCAL,
    CLOUD;

    private static final EnumEntries<ConfigStorageTab> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ConfigStorageTab> getEntries() {
        return $ENTRIES;
    }
}
