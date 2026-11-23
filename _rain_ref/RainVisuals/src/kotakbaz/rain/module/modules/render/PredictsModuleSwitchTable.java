package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.render.entity.ProjectilePhysics;

public final class PredictsModuleSwitchTable {
    static {
        int[] var0 = new int[ProjectilePhysics.values().length];

        try {
            var0[ProjectilePhysics.TRIDENT.ordinal()] = 1;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[ProjectilePhysics.BOW_ARROW.ordinal()] = 2;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
