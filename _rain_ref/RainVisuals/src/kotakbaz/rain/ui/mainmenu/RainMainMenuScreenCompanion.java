package kotakbaz.rain.ui.mainmenu;

import kotakbaz.rain.friend.FriendManagerFriendEntry;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;

public final class RainMainMenuScreenCompanion {
    public final void setSelectedBackgroundIndex(int n) {
        RainMainMenuScreen.access$setSelectedBackgroundIndex$cp(n);
    }

    @NotNull
    public final List<RainMainMenuScreenBottomAction> getBOTTOM_ACTIONS() {
        return RainMainMenuScreen.access$getBOTTOM_ACTIONS$cp();
    }

    @NotNull
    public final List<String> getRANDOM_ACCOUNT_PREFIXES() {
        return RainMainMenuScreen.access$getRANDOM_ACCOUNT_PREFIXES$cp();
    }

    public final Color getBUTTON_GRADIENT_TOP() {
        return RainMainMenuScreen.access$getBUTTON_GRADIENT_TOP$cp();
    }

    @NotNull
    public final HashMap<String, FriendManagerFriendEntry> getACCOUNT_SKIN_ENTRIES() {
        return RainMainMenuScreen.access$getACCOUNT_SKIN_ENTRIES$cp();
    }

    public final int getSelectedBackgroundIndex() {
        return RainMainMenuScreen.access$getSelectedBackgroundIndex$cp();
    }

    public /* synthetic */ RainMainMenuScreenCompanion(
            DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RainMainMenuScreenCompanion() {
        super();
    }

    @NotNull
    public final Color getBUTTON_GRADIENT_BOTTOM() {
        return RainMainMenuScreen.access$getBUTTON_GRADIENT_BOTTOM$cp();
    }

    @NotNull
    public final List<String> getRANDOM_ACCOUNT_SUFFIXES() {
        return RainMainMenuScreen.access$getRANDOM_ACCOUNT_SUFFIXES$cp();
    }

    @NotNull
    public final Color getBUTTON_SHADOW_COLOR() {
        return RainMainMenuScreen.access$getBUTTON_SHADOW_COLOR$cp();
    }
}
