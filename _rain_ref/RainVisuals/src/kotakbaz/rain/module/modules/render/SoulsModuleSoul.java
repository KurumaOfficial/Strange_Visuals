package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SoulsModuleSoul {
    private final float baseYaw;
    @NotNull private final Vec3d startPos;
    @NotNull private final OtherClientPlayerEntity ghost;
    private final long startAt;

    public SoulsModuleSoul(
            @NotNull Vec3d var1, long var2, @NotNull OtherClientPlayerEntity var4, float var5) {
        this(prepareConstructor1(var1, var2, var4, var5), var1, var2, var4, var5);
    }

    public final float getBaseYaw() {
        return this.baseYaw;
    }

    public final long component2() {
        return this.startAt;
    }

    @NotNull
    public final OtherClientPlayerEntity component3() {
        return this.ghost;
    }

    public final long getStartAt() {
        return this.startAt;
    }

    @NotNull
    public final Vec3d getStartPos() {
        return this.startPos;
    }

    @NotNull
    public final OtherClientPlayerEntity getGhost() {
        return this.ghost;
    }

    @NotNull
    public String toString() {
        return "" + this.startPos + this.startAt + this.ghost + this.baseYaw;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof SoulsModuleSoul var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.startPos, var2.startPos)) {
            return false;
        } else if (this.startAt != var2.startAt) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.ghost, var2.ghost)
                    ? false
                    : Float.compare(this.baseYaw, var2.baseYaw) == 0;
        }
    }

    public final float component4() {
        return this.baseYaw;
    }

    @NotNull
    public final SoulsModuleSoul copy(
            @NotNull Vec3d var1, long var2, @NotNull OtherClientPlayerEntity var4, float var5) {
        Intrinsics.checkNotNullParameter(var1, "startPos");
        Intrinsics.checkNotNullParameter(var4, "ghost");
        return new SoulsModuleSoul(var1, var2, var4, var5);
    }

    public int hashCode() {
        int var1 = this.startPos.hashCode();
        var1 = var1 * 31 + Long.hashCode(this.startAt);
        var1 = var1 * 31 + this.ghost.hashCode();
        return var1 * 31 + Float.hashCode(this.baseYaw);
    }

    @NotNull
    public final Vec3d component1() {
        return this.startPos;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Vec3d var1, long var2, @NotNull OtherClientPlayerEntity var4, float var5) {

        Intrinsics.checkNotNullParameter(var1, "startPos");
        Intrinsics.checkNotNullParameter(var4, "ghost");

        return null;
    }

    private SoulsModuleSoul(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Vec3d var1,
            long var2,
            @NotNull OtherClientPlayerEntity var4,
            float var5) {
        super();
        this.startPos = var1;
        this.startAt = var2;
        this.ghost = var4;
        this.baseYaw = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ SoulsModuleSoul copy$default(
            SoulsModuleSoul soulsModuleSoul,
            Vec3d vec3d,
            long l,
            OtherClientPlayerEntity otherClientPlayerEntity,
            float f,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            vec3d = soulsModuleSoul.startPos;
        }
        if ((n & 2) != 0) {
            l = soulsModuleSoul.startAt;
        }
        if ((n & 4) != 0) {
            otherClientPlayerEntity = soulsModuleSoul.ghost;
        }
        if ((n & 8) != 0) {
            f = soulsModuleSoul.baseYaw;
        }
        return soulsModuleSoul.copy(vec3d, l, otherClientPlayerEntity, f);
    }
}
