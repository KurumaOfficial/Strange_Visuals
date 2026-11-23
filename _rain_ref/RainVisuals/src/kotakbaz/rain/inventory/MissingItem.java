package kotakbaz.rain.inventory;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MissingItem {
    @NotNull private final ItemStack stack;
    private final int count;

    public final int component2() {
        return this.count;
    }

    @NotNull
    public String toString() {
        return "" + this.stack + this.count;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final ItemStack component1() {
        return this.stack;
    }

    public int hashCode() {
        int var1 = this.stack.hashCode();
        return var1 * 31 + Integer.hashCode(this.count);
    }

    @NotNull
    public final ItemStack getStack() {
        return this.stack;
    }

    public MissingItem(@NotNull ItemStack var1, int var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final MissingItem copy(@NotNull ItemStack var1, int var2) {
        Intrinsics.checkNotNullParameter(var1, "stack");
        return new MissingItem(var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof MissingItem var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.stack, var2.stack) ? false : this.count == var2.count;
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull ItemStack var1, int var2) {

        Intrinsics.checkNotNullParameter(var1, "stack");

        return null;
    }

    private MissingItem(ConstructorPrelude1 constructorPrelude, @NotNull ItemStack var1, int var2) {
        super();
        this.stack = var1;
        this.count = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ MissingItem copy$default(
            MissingItem missingItem, ItemStack itemStack, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            itemStack = missingItem.stack;
        }
        if ((n2 & 2) != 0) {
            n = missingItem.count;
        }
        return missingItem.copy(itemStack, n);
    }
}
