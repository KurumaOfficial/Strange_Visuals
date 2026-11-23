package kotakbaz.rain.ui.mainmenu;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum RainMainMenuScreenMainMenuPage {
    HOME,
    ACCOUNTS;

    private static final EnumEntries<RainMainMenuScreenMainMenuPage> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<RainMainMenuScreenMainMenuPage> getEntries() {
        return $ENTRIES;
    }
}
