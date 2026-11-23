package kotakbaz.rain.ui.menu.component;

public final class WaypointCategoryComponentInputFieldSwitchTable {
    static {
        int[] var0 = new int[WaypointCategoryComponentInputField.values().length];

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

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
