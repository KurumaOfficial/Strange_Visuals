package kotakbaz.rain.ui.hud;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DataLeadingItem implements DataLeading {
    @NotNull private final ItemStack stack;

    public int hashCode() {
        return this.stack.hashCode();
    }

    @NotNull
    public final DataLeadingItem copy(@NotNull ItemStack var1) {
        Intrinsics.checkNotNullParameter(var1, "stack");
        return new DataLeadingItem(var1);
    }

    @NotNull
    public final ItemStack component1() {
        return this.stack;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else {
            return !(var1 instanceof DataLeadingItem var2)
                    ? false
                    : Intrinsics.areEqual(this.stack, var2.stack);
        }
    }

    @NotNull
    public String toString() {
        return this.stack + "";
    }

    public DataLeadingItem(@NotNull ItemStack var1) {
        this(prepareConstructor1(var1), var1);
    }

    @NotNull
    public final ItemStack getStack() {
        return this.stack;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull ItemStack var1) {

        Intrinsics.checkNotNullParameter(var1, "stack");

        return null;
    }

    private DataLeadingItem(ConstructorPrelude1 constructorPrelude, @NotNull ItemStack var1) {
        super();
        this.stack = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ DataLeadingItem copy$default(
            DataLeadingItem dataLeadingItem, ItemStack itemStack, int n, Object object) {
        if ((n & 1) != 0) {
            itemStack = dataLeadingItem.stack;
        }
        return dataLeadingItem.copy(itemStack);
    }
}
