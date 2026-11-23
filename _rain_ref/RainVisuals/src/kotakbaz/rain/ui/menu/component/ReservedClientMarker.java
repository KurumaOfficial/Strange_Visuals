package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.config.ConfigManagerRenameResult;
import kotakbaz.rain.ui.menu.ConfigStorageTab;

public final class ReservedClientMarker {
    static {
        int[] var0 = new int[ConfigStorageTab.values().length];

        try {
            var0[ConfigStorageTab.LOCAL.ordinal()] = 1;
        } catch (NoSuchFieldError var9) {
        }

        try {
            var0[ConfigStorageTab.CLOUD.ordinal()] = 2;
        } catch (NoSuchFieldError var8) {
        }

        $EnumSwitchMapping$0 = var0;
        var0 = new int[ConfigManagerRenameResult.values().length];

        try {
            var0[ConfigManagerRenameResult.RENAMED.ordinal()] = 1;
        } catch (NoSuchFieldError var7) {
        }

        try {
            var0[ConfigManagerRenameResult.UNCHANGED.ordinal()] = 2;
        } catch (NoSuchFieldError var6) {
        }

        try {
            var0[ConfigManagerRenameResult.NOT_FOUND.ordinal()] = 3;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[ConfigManagerRenameResult.ALREADY_EXISTS.ordinal()] = 4;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[ConfigManagerRenameResult.INVALID_NAME.ordinal()] = 5;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[ConfigManagerRenameResult.SAVE_FAILED.ordinal()] = 6;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$1 = var0;
    }

    public static final int[] $EnumSwitchMapping$1;

    public static final int[] $EnumSwitchMapping$0;
}
