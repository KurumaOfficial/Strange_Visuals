package kotakbaz.rain.ui.animation;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class ValueAnimation {
    private long start;
    private double value;
    private long duration;
    private double toValue;
    private double fromValue;
    @NotNull private LegacyEasing easing = LegacyEasing.LINEAR;

    @NotNull
    public final ValueAnimation run(float var1, long var2, @NotNull LegacyEasing var4) {
        Intrinsics.checkNotNullParameter(var4, "easing");
        return this.run(var1, var2, var4, false);
    }

    @NotNull
    public final ValueAnimation run(
            double var1, long var3, @NotNull LegacyEasing var5, boolean var6) {
        Intrinsics.checkNotNullParameter(var5, "easing");
        if (!this.check(var6, var1)) {
            this.easing = var5;
            this.duration = var3;
            this.start = System.currentTimeMillis();
            this.fromValue = this.value;
            this.toValue = var1;
        }

        return this;
    }

    public final long getDuration() {
        return this.duration;
    }

    private final boolean check(boolean var1, double var2) {
        return var1
                && this.alive()
                && (var2 == this.fromValue || var2 == this.toValue || var2 == this.value);
    }

    public final double getFromValue() {
        return this.fromValue;
    }

    public final void snap(double var1) {
        this.value = var1;
        this.fromValue = var1;
        this.toValue = var1;
    }

    private final double interpolate(double var1, double var3, double var5) {
        return var1 + (var3 - var1) * var5;
    }

    @NotNull
    public final ValueAnimation run(double var1, long var3, @NotNull LegacyEasing var5) {
        Intrinsics.checkNotNullParameter(var5, "easing");
        return this.run(var1, var3, var5, false);
    }

    public final float get() {
        return (float) this.value;
    }

    public final boolean alive() {
        return !this.finished();
    }

    private final double calculatePart() {
        return this.duration <= 0L
                ? 1.0
                : (double) (System.currentTimeMillis() - this.start) / this.duration;
    }

    public final double getToValue() {
        return this.toValue;
    }

    public final boolean update() {
        boolean var1 = this.alive();
        if (var1) {
            this.value =
                    this.interpolate(
                            this.fromValue, this.toValue, this.easing.apply(this.calculatePart()));
        } else {
            this.start = 0L;
            this.value = this.toValue;
        }

        return var1;
    }

    public final boolean finished() {
        return this.calculatePart() >= 1.0;
    }
}
