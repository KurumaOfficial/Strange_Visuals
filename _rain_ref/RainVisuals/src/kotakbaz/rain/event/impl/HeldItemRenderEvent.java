package kotakbaz.rain.event.impl;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

import org.jetbrains.annotations.NotNull;

public final class HeldItemRenderEvent {
    @NotNull private final Hand hand;
    @NotNull private final ItemStack stack;
    @NotNull private final MatrixStack matrices;

    @NotNull
    public final ItemStack getStack() {
        return this.stack;
    }

    @NotNull
    public final MatrixStack getMatrices() {
        return this.matrices;
    }

    public HeldItemRenderEvent(
            @NotNull MatrixStack var1, @NotNull ItemStack var2, @NotNull Hand var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final Hand getHand() {
        return this.hand;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull MatrixStack var1, @NotNull ItemStack var2, @NotNull Hand var3) {

        Intrinsics.checkNotNullParameter(var1, "matrices");
        Intrinsics.checkNotNullParameter(var2, "stack");
        Intrinsics.checkNotNullParameter(var3, "hand");

        return null;
    }

    private HeldItemRenderEvent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull MatrixStack var1,
            @NotNull ItemStack var2,
            @NotNull Hand var3) {
        super();
        this.matrices = var1;
        this.stack = var2;
        this.hand = var3;
    }
}
