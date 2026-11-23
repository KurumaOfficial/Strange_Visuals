package kotakbaz.rain.render.pipeline;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum ClientRenderPipeline {
    WINDOW_TEXT,
    WINDOW_SPECIAL,
    WINDOW_RECT,
    GUI_TEXT,
    GUI_SPECIAL,
    GUI_RECT,
    HUD_TEXT,
    HUD_SPECIAL,
    HUD_RECT,
    HUD_WAYPOINT,
    HIGH,
    MEDIUM,
    LOW,
    WORLD;

    private static final EnumEntries<ClientRenderPipeline> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ClientRenderPipeline> getEntries() {
        return $ENTRIES;
    }
}
