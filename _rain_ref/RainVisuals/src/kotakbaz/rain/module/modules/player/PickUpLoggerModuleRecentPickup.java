package kotakbaz.rain.module.modules.player;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

public final class PickUpLoggerModuleRecentPickup {
    private int remainingAmount;
    @NotNull private final ItemStack stack;
    private final long createdAt;

    public final void setRemainingAmount(int var1) {
        this.remainingAmount = var1;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final ItemStack getStack() {
        return this.stack;
    }

    public PickUpLoggerModuleRecentPickup(@NotNull ItemStack var1, int var2, long var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public final int getRemainingAmount() {
        return this.remainingAmount;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ItemStack var1, int var2, long var3) {

        Intrinsics.checkNotNullParameter(var1, "stack");

        return null;
    }

    private PickUpLoggerModuleRecentPickup(
            ConstructorPrelude1 constructorPrelude, @NotNull ItemStack var1, int var2, long var3) {
        super();
        this.stack = var1;
        this.remainingAmount = var2;
        this.createdAt = var3;
    }
}
