package kotakbaz.rain.module.modules.render;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CustomHitBoxModuleDamageAnimation {
    private long lastUpdateAt;
    private float progress;

    public final void setLastUpdateAt(long var1) {
        this.lastUpdateAt = var1;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof CustomHitBoxModuleDamageAnimation var2)) {
            return false;
        } else {
            return Float.compare(this.progress, var2.progress) != 0
                    ? false
                    : this.lastUpdateAt == var2.lastUpdateAt;
        }
    }

    public final void setProgress(float var1) {
        this.progress = var1;
    }

    public final long component2() {
        return this.lastUpdateAt;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.progress);
        return var1 * 31 + Long.hashCode(this.lastUpdateAt);
    }

    @NotNull
    public String toString() {
        return "" + this.progress + this.lastUpdateAt;
    }

    @NotNull
    public final CustomHitBoxModuleDamageAnimation copy(float var1, long var2) {
        return new CustomHitBoxModuleDamageAnimation(var1, var2);
    }

    public final float getProgress() {
        return this.progress;
    }

    public CustomHitBoxModuleDamageAnimation() {
        this(0.0F, 0L, 3, null);
    }

    public final float component1() {
        return this.progress;
    }

    public CustomHitBoxModuleDamageAnimation(float var1, long var2) {
        super();
        this.progress = var1;
        this.lastUpdateAt = var2;
    }

    public final long getLastUpdateAt() {
        return this.lastUpdateAt;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ CustomHitBoxModuleDamageAnimation(
            float f, long l, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? (f = 0.0f) : f), (((n & 2) != 0) ? (l = 0L) : l));
    }

    public static /* synthetic */ CustomHitBoxModuleDamageAnimation copy$default(
            CustomHitBoxModuleDamageAnimation customHitBoxModuleDamageAnimation,
            float f,
            long l,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = customHitBoxModuleDamageAnimation.progress;
        }
        if ((n & 2) != 0) {
            l = customHitBoxModuleDamageAnimation.lastUpdateAt;
        }
        return customHitBoxModuleDamageAnimation.copy(f, l);
    }
}
