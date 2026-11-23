package kotakbaz.rain.render.pipeline;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum RenderEnvironment {
    HUD,
    GUI,
    WINDOW;

    private static final EnumEntries<RenderEnvironment> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<RenderEnvironment> getEntries() {
        return $ENTRIES;
    }
}
