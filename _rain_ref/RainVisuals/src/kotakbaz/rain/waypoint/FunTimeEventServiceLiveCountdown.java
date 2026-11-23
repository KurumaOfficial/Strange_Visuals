package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventServiceLiveCountdown {
    @Nullable private final Integer anarchy;
    private final long deadlineAt;

    @NotNull
    public final FunTimeEventServiceLiveCountdown copy(@Nullable Integer var1, long var2) {
        return new FunTimeEventServiceLiveCountdown(var1, var2);
    }

    @Nullable
    public final Integer getAnarchy() {
        return this.anarchy;
    }

    public final long getDeadlineAt() {
        return this.deadlineAt;
    }

    public FunTimeEventServiceLiveCountdown(@Nullable Integer var1, long var2) {
        this.anarchy = var1;
        this.deadlineAt = var2;
    }

    @Nullable
    public final Integer component1() {
        return this.anarchy;
    }

    @NotNull
    public String toString() {
        return "LiveCountdown(anarchy=" + this.anarchy + ", deadlineAt=" + this.deadlineAt + ")";
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FunTimeEventServiceLiveCountdown var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.anarchy, var2.anarchy)
                    ? false
                    : this.deadlineAt == var2.deadlineAt;
        }
    }

    public int hashCode() {
        int var1 = this.anarchy == null ? 0 : this.anarchy.hashCode();
        return var1 * 31 + Long.hashCode(this.deadlineAt);
    }

    public final long component2() {
        return this.deadlineAt;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventServiceLiveCountdown copy$default(
            FunTimeEventServiceLiveCountdown funTimeEventServiceLiveCountdown,
            Integer n,
            long l,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            n = funTimeEventServiceLiveCountdown.anarchy;
        }
        if ((n2 & 2) != 0) {
            l = funTimeEventServiceLiveCountdown.deadlineAt;
        }
        return funTimeEventServiceLiveCountdown.copy(n, l);
    }
}
