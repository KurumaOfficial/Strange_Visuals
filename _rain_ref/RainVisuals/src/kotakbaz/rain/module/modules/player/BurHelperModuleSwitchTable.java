package kotakbaz.rain.module.modules.player;

import net.minecraft.util.math.Direction.Axis;

public final class BurHelperModuleSwitchTable {
    static {
        int[] var0 = new int[Axis.values().length];

        try {
            var0[Axis.X.ordinal()] = 1;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[Axis.Y.ordinal()] = 2;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[Axis.Z.ordinal()] = 3;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
