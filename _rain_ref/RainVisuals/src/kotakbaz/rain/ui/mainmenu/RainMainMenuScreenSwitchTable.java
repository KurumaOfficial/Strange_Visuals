package kotakbaz.rain.ui.mainmenu;

import kotakbaz.rain.account.AccountManagerAddResult;

public final class RainMainMenuScreenSwitchTable {
    static {
        int[] var0 = new int[AccountManagerAddResult.values().length];

        try {
            var0[AccountManagerAddResult.ADDED.ordinal()] = 1;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[AccountManagerAddResult.ALREADY_EXISTS.ordinal()] = 2;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
