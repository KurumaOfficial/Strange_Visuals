package kotakbaz.rain.module.modules.player;

public final class ElytraSwapModuleSwitchTable {
    static {
        int[] var0 = new int[ElytraSwapModuleState.values().length];

        try {
            var0[ElytraSwapModuleState.OPENING_INVENTORY.ordinal()] = 1;
        } catch (NoSuchFieldError var7) {
        }

        try {
            var0[ElytraSwapModuleState.PICKING_CHEST_SLOT.ordinal()] = 2;
        } catch (NoSuchFieldError var6) {
        }

        try {
            var0[ElytraSwapModuleState.PICKING_TARGET_SLOT.ordinal()] = 3;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[ElytraSwapModuleState.PLACING_CHEST_SLOT.ordinal()] = 4;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[ElytraSwapModuleState.CLOSING_INVENTORY.ordinal()] = 5;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[ElytraSwapModuleState.IDLE.ordinal()] = 6;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
