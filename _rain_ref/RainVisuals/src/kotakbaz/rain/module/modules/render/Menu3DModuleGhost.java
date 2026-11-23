package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Menu3DModuleGhost {
    private final long startedAtNanos;
    @NotNull private final Menu3DModulePlacement placement;
    private final long holdNanos;
    private final long fadeNanos;

    public final long component4() {
        return this.fadeNanos;
    }

    public final long getFadeNanos() {
        return this.fadeNanos;
    }

    public Menu3DModuleGhost(@NotNull Menu3DModulePlacement var1, long var2, long var4, long var6) {
        this(prepareConstructor1(var1, var2, var4, var6), var1, var2, var4, var6);
    }

    public final long component2() {
        return this.startedAtNanos;
    }

    public final long component3() {
        return this.holdNanos;
    }

    public int hashCode() {
        int var1 = this.placement.hashCode();
        var1 = var1 * 31 + Long.hashCode(this.startedAtNanos);
        var1 = var1 * 31 + Long.hashCode(this.holdNanos);
        return var1 * 31 + Long.hashCode(this.fadeNanos);
    }

    public final long getHoldNanos() {
        return this.holdNanos;
    }

    @NotNull
    public final Menu3DModulePlacement getPlacement() {
        return this.placement;
    }

    public final long getStartedAtNanos() {
        return this.startedAtNanos;
    }

    @NotNull
    public final Menu3DModulePlacement component1() {
        return this.placement;
    }

    @NotNull
    public final Menu3DModuleGhost copy(
            @NotNull Menu3DModulePlacement var1, long var2, long var4, long var6) {
        Intrinsics.checkNotNullParameter(var1, "placement");
        return new Menu3DModuleGhost(var1, var2, var4, var6);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof Menu3DModuleGhost var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.placement, var2.placement)) {
            return false;
        } else if (this.startedAtNanos != var2.startedAtNanos) {
            return false;
        } else {
            return this.holdNanos != var2.holdNanos ? false : this.fadeNanos == var2.fadeNanos;
        }
    }

    public final float alpha(long var1) {
        long var3 = RangesKt.coerceAtLeast(var1 - this.startedAtNanos, 0L);
        if (var3 <= this.holdNanos) {
            return 1.0F;
        }

        float var5 =
                (float)
                        RangesKt.coerceIn(
                                (double) (var3 - this.holdNanos) / this.fadeNanos, 0.0, 1.0);
        float var6 = var5 * var5 * (3.0F - 2.0F * var5);
        return 1.0F - var6;
    }

    @NotNull
    public String toString() {
        return "" + this.placement + this.startedAtNanos + this.holdNanos + this.fadeNanos;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Menu3DModulePlacement var1, long var2, long var4, long var6) {

        Intrinsics.checkNotNullParameter(var1, "placement");

        return null;
    }

    private Menu3DModuleGhost(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Menu3DModulePlacement var1,
            long var2,
            long var4,
            long var6) {
        super();
        this.placement = var1;
        this.startedAtNanos = var2;
        this.holdNanos = var4;
        this.fadeNanos = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ Menu3DModuleGhost copy$default(
            Menu3DModuleGhost menu3DModuleGhost,
            Menu3DModulePlacement menu3DModulePlacement,
            long l,
            long l2,
            long l3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            menu3DModulePlacement = menu3DModuleGhost.placement;
        }
        if ((n & 2) != 0) {
            l = menu3DModuleGhost.startedAtNanos;
        }
        if ((n & 4) != 0) {
            l2 = menu3DModuleGhost.holdNanos;
        }
        if ((n & 8) != 0) {
            l3 = menu3DModuleGhost.fadeNanos;
        }
        return menu3DModuleGhost.copy(menu3DModulePlacement, l, l2, l3);
    }
}
