package kotakbaz.rain.module.modules.render;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TargetESPModuleRingSweepState {
    private final double trailOffset;
    private final double leadingEdgeY;

    public final double getLeadingEdgeY() {
        return this.leadingEdgeY;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TargetESPModuleRingSweepState var2)) {
            return false;
        } else {
            return Double.compare(this.leadingEdgeY, var2.leadingEdgeY) != 0
                    ? false
                    : Double.compare(this.trailOffset, var2.trailOffset) == 0;
        }
    }

    public final double component1() {
        return this.leadingEdgeY;
    }

    @NotNull
    public String toString() {
        return "" + this.leadingEdgeY + this.trailOffset;
    }

    @NotNull
    public final TargetESPModuleRingSweepState copy(double var1, double var3) {
        return new TargetESPModuleRingSweepState(var1, var3);
    }

    public final double getTrailOffset() {
        return this.trailOffset;
    }

    public final double component2() {
        return this.trailOffset;
    }

    public int hashCode() {
        int var1 = Double.hashCode(this.leadingEdgeY);
        return var1 * 31 + Double.hashCode(this.trailOffset);
    }

    public TargetESPModuleRingSweepState(double var1, double var3) {
        this.leadingEdgeY = var1;
        this.trailOffset = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TargetESPModuleRingSweepState copy$default(
            TargetESPModuleRingSweepState targetESPModuleRingSweepState,
            double d,
            double d2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            d = targetESPModuleRingSweepState.leadingEdgeY;
        }
        if ((n & 2) != 0) {
            d2 = targetESPModuleRingSweepState.trailOffset;
        }
        return targetESPModuleRingSweepState.copy(d, d2);
    }
}
