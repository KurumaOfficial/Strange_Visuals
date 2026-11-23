package kotakbaz.rain.module.modules.render.predicts;

import kotakbaz.rain.render.entity.TrajectoryImpactType;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TrajectoryImpact {
    @Nullable private final LivingEntity target;
    @NotNull private final TrajectoryImpactType type;
    @NotNull private final Vec3d position;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TrajectoryImpact var2)) {
            return false;
        } else if (this.type != var2.type) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.position, var2.position)
                    ? false
                    : Intrinsics.areEqual(this.target, var2.target);
        }
    }

    @NotNull
    public final Vec3d component2() {
        return this.position;
    }

    public TrajectoryImpact(
            @NotNull TrajectoryImpactType var1, @NotNull Vec3d var2, @Nullable LivingEntity var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final TrajectoryImpact copy(
            @NotNull TrajectoryImpactType var1, @NotNull Vec3d var2, @Nullable LivingEntity var3) {
        Intrinsics.checkNotNullParameter(var1, "type");
        Intrinsics.checkNotNullParameter(var2, "position");
        return new TrajectoryImpact(var1, var2, var3);
    }

    @Nullable
    public final LivingEntity getTarget() {
        return this.target;
    }

    @Nullable
    public final LivingEntity component3() {
        return this.target;
    }

    @NotNull
    public final Vec3d getPosition() {
        return this.position;
    }

    @NotNull
    public final TrajectoryImpactType getType() {
        return this.type;
    }

    @NotNull
    public String toString() {
        return "" + this.type + this.position + this.target;
    }

    @NotNull
    public final TrajectoryImpactType component1() {
        return this.type;
    }

    public int hashCode() {
        int var1 = this.type.hashCode();
        var1 = var1 * 31 + this.position.hashCode();
        return var1 * 31 + (this.target == null ? 0 : this.target.hashCode());
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull TrajectoryImpactType var1, @NotNull Vec3d var2, @Nullable LivingEntity var3) {

        Intrinsics.checkNotNullParameter(var1, "type");
        Intrinsics.checkNotNullParameter(var2, "position");

        return null;
    }

    private TrajectoryImpact(
            ConstructorPrelude1 constructorPrelude,
            @NotNull TrajectoryImpactType var1,
            @NotNull Vec3d var2,
            @Nullable LivingEntity var3) {
        super();
        this.type = var1;
        this.position = var2;
        this.target = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ TrajectoryImpact(
            TrajectoryImpactType trajectoryImpactType,
            Vec3d vec3d,
            LivingEntity livingEntity,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(trajectoryImpactType, vec3d, (((n & 4) != 0) ? (livingEntity = null) : livingEntity));
    }

    public static /* synthetic */ TrajectoryImpact copy$default(
            TrajectoryImpact trajectoryImpact,
            TrajectoryImpactType trajectoryImpactType,
            Vec3d vec3d,
            LivingEntity livingEntity,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            trajectoryImpactType = trajectoryImpact.type;
        }
        if ((n & 2) != 0) {
            vec3d = trajectoryImpact.position;
        }
        if ((n & 4) != 0) {
            livingEntity = trajectoryImpact.target;
        }
        return trajectoryImpact.copy(trajectoryImpactType, vec3d, livingEntity);
    }
}
