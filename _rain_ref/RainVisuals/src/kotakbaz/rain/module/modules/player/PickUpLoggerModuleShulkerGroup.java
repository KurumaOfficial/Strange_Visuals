package kotakbaz.rain.module.modules.player;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class PickUpLoggerModuleShulkerGroup {
    @NotNull private final List<ItemStack> contents;
    private int containerCount;
    @NotNull private final ItemStack shell;

    public final void setContainerCount(int var1) {
        this.containerCount = var1;
    }

    @NotNull
    public final ItemStack getShell() {
        return this.shell;
    }

    @NotNull
    public final List<ItemStack> getContents() {
        return this.contents;
    }

    public final int getContainerCount() {
        return this.containerCount;
    }

    public final void addContent(@NotNull ItemStack var1) {
        Intrinsics.checkNotNullParameter(var1, "stack");
        Iterable var3 = (Iterable) this.contents;
        boolean var4 = false;
        Iterator var5 = var3.iterator();

        Object var10000;
        while (true) {
            if (var5.hasNext()) {
                Object var6 = var5.next();
                ItemStack var7 = (ItemStack) var6;
                boolean var8 = false;
                if (!ItemStack.areItemsAndComponentsEqual(var7, var1)) {
                    continue;
                }

                var10000 = var6;
                break;
            }

            var10000 = null;
            break;
        }

        ItemStack var2 = (ItemStack) var10000;
        if (var2 == null) {
            ((Collection) this.contents).add(var1.copy());
        } else {
            var2.increment(var1.getCount());
        }
    }

    public PickUpLoggerModuleShulkerGroup(
            @NotNull ItemStack var1, int var2, @NotNull List<ItemStack> var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ItemStack var1, int var2, @NotNull List<ItemStack> var3) {

        Intrinsics.checkNotNullParameter(var1, "shell");
        Intrinsics.checkNotNullParameter(var3, "contents");

        return null;
    }

    private PickUpLoggerModuleShulkerGroup(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ItemStack var1,
            int var2,
            @NotNull List<ItemStack> var3) {
        super();
        this.shell = var1;
        this.containerCount = var2;
        this.contents = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ PickUpLoggerModuleShulkerGroup(
            ItemStack itemStack,
            int n,
            List list,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                itemStack,
                (((n2 & 2) != 0) ? (n = 0) : n),
                (((n2 & 4) != 0) ? (list = new ArrayList()) : list));
    }
}
