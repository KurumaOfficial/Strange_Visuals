package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.BlockPos;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WayPointModuleDetectedEvent {
    @NotNull private final String name;
    @NotNull private final BlockPos pos;

    @NotNull
    public final WayPointModuleDetectedEvent copy(@NotNull String var1, @NotNull BlockPos var2) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "pos");
        return new WayPointModuleDetectedEvent(var1, var2);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public WayPointModuleDetectedEvent(@NotNull String var1, @NotNull BlockPos var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final BlockPos getPos() {
        return this.pos;
    }

    @NotNull
    public final BlockPos component2() {
        return this.pos;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof WayPointModuleDetectedEvent var2)) {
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

    public int hashCode() {
        int var1 = this.name.hashCode();
        return var1 * 31 + this.pos.hashCode();
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull BlockPos var2) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "pos");

        return null;
    }

    private WayPointModuleDetectedEvent(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, @NotNull BlockPos var2) {
        super();
        this.name = var1;
        this.pos = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ WayPointModuleDetectedEvent copy$default(
            WayPointModuleDetectedEvent wayPointModuleDetectedEvent,
            String string,
            BlockPos blockPos,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = wayPointModuleDetectedEvent.name;
        }
        if ((n & 2) != 0) {
            blockPos = wayPointModuleDetectedEvent.pos;
        }
        return wayPointModuleDetectedEvent.copy(string, blockPos);
    }
}
