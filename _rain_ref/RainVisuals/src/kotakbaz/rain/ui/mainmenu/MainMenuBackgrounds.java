package kotakbaz.rain.ui.mainmenu;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class MainMenuBackgrounds {
    @NotNull private static final List<String> MAIN_MENU_BACKGROUND_TEXTURE_KEYS;

    @NotNull
    public static final List<String> getMAIN_MENU_BACKGROUND_TEXTURE_KEYS() {
        return MAIN_MENU_BACKGROUND_TEXTURE_KEYS;
    }

    static {
        byte var0 = 11;
        ArrayList var1 = new ArrayList(var0);

        for (int var2 = 0; var2 < var0; var2++) {
            int var3 = var2;
            int var4 = var3;
            ArrayList var6 = var1;
            boolean var5 = false;
            var6.add(var4 + 1 + "");
        }

        MAIN_MENU_BACKGROUND_TEXTURE_KEYS = (List<String>) var1;
    }
}
