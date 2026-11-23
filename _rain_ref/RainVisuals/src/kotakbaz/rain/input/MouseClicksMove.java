package kotakbaz.rain.input;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class MouseClicksMove {
    private final int target;
    @NotNull private final List<MouseClicksClick> clicks;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof MouseClicksMove var2)) {
            return false;
        } else {
            return this.target != var2.target
                    ? false
                    : Intrinsics.areEqual(this.clicks, var2.clicks);
        }
    }

    public final int getTarget() {
        return this.target;
    }

    public final int component1() {
        return this.target;
    }

    @NotNull
    public final List<MouseClicksClick> getClicks() {
        return this.clicks;
    }

    @NotNull
    public final MouseClicksMove copy(int var1, @NotNull List<MouseClicksClick> var2) {
        Intrinsics.checkNotNullParameter(var2, "clicks");
        return new MouseClicksMove(var1, var2);
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.target);
        return var1 * 31 + this.clicks.hashCode();
    }

    public MouseClicksMove(int var1, @NotNull List<MouseClicksClick> var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final List<MouseClicksClick> component2() {
        return this.clicks;
    }

    @NotNull
    public String toString() {
        return "" + this.target + this.clicks;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            int var1, @NotNull List<MouseClicksClick> var2) {

        Intrinsics.checkNotNullParameter(var2, "clicks");

        return null;
    }

    private MouseClicksMove(
            ConstructorPrelude1 constructorPrelude,
            int var1,
            @NotNull List<MouseClicksClick> var2) {
        super();
        this.target = var1;
        this.clicks = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ MouseClicksMove copy$default(
            MouseClicksMove mouseClicksMove, int n, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = mouseClicksMove.target;
        }
        if ((n2 & 2) != 0) {
            list = mouseClicksMove.clicks;
        }
        return mouseClicksMove.copy(n, list);
    }
}
