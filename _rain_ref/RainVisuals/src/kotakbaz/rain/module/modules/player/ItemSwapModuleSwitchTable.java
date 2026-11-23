package kotakbaz.rain.module.modules.player;

public final class ItemSwapModuleSwitchTable {
    static {
        int[] var0 = new int[ItemSwapModuleState.values().length];

        try {
            var0[ItemSwapModuleState.STOPPING_MOVEMENT.ordinal()] = 1;
        } catch (NoSuchFieldError var6) {
        }

        try {
            var0[ItemSwapModuleState.WAITING_BEFORE_SWAP.ordinal()] = 2;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[ItemSwapModuleState.SWAPPING.ordinal()] = 3;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[ItemSwapModuleState.FINISHING.ordinal()] = 4;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[ItemSwapModuleState.IDLE.ordinal()] = 5;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
