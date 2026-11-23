package kotakbaz.rain.ui.animation.easing;

import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.FloatEasing;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class LinearEasingAdapter implements FloatEasing, FunctionAdapter {
    final /* synthetic */ Easings $tmp0;

    @Override
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.$tmp0, Easings.class, "linear", "linear(F)F", 0);
    }

    @Override
    public final float apply(float f) {
        return this.$tmp0.linear(f);
    }

    public LinearEasingAdapter(Easings easings) {
        super();
        this.$tmp0 = easings;
    }

    public final boolean equals(Object object) {
        return object instanceof FloatEasing
                ? (object instanceof FunctionAdapter
                        ? Intrinsics.areEqual(
                                ((FunctionAdapter) this).getFunctionDelegate(),
                                ((FunctionAdapter) object).getFunctionDelegate())
                        : false)
                : false;
    }

    public final int hashCode() {
        return ((FunctionAdapter) this).getFunctionDelegate().hashCode();
    }
}
