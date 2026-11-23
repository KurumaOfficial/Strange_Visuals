package kotakbaz.rain.module.modules.render.predicts;

import kotakbaz.rain.render.entity.TrajectoryImpactType;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class TrajectoryPrediction {
    @NotNull private final List<Vec3d> points;
    @NotNull private final TrajectoryImpact impact;

    @NotNull
    public String toString() {
        return "" + this.points + this.impact;
    }

    @NotNull
    public final TrajectoryPrediction copy(
            @NotNull List<? extends Vec3d> var1, @NotNull TrajectoryImpact var2) {
        Intrinsics.checkNotNullParameter(var1, "points");
        Intrinsics.checkNotNullParameter(var2, "impact");
        return new TrajectoryPrediction(var1, var2);
    }

    @NotNull
    public final TrajectoryImpact component2() {
        return this.impact;
    }

    public final boolean getHitsTarget() {
        return this.impact.getType() == TrajectoryImpactType.ENTITY
                && this.impact.getTarget() != null;
    }

    public int hashCode() {
        int var1 = this.points.hashCode();
        return var1 * 31 + this.impact.hashCode();
    }

    public TrajectoryPrediction(
            @NotNull List<? extends Vec3d> var1, @NotNull TrajectoryImpact var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final TrajectoryImpact getImpact() {
        return this.impact;
    }

    @NotNull
    public final List<Vec3d> getPoints() {
        return this.points;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TrajectoryPrediction var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.points, var2.points)
                    ? false
                    : Intrinsics.areEqual(this.impact, var2.impact);
        }
    }

    @NotNull
    public final List<Vec3d> component1() {
        return this.points;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull List<? extends Vec3d> var1, @NotNull TrajectoryImpact var2) {

        Intrinsics.checkNotNullParameter(var1, "points");
        Intrinsics.checkNotNullParameter(var2, "impact");

        return null;
    }

    private TrajectoryPrediction(
            ConstructorPrelude1 constructorPrelude,
            @NotNull List<? extends Vec3d> var1,
            @NotNull TrajectoryImpact var2) {
        super();
        this.points = (List) var1;
        this.impact = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TrajectoryPrediction copy$default(
            TrajectoryPrediction trajectoryPrediction,
            List list,
            TrajectoryImpact trajectoryImpact,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            list = trajectoryPrediction.points;
        }
        if ((n & 2) != 0) {
            trajectoryImpact = trajectoryPrediction.impact;
        }
        return trajectoryPrediction.copy(list, trajectoryImpact);
    }
}
