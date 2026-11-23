package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventDelayParserLineNoActiveEvent implements FunTimeEventDelayParserLine {
    @Nullable private final Integer index;

    @Nullable
    public final Integer component1() {
        return this.index;
    }

    @Nullable
    public final Integer getIndex() {
        return this.index;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else {
            return !(var1 instanceof FunTimeEventDelayParserLineNoActiveEvent var2)
                    ? false
                    : Intrinsics.areEqual(this.index, var2.index);
        }
    }

    public int hashCode() {
        return this.index == null ? 0 : this.index.hashCode();
    }

    public FunTimeEventDelayParserLineNoActiveEvent(@Nullable Integer var1) {
        this.index = var1;
    }

    @NotNull
    public String toString() {
        return this.index + "";
    }

    @NotNull
    public final FunTimeEventDelayParserLineNoActiveEvent copy(@Nullable Integer var1) {
        return new FunTimeEventDelayParserLineNoActiveEvent(var1);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventDelayParserLineNoActiveEvent copy$default(
            FunTimeEventDelayParserLineNoActiveEvent funTimeEventDelayParserLineNoActiveEvent,
            Integer n,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            n = funTimeEventDelayParserLineNoActiveEvent.index;
        }
        return funTimeEventDelayParserLineNoActiveEvent.copy(n);
    }
}
