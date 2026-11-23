package kotakbaz.rain.ui.menu;

import kotakbaz.rain.config.ConfigManagerCreateResult;

public final class ClickGuiScreenSwitchTable {
    static {
        int[] var0 = new int[ClickGuiScreenAvatarPopupBindTarget.values().length];

        try {
            var0[ClickGuiScreenAvatarPopupBindTarget.EMOTE_WHEEL.ordinal()] = 1;
        } catch (NoSuchFieldError var8) {
        }

        try {
            var0[ClickGuiScreenAvatarPopupBindTarget.OPEN_GUI.ordinal()] = 2;
        } catch (NoSuchFieldError var7) {
        }

        $EnumSwitchMapping$0 = var0;
        var0 = new int[ConfigManagerCreateResult.values().length];

        try {
            var0[ConfigManagerCreateResult.CREATED.ordinal()] = 1;
        } catch (NoSuchFieldError var6) {
        }

        try {
            var0[ConfigManagerCreateResult.ALREADY_EXISTS.ordinal()] = 2;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[ConfigManagerCreateResult.INVALID_NAME.ordinal()] = 3;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[ConfigManagerCreateResult.CLOUD_SOURCE.ordinal()] = 4;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[ConfigManagerCreateResult.SAVE_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$1 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;

    public static final int[] $EnumSwitchMapping$1;
}
