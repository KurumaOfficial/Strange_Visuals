package kotakbaz.rain.ui.menu;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum ClickGuiScreenAvatarPopupBindTarget {
    EMOTE_WHEEL,
    OPEN_GUI;

    private static final EnumEntries<ClickGuiScreenAvatarPopupBindTarget> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ClickGuiScreenAvatarPopupBindTarget> getEntries() {
        return $ENTRIES;
    }
}
