package kotakbaz.rain.ui.animation.easing;

import kotakbaz.rain.ui.animation.FloatEasing;

import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunctionEasingAdapter implements FloatEasing, FunctionAdapter {
    private final /* synthetic */ Function1 function;

    @Override
    public final /* synthetic */ float apply(float f) {
        return ((Number) this.function.invoke(Float.valueOf(f))).floatValue();
    }

    public final boolean equals(@Nullable Object object) {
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

    public FunctionEasingAdapter(Function1 function1) {
        this(prepareConstructor1(function1), function1);
    }

    @Override
    @NotNull
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(Function1 function1) {

        Intrinsics.checkNotNullParameter(function1, "function");

        return null;
    }

    private FunctionEasingAdapter(ConstructorPrelude1 constructorPrelude, Function1 function1) {
        super();
        this.function = function1;
    }
}
