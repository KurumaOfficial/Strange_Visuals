package kotakbaz.rain.ui.animation;

import kotakbaz.rain.ui.animation.easing.LinearEasingAdapter;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class AnimationUtil {
    private float startValue;
    @NotNull private static final FloatEasing LINEAR_EASING;
    private float durationMs;
    private long startTimeMs;
    @NotNull private static final AnimationUtilCompanion Companion;
    private float targetValue;
    private float currentValue;

    static {
        Companion = new AnimationUtilCompanion(null);
        Easings easings = Easings.INSTANCE;
        LINEAR_EASING = new LinearEasingAdapter(easings);
    }

    public static /* synthetic */ float animate$default(
            AnimationUtil animationUtil,
            float f,
            float f2,
            FloatEasing floatEasing,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            floatEasing = LINEAR_EASING;
        }
        return animationUtil.animate(f, f2, floatEasing);
    }

    public /* synthetic */ AnimationUtil(
            float f, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? (f = 0.0f) : f));
    }

    public final float animate(float f, float f2, @NotNull FloatEasing floatEasing) {
        Intrinsics.checkNotNullParameter(floatEasing, "easing");
        long l = System.currentTimeMillis();
        if (!(f == this.targetValue) || !(f2 == this.durationMs)) {
            this.startValue = this.currentValue;
            this.targetValue = f;
            this.durationMs = f2;
            this.startTimeMs = l;
        }
        if (this.durationMs <= 0.0f) {
            this.currentValue = this.targetValue;
            return this.currentValue;
        }
        float f3 = RangesKt.coerceIn((float) (l - this.startTimeMs) / this.durationMs, 0.0f, 1.0f);
        float f4 = floatEasing.apply(f3);
        this.currentValue = this.startValue + (this.targetValue - this.startValue) * f4;
        return this.currentValue;
    }

    public AnimationUtil(float f) {
        super();
        this.currentValue = f;
        this.startValue = f;
        this.targetValue = f;
    }

    public AnimationUtil() {
        this(0.0f, 1, null);
    }

    public static final /* synthetic */ FloatEasing access$getLINEAR_EASING$cp() {
        return LINEAR_EASING;
    }
}
