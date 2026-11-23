package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TrailsModuleTrailPoint {
    private final int alpha;
    @NotNull private final Vec3d position;

    @NotNull
    public final Vec3d component1() {
        return this.position;
    }

    public int hashCode() {
        int var1 = this.position.hashCode();
        return var1 * 31 + Integer.hashCode(this.alpha);
    }

    @NotNull
    public final TrailsModuleTrailPoint copy(@NotNull Vec3d var1, int var2) {
        Intrinsics.checkNotNullParameter(var1, "position");
        return new TrailsModuleTrailPoint(var1, var2);
    }

    @NotNull
    public final Vec3d getPosition() {
        return this.position;
    }

    @NotNull
    public String toString() {
        return "" + this.position + this.alpha;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TrailsModuleTrailPoint var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.position, var2.position)
                    ? false
                    : this.alpha == var2.alpha;
        }
    }

    public final int getAlpha() {
        return this.alpha;
    }

    public TrailsModuleTrailPoint(@NotNull Vec3d var1, int var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public final int component2() {
        return this.alpha;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull Vec3d var1, int var2) {

        Intrinsics.checkNotNullParameter(var1, "position");

        return null;
    }

    private TrailsModuleTrailPoint(
            ConstructorPrelude1 constructorPrelude, @NotNull Vec3d var1, int var2) {
        super();
        this.position = var1;
        this.alpha = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TrailsModuleTrailPoint copy$default(
            TrailsModuleTrailPoint trailsModuleTrailPoint,
            Vec3d vec3d,
            int n,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            vec3d = trailsModuleTrailPoint.position;
        }
        if ((n2 & 2) != 0) {
            n = trailsModuleTrailPoint.alpha;
        }
        return trailsModuleTrailPoint.copy(vec3d, n);
    }
}
