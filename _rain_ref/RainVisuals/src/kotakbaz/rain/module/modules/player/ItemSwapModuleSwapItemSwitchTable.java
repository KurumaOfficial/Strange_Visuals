package kotakbaz.rain.module.modules.player;

public final class ItemSwapModuleSwapItemSwitchTable {
    static {
        int[] var0 = new int[ItemSwapModuleSwapItem.values().length];

        try {
            var0[ItemSwapModuleSwapItem.TALISMAN.ordinal()] = 1;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[ItemSwapModuleSwapItem.TOTEM.ordinal()] = 2;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[ItemSwapModuleSwapItem.SPHERE.ordinal()] = 3;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
