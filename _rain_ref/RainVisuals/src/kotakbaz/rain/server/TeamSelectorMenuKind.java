package kotakbaz.rain.server;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum TeamSelectorMenuKind {
    ROOT,
    TEAM,
    SERVERS;

    private static final EnumEntries<TeamSelectorMenuKind> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<TeamSelectorMenuKind> getEntries() {
        return $ENTRIES;
    }
}
