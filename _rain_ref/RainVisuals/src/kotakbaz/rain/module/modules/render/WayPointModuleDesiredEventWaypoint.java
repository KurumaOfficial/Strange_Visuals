package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.BlockPos;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WayPointModuleDesiredEventWaypoint {
    @NotNull private final BlockPos pos;
    @NotNull private final String name;

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final BlockPos getPos() {
        return this.pos;
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        return var1 * 31 + this.pos.hashCode();
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof WayPointModuleDesiredEventWaypoint var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.name, var2.name)
                    ? false
                    : Intrinsics.areEqual(this.pos, var2.pos);
        }
    }

    @NotNull
    public String toString() {
        return this.name + this.pos;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final WayPointModuleDesiredEventWaypoint copy(
            @NotNull String var1, @NotNull BlockPos var2) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "pos");
        return new WayPointModuleDesiredEventWaypoint(var1, var2);
    }

    @NotNull
    public final BlockPos component2() {
        return this.pos;
    }

    public WayPointModuleDesiredEventWaypoint(@NotNull String var1, @NotNull BlockPos var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull BlockPos var2) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "pos");

        return null;
    }

    private WayPointModuleDesiredEventWaypoint(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, @NotNull BlockPos var2) {
        super();
        this.name = var1;
        this.pos = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ WayPointModuleDesiredEventWaypoint copy$default(
            WayPointModuleDesiredEventWaypoint wayPointModuleDesiredEventWaypoint,
            String string,
            BlockPos blockPos,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = wayPointModuleDesiredEventWaypoint.name;
        }
        if ((n & 2) != 0) {
            blockPos = wayPointModuleDesiredEventWaypoint.pos;
        }
        return wayPointModuleDesiredEventWaypoint.copy(string, blockPos);
    }
}
