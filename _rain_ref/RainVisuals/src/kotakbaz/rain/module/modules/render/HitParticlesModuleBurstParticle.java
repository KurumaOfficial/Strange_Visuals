package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HitParticlesModuleBurstParticle {
    private long lastUpdatedAtNanos;
    private float rotation;
    private final double fadeStart;
    private float currentSize;
    private final double drag;
    private double positionY;
    private final double gravity;
    private double velocityY;
    private float alpha;
    private double positionZ;
    private final int textureIndex;
    private final double restitution;
    private final double shrinkAmount;
    private final long lifeTimeNanos;
    private final long spawnedAtNanos;
    private float angularVelocity;
    private final float initialSize;
    private double positionX;
    private double velocityX;
    private int bounceCount;
    private float impactPulse;
    private double velocityZ;
    private final double fullStepDrag;
    private boolean grounded;
    @NotNull private final HitParticlesModuleParticlePhysics physics;

    public final double component10() {
        return this.fadeStart;
    }

    @NotNull
    public final HitParticlesModuleParticlePhysics component1() {
        return this.physics;
    }

    public final long getLifeTimeNanos() {
        return this.lifeTimeNanos;
    }

    public final double component7() {
        return this.drag;
    }

    @NotNull
    public String toString() {
        return ""
                + this.physics
                + this.spawnedAtNanos
                + this.lastUpdatedAtNanos
                + this.lifeTimeNanos
                + this.initialSize
                + this.textureIndex
                + this.drag
                + this.gravity
                + this.angularVelocity
                + this.fadeStart
                + this.shrinkAmount
                + this.restitution
                + this.positionX
                + this.positionY
                + this.positionZ
                + this.velocityX
                + this.velocityY
                + this.velocityZ
                + this.fullStepDrag
                + this.currentSize
                + this.rotation
                + this.alpha
                + this.impactPulse
                + this.bounceCount
                + this.grounded;
    }

    public final void setAngularVelocity(float var1) {
        this.angularVelocity = var1;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final int component6() {
        return this.textureIndex;
    }

    public final int getTextureIndex() {
        return this.textureIndex;
    }

    public final float component21() {
        return this.rotation;
    }

    public final double getGravity() {
        return this.gravity;
    }

    public final double getRestitution() {
        return this.restitution;
    }

    public final double component8() {
        return this.gravity;
    }

    public final long component4() {
        return this.lifeTimeNanos;
    }

    public final double getShrinkAmount() {
        return this.shrinkAmount;
    }

    public final double getFadeStart() {
        return this.fadeStart;
    }

    public final double getVelocityX() {
        return this.velocityX;
    }

    public final double getDrag() {
        return this.drag;
    }

    public final double getPositionZ() {
        return this.positionZ;
    }

    public final double component12() {
        return this.restitution;
    }

    public final float component23() {
        return this.impactPulse;
    }

    public final long component3() {
        return this.lastUpdatedAtNanos;
    }

    @NotNull
    public final HitParticlesModuleParticlePhysics getPhysics() {
        return this.physics;
    }

    public final double getPositionX() {
        return this.positionX;
    }

    public final void setPositionY(double var1) {
        this.positionY = var1;
    }

    public final double getVelocityY() {
        return this.velocityY;
    }

    public final int getBounceCount() {
        return this.bounceCount;
    }

    public final long component2() {
        return this.spawnedAtNanos;
    }

    public final void setCurrentSize(float var1) {
        this.currentSize = var1;
    }

    public final void setVelocityZ(double var1) {
        this.velocityZ = var1;
    }

    public final double component18() {
        return this.velocityZ;
    }

    public final double component14() {
        return this.positionY;
    }

    public final void setBounceCount(int var1) {
        this.bounceCount = var1;
    }

    public HitParticlesModuleBurstParticle(
            @NotNull HitParticlesModuleParticlePhysics var1,
            long var2,
            long var4,
            long var6,
            float var8,
            int var9,
            double var10,
            double var12,
            float var14,
            double var15,
            double var17,
            double var19,
            double var21,
            double var23,
            double var25,
            double var27,
            double var29,
            double var31,
            double var33,
            float var35,
            float var36,
            float var37,
            float var38,
            int var39,
            boolean var40) {
        this(
                prepareConstructor1(
                        var1, var2, var4, var6, var8, var9, var10, var12, var14, var15, var17,
                        var19, var21, var23, var25, var27, var29, var31, var33, var35, var36, var37,
                        var38, var39, var40),
                var1,
                var2,
                var4,
                var6,
                var8,
                var9,
                var10,
                var12,
                var14,
                var15,
                var17,
                var19,
                var21,
                var23,
                var25,
                var27,
                var29,
                var31,
                var33,
                var35,
                var36,
                var37,
                var38,
                var39,
                var40);
    }

    public final long getLastUpdatedAtNanos() {
        return this.lastUpdatedAtNanos;
    }

    public final boolean component25() {
        return this.grounded;
    }

    public final void setAlpha(float var1) {
        this.alpha = var1;
    }

    public final double component17() {
        return this.velocityY;
    }

    public final float getAngularVelocity() {
        return this.angularVelocity;
    }

    public final void setPositionZ(double var1) {
        this.positionZ = var1;
    }

    public final void setLastUpdatedAtNanos(long var1) {
        this.lastUpdatedAtNanos = var1;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final long getSpawnedAtNanos() {
        return this.spawnedAtNanos;
    }

    public final double getVelocityZ() {
        return this.velocityZ;
    }

    public final int component24() {
        return this.bounceCount;
    }

    public final void setImpactPulse(float var1) {
        this.impactPulse = var1;
    }

    public final void setPositionX(double var1) {
        this.positionX = var1;
    }

    public final void setVelocityY(double var1) {
        this.velocityY = var1;
    }

    public final void setGrounded(boolean var1) {
        this.grounded = var1;
    }

    public final double component15() {
        return this.positionZ;
    }

    @NotNull
    public final HitParticlesModuleBurstParticle copy(
            @NotNull HitParticlesModuleParticlePhysics var1,
            long var2,
            long var4,
            long var6,
            float var8,
            int var9,
            double var10,
            double var12,
            float var14,
            double var15,
            double var17,
            double var19,
            double var21,
            double var23,
            double var25,
            double var27,
            double var29,
            double var31,
            double var33,
            float var35,
            float var36,
            float var37,
            float var38,
            int var39,
            boolean var40) {
        Intrinsics.checkNotNullParameter(var1, "physics");
        return new HitParticlesModuleBurstParticle(
                var1, var2, var4, var6, var8, var9, var10, var12, var14, var15, var17, var19, var21,
                var23, var25, var27, var29, var31, var33, var35, var36, var37, var38, var39, var40);
    }

    public final float component20() {
        return this.currentSize;
    }

    public final double component16() {
        return this.velocityX;
    }

    public final double getFullStepDrag() {
        return this.fullStepDrag;
    }

    public int hashCode() {
        int var1 = this.physics.hashCode();
        var1 = var1 * 31 + Long.hashCode(this.spawnedAtNanos);
        var1 = var1 * 31 + Long.hashCode(this.lastUpdatedAtNanos);
        var1 = var1 * 31 + Long.hashCode(this.lifeTimeNanos);
        var1 = var1 * 31 + Float.hashCode(this.initialSize);
        var1 = var1 * 31 + Integer.hashCode(this.textureIndex);
        var1 = var1 * 31 + Double.hashCode(this.drag);
        var1 = var1 * 31 + Double.hashCode(this.gravity);
        var1 = var1 * 31 + Float.hashCode(this.angularVelocity);
        var1 = var1 * 31 + Double.hashCode(this.fadeStart);
        var1 = var1 * 31 + Double.hashCode(this.shrinkAmount);
        var1 = var1 * 31 + Double.hashCode(this.restitution);
        var1 = var1 * 31 + Double.hashCode(this.positionX);
        var1 = var1 * 31 + Double.hashCode(this.positionY);
        var1 = var1 * 31 + Double.hashCode(this.positionZ);
        var1 = var1 * 31 + Double.hashCode(this.velocityX);
        var1 = var1 * 31 + Double.hashCode(this.velocityY);
        var1 = var1 * 31 + Double.hashCode(this.velocityZ);
        var1 = var1 * 31 + Double.hashCode(this.fullStepDrag);
        var1 = var1 * 31 + Float.hashCode(this.currentSize);
        var1 = var1 * 31 + Float.hashCode(this.rotation);
        var1 = var1 * 31 + Float.hashCode(this.alpha);
        var1 = var1 * 31 + Float.hashCode(this.impactPulse);
        var1 = var1 * 31 + Integer.hashCode(this.bounceCount);
        return var1 * 31 + Boolean.hashCode(this.grounded);
    }

    public final float getImpactPulse() {
        return this.impactPulse;
    }

    public final boolean getGrounded() {
        return this.grounded;
    }

    public final double component19() {
        return this.fullStepDrag;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HitParticlesModuleBurstParticle var2)) {
            return false;
        } else if (this.physics != var2.physics) {
            return false;
        } else if (this.spawnedAtNanos != var2.spawnedAtNanos) {
            return false;
        } else if (this.lastUpdatedAtNanos != var2.lastUpdatedAtNanos) {
            return false;
        } else if (this.lifeTimeNanos != var2.lifeTimeNanos) {
            return false;
        } else if (Float.compare(this.initialSize, var2.initialSize) != 0) {
            return false;
        } else if (this.textureIndex != var2.textureIndex) {
            return false;
        } else if (Double.compare(this.drag, var2.drag) != 0) {
            return false;
        } else if (Double.compare(this.gravity, var2.gravity) != 0) {
            return false;
        } else if (Float.compare(this.angularVelocity, var2.angularVelocity) != 0) {
            return false;
        } else if (Double.compare(this.fadeStart, var2.fadeStart) != 0) {
            return false;
        } else if (Double.compare(this.shrinkAmount, var2.shrinkAmount) != 0) {
            return false;
        } else if (Double.compare(this.restitution, var2.restitution) != 0) {
            return false;
        } else if (Double.compare(this.positionX, var2.positionX) != 0) {
            return false;
        } else if (Double.compare(this.positionY, var2.positionY) != 0) {
            return false;
        } else if (Double.compare(this.positionZ, var2.positionZ) != 0) {
            return false;
        } else if (Double.compare(this.velocityX, var2.velocityX) != 0) {
            return false;
        } else if (Double.compare(this.velocityY, var2.velocityY) != 0) {
            return false;
        } else if (Double.compare(this.velocityZ, var2.velocityZ) != 0) {
            return false;
        } else if (Double.compare(this.fullStepDrag, var2.fullStepDrag) != 0) {
            return false;
        } else if (Float.compare(this.currentSize, var2.currentSize) != 0) {
            return false;
        } else if (Float.compare(this.rotation, var2.rotation) != 0) {
            return false;
        } else if (Float.compare(this.alpha, var2.alpha) != 0) {
            return false;
        } else if (Float.compare(this.impactPulse, var2.impactPulse) != 0) {
            return false;
        } else {
            return this.bounceCount != var2.bounceCount ? false : this.grounded == var2.grounded;
        }
    }

    public final float getCurrentSize() {
        return this.currentSize;
    }

    public final void setVelocityX(double var1) {
        this.velocityX = var1;
    }

    public final float component5() {
        return this.initialSize;
    }

    public final double getPositionY() {
        return this.positionY;
    }

    public final void setRotation(float var1) {
        this.rotation = var1;
    }

    public final double component13() {
        return this.positionX;
    }

    public final float component9() {
        return this.angularVelocity;
    }

    public final float component22() {
        return this.alpha;
    }

    public final double component11() {
        return this.shrinkAmount;
    }

    public final float getInitialSize() {
        return this.initialSize;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull HitParticlesModuleParticlePhysics var1,
            long var2,
            long var4,
            long var6,
            float var8,
            int var9,
            double var10,
            double var12,
            float var14,
            double var15,
            double var17,
            double var19,
            double var21,
            double var23,
            double var25,
            double var27,
            double var29,
            double var31,
            double var33,
            float var35,
            float var36,
            float var37,
            float var38,
            int var39,
            boolean var40) {

        Intrinsics.checkNotNullParameter(var1, "physics");

        return null;
    }

    private HitParticlesModuleBurstParticle(
            ConstructorPrelude1 constructorPrelude,
            @NotNull HitParticlesModuleParticlePhysics var1,
            long var2,
            long var4,
            long var6,
            float var8,
            int var9,
            double var10,
            double var12,
            float var14,
            double var15,
            double var17,
            double var19,
            double var21,
            double var23,
            double var25,
            double var27,
            double var29,
            double var31,
            double var33,
            float var35,
            float var36,
            float var37,
            float var38,
            int var39,
            boolean var40) {
        super();
        this.physics = var1;
        this.spawnedAtNanos = var2;
        this.lastUpdatedAtNanos = var4;
        this.lifeTimeNanos = var6;
        this.initialSize = var8;
        this.textureIndex = var9;
        this.drag = var10;
        this.gravity = var12;
        this.angularVelocity = var14;
        this.fadeStart = var15;
        this.shrinkAmount = var17;
        this.restitution = var19;
        this.positionX = var21;
        this.positionY = var23;
        this.positionZ = var25;
        this.velocityX = var27;
        this.velocityY = var29;
        this.velocityZ = var31;
        this.fullStepDrag = var33;
        this.currentSize = var35;
        this.rotation = var36;
        this.alpha = var37;
        this.impactPulse = var38;
        this.bounceCount = var39;
        this.grounded = var40;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HitParticlesModuleBurstParticle copy$default(
            HitParticlesModuleBurstParticle hitParticlesModuleBurstParticle,
            HitParticlesModuleParticlePhysics hitParticlesModuleParticlePhysics,
            long l,
            long l2,
            long l3,
            float f,
            int n,
            double d,
            double d2,
            float f2,
            double d3,
            double d4,
            double d5,
            double d6,
            double d7,
            double d8,
            double d9,
            double d10,
            double d11,
            double d12,
            float f3,
            float f4,
            float f5,
            float f6,
            int n2,
            boolean bl,
            int n3,
            Object object) {
        if ((n3 & 1) != 0) {
            hitParticlesModuleParticlePhysics = hitParticlesModuleBurstParticle.physics;
        }
        if ((n3 & 2) != 0) {
            l = hitParticlesModuleBurstParticle.spawnedAtNanos;
        }
        if ((n3 & 4) != 0) {
            l2 = hitParticlesModuleBurstParticle.lastUpdatedAtNanos;
        }
        if ((n3 & 8) != 0) {
            l3 = hitParticlesModuleBurstParticle.lifeTimeNanos;
        }
        if ((n3 & 0x10) != 0) {
            f = hitParticlesModuleBurstParticle.initialSize;
        }
        if ((n3 & 0x20) != 0) {
            n = hitParticlesModuleBurstParticle.textureIndex;
        }
        if ((n3 & 0x40) != 0) {
            d = hitParticlesModuleBurstParticle.drag;
        }
        if ((n3 & 0x80) != 0) {
            d2 = hitParticlesModuleBurstParticle.gravity;
        }
        if ((n3 & 0x100) != 0) {
            f2 = hitParticlesModuleBurstParticle.angularVelocity;
        }
        if ((n3 & 0x200) != 0) {
            d3 = hitParticlesModuleBurstParticle.fadeStart;
        }
        if ((n3 & 0x400) != 0) {
            d4 = hitParticlesModuleBurstParticle.shrinkAmount;
        }
        if ((n3 & 0x800) != 0) {
            d5 = hitParticlesModuleBurstParticle.restitution;
        }
        if ((n3 & 0x1000) != 0) {
            d6 = hitParticlesModuleBurstParticle.positionX;
        }
        if ((n3 & 0x2000) != 0) {
            d7 = hitParticlesModuleBurstParticle.positionY;
        }
        if ((n3 & 0x4000) != 0) {
            d8 = hitParticlesModuleBurstParticle.positionZ;
        }
        if ((n3 & 0x8000) != 0) {
            d9 = hitParticlesModuleBurstParticle.velocityX;
        }
        if ((n3 & 0x10000) != 0) {
            d10 = hitParticlesModuleBurstParticle.velocityY;
        }
        if ((n3 & 0x20000) != 0) {
            d11 = hitParticlesModuleBurstParticle.velocityZ;
        }
        if ((n3 & 0x40000) != 0) {
            d12 = hitParticlesModuleBurstParticle.fullStepDrag;
        }
        if ((n3 & 0x80000) != 0) {
            f3 = hitParticlesModuleBurstParticle.currentSize;
        }
        if ((n3 & 0x100000) != 0) {
            f4 = hitParticlesModuleBurstParticle.rotation;
        }
        if ((n3 & 0x200000) != 0) {
            f5 = hitParticlesModuleBurstParticle.alpha;
        }
        if ((n3 & 0x400000) != 0) {
            f6 = hitParticlesModuleBurstParticle.impactPulse;
        }
        if ((n3 & 0x800000) != 0) {
            n2 = hitParticlesModuleBurstParticle.bounceCount;
        }
        if ((n3 & 0x1000000) != 0) {
            bl = hitParticlesModuleBurstParticle.grounded;
        }
        return hitParticlesModuleBurstParticle.copy(
                hitParticlesModuleParticlePhysics,
                l,
                l2,
                l3,
                f,
                n,
                d,
                d2,
                f2,
                d3,
                d4,
                d5,
                d6,
                d7,
                d8,
                d9,
                d10,
                d11,
                d12,
                f3,
                f4,
                f5,
                f6,
                n2,
                bl);
    }

    public /* synthetic */ HitParticlesModuleBurstParticle(
            HitParticlesModuleParticlePhysics hitParticlesModuleParticlePhysics,
            long l,
            long l2,
            long l3,
            float f,
            int n,
            double d,
            double d2,
            float f2,
            double d3,
            double d4,
            double d5,
            double d6,
            double d7,
            double d8,
            double d9,
            double d10,
            double d11,
            double d12,
            float f3,
            float f4,
            float f5,
            float f6,
            int n2,
            boolean bl,
            int n3,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                hitParticlesModuleParticlePhysics,
                l,
                l2,
                l3,
                f,
                n,
                d,
                d2,
                f2,
                d3,
                d4,
                d5,
                d6,
                d7,
                d8,
                d9,
                d10,
                d11,
                d12,
                (((n3 & 0x80000) != 0) ? (f3 = 0.0f) : f3),
                f4,
                (((n3 & 0x200000) != 0) ? (f5 = 0.0f) : f5),
                (((n3 & 0x400000) != 0) ? (f6 = 0.0f) : f6),
                (((n3 & 0x800000) != 0) ? (n2 = 0) : n2),
                (((n3 & 0x1000000) != 0) ? (bl = false) : bl));
    }
}
