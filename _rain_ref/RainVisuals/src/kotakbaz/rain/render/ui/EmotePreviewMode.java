package kotakbaz.rain.render.ui;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum EmotePreviewMode {
    BASIC,
    TEXTURED;

    private static final EnumEntries<EmotePreviewMode> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<EmotePreviewMode> getEntries() {
        return $ENTRIES;
    }
}
