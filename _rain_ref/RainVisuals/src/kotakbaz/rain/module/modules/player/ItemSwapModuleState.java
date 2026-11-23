package kotakbaz.rain.module.modules.player;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum ItemSwapModuleState {
    IDLE,
    STOPPING_MOVEMENT,
    WAITING_BEFORE_SWAP,
    SWAPPING,
    FINISHING;

    private static final EnumEntries<ItemSwapModuleState> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ItemSwapModuleState> getEntries() {
        return $ENTRIES;
    }
}
