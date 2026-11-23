package kotakbaz.rain.ui.animation;

import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class AnimatedText {
    private final float duration;
    @NotNull private final AnimationUtil animation;
    @NotNull private String current;
    private final float travel;
    @NotNull private String previous;

    public AnimatedText(float f, float f2) {
        super();
        this.duration = f;
        this.travel = f2;
        this.animation = new AnimationUtil(1.0f);
        this.current = "";
        this.previous = "";
    }

    public /* synthetic */ AnimatedText(
            float f, float f2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? (f = 190.0f) : f), (((n & 2) != 0) ? (f2 = 2.0f) : f2));
    }

    @NotNull
    public final List<AnimatedTextLayer> update(@Nullable String string) {
        String string2;
        String string3 = string;
        if (string3 == null) {
            string3 = "";
        }
        if (!Intrinsics.areEqual(string2 = string3, this.current)) {
            this.previous = this.current;
            this.current = string2;
            AnimationUtil.animate$default(this.animation, 0.0f, 0.0f, null, 4, null);
        }
        Object object = Easings.INSTANCE;
        float f =
                RangesKt.coerceIn(
                        this.animation.animate(
                                1.0f,
                                this.duration,
                                new StandardDecelerateEasingAdapter((Easings) object)),
                        0.0f,
                        1.0f);
        object = new ArrayList(2);
        if (((CharSequence) this.previous).length() > 0 && f < 0.999f) {
            ((Collection) object)
                    .add(new AnimatedTextLayer(this.previous, 1.0f - f, -this.travel * f));
        }
        if (((CharSequence) this.current).length() > 0 && f > 0.001f) {
            ((Collection) object)
                    .add(new AnimatedTextLayer(this.current, f, this.travel * (1.0f - f)));
        }
        if (f >= 0.999f) {
            this.previous = "";
        }
        return (List) object;
    }

    public final void reset() {
        this.current = "";
        this.previous = "";
        AnimationUtil.animate$default(this.animation, 1.0f, 0.0f, null, 4, null);
    }

    public AnimatedText() {
        this(0.0f, 0.0f, 3, null);
    }
}
