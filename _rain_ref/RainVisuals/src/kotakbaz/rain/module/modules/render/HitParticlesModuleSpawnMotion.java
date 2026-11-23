package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HitParticlesModuleSpawnMotion {
    private final float lifeTimeMultiplier;
    private final double gravityMultiplier;
    private final double restitution;
    @NotNull private final Vec3d direction;
    @NotNull private final Vec3d velocity;
    private final double drag;
    private final double fadeStart;
    private final float angularVelocity;
    private final double shrinkAmount;

    public final double component4() {
        return this.gravityMultiplier;
    }

    public final float getLifeTimeMultiplier() {
        return this.lifeTimeMultiplier;
    }

    @NotNull
    public String toString() {
        return ""
                + this.direction
                + this.velocity
                + this.drag
                + this.gravityMultiplier
                + this.lifeTimeMultiplier
                + this.fadeStart
                + this.shrinkAmount
                + this.restitution
                + this.angularVelocity;
    }

    public HitParticlesModuleSpawnMotion(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            double var3,
            double var5,
            float var7,
            double var8,
            double var10,
            double var12,
            float var14) {
        this(
                prepareConstructor1(var1, var2, var3, var5, var7, var8, var10, var12, var14),
                var1,
                var2,
                var3,
                var5,
                var7,
                var8,
                var10,
                var12,
                var14);
    }

    @NotNull
    public final HitParticlesModuleSpawnMotion copy(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            double var3,
            double var5,
            float var7,
            double var8,
            double var10,
            double var12,
            float var14) {
        Intrinsics.checkNotNullParameter(var1, "direction");
        Intrinsics.checkNotNullParameter(var2, "velocity");
        return new HitParticlesModuleSpawnMotion(
                var1, var2, var3, var5, var7, var8, var10, var12, var14);
    }

    public final float getAngularVelocity() {
        return this.angularVelocity;
    }

    public final double component6() {
        return this.fadeStart;
    }

    public final double component7() {
        return this.shrinkAmount;
    }

    @NotNull
    public final Vec3d getVelocity() {
        return this.velocity;
    }

    public final double component8() {
        return this.restitution;
    }

    public final float component5() {
        return this.lifeTimeMultiplier;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HitParticlesModuleSpawnMotion var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.direction, var2.direction)) {
            return false;
        } else if (!Intrinsics.areEqual(this.velocity, var2.velocity)) {
            return false;
        } else if (Double.compare(this.drag, var2.drag) != 0) {
            return false;
        } else if (Double.compare(this.gravityMultiplier, var2.gravityMultiplier) != 0) {
            return false;
        } else if (Float.compare(this.lifeTimeMultiplier, var2.lifeTimeMultiplier) != 0) {
            return false;
        } else if (Double.compare(this.fadeStart, var2.fadeStart) != 0) {
            return false;
        } else if (Double.compare(this.shrinkAmount, var2.shrinkAmount) != 0) {
            return false;
        } else {
            return Double.compare(this.restitution, var2.restitution) != 0
                    ? false
                    : Float.compare(this.angularVelocity, var2.angularVelocity) == 0;
        }
    }

    public int hashCode() {
        int var1 = this.direction.hashCode();
        var1 = var1 * 31 + this.velocity.hashCode();
        var1 = var1 * 31 + Double.hashCode(this.drag);
        var1 = var1 * 31 + Double.hashCode(this.gravityMultiplier);
        var1 = var1 * 31 + Float.hashCode(this.lifeTimeMultiplier);
        var1 = var1 * 31 + Double.hashCode(this.fadeStart);
        var1 = var1 * 31 + Double.hashCode(this.shrinkAmount);
        var1 = var1 * 31 + Double.hashCode(this.restitution);
        return var1 * 31 + Float.hashCode(this.angularVelocity);
    }

    @NotNull
    public final Vec3d component1() {
        return this.direction;
    }

    @NotNull
    public final Vec3d getDirection() {
        return this.direction;
    }

    public final double getShrinkAmount() {
        return this.shrinkAmount;
    }

    public final double getFadeStart() {
        return this.fadeStart;
    }

    @NotNull
    public final Vec3d component2() {
        return this.velocity;
    }

    public final double getRestitution() {
        return this.restitution;
    }

    public final double getDrag() {
        return this.drag;
    }

    public final double getGravityMultiplier() {
        return this.gravityMultiplier;
    }

    public final float component9() {
        return this.angularVelocity;
    }

    public final double component3() {
        return this.drag;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            double var3,
            double var5,
            float var7,
            double var8,
            double var10,
            double var12,
            float var14) {

        Intrinsics.checkNotNullParameter(var1, "direction");
        Intrinsics.checkNotNullParameter(var2, "velocity");

        return null;
    }

    private HitParticlesModuleSpawnMotion(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            double var3,
            double var5,
            float var7,
            double var8,
            double var10,
            double var12,
            float var14) {
        super();
        this.direction = var1;
        this.velocity = var2;
        this.drag = var3;
        this.gravityMultiplier = var5;
        this.lifeTimeMultiplier = var7;
        this.fadeStart = var8;
        this.shrinkAmount = var10;
        this.restitution = var12;
        this.angularVelocity = var14;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HitParticlesModuleSpawnMotion copy$default(
            HitParticlesModuleSpawnMotion hitParticlesModuleSpawnMotion,
            Vec3d vec3d,
            Vec3d vec3d2,
            double d,
            double d2,
            float f,
            double d3,
            double d4,
            double d5,
            float f2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            vec3d = hitParticlesModuleSpawnMotion.direction;
        }
        if ((n & 2) != 0) {
            vec3d2 = hitParticlesModuleSpawnMotion.velocity;
        }
        if ((n & 4) != 0) {
            d = hitParticlesModuleSpawnMotion.drag;
        }
        if ((n & 8) != 0) {
            d2 = hitParticlesModuleSpawnMotion.gravityMultiplier;
        }
        if ((n & 0x10) != 0) {
            f = hitParticlesModuleSpawnMotion.lifeTimeMultiplier;
        }
        if ((n & 0x20) != 0) {
            d3 = hitParticlesModuleSpawnMotion.fadeStart;
        }
        if ((n & 0x40) != 0) {
            d4 = hitParticlesModuleSpawnMotion.shrinkAmount;
        }
        if ((n & 0x80) != 0) {
            d5 = hitParticlesModuleSpawnMotion.restitution;
        }
        if ((n & 0x100) != 0) {
            f2 = hitParticlesModuleSpawnMotion.angularVelocity;
        }
        return hitParticlesModuleSpawnMotion.copy(vec3d, vec3d2, d, d2, f, d3, d4, d5, f2);
    }
}
