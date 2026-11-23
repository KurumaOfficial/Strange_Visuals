package kotakbaz.rain.server;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum TeamSelectorState {
    IDLE,
    SELECT_ANARCHY,
    SELECT_TEAM,
    WAIT_SERVERS,
    SELECT_BEST_TEAM,
    WAIT_BEST_SERVER,
    JOIN_BEST;

    private static final EnumEntries<TeamSelectorState> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<TeamSelectorState> getEntries() {
        return $ENTRIES;
    }
}
