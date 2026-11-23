package kotakbaz.rain.module.modules.player;

public final class AutoResaleModuleSwitchTable {
    static {
        int[] var0 = new int[AutoResaleModuleState.values().length];

        try {
            var0[AutoResaleModuleState.WAITING_CYCLE.ordinal()] = 1;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[AutoResaleModuleState.WAITING_STORAGE_SCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[AutoResaleModuleState.WAITING_CONFIRM_SCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[AutoResaleModuleState.WAITING_CLOSE.ordinal()] = 4;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
