package kotakbaz.rain.render.pipeline;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum RectType {
    BASIC((byte) 0),
    TEXTURE((byte) 1),
    POINTER((byte) 2),
    SHADOW((byte) 3);

    private static final EnumEntries<RectType> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
    private final byte value;

    RectType(byte var3) {
        this.value = var3;
    }

    public final byte getValue() {
        return this.value;
    }

    @NotNull
    public static EnumEntries<RectType> getEntries() {
        return $ENTRIES;
    }
}
