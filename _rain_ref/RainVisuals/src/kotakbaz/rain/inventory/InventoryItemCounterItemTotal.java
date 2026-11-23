package kotakbaz.rain.inventory;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InventoryItemCounterItemTotal {
    private boolean present;
    @NotNull private final ItemStack stack;
    private int count;

    @NotNull
    public final InventoryItemCounterItemTotal copy(
            @NotNull ItemStack var1, int var2, boolean var3) {
        Intrinsics.checkNotNullParameter(var1, "stack");
        return new InventoryItemCounterItemTotal(var1, var2, var3);
    }

    public final boolean component3() {
        return this.present;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof InventoryItemCounterItemTotal var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.stack, var2.stack)) {
            return false;
        } else {
            return this.count != var2.count ? false : this.present == var2.present;
        }
    }

    @NotNull
    public final ItemStack getStack() {
        return this.stack;
    }

    public final int component2() {
        return this.count;
    }

    @NotNull
    public final ItemStack component1() {
        return this.stack;
    }

    public final int getCount() {
        return this.count;
    }

    public final boolean getPresent() {
        return this.present;
    }

    public InventoryItemCounterItemTotal(@NotNull ItemStack var1, int var2, boolean var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public final void setCount(int var1) {
        this.count = var1;
    }

    public final void setPresent(boolean var1) {
        this.present = var1;
    }

    @NotNull
    public String toString() {
        return "" + this.stack + this.count + this.present;
    }

    public int hashCode() {
        int var1 = this.stack.hashCode();
        var1 = var1 * 31 + Integer.hashCode(this.count);
        return var1 * 31 + Boolean.hashCode(this.present);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ItemStack var1, int var2, boolean var3) {

        Intrinsics.checkNotNullParameter(var1, "stack");

        return null;
    }

    private InventoryItemCounterItemTotal(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ItemStack var1,
            int var2,
            boolean var3) {
        super();
        this.stack = var1;
        this.count = var2;
        this.present = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ InventoryItemCounterItemTotal copy$default(
            InventoryItemCounterItemTotal inventoryItemCounterItemTotal,
            ItemStack itemStack,
            int n,
            boolean bl,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            itemStack = inventoryItemCounterItemTotal.stack;
        }
        if ((n2 & 2) != 0) {
            n = inventoryItemCounterItemTotal.count;
        }
        if ((n2 & 4) != 0) {
            bl = inventoryItemCounterItemTotal.present;
        }
        return inventoryItemCounterItemTotal.copy(itemStack, n, bl);
    }

    public /* synthetic */ InventoryItemCounterItemTotal(
            ItemStack itemStack,
            int n,
            boolean bl,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(itemStack, n, (((n2 & 4) != 0) ? (bl = false) : bl));
    }
}
