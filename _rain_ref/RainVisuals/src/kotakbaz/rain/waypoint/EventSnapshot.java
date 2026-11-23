package kotakbaz.rain.waypoint;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class EventSnapshot {
    @NotNull private final List<FunTimeEventServiceEvent> events;
    private final boolean failed;
    private final long updatedAt;
    private final long generation;
    private final boolean loading;

    public final long component1() {
        return this.generation;
    }

    public EventSnapshot() {
        this(0L, null, false, false, 0L, 31, null);
    }

    @NotNull
    public final List<FunTimeEventServiceEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final List<FunTimeEventServiceEvent> component2() {
        return this.events;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    @NotNull
    public String toString() {
        return "Snapshot(generation="
                + this.generation
                + ", events="
                + this.events
                + ", loading="
                + this.loading
                + ", failed="
                + this.failed
                + ", updatedAt="
                + this.updatedAt
                + ")";
    }

    public final long component5() {
        return this.updatedAt;
    }

    public final long getGeneration() {
        return this.generation;
    }

    public final boolean component3() {
        return this.loading;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof EventSnapshot var2)) {
            return false;
        } else if (this.generation != var2.generation) {
            return false;
        } else if (!Intrinsics.areEqual(this.events, var2.events)) {
            return false;
        } else if (this.loading != var2.loading) {
            return false;
        } else {
            return this.failed != var2.failed ? false : this.updatedAt == var2.updatedAt;
        }
    }

    public EventSnapshot(
            long var1,
            @NotNull List<FunTimeEventServiceEvent> var3,
            boolean var4,
            boolean var5,
            long var6) {
        this(prepareConstructor1(var1, var3, var4, var5, var6), var1, var3, var4, var5, var6);
    }

    public final boolean component4() {
        return this.failed;
    }

    public final boolean getFailed() {
        return this.failed;
    }

    public int hashCode() {
        int var1 = Long.hashCode(this.generation);
        var1 = var1 * 31 + this.events.hashCode();
        var1 = var1 * 31 + Boolean.hashCode(this.loading);
        var1 = var1 * 31 + Boolean.hashCode(this.failed);
        return var1 * 31 + Long.hashCode(this.updatedAt);
    }

    @NotNull
    public final EventSnapshot copy(
            long var1,
            @NotNull List<FunTimeEventServiceEvent> var3,
            boolean var4,
            boolean var5,
            long var6) {
        Intrinsics.checkNotNullParameter(var3, "events");
        return new EventSnapshot(var1, var3, var4, var5, var6);
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            long var1,
            @NotNull List<FunTimeEventServiceEvent> var3,
            boolean var4,
            boolean var5,
            long var6) {

        Intrinsics.checkNotNullParameter(var3, "events");

        return null;
    }

    private EventSnapshot(
            ConstructorPrelude1 constructorPrelude,
            long var1,
            @NotNull List<FunTimeEventServiceEvent> var3,
            boolean var4,
            boolean var5,
            long var6) {
        super();
        this.generation = var1;
        this.events = var3;
        this.loading = var4;
        this.failed = var5;
        this.updatedAt = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ EventSnapshot copy$default(
            EventSnapshot eventSnapshot,
            long l,
            List list,
            boolean bl,
            boolean bl2,
            long l2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            l = eventSnapshot.generation;
        }
        if ((n & 2) != 0) {
            list = eventSnapshot.events;
        }
        if ((n & 4) != 0) {
            bl = eventSnapshot.loading;
        }
        if ((n & 8) != 0) {
            bl2 = eventSnapshot.failed;
        }
        if ((n & 0x10) != 0) {
            l2 = eventSnapshot.updatedAt;
        }
        return eventSnapshot.copy(l, list, bl, bl2, l2);
    }

    public /* synthetic */ EventSnapshot(
            long l,
            List list,
            boolean bl,
            boolean bl2,
            long l2,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (((n & 1) != 0) ? (l = 0L) : l),
                (((n & 2) != 0) ? (list = CollectionsKt.emptyList()) : list),
                (((n & 4) != 0) ? (bl = false) : bl),
                (((n & 8) != 0) ? (bl2 = false) : bl2),
                (((n & 0x10) != 0) ? (l2 = 0L) : l2));
    }
}
