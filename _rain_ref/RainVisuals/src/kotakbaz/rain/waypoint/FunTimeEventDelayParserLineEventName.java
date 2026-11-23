package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventDelayParserLineEventName implements FunTimeEventDelayParserLine {
    private final int index;
    @NotNull private final String name;

    @NotNull
    public final String getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FunTimeEventDelayParserLineEventName var2)) {
            return false;
        } else {
            return this.index != var2.index ? false : Intrinsics.areEqual(this.name, var2.name);
        }
    }

    public FunTimeEventDelayParserLineEventName(int var1, @NotNull String var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public final int component1() {
        return this.index;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.index);
        return var1 * 31 + this.name.hashCode();
    }

    public final int getIndex() {
        return this.index;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final FunTimeEventDelayParserLineEventName copy(int var1, @NotNull String var2) {
        Intrinsics.checkNotNullParameter(var2, "name");
        return new FunTimeEventDelayParserLineEventName(var1, var2);
    }

    @NotNull
    public String toString() {
        return this.index + this.name;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(int var1, @NotNull String var2) {

        Intrinsics.checkNotNullParameter(var2, "name");

        return null;
    }

    private FunTimeEventDelayParserLineEventName(
            ConstructorPrelude1 constructorPrelude, int var1, @NotNull String var2) {
        super();
        this.index = var1;
        this.name = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventDelayParserLineEventName copy$default(
            FunTimeEventDelayParserLineEventName funTimeEventDelayParserLineEventName,
            int n,
            String string,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            n = funTimeEventDelayParserLineEventName.index;
        }
        if ((n2 & 2) != 0) {
            string = funTimeEventDelayParserLineEventName.name;
        }
        return funTimeEventDelayParserLineEventName.copy(n, string);
    }
}
