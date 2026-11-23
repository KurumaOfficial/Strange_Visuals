package kotakbaz.rain.module.modules.render;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ItemViewModelModuleHandHitbox {
    private final double bottom;
    private final double left;
    private final double right;
    private final double top;

    public final boolean contains(double var1, double var3) {
        double var5 = this.left;
        if (var1 <= this.right ? var5 <= var1 : false) {
            var5 = this.top;
            if (var3 <= this.bottom ? var5 <= var3 : false) {
                return true;
            }
        }

        return false;
    }

    public final double component2() {
        return this.top;
    }

    public ItemViewModelModuleHandHitbox(double var1, double var3, double var5, double var7) {
        this.left = var1;
        this.top = var3;
        this.right = var5;
        this.bottom = var7;
    }

    public final double component4() {
        return this.bottom;
    }

    public final double component1() {
        return this.left;
    }

    public final double getLeft() {
        return this.left;
    }

    public final double getTop() {
        return this.top;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ItemViewModelModuleHandHitbox var2)) {
            return false;
        } else if (Double.compare(this.left, var2.left) != 0) {
            return false;
        } else if (Double.compare(this.top, var2.top) != 0) {
            return false;
        } else {
            return Double.compare(this.right, var2.right) != 0
                    ? false
                    : Double.compare(this.bottom, var2.bottom) == 0;
        }
    }

    @NotNull
    public final ItemViewModelModuleHandHitbox copy(
            double var1, double var3, double var5, double var7) {
        return new ItemViewModelModuleHandHitbox(var1, var3, var5, var7);
    }

    public final double getBottom() {
        return this.bottom;
    }

    public final double getCenterY() {
        return (this.top + this.bottom) * 0.5;
    }

    public int hashCode() {
        int var1 = Double.hashCode(this.left);
        var1 = var1 * 31 + Double.hashCode(this.top);
        var1 = var1 * 31 + Double.hashCode(this.right);
        return var1 * 31 + Double.hashCode(this.bottom);
    }

    @NotNull
    public String toString() {
        return "" + this.left + this.top + this.right + this.bottom;
    }

    public final double component3() {
        return this.right;
    }

    public final double getCenterX() {
        return (this.left + this.right) * 0.5;
    }

    public final double getRight() {
        return this.right;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ItemViewModelModuleHandHitbox copy$default(
            ItemViewModelModuleHandHitbox itemViewModelModuleHandHitbox,
            double d,
            double d2,
            double d3,
            double d4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            d = itemViewModelModuleHandHitbox.left;
        }
        if ((n & 2) != 0) {
            d2 = itemViewModelModuleHandHitbox.top;
        }
        if ((n & 4) != 0) {
            d3 = itemViewModelModuleHandHitbox.right;
        }
        if ((n & 8) != 0) {
            d4 = itemViewModelModuleHandHitbox.bottom;
        }
        return itemViewModelModuleHandHitbox.copy(d, d2, d3, d4);
    }
}
