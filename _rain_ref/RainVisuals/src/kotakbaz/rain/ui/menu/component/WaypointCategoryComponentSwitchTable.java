package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.waypoint.WaypointManagerRenameResult;

public final class WaypointCategoryComponentSwitchTable {
    static {
        int[] var0 = new int[WaypointManagerRenameResult.values().length];

        try {
            var0[WaypointManagerRenameResult.RENAMED.ordinal()] = 1;
        } catch (NoSuchFieldError var11) {
        }

        try {
            var0[WaypointManagerRenameResult.UNCHANGED.ordinal()] = 2;
        } catch (NoSuchFieldError var10) {
        }

        try {
            var0[WaypointManagerRenameResult.NOT_FOUND.ordinal()] = 3;
        } catch (NoSuchFieldError var9) {
        }

        try {
            var0[WaypointManagerRenameResult.ALREADY_EXISTS.ordinal()] = 4;
        } catch (NoSuchFieldError var8) {
        }

        try {
            var0[WaypointManagerRenameResult.INVALID_NAME.ordinal()] = 5;
        } catch (NoSuchFieldError var7) {
        }

        try {
            var0[WaypointManagerRenameResult.SAVE_FAILED.ordinal()] = 6;
        } catch (NoSuchFieldError var6) {
        }

        $EnumSwitchMapping$0 = var0;
        var0 = new int[WaypointCategoryComponentInputField.values().length];

        try {
            var0[WaypointCategoryComponentInputField.NAME.ordinal()] = 1;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[WaypointCategoryComponentInputField.X.ordinal()] = 2;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[WaypointCategoryComponentInputField.Y.ordinal()] = 3;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[WaypointCategoryComponentInputField.Z.ordinal()] = 4;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$1 = var0;
    }

    public static final int[] $EnumSwitchMapping$1;

    public static final int[] $EnumSwitchMapping$0;
}
