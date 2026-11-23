package kotakbaz.rain.module.modules.player;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import org.jetbrains.annotations.NotNull;

public enum ItemSwapModuleSwapItem {
    TALISMAN("Талисман"),
    TOTEM("Тотем"),
    SPHERE("Сфера");

    private static final EnumEntries<ItemSwapModuleSwapItem> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
    @NotNull private final String title;

    // $VF: Unable to simplify switch on enum

    public final boolean matches(@NotNull ItemStack var1) {
        Intrinsics.checkNotNullParameter(var1, "stack");

        return switch (ItemSwapModuleSwapItemSwitchTable.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1 -> var1.isOf(Items.TOTEM_OF_UNDYING) && var1.hasGlint();
            case 2 -> var1.isOf(Items.TOTEM_OF_UNDYING) && !var1.hasGlint();
            case 3 -> var1.isOf(Items.PLAYER_HEAD);
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    ItemSwapModuleSwapItem(String var3) {
        this.title = var3;
    }

    @NotNull
    public static EnumEntries<ItemSwapModuleSwapItem> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }
}
