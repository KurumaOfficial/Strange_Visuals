package kotakbaz.rain.util;

import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardAccelerateEasingAdapter;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class ScrollUtil {
    private float targetValue;
    private float speed;
    private float value;
    @NotNull private final AnimationUtil animation;
    private float max;

    @NotNull
    public final ScrollUtil setMax(float f) {
        this.max = RangesKt.coerceAtLeast(f, 0.0f);
        return this;
    }

    public ScrollUtil() {
        this(0.0f, 1, null);
    }

    public final void update() {
        this.targetValue = RangesKt.coerceIn(this.targetValue, -this.max, 0.0f);
        float f = this.targetValue - this.value;
        Easings easings = Easings.INSTANCE;
        this.value =
                this.animation.animate(
                        this.targetValue, 80.0f, new StandardAccelerateEasingAdapter(easings));
        if (Math.abs(f) < 0.1f) {
            this.value = this.targetValue;
        }
    }

    public final void clamp(float f, float f2) {
        this.setMax(RangesKt.coerceAtLeast(f - f2, 0.0f));
        this.update();
        if (this.max <= 0.0f) {
            this.targetValue = 0.0f;
            this.value = 0.0f;
            AnimationUtil.animate$default(this.animation, 0.0f, 0.0f, null, 4, null);
            return;
        }
    }

    public /* synthetic */ ScrollUtil(
            float f, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? (f = 8.0f) : f));
    }

    public final float max() {
        return this.max;
    }

    public ScrollUtil(float f) {
        super();
        this.speed = f;
        this.animation = new AnimationUtil(0.0f, 1, null);
    }

    public final void scroll(float f) {
        this.targetValue += f * this.speed;
    }

    public final float getOffset() {
        return this.value;
    }

    public final void setSpeed(float f) {
        this.speed = f;
    }

    @NotNull
    public final ScrollUtil setValue(float f) {
        this.value = f;
        return this;
    }

    @NotNull
    public final ScrollUtil setTargetValue(float f) {
        this.targetValue = f;
        return this;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final float value() {
        return -this.value;
    }
}
