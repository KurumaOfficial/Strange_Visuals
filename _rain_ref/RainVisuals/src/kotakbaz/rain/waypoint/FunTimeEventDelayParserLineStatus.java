package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventDelayParserLineStatus implements FunTimeEventDelayParserLine {
    @NotNull private final String raw;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else {
            return !(var1 instanceof FunTimeEventDelayParserLineStatus var2)
                    ? false
                    : Intrinsics.areEqual(this.raw, var2.raw);
        }
    }

    @NotNull
    public final String getRaw() {
        return this.raw;
    }

    @NotNull
    public final String component1() {
        return this.raw;
    }

    public FunTimeEventDelayParserLineStatus(@NotNull String var1) {
        this(prepareConstructor1(var1), var1);
    }

    public int hashCode() {
        return this.raw.hashCode();
    }

    @NotNull
    public String toString() {
        return this.raw + "";
    }

    @NotNull
    public final FunTimeEventDelayParserLineStatus copy(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "raw");
        return new FunTimeEventDelayParserLineStatus(var1);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull String var1) {

        Intrinsics.checkNotNullParameter(var1, "raw");

        return null;
    }

    private FunTimeEventDelayParserLineStatus(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1) {
        super();
        this.raw = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventDelayParserLineStatus copy$default(
            FunTimeEventDelayParserLineStatus funTimeEventDelayParserLineStatus,
            String string,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = funTimeEventDelayParserLineStatus.raw;
        }
        return funTimeEventDelayParserLineStatus.copy(string);
    }
}
