package kotakbaz.rain.module.modules.render.predicts;

import kotakbaz.rain.render.entity.ProjectilePhysics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProjectileLaunch {
    private final double speed;
    @NotNull private final Vec3d direction;
    @NotNull private final ProjectilePhysics projectile;
    @NotNull private final Vec3d origin;
    @NotNull private final Vec3d inheritedMovement;

    public int hashCode() {
        int var1 = this.origin.hashCode();
        var1 = var1 * 31 + this.direction.hashCode();
        var1 = var1 * 31 + this.projectile.hashCode();
        var1 = var1 * 31 + Double.hashCode(this.speed);
        return var1 * 31 + this.inheritedMovement.hashCode();
    }

    public final double component4() {
        return this.speed;
    }

    @NotNull
    public final ProjectileLaunch copy(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            @NotNull ProjectilePhysics var3,
            double var4,
            @NotNull Vec3d var6) {
        Intrinsics.checkNotNullParameter(var1, "origin");
        Intrinsics.checkNotNullParameter(var2, "direction");
        Intrinsics.checkNotNullParameter(var3, "projectile");
        Intrinsics.checkNotNullParameter(var6, "inheritedMovement");
        return new ProjectileLaunch(var1, var2, var3, var4, var6);
    }

    @NotNull
    public final Vec3d getDirection() {
        return this.direction;
    }

    @NotNull
    public final ProjectilePhysics getProjectile() {
        return this.projectile;
    }

    public final double getSpeed() {
        return this.speed;
    }

    @NotNull
    public final ProjectilePhysics component3() {
        return this.projectile;
    }

    @NotNull
    public final Vec3d component2() {
        return this.direction;
    }

    @NotNull
    public final Vec3d getInheritedMovement() {
        return this.inheritedMovement;
    }

    @NotNull
    public final Vec3d component5() {
        return this.inheritedMovement;
    }

    @NotNull
    public final Vec3d component1() {
        return this.origin;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ProjectileLaunch var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.origin, var2.origin)) {
            return false;
        } else if (!Intrinsics.areEqual(this.direction, var2.direction)) {
            return false;
        } else if (this.projectile != var2.projectile) {
            return false;
        } else {
            return Double.compare(this.speed, var2.speed) != 0
                    ? false
                    : Intrinsics.areEqual(this.inheritedMovement, var2.inheritedMovement);
        }
    }

    @NotNull
    public String toString() {
        return ""
                + this.origin
                + this.direction
                + this.projectile
                + this.speed
                + this.inheritedMovement;
    }

    @NotNull
    public final Vec3d getOrigin() {
        return this.origin;
    }

    public ProjectileLaunch(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            @NotNull ProjectilePhysics var3,
            double var4,
            @NotNull Vec3d var6) {
        this(prepareConstructor1(var1, var2, var3, var4, var6), var1, var2, var3, var4, var6);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            @NotNull ProjectilePhysics var3,
            double var4,
            @NotNull Vec3d var6) {

        Intrinsics.checkNotNullParameter(var1, "origin");
        Intrinsics.checkNotNullParameter(var2, "direction");
        Intrinsics.checkNotNullParameter(var3, "projectile");
        Intrinsics.checkNotNullParameter(var6, "inheritedMovement");

        return null;
    }

    private ProjectileLaunch(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            @NotNull ProjectilePhysics var3,
            double var4,
            @NotNull Vec3d var6) {
        super();
        this.origin = var1;
        this.direction = var2;
        this.projectile = var3;
        this.speed = var4;
        this.inheritedMovement = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ProjectileLaunch copy$default(
            ProjectileLaunch projectileLaunch,
            Vec3d vec3d,
            Vec3d vec3d2,
            ProjectilePhysics projectilePhysics,
            double d,
            Vec3d vec3d3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            vec3d = projectileLaunch.origin;
        }
        if ((n & 2) != 0) {
            vec3d2 = projectileLaunch.direction;
        }
        if ((n & 4) != 0) {
            projectilePhysics = projectileLaunch.projectile;
        }
        if ((n & 8) != 0) {
            d = projectileLaunch.speed;
        }
        if ((n & 0x10) != 0) {
            vec3d3 = projectileLaunch.inheritedMovement;
        }
        return projectileLaunch.copy(vec3d, vec3d2, projectilePhysics, d, vec3d3);
    }

    public /* synthetic */ ProjectileLaunch(
            Vec3d vec3d,
            Vec3d vec3d2,
            ProjectilePhysics projectilePhysics,
            double d,
            Vec3d vec3d3,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                vec3d,
                vec3d2,
                projectilePhysics,
                (((n & 8) != 0) ? (d = projectilePhysics.getSpeed()) : d),
                (((n & 0x10) != 0) ? (vec3d3 = recoveredCheckedDefault_1()) : vec3d3));
    }

    private static Vec3d recoveredCheckedDefault_1() {
        Vec3d vec3d4 = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(vec3d4, "ZERO");
        return vec3d4;
    }
}
