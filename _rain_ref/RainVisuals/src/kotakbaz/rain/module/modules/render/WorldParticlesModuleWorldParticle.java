package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WorldParticlesModuleWorldParticle {
    @NotNull private Vec3d velocity;
    private float rotation;
    private long lastRetargetAtNanos;
    private float alpha;
    private final double driftPhase;
    private float angularVelocity;
    private final long createdAtNanos;
    private final float baseSize;
    @NotNull private Vec3d position;
    private float size;
    @NotNull private Vec3d target;

    public final float component10() {
        return this.alpha;
    }

    public final void setRotation(float var1) {
        this.rotation = var1;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float component11() {
        return this.size;
    }

    public int hashCode() {
        int var1 = this.position.hashCode();
        var1 = var1 * 31 + this.target.hashCode();
        var1 = var1 * 31 + this.velocity.hashCode();
        var1 = var1 * 31 + Long.hashCode(this.createdAtNanos);
        var1 = var1 * 31 + Long.hashCode(this.lastRetargetAtNanos);
        var1 = var1 * 31 + Float.hashCode(this.baseSize);
        var1 = var1 * 31 + Double.hashCode(this.driftPhase);
        var1 = var1 * 31 + Float.hashCode(this.rotation);
        var1 = var1 * 31 + Float.hashCode(this.angularVelocity);
        var1 = var1 * 31 + Float.hashCode(this.alpha);
        return var1 * 31 + Float.hashCode(this.size);
    }

    public final float getBaseSize() {
        return this.baseSize;
    }

    @NotNull
    public final Vec3d getPosition() {
        return this.position;
    }

    public final void setAlpha(float var1) {
        this.alpha = var1;
    }

    public final float component8() {
        return this.rotation;
    }

    public final void setSize(float var1) {
        this.size = var1;
    }

    public final void setPosition(@NotNull Vec3d var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.position = var1;
    }

    public final void setAngularVelocity(float var1) {
        this.angularVelocity = var1;
    }

    public final long getCreatedAtNanos() {
        return this.createdAtNanos;
    }

    public final float getSize() {
        return this.size;
    }

    @NotNull
    public final Vec3d component1() {
        return this.position;
    }

    public final double component7() {
        return this.driftPhase;
    }

    public final void setTarget(@NotNull Vec3d var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.target = var1;
    }

    public final float component9() {
        return this.angularVelocity;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final double getDriftPhase() {
        return this.driftPhase;
    }

    public final void setLastRetargetAtNanos(long var1) {
        this.lastRetargetAtNanos = var1;
    }

    public final float getAngularVelocity() {
        return this.angularVelocity;
    }

    public final long getLastRetargetAtNanos() {
        return this.lastRetargetAtNanos;
    }

    public final void setVelocity(@NotNull Vec3d var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.velocity = var1;
    }

    public WorldParticlesModuleWorldParticle(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            @NotNull Vec3d var3,
            long var4,
            long var6,
            float var8,
            double var9,
            float var11,
            float var12,
            float var13,
            float var14) {
        this(
                prepareConstructor1(
                        var1, var2, var3, var4, var6, var8, var9, var11, var12, var13, var14),
                var1,
                var2,
                var3,
                var4,
                var6,
                var8,
                var9,
                var11,
                var12,
                var13,
                var14);
    }

    public final long component4() {
        return this.createdAtNanos;
    }

    @NotNull
    public String toString() {
        return ""
                + this.position
                + this.target
                + this.velocity
                + this.createdAtNanos
                + this.lastRetargetAtNanos
                + this.baseSize
                + this.driftPhase
                + this.rotation
                + this.angularVelocity
                + this.alpha
                + this.size;
    }

    @NotNull
    public final Vec3d getTarget() {
        return this.target;
    }

    public final float component6() {
        return this.baseSize;
    }

    @NotNull
    public final Vec3d component2() {
        return this.target;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof WorldParticlesModuleWorldParticle var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.position, var2.position)) {
            return false;
        } else if (!Intrinsics.areEqual(this.target, var2.target)) {
            return false;
        } else if (!Intrinsics.areEqual(this.velocity, var2.velocity)) {
            return false;
        } else if (this.createdAtNanos != var2.createdAtNanos) {
            return false;
        } else if (this.lastRetargetAtNanos != var2.lastRetargetAtNanos) {
            return false;
        } else if (Float.compare(this.baseSize, var2.baseSize) != 0) {
            return false;
        } else if (Double.compare(this.driftPhase, var2.driftPhase) != 0) {
            return false;
        } else if (Float.compare(this.rotation, var2.rotation) != 0) {
            return false;
        } else if (Float.compare(this.angularVelocity, var2.angularVelocity) != 0) {
            return false;
        } else {
            return Float.compare(this.alpha, var2.alpha) != 0
                    ? false
                    : Float.compare(this.size, var2.size) == 0;
        }
    }

    @NotNull
    public final Vec3d component3() {
        return this.velocity;
    }

    @NotNull
    public final WorldParticlesModuleWorldParticle copy(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            @NotNull Vec3d var3,
            long var4,
            long var6,
            float var8,
            double var9,
            float var11,
            float var12,
            float var13,
            float var14) {
        Intrinsics.checkNotNullParameter(var1, "position");
        Intrinsics.checkNotNullParameter(var2, "target");
        Intrinsics.checkNotNullParameter(var3, "velocity");
        return new WorldParticlesModuleWorldParticle(
                var1, var2, var3, var4, var6, var8, var9, var11, var12, var13, var14);
    }

    public final long component5() {
        return this.lastRetargetAtNanos;
    }

    @NotNull
    public final Vec3d getVelocity() {
        return this.velocity;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            @NotNull Vec3d var3,
            long var4,
            long var6,
            float var8,
            double var9,
            float var11,
            float var12,
            float var13,
            float var14) {

        Intrinsics.checkNotNullParameter(var1, "position");
        Intrinsics.checkNotNullParameter(var2, "target");
        Intrinsics.checkNotNullParameter(var3, "velocity");

        return null;
    }

    private WorldParticlesModuleWorldParticle(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Vec3d var1,
            @NotNull Vec3d var2,
            @NotNull Vec3d var3,
            long var4,
            long var6,
            float var8,
            double var9,
            float var11,
            float var12,
            float var13,
            float var14) {
        super();
        this.position = var1;
        this.target = var2;
        this.velocity = var3;
        this.createdAtNanos = var4;
        this.lastRetargetAtNanos = var6;
        this.baseSize = var8;
        this.driftPhase = var9;
        this.rotation = var11;
        this.angularVelocity = var12;
        this.alpha = var13;
        this.size = var14;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ WorldParticlesModuleWorldParticle(
            Vec3d vec3d,
            Vec3d vec3d2,
            Vec3d vec3d3,
            long l,
            long l2,
            float f,
            double d,
            float f2,
            float f3,
            float f4,
            float f5,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                vec3d,
                vec3d2,
                vec3d3,
                l,
                l2,
                f,
                d,
                f2,
                f3,
                (((n & 0x200) != 0) ? (f4 = 0.0f) : f4),
                (((n & 0x400) != 0) ? (f5 = 0.2f) : f5));
    }

    public static /* synthetic */ WorldParticlesModuleWorldParticle copy$default(
            WorldParticlesModuleWorldParticle worldParticlesModuleWorldParticle,
            Vec3d vec3d,
            Vec3d vec3d2,
            Vec3d vec3d3,
            long l,
            long l2,
            float f,
            double d,
            float f2,
            float f3,
            float f4,
            float f5,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            vec3d = worldParticlesModuleWorldParticle.position;
        }
        if ((n & 2) != 0) {
            vec3d2 = worldParticlesModuleWorldParticle.target;
        }
        if ((n & 4) != 0) {
            vec3d3 = worldParticlesModuleWorldParticle.velocity;
        }
        if ((n & 8) != 0) {
            l = worldParticlesModuleWorldParticle.createdAtNanos;
        }
        if ((n & 0x10) != 0) {
            l2 = worldParticlesModuleWorldParticle.lastRetargetAtNanos;
        }
        if ((n & 0x20) != 0) {
            f = worldParticlesModuleWorldParticle.baseSize;
        }
        if ((n & 0x40) != 0) {
            d = worldParticlesModuleWorldParticle.driftPhase;
        }
        if ((n & 0x80) != 0) {
            f2 = worldParticlesModuleWorldParticle.rotation;
        }
        if ((n & 0x100) != 0) {
            f3 = worldParticlesModuleWorldParticle.angularVelocity;
        }
        if ((n & 0x200) != 0) {
            f4 = worldParticlesModuleWorldParticle.alpha;
        }
        if ((n & 0x400) != 0) {
            f5 = worldParticlesModuleWorldParticle.size;
        }
        return worldParticlesModuleWorldParticle.copy(
                vec3d, vec3d2, vec3d3, l, l2, f, d, f2, f3, f4, f5);
    }
}
