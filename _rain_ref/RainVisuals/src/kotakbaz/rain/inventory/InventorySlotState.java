package kotakbaz.rain.inventory;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum InventorySlotState {
    CORRECT,
    MISSING,
    MISPLACED,
    CONFLICT;

    private static final EnumEntries<InventorySlotState> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<InventorySlotState> getEntries() {
        return $ENTRIES;
    }
}
