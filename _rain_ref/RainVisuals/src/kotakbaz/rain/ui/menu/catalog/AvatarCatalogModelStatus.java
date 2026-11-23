package kotakbaz.rain.ui.menu.catalog;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum AvatarCatalogModelStatus {
    READY,
    LOADING,
    FAILED,
    EMPTY;

    private static final EnumEntries<AvatarCatalogModelStatus> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<AvatarCatalogModelStatus> getEntries() {
        return $ENTRIES;
    }
}
