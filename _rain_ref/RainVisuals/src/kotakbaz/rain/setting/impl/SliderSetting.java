package kotakbaz.rain.setting.impl;

import kotakbaz.rain.setting.Setting;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class SliderSetting extends Setting<Float> {
    private final float max;
    private final float step;
    private final float min;

    @NotNull
    public SliderSetting setVisible(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        super.setVisible(var1);
        return this;
    }

    public final float getStep() {
        return this.step;
    }

    public final float progress() {
        float var1 = this.max - this.min;
        return var1 <= 0.0F
                ? 0.0F
                : RangesKt.coerceIn(
                        (((Number) this.getValue()).floatValue() - this.min) / var1, 0.0F, 1.0F);
    }

    public final float getMin() {
        return this.min;
    }

    public final void setClamped(float var1) {
        this.set(this.clampValue(var1));
    }

    public final float getMax() {
        return this.max;
    }

    public SliderSetting(
            @NotNull String var1,
            float var2,
            float var3,
            float var4,
            float var5,
            @NotNull String var6) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6);
    }

    public final float clampValue(float var1) {
        float var2 = RangesKt.coerceIn(var1, this.min, this.max);
        if (this.step > 0.0F) {
            float var3 = (float) Math.rint((var2 - this.min) / this.step);
            var2 = RangesKt.coerceIn(this.min + var3 * this.step, this.min, this.max);
        }

        return var2;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            float var2,
            float var3,
            float var4,
            float var5,
            @NotNull String var6) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var6, "configKey");

        return null;
    }

    private SliderSetting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            float var2,
            float var3,
            float var4,
            float var5,
            @NotNull String var6) {
        super(var1, RangesKt.coerceIn(var2, var3, var4), var6);
        this.min = var3;
        this.max = var4;
        this.step = var5;
        if (!(this.max >= this.min)) {
            boolean var7 = false;
            String var8 = "max must be >= min";
            throw new IllegalArgumentException(var8.toString());
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ SliderSetting(
            String string,
            float f,
            float f2,
            float f3,
            float f4,
            String string2,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, f, f2, f3, (((n & 0x10) != 0) ? (f4 = 0.0f) : f4), string2);
    }
}
