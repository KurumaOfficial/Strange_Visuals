package kotakbaz.rain.waypoint;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventDelayParserLineCoordinates implements FunTimeEventDelayParserLine {
    private final int y;
    private final int z;
    private final int x;

    public final int component3() {
        return this.z;
    }

    public final int component1() {
        return this.x;
    }

    @NotNull
    public String toString() {
        return "" + this.x + this.y + this.z;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FunTimeEventDelayParserLineCoordinates var2)) {
            return false;
        } else if (this.x != var2.x) {
            return false;
        } else {
            return this.y != var2.y ? false : this.z == var2.z;
        }
    }

    @NotNull
    public final FunTimeEventDelayParserLineCoordinates copy(int var1, int var2, int var3) {
        return new FunTimeEventDelayParserLineCoordinates(var1, var2, var3);
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.x);
        var1 = var1 * 31 + Integer.hashCode(this.y);
        return var1 * 31 + Integer.hashCode(this.z);
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public FunTimeEventDelayParserLineCoordinates(int var1, int var2, int var3) {
        this.x = var1;
        this.y = var2;
        this.z = var3;
    }

    public final int component2() {
        return this.y;
    }

    public final int getZ() {
        return this.z;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventDelayParserLineCoordinates copy$default(
            FunTimeEventDelayParserLineCoordinates funTimeEventDelayParserLineCoordinates,
            int n,
            int n2,
            int n3,
            int n4,
            Object object) {
        if ((n4 & 1) != 0) {
            n = funTimeEventDelayParserLineCoordinates.x;
        }
        if ((n4 & 2) != 0) {
            n2 = funTimeEventDelayParserLineCoordinates.y;
        }
        if ((n4 & 4) != 0) {
            n3 = funTimeEventDelayParserLineCoordinates.z;
        }
        return funTimeEventDelayParserLineCoordinates.copy(n, n2, n3);
    }
}
