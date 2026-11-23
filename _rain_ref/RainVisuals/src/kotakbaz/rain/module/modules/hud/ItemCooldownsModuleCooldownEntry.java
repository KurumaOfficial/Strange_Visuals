package kotakbaz.rain.module.modules.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ItemCooldownsModuleCooldownEntry {
    @NotNull private String name;
    @Nullable private ItemStack stack;
    private int remainingTicks;

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setStack(@Nullable ItemStack var1) {
        this.stack = var1;
    }

    public final void setName(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.name = var1;
    }

    public ItemCooldownsModuleCooldownEntry(
            @Nullable ItemStack var1, @NotNull String var2, int var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public final int getRemainingTicks() {
        return this.remainingTicks;
    }

    @Nullable
    public final ItemStack getStack() {
        return this.stack;
    }

    public final void setRemainingTicks(int var1) {
        this.remainingTicks = var1;
    }

    public ItemCooldownsModuleCooldownEntry() {
        this(null, null, 0, 7, null);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @Nullable ItemStack var1, @NotNull String var2, int var3) {

        Intrinsics.checkNotNullParameter(var2, "name");

        return null;
    }

    private ItemCooldownsModuleCooldownEntry(
            ConstructorPrelude1 constructorPrelude,
            @Nullable ItemStack var1,
            @NotNull String var2,
            int var3) {
        super();
        this.stack = var1;
        this.name = var2;
        this.remainingTicks = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ ItemCooldownsModuleCooldownEntry(
            ItemStack itemStack,
            String string,
            int n,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (((n2 & 1) != 0) ? (itemStack = null) : itemStack),
                (((n2 & 2) != 0) ? (string = "") : string),
                (((n2 & 4) != 0) ? (n = 0) : n));
    }
}
