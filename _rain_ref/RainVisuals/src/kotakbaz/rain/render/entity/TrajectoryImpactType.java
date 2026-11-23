package kotakbaz.rain.render.entity;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum TrajectoryImpactType {
    ENTITY,
    BLOCK,
    LIMIT;

    private static final EnumEntries<TrajectoryImpactType> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<TrajectoryImpactType> getEntries() {
        return $ENTRIES;
    }
}
