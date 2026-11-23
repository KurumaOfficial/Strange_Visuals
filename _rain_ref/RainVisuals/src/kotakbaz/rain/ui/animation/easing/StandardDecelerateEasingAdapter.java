package kotakbaz.rain.ui.animation.easing;

import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.FloatEasing;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class StandardDecelerateEasingAdapter implements FloatEasing, FunctionAdapter {
    public final boolean equals(Object var1) {
        return var1 instanceof FloatEasing
                ? (var1 instanceof FunctionAdapter
                        ? Intrinsics.areEqual(
                                this.getFunctionDelegate(),
                                ((FunctionAdapter) var1).getFunctionDelegate())
                        : false)
                : false;
    }

    public StandardDecelerateEasingAdapter(Easings var1) {
        this.$tmp0 = var1;
    }

    public final Function<?> getFunctionDelegate() {
        return (Function<?>)
                (new FunctionReferenceImpl(
                        1,
                        this.$tmp0,
                        Easings.class,
                        "standardDecelerate",
                        "standardDecelerate(F)F",
                        0));
    }

    public final int hashCode() {
        return this.getFunctionDelegate().hashCode();
    }

    public final float apply(float var1) {
        return this.$tmp0.standardDecelerate(var1);
    }

    final kotakbaz.rain.ui.animation.Easings $tmp0;
}
