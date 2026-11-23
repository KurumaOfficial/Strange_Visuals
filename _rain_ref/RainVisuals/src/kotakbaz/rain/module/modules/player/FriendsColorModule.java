package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.friend.FriendManager;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FriendsColorModule extends ClientModule {
    private static final int FRIEND_ARMOR_COLOR = 65280;
    @NotNull public static final FriendsColorModule INSTANCE;

    private final ItemStack createColoredArmor(Item var1) {
        ItemStack var2 = new ItemStack((ItemConvertible) var1);
        ItemStack var3 = var2;
        boolean var4 = false;
        var3.set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(65280));
        return var2;
    }

    public final boolean shouldReplaceArmor(@Nullable String var1, boolean var2) {
        return this.isEnabled() && !var2 && FriendManager.INSTANCE.isFriend(var1);
    }

    @Nullable
    public final ItemStack createReplacementArmor(@Nullable EquipmentSlot var1) {
        Item var10000 =
                switch (var1 == null
                        ? -1
                        : FriendsColorModuleSwitchTable.$EnumSwitchMapping$0[var1.ordinal()]) {
                    case 1 -> Items.LEATHER_HELMET;
                    case 2 -> Items.LEATHER_CHESTPLATE;
                    case 3 -> Items.LEATHER_LEGGINGS;
                    case 4 -> Items.LEATHER_BOOTS;
                    default -> null;
                };
        if (var10000 == null) {
            return null;
        }

        Item var2 = var10000;
        return this.createColoredArmor(var2);
    }

    private FriendsColorModule() {
        super(
                "FriendsColor",
                ModuleCategories.getPLAYER(),
                "Отображает друзей в зелёной броне",
                "FriendsColorModule");
    }

    static {
        INSTANCE = new FriendsColorModule();
    }
}
