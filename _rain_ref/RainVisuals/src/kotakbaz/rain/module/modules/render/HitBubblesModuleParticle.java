package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

public final class HitBubblesModuleParticle {
    @NotNull private final Vec3d position;
    private final float rotY;
    private final long createdAt;
    private final float rotZDir;
    @NotNull private final Quaternionf spawnRotation;
    private final float rotX;

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final float component5() {
        return this.rotY;
    }

    public HitBubblesModuleParticle(
            long var1,
            @NotNull Vec3d var3,
            @NotNull Quaternionf var4,
            float var5,
            float var6,
            float var7) {
        this(
                prepareConstructor1(var1, var3, var4, var5, var6, var7),
                var1,
                var3,
                var4,
                var5,
                var6,
                var7);
    }

    public final float component4() {
        return this.rotX;
    }

    public final float getRotX() {
        return this.rotX;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HitBubblesModuleParticle var2)) {
            return false;
        } else if (this.createdAt != var2.createdAt) {
            return false;
        } else if (!Intrinsics.areEqual(this.position, var2.position)) {
            return false;
        } else if (!Intrinsics.areEqual(this.spawnRotation, var2.spawnRotation)) {
            return false;
        } else if (Float.compare(this.rotX, var2.rotX) != 0) {
            return false;
        } else {
            return Float.compare(this.rotY, var2.rotY) != 0
                    ? false
                    : Float.compare(this.rotZDir, var2.rotZDir) == 0;
        }
    }

    public int hashCode() {
        int var1 = Long.hashCode(this.createdAt);
        var1 = var1 * 31 + this.position.hashCode();
        var1 = var1 * 31 + this.spawnRotation.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.rotX);
        var1 = var1 * 31 + Float.hashCode(this.rotY);
        return var1 * 31 + Float.hashCode(this.rotZDir);
    }

    public final float getRotZDir() {
        return this.rotZDir;
    }

    public final float getRotY() {
        return this.rotY;
    }

    @NotNull
    public final HitBubblesModuleParticle copy(
            long var1,
            @NotNull Vec3d var3,
            @NotNull Quaternionf var4,
            float var5,
            float var6,
            float var7) {
        Intrinsics.checkNotNullParameter(var3, "position");
        Intrinsics.checkNotNullParameter(var4, "spawnRotation");
        return new HitBubblesModuleParticle(var1, var3, var4, var5, var6, var7);
    }

    @NotNull
    public final Quaternionf getSpawnRotation() {
        return this.spawnRotation;
    }

    @NotNull
    public final Vec3d component2() {
        return this.position;
    }

    public final long component1() {
        return this.createdAt;
    }

    @NotNull
    public final Vec3d getPosition() {
        return this.position;
    }

    @NotNull
    public final Quaternionf component3() {
        return this.spawnRotation;
    }

    @NotNull
    public String toString() {
        return ""
                + this.createdAt
                + this.position
                + this.spawnRotation
                + this.rotX
                + this.rotY
                + this.rotZDir;
    }

    public final float component6() {
        return this.rotZDir;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            long var1,
            @NotNull Vec3d var3,
            @NotNull Quaternionf var4,
            float var5,
            float var6,
            float var7) {

        Intrinsics.checkNotNullParameter(var3, "position");
        Intrinsics.checkNotNullParameter(var4, "spawnRotation");

        return null;
    }

    private HitBubblesModuleParticle(
            ConstructorPrelude1 constructorPrelude,
            long var1,
            @NotNull Vec3d var3,
            @NotNull Quaternionf var4,
            float var5,
            float var6,
            float var7) {
        super();
        this.createdAt = var1;
        this.position = var3;
        this.spawnRotation = var4;
        this.rotX = var5;
        this.rotY = var6;
        this.rotZDir = var7;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HitBubblesModuleParticle copy$default(
            HitBubblesModuleParticle hitBubblesModuleParticle,
            long l,
            Vec3d vec3d,
            Quaternionf quaternionf,
            float f,
            float f2,
            float f3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            l = hitBubblesModuleParticle.createdAt;
        }
        if ((n & 2) != 0) {
            vec3d = hitBubblesModuleParticle.position;
        }
        if ((n & 4) != 0) {
            quaternionf = hitBubblesModuleParticle.spawnRotation;
        }
        if ((n & 8) != 0) {
            f = hitBubblesModuleParticle.rotX;
        }
        if ((n & 0x10) != 0) {
            f2 = hitBubblesModuleParticle.rotY;
        }
        if ((n & 0x20) != 0) {
            f3 = hitBubblesModuleParticle.rotZDir;
        }
        return hitBubblesModuleParticle.copy(l, vec3d, quaternionf, f, f2, f3);
    }
}
