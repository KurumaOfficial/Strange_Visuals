package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HitColorModuleDamageAnimation {
    private float progress;
    private long lastUpdateAt;

    public int hashCode() {
        int var1 = Float.hashCode(this.progress);
        return var1 * 31 + Long.hashCode(this.lastUpdateAt);
    }

    @NotNull
    public final HitColorModuleDamageAnimation copy(float var1, long var2) {
        return new HitColorModuleDamageAnimation(var1, var2);
    }

    public final long component2() {
        return this.lastUpdateAt;
    }

    public HitColorModuleDamageAnimation() {
        this(0.0F, 0L, 3, null);
    }

    public final float getProgress() {
        return this.progress;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HitColorModuleDamageAnimation var2)) {
            return false;
        } else {
            return Float.compare(this.progress, var2.progress) != 0
                    ? false
                    : this.lastUpdateAt == var2.lastUpdateAt;
        }
    }

    @NotNull
    public String toString() {
        return "" + this.progress + this.lastUpdateAt;
    }

    public final long getLastUpdateAt() {
        return this.lastUpdateAt;
    }

    public final void setLastUpdateAt(long var1) {
        this.lastUpdateAt = var1;
    }

    public final float component1() {
        return this.progress;
    }

    public final void setProgress(float var1) {
        this.progress = var1;
    }

    public HitColorModuleDamageAnimation(float var1, long var2) {
        this.progress = var1;
        this.lastUpdateAt = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HitColorModuleDamageAnimation copy$default(
            HitColorModuleDamageAnimation hitColorModuleDamageAnimation,
            float f,
            long l,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = hitColorModuleDamageAnimation.progress;
        }
        if ((n & 2) != 0) {
            l = hitColorModuleDamageAnimation.lastUpdateAt;
        }
        return hitColorModuleDamageAnimation.copy(f, l);
    }

    public /* synthetic */ HitColorModuleDamageAnimation(
            float f, long l, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? (f = 0.0f) : f), (((n & 2) != 0) ? (l = 0L) : l));
    }
}
