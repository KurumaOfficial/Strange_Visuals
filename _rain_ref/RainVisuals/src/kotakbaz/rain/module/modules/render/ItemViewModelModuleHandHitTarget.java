package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.Hand;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ItemViewModelModuleHandHitTarget {
    @NotNull private final ItemViewModelModuleHandHitbox hitbox;
    private final double distanceSquared;
    @NotNull private final Hand hand;

    public int hashCode() {
        int var1 = this.hand.hashCode();
        var1 = var1 * 31 + this.hitbox.hashCode();
        return var1 * 31 + Double.hashCode(this.distanceSquared);
    }

    @NotNull
    public final ItemViewModelModuleHandHitTarget copy(
            @NotNull Hand var1, @NotNull ItemViewModelModuleHandHitbox var2, double var3) {
        Intrinsics.checkNotNullParameter(var1, "hand");
        Intrinsics.checkNotNullParameter(var2, "hitbox");
        return new ItemViewModelModuleHandHitTarget(var1, var2, var3);
    }

    @NotNull
    public final ItemViewModelModuleHandHitbox component2() {
        return this.hitbox;
    }

    public ItemViewModelModuleHandHitTarget(
            @NotNull Hand var1, @NotNull ItemViewModelModuleHandHitbox var2, double var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public final double component3() {
        return this.distanceSquared;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ItemViewModelModuleHandHitTarget var2)) {
            return false;
        } else if (this.hand != var2.hand) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.hitbox, var2.hitbox)
                    ? false
                    : Double.compare(this.distanceSquared, var2.distanceSquared) == 0;
        }
    }

    @NotNull
    public String toString() {
        return "" + this.hand + this.hitbox + this.distanceSquared;
    }

    public final double getDistanceSquared() {
        return this.distanceSquared;
    }

    @NotNull
    public final ItemViewModelModuleHandHitbox getHitbox() {
        return this.hitbox;
    }

    @NotNull
    public final Hand component1() {
        return this.hand;
    }

    @NotNull
    public final Hand getHand() {
        return this.hand;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Hand var1, @NotNull ItemViewModelModuleHandHitbox var2, double var3) {

        Intrinsics.checkNotNullParameter(var1, "hand");
        Intrinsics.checkNotNullParameter(var2, "hitbox");

        return null;
    }

    private ItemViewModelModuleHandHitTarget(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Hand var1,
            @NotNull ItemViewModelModuleHandHitbox var2,
            double var3) {
        super();
        this.hand = var1;
        this.hitbox = var2;
        this.distanceSquared = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ItemViewModelModuleHandHitTarget copy$default(
            ItemViewModelModuleHandHitTarget itemViewModelModuleHandHitTarget,
            Hand hand,
            ItemViewModelModuleHandHitbox itemViewModelModuleHandHitbox,
            double d,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            hand = itemViewModelModuleHandHitTarget.hand;
        }
        if ((n & 2) != 0) {
            itemViewModelModuleHandHitbox = itemViewModelModuleHandHitTarget.hitbox;
        }
        if ((n & 4) != 0) {
            d = itemViewModelModuleHandHitTarget.distanceSquared;
        }
        return itemViewModelModuleHandHitTarget.copy(hand, itemViewModelModuleHandHitbox, d);
    }
}
