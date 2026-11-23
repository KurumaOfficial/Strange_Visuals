package kotakbaz.rain.module.modules.player;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum ElytraSwapModuleState {
    IDLE,
    OPENING_INVENTORY,
    PICKING_CHEST_SLOT,
    PICKING_TARGET_SLOT,
    PLACING_CHEST_SLOT,
    CLOSING_INVENTORY;

    private static final EnumEntries<ElytraSwapModuleState> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ElytraSwapModuleState> getEntries() {
        return $ENTRIES;
    }
}
