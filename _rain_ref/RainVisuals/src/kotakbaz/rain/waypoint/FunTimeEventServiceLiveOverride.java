package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventServiceLiveOverride {
    private final long expiresAt;
    @NotNull private final FunTimeEventServiceEvent event;

    public FunTimeEventServiceLiveOverride(@NotNull FunTimeEventServiceEvent var1, long var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public final long component2() {
        return this.expiresAt;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FunTimeEventServiceLiveOverride var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.event, var2.event)
                    ? false
                    : this.expiresAt == var2.expiresAt;
        }
    }

    public final long getExpiresAt() {
        return this.expiresAt;
    }

    @NotNull
    public final FunTimeEventServiceEvent component1() {
        return this.event;
    }

    @NotNull
    public String toString() {
        return "LiveOverride(event=" + this.event + ", expiresAt=" + this.expiresAt + ")";
    }

    @NotNull
    public final FunTimeEventServiceLiveOverride copy(
            @NotNull FunTimeEventServiceEvent var1, long var2) {
        Intrinsics.checkNotNullParameter(var1, "event");
        return new FunTimeEventServiceLiveOverride(var1, var2);
    }

    public int hashCode() {
        int var1 = this.event.hashCode();
        return var1 * 31 + Long.hashCode(this.expiresAt);
    }

    @NotNull
    public final FunTimeEventServiceEvent getEvent() {
        return this.event;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull FunTimeEventServiceEvent var1, long var2) {

        Intrinsics.checkNotNullParameter(var1, "event");

        return null;
    }

    private FunTimeEventServiceLiveOverride(
            ConstructorPrelude1 constructorPrelude,
            @NotNull FunTimeEventServiceEvent var1,
            long var2) {
        super();
        this.event = var1;
        this.expiresAt = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventServiceLiveOverride copy$default(
            FunTimeEventServiceLiveOverride funTimeEventServiceLiveOverride,
            FunTimeEventServiceEvent funTimeEventServiceEvent,
            long l,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            funTimeEventServiceEvent = funTimeEventServiceLiveOverride.event;
        }
        if ((n & 2) != 0) {
            l = funTimeEventServiceLiveOverride.expiresAt;
        }
        return funTimeEventServiceLiveOverride.copy(funTimeEventServiceEvent, l);
    }
}
