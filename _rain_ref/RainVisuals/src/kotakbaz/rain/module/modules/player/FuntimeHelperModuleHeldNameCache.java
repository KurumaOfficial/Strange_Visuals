package kotakbaz.rain.module.modules.player;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FuntimeHelperModuleHeldNameCache {
    @Nullable private ItemStack stack;
    @NotNull private String name = "";
    private int componentsHash;

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setComponentsHash(int var1) {
        this.componentsHash = var1;
    }

    public final void setName(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.name = var1;
    }

    @Nullable
    public final ItemStack getStack() {
        return this.stack;
    }

    public FuntimeHelperModuleHeldNameCache() {}

    public final int getComponentsHash() {
        return this.componentsHash;
    }

    public final void setStack(@Nullable ItemStack var1) {
        this.stack = var1;
    }
}
