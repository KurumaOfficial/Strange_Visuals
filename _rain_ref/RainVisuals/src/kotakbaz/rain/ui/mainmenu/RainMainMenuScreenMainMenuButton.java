package kotakbaz.rain.ui.mainmenu;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum RainMainMenuScreenMainMenuButton {
    MULTIPLAYER,
    SINGLEPLAYER,
    MODS,
    ACCOUNTS,
    SETTINGS,
    EXIT_ICON,
    BACKGROUND,
    VANILLA_MENU,
    ACCOUNT_NICKNAME,
    ACCOUNT_ADD,
    ACCOUNT_MICROSOFT,
    ACCOUNT_RANDOM;

    private static final EnumEntries<RainMainMenuScreenMainMenuButton> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<RainMainMenuScreenMainMenuButton> getEntries() {
        return $ENTRIES;
    }
}
