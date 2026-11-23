package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.List;

public final class HitWavesModuleWave {
    @NotNull private final Vec3d center;
    private final float radius;
    @NotNull private final List<BlockPos> blocks;
    @NotNull private final Color color;
    private final float speed;
    private final float durationSeconds;
    private final long startTime;

    @NotNull
    public final Color getColor() {
        return this.color;
    }

    @NotNull
    public String toString() {
        return ""
                + this.center
                + this.radius
                + this.speed
                + this.durationSeconds
                + this.color
                + this.startTime
                + this.blocks;
    }

    public final float component3() {
        return this.speed;
    }

    public HitWavesModuleWave(
            @NotNull Vec3d var1,
            float var2,
            float var3,
            float var4,
            @NotNull Color var5,
            long var6,
            @NotNull List<? extends BlockPos> var8) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6, var8),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var8);
    }

    public final float getRadius() {
        return this.radius;
    }

    public final long component6() {
        return this.startTime;
    }

    @NotNull
    public final Vec3d component1() {
        return this.center;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final HitWavesModuleWave copy(
            @NotNull Vec3d var1,
            float var2,
            float var3,
            float var4,
            @NotNull Color var5,
            long var6,
            @NotNull List<? extends BlockPos> var8) {
        Intrinsics.checkNotNullParameter(var1, "center");
        Intrinsics.checkNotNullParameter(var5, "color");
        Intrinsics.checkNotNullParameter(var8, "blocks");
        return new HitWavesModuleWave(var1, var2, var3, var4, var5, var6, var8);
    }

    public final float component4() {
        return this.durationSeconds;
    }

    @NotNull
    public final List<BlockPos> getBlocks() {
        return this.blocks;
    }

    public final float getDurationSeconds() {
        return this.durationSeconds;
    }

    public final float component2() {
        return this.radius;
    }

    public int hashCode() {
        int var1 = this.center.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.radius);
        var1 = var1 * 31 + Float.hashCode(this.speed);
        var1 = var1 * 31 + Float.hashCode(this.durationSeconds);
        var1 = var1 * 31 + this.color.hashCode();
        var1 = var1 * 31 + Long.hashCode(this.startTime);
        return var1 * 31 + this.blocks.hashCode();
    }

    @NotNull
    public final List<BlockPos> component7() {
        return this.blocks;
    }

    @NotNull
    public final Color component5() {
        return this.color;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HitWavesModuleWave var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.center, var2.center)) {
            return false;
        } else if (Float.compare(this.radius, var2.radius) != 0) {
            return false;
        } else if (Float.compare(this.speed, var2.speed) != 0) {
            return false;
        } else if (Float.compare(this.durationSeconds, var2.durationSeconds) != 0) {
            return false;
        } else if (!Intrinsics.areEqual(this.color, var2.color)) {
            return false;
        } else {
            return this.startTime != var2.startTime
                    ? false
                    : Intrinsics.areEqual(this.blocks, var2.blocks);
        }
    }

    @NotNull
    public final Vec3d getCenter() {
        return this.center;
    }

    public final float getSpeed() {
        return this.speed;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Vec3d var1,
            float var2,
            float var3,
            float var4,
            @NotNull Color var5,
            long var6,
            @NotNull List<? extends BlockPos> var8) {

        Intrinsics.checkNotNullParameter(var1, "center");
        Intrinsics.checkNotNullParameter(var5, "color");
        Intrinsics.checkNotNullParameter(var8, "blocks");

        return null;
    }

    private HitWavesModuleWave(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Vec3d var1,
            float var2,
            float var3,
            float var4,
            @NotNull Color var5,
            long var6,
            @NotNull List<? extends BlockPos> var8) {
        super();
        this.center = var1;
        this.radius = var2;
        this.speed = var3;
        this.durationSeconds = var4;
        this.color = var5;
        this.startTime = var6;
        this.blocks = (List) var8;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HitWavesModuleWave copy$default(
            HitWavesModuleWave hitWavesModuleWave,
            Vec3d vec3d,
            float f,
            float f2,
            float f3,
            Color color,
            long l,
            List list,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            vec3d = hitWavesModuleWave.center;
        }
        if ((n & 2) != 0) {
            f = hitWavesModuleWave.radius;
        }
        if ((n & 4) != 0) {
            f2 = hitWavesModuleWave.speed;
        }
        if ((n & 8) != 0) {
            f3 = hitWavesModuleWave.durationSeconds;
        }
        if ((n & 0x10) != 0) {
            color = hitWavesModuleWave.color;
        }
        if ((n & 0x20) != 0) {
            l = hitWavesModuleWave.startTime;
        }
        if ((n & 0x40) != 0) {
            list = hitWavesModuleWave.blocks;
        }
        return hitWavesModuleWave.copy(vec3d, f, f2, f3, color, l, list);
    }
}
