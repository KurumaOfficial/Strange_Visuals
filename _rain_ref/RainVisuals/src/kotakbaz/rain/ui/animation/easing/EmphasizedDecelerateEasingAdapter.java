package kotakbaz.rain.ui.animation.easing;

import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.FloatEasing;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

public final class EmphasizedDecelerateEasingAdapter implements FunctionAdapter, FloatEasing {
    final /* synthetic */ Easings $tmp0;

    @Override
    public final float apply(float f) {
        return this.$tmp0.emphasizedDecelerate(f);
    }

    public final int hashCode() {
        return ((FunctionAdapter) this).getFunctionDelegate().hashCode();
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

    @Override
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(
                1,
                this.$tmp0,
                Easings.class,
                "emphasizedDecelerate",
                "emphasizedDecelerate(F)F",
                0);
    }

    public EmphasizedDecelerateEasingAdapter(Easings easings) {
        super();
        this.$tmp0 = easings;
    }
}
