package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.render.entity.ProjectilePhysics;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PredictsModuleHeldWeapon {
    @NotNull private final ItemStack stack;
    @NotNull private final ProjectilePhysics projectile;

    @NotNull
    public final ItemStack getStack() {
        return this.stack;
    }

    public PredictsModuleHeldWeapon(@NotNull ItemStack var1, @NotNull ProjectilePhysics var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final ProjectilePhysics getProjectile() {
        return this.projectile;
    }

    @NotNull
    public final PredictsModuleHeldWeapon copy(
            @NotNull ItemStack var1, @NotNull ProjectilePhysics var2) {
        Intrinsics.checkNotNullParameter(var1, "stack");
        Intrinsics.checkNotNullParameter(var2, "projectile");
        return new PredictsModuleHeldWeapon(var1, var2);
    }

    @NotNull
    public final ItemStack component1() {
        return this.stack;
    }

    @NotNull
    public String toString() {
        return "" + this.stack + this.projectile;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof PredictsModuleHeldWeapon var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.stack, var2.stack)
                    ? false
                    : this.projectile == var2.projectile;
        }
    }

    public int hashCode() {
        int var1 = this.stack.hashCode();
        return var1 * 31 + this.projectile.hashCode();
    }

    @NotNull
    public final ProjectilePhysics component2() {
        return this.projectile;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ItemStack var1, @NotNull ProjectilePhysics var2) {

        Intrinsics.checkNotNullParameter(var1, "stack");
        Intrinsics.checkNotNullParameter(var2, "projectile");

        return null;
    }

    private PredictsModuleHeldWeapon(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ItemStack var1,
            @NotNull ProjectilePhysics var2) {
        super();
        this.stack = var1;
        this.projectile = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ PredictsModuleHeldWeapon copy$default(
            PredictsModuleHeldWeapon predictsModuleHeldWeapon,
            ItemStack itemStack,
            ProjectilePhysics projectilePhysics,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            itemStack = predictsModuleHeldWeapon.stack;
        }
        if ((n & 2) != 0) {
            projectilePhysics = predictsModuleHeldWeapon.projectile;
        }
        return predictsModuleHeldWeapon.copy(itemStack, projectilePhysics);
    }
}
