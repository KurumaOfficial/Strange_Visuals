package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TracesModuleTrailPoint {
    @NotNull private final Vec3d position;
    private final float yaw;
    private final long time;

    public int hashCode() {
        int var1 = this.position.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.yaw);
        return var1 * 31 + Long.hashCode(this.time);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TracesModuleTrailPoint var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.position, var2.position)) {
            return false;
        } else {
            return Float.compare(this.yaw, var2.yaw) != 0 ? false : this.time == var2.time;
        }
    }

    public final float component2() {
        return this.yaw;
    }

    public TracesModuleTrailPoint(@NotNull Vec3d var1, float var2, long var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final TracesModuleTrailPoint copy(@NotNull Vec3d var1, float var2, long var3) {
        Intrinsics.checkNotNullParameter(var1, "position");
        return new TracesModuleTrailPoint(var1, var2, var3);
    }

    @NotNull
    public final Vec3d getPosition() {
        return this.position;
    }

    public final long component3() {
        return this.time;
    }

    public final float getYaw() {
        return this.yaw;
    }

    @NotNull
    public String toString() {
        return "" + this.position + this.yaw + this.time;
    }

    @NotNull
    public final Vec3d component1() {
        return this.position;
    }

    public final long getTime() {
        return this.time;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Vec3d var1, float var2, long var3) {

        Intrinsics.checkNotNullParameter(var1, "position");

        return null;
    }

    private TracesModuleTrailPoint(
            ConstructorPrelude1 constructorPrelude, @NotNull Vec3d var1, float var2, long var3) {
        super();
        this.position = var1;
        this.yaw = var2;
        this.time = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TracesModuleTrailPoint copy$default(
            TracesModuleTrailPoint tracesModuleTrailPoint,
            Vec3d vec3d,
            float f,
            long l,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            vec3d = tracesModuleTrailPoint.position;
        }
        if ((n & 2) != 0) {
            f = tracesModuleTrailPoint.yaw;
        }
        if ((n & 4) != 0) {
            l = tracesModuleTrailPoint.time;
        }
        return tracesModuleTrailPoint.copy(vec3d, f, l);
    }
}
