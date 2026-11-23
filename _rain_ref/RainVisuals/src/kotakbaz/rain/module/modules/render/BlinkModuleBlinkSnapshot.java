package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlinkModuleBlinkSnapshot {
    private final long createdAt;
    private final float pitch;
    private final float bodyYaw;
    private final float headYaw;
    @NotNull public static final BlinkModuleBlinkSnapshotCompanion Companion;
    @NotNull private final Vec3d position;
    private final boolean gliding;
    private final float limbSpeed;
    private final float limbPos;

    public final float getHeadYaw() {
        return this.headYaw;
    }

    public int hashCode() {
        int n = Long.hashCode(this.createdAt);
        n = n * 31 + this.position.hashCode();
        n = n * 31 + Float.hashCode(this.pitch);
        n = n * 31 + Float.hashCode(this.bodyYaw);
        n = n * 31 + Float.hashCode(this.headYaw);
        n = n * 31 + Float.hashCode(this.limbPos);
        n = n * 31 + Float.hashCode(this.limbSpeed);
        n = n * 31 + Boolean.hashCode(this.gliding);
        return n;
    }

    public final float getBodyYaw() {
        return this.bodyYaw;
    }

    public final float getPitch() {
        return this.pitch;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof BlinkModuleBlinkSnapshot)) {
            return false;
        }
        BlinkModuleBlinkSnapshot blinkModuleBlinkSnapshot = (BlinkModuleBlinkSnapshot) object;
        if (this.createdAt != blinkModuleBlinkSnapshot.createdAt) {
            return false;
        }
        if (!Intrinsics.areEqual(this.position, blinkModuleBlinkSnapshot.position)) {
            return false;
        }
        if (Float.compare(this.pitch, blinkModuleBlinkSnapshot.pitch) != 0) {
            return false;
        }
        if (Float.compare(this.bodyYaw, blinkModuleBlinkSnapshot.bodyYaw) != 0) {
            return false;
        }
        if (Float.compare(this.headYaw, blinkModuleBlinkSnapshot.headYaw) != 0) {
            return false;
        }
        if (Float.compare(this.limbPos, blinkModuleBlinkSnapshot.limbPos) != 0) {
            return false;
        }
        if (Float.compare(this.limbSpeed, blinkModuleBlinkSnapshot.limbSpeed) != 0) {
            return false;
        }
        return this.gliding == blinkModuleBlinkSnapshot.gliding;
    }

    public final float getLimbSpeed() {
        return this.limbSpeed;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final float component7() {
        return this.limbSpeed;
    }

    public static /* synthetic */ BlinkModuleBlinkSnapshot copy$default(
            BlinkModuleBlinkSnapshot blinkModuleBlinkSnapshot,
            long l,
            Vec3d vec3d,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            boolean bl,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            l = blinkModuleBlinkSnapshot.createdAt;
        }
        if ((n & 2) != 0) {
            vec3d = blinkModuleBlinkSnapshot.position;
        }
        if ((n & 4) != 0) {
            f = blinkModuleBlinkSnapshot.pitch;
        }
        if ((n & 8) != 0) {
            f2 = blinkModuleBlinkSnapshot.bodyYaw;
        }
        if ((n & 0x10) != 0) {
            f3 = blinkModuleBlinkSnapshot.headYaw;
        }
        if ((n & 0x20) != 0) {
            f4 = blinkModuleBlinkSnapshot.limbPos;
        }
        if ((n & 0x40) != 0) {
            f5 = blinkModuleBlinkSnapshot.limbSpeed;
        }
        if ((n & 0x80) != 0) {
            bl = blinkModuleBlinkSnapshot.gliding;
        }
        return blinkModuleBlinkSnapshot.copy(l, vec3d, f, f2, f3, f4, f5, bl);
    }

    @NotNull
    public final BlinkModuleBlinkSnapshot copy(
            long l,
            @NotNull Vec3d vec3d,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            boolean bl) {
        Intrinsics.checkNotNullParameter(vec3d, "position");
        return new BlinkModuleBlinkSnapshot(l, vec3d, f, f2, f3, f4, f5, bl);
    }

    public BlinkModuleBlinkSnapshot(
            long l,
            @NotNull Vec3d vec3d,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            boolean bl) {
        this(prepareConstructor1(l, vec3d, f, f2, f3, f4, f5, bl), l, vec3d, f, f2, f3, f4, f5, bl);
    }

    @NotNull
    public final Vec3d component2() {
        return this.position;
    }

    @NotNull
    public final Vec3d getPosition() {
        return this.position;
    }

    public final boolean component8() {
        return this.gliding;
    }

    public final float component5() {
        return this.headYaw;
    }

    public final float alpha(long l, long l2) {
        float f = RangesKt.coerceIn((float) (l2 - this.createdAt) / (float) l, 0.0f, 1.0f);
        return (1.0f - f) * (1.0f - f);
    }

    public final long component1() {
        return this.createdAt;
    }

    public final float component6() {
        return this.limbPos;
    }

    public final float component3() {
        return this.pitch;
    }

    public final boolean getGliding() {
        return this.gliding;
    }

    @NotNull
    public String toString() {
        return "BlinkSnapshot(createdAt="
                + this.createdAt
                + ", position="
                + this.position
                + ", pitch="
                + this.pitch
                + ", bodyYaw="
                + this.bodyYaw
                + ", headYaw="
                + this.headYaw
                + ", limbPos="
                + this.limbPos
                + ", limbSpeed="
                + this.limbSpeed
                + ", gliding="
                + this.gliding
                + ")";
    }

    public final float component4() {
        return this.bodyYaw;
    }

    public final float getLimbPos() {
        return this.limbPos;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            long l,
            @NotNull Vec3d vec3d,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            boolean bl) {

        Intrinsics.checkNotNullParameter(vec3d, "position");

        return null;
    }

    private BlinkModuleBlinkSnapshot(
            ConstructorPrelude1 constructorPrelude,
            long l,
            @NotNull Vec3d vec3d,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            boolean bl) {
        super();
        this.createdAt = l;
        this.position = vec3d;
        this.pitch = f;
        this.bodyYaw = f2;
        this.headYaw = f3;
        this.limbPos = f4;
        this.limbSpeed = f5;
        this.gliding = bl;
    }

    static {
        Companion = new BlinkModuleBlinkSnapshotCompanion(null);
    }
}
