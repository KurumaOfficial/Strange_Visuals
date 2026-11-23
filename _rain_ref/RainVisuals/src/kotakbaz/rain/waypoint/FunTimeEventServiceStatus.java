package kotakbaz.rain.waypoint;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum FunTimeEventServiceStatus {
    LOOTING("Можно забирать лут", false, 0),
    OPENED("Открыт", false, 1),
    RUNNING("Активен", true, 2),
    ACTIVATING("Начнётся через", true, 3),
    WAITING("Ожидает игроков", false, 4),
    UPCOMING("Появится через", true, 5),
    IDLE("Нет активных событий", false, 6);

    private static final EnumEntries<FunTimeEventServiceStatus> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
    @NotNull private final String label;
    private final boolean hasCountdown;
    private final int priority;

    @NotNull
    public static EnumEntries<FunTimeEventServiceStatus> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final int getPriority() {
        return this.priority;
    }

    FunTimeEventServiceStatus(String var3, boolean var4, int var5) {
        this.label = var3;
        this.hasCountdown = var4;
        this.priority = var5;
    }

    public final boolean getHasCountdown() {
        return this.hasCountdown;
    }
}
