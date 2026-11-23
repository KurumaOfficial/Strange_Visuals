package kotakbaz.rain.module.modules.player;

import net.minecraft.entity.EquipmentSlot;

public final class FriendsColorModuleSwitchTable {
    static {
        int[] var0 = new int[EquipmentSlot.values().length];

        try {
            var0[EquipmentSlot.HEAD.ordinal()] = 1;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[EquipmentSlot.CHEST.ordinal()] = 2;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[EquipmentSlot.LEGS.ordinal()] = 3;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[EquipmentSlot.FEET.ordinal()] = 4;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}
