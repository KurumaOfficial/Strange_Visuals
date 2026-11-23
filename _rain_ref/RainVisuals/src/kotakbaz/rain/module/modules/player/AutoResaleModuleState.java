package kotakbaz.rain.module.modules.player;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum AutoResaleModuleState {
    WAITING_CYCLE,
    WAITING_STORAGE_SCREEN,
    WAITING_CONFIRM_SCREEN,
    WAITING_CLOSE;

    private static final EnumEntries<AutoResaleModuleState> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<AutoResaleModuleState> getEntries() {
        return $ENTRIES;
    }
}
