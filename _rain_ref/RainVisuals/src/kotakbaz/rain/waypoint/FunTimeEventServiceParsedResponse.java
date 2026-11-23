package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

public final class FunTimeEventServiceParsedResponse {
    @NotNull private final List<FunTimeEventServiceEvent> events;
    @NotNull private final Map<Integer, Integer> systemCountdowns;
    private final long fetchedAt;

    @NotNull
    public final Map<Integer, Integer> getSystemCountdowns() {
        return this.systemCountdowns;
    }

    public final long component2() {
        return this.fetchedAt;
    }

    @NotNull
    public String toString() {
        return "ParsedResponse(events="
                + this.events
                + ", fetchedAt="
                + this.fetchedAt
                + ", systemCountdowns="
                + this.systemCountdowns
                + ")";
    }

    @NotNull
    public final FunTimeEventServiceParsedResponse copy(
            @NotNull List<FunTimeEventServiceEvent> var1,
            long var2,
            @NotNull Map<Integer, Integer> var4) {
        Intrinsics.checkNotNullParameter(var1, "events");
        Intrinsics.checkNotNullParameter(var4, "systemCountdowns");
        return new FunTimeEventServiceParsedResponse(var1, var2, var4);
    }

    public FunTimeEventServiceParsedResponse(
            @NotNull List<FunTimeEventServiceEvent> var1,
            long var2,
            @NotNull Map<Integer, Integer> var4) {
        this(prepareConstructor1(var1, var2, var4), var1, var2, var4);
    }

    public int hashCode() {
        int var1 = this.events.hashCode();
        var1 = var1 * 31 + Long.hashCode(this.fetchedAt);
        return var1 * 31 + this.systemCountdowns.hashCode();
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FunTimeEventServiceParsedResponse var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.events, var2.events)) {
            return false;
        } else {
            return this.fetchedAt != var2.fetchedAt
                    ? false
                    : Intrinsics.areEqual(this.systemCountdowns, var2.systemCountdowns);
        }
    }

    @NotNull
    public final List<FunTimeEventServiceEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final Map<Integer, Integer> component3() {
        return this.systemCountdowns;
    }

    @NotNull
    public final List<FunTimeEventServiceEvent> component1() {
        return this.events;
    }

    public final long getFetchedAt() {
        return this.fetchedAt;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull List<FunTimeEventServiceEvent> var1,
            long var2,
            @NotNull Map<Integer, Integer> var4) {

        Intrinsics.checkNotNullParameter(var1, "events");
        Intrinsics.checkNotNullParameter(var4, "systemCountdowns");

        return null;
    }

    private FunTimeEventServiceParsedResponse(
            ConstructorPrelude1 constructorPrelude,
            @NotNull List<FunTimeEventServiceEvent> var1,
            long var2,
            @NotNull Map<Integer, Integer> var4) {
        super();
        this.events = var1;
        this.fetchedAt = var2;
        this.systemCountdowns = var4;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventServiceParsedResponse copy$default(
            FunTimeEventServiceParsedResponse funTimeEventServiceParsedResponse,
            List list,
            long l,
            Map map,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            list = funTimeEventServiceParsedResponse.events;
        }
        if ((n & 2) != 0) {
            l = funTimeEventServiceParsedResponse.fetchedAt;
        }
        if ((n & 4) != 0) {
            map = funTimeEventServiceParsedResponse.systemCountdowns;
        }
        return funTimeEventServiceParsedResponse.copy(list, l, map);
    }
}
