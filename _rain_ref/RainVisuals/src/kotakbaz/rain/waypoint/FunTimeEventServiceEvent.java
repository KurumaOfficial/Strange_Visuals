package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventServiceEvent {
    private final int anarchy;
    @NotNull private final FunTimeEventServiceStatus status;
    @Nullable private final Integer reportedSeconds;
    @NotNull private final String name;
    private final boolean highlighted;
    @Nullable private final Long deadlineAt;
    @NotNull private final String timerIdentity;

    @NotNull
    public final String statusText(long var1) {
        Integer var3 = this.remainingSeconds(var1);
        return var3 != null && this.status.getHasCountdown()
                ? this.status.getLabel()
                        + ": "
                        + FunTimeEventService.access$formatDuration(
                                FunTimeEventService.INSTANCE, var3)
                : this.status.getLabel();
    }

    @NotNull
    public final FunTimeEventServiceStatus component3() {
        return this.status;
    }

    public final boolean component6() {
        return this.highlighted;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int getAnarchy() {
        return this.anarchy;
    }

    @Nullable
    public final Integer remainingSeconds(long var1) {
        Integer var10000;
        if (this.deadlineAt != null) {
            long var3 = ((Number) this.deadlineAt).longValue();
            boolean var5 = false;
            var10000 = RangesKt.coerceAtLeast((int) ((var3 - var1 + 999L) / 1000L), 0);
        } else {
            var10000 = null;
        }

        return var10000;
    }

    public FunTimeEventServiceEvent(
            int var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            @Nullable Integer var4,
            @Nullable Long var5,
            boolean var6,
            @NotNull String var7) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6, var7),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var7);
    }

    @NotNull
    public String toString() {
        return "Event(anarchy="
                + this.anarchy
                + ", name="
                + this.name
                + ", status="
                + this.status
                + ", reportedSeconds="
                + this.reportedSeconds
                + ", deadlineAt="
                + this.deadlineAt
                + ", highlighted="
                + this.highlighted
                + ", timerIdentity="
                + this.timerIdentity
                + ")";
    }

    public final int sortPriority() {
        return this.status.getPriority();
    }

    public final int component1() {
        return this.anarchy;
    }

    @NotNull
    public final FunTimeEventServiceEvent copy(
            int var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            @Nullable Integer var4,
            @Nullable Long var5,
            boolean var6,
            @NotNull String var7) {
        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "status");
        Intrinsics.checkNotNullParameter(var7, "timerIdentity");
        return new FunTimeEventServiceEvent(var1, var2, var3, var4, var5, var6, var7);
    }

    public final boolean getKnown() {
        return this.highlighted;
    }

    @NotNull
    public final FunTimeEventServiceStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.anarchy);
        var1 = var1 * 31 + this.name.hashCode();
        var1 = var1 * 31 + this.status.hashCode();
        var1 = var1 * 31 + (this.reportedSeconds == null ? 0 : this.reportedSeconds.hashCode());
        var1 = var1 * 31 + (this.deadlineAt == null ? 0 : this.deadlineAt.hashCode());
        var1 = var1 * 31 + Boolean.hashCode(this.highlighted);
        return var1 * 31 + this.timerIdentity.hashCode();
    }

    @NotNull
    public final String component7$rain_visuals() {
        return this.timerIdentity;
    }

    @Nullable
    public final Long getDeadlineAt() {
        return this.deadlineAt;
    }

    @Nullable
    public final Integer component4() {
        return this.reportedSeconds;
    }

    @Nullable
    public final Long component5() {
        return this.deadlineAt;
    }

    @Nullable
    public final Integer getReportedSeconds() {
        return this.reportedSeconds;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FunTimeEventServiceEvent var2)) {
            return false;
        } else if (this.anarchy != var2.anarchy) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else if (this.status != var2.status) {
            return false;
        } else if (!Intrinsics.areEqual(this.reportedSeconds, var2.reportedSeconds)) {
            return false;
        } else if (!Intrinsics.areEqual(this.deadlineAt, var2.deadlineAt)) {
            return false;
        } else {
            return this.highlighted != var2.highlighted
                    ? false
                    : Intrinsics.areEqual(this.timerIdentity, var2.timerIdentity);
        }
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getHighlighted() {
        return this.highlighted;
    }

    @NotNull
    public final String getTimerIdentity$rain_visuals() {
        return this.timerIdentity;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            int var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            @Nullable Integer var4,
            @Nullable Long var5,
            boolean var6,
            @NotNull String var7) {

        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "status");
        Intrinsics.checkNotNullParameter(var7, "timerIdentity");

        return null;
    }

    private FunTimeEventServiceEvent(
            ConstructorPrelude1 constructorPrelude,
            int var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            @Nullable Integer var4,
            @Nullable Long var5,
            boolean var6,
            @NotNull String var7) {
        super();
        this.anarchy = var1;
        this.name = var2;
        this.status = var3;
        this.reportedSeconds = var4;
        this.deadlineAt = var5;
        this.highlighted = var6;
        this.timerIdentity = var7;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventServiceEvent copy$default(
            FunTimeEventServiceEvent funTimeEventServiceEvent,
            int n,
            String string,
            FunTimeEventServiceStatus funTimeEventServiceStatus,
            Integer n2,
            Long l,
            boolean bl,
            String string2,
            int n3,
            Object object) {
        if ((n3 & 1) != 0) {
            n = funTimeEventServiceEvent.anarchy;
        }
        if ((n3 & 2) != 0) {
            string = funTimeEventServiceEvent.name;
        }
        if ((n3 & 4) != 0) {
            funTimeEventServiceStatus = funTimeEventServiceEvent.status;
        }
        if ((n3 & 8) != 0) {
            n2 = funTimeEventServiceEvent.reportedSeconds;
        }
        if ((n3 & 0x10) != 0) {
            l = funTimeEventServiceEvent.deadlineAt;
        }
        if ((n3 & 0x20) != 0) {
            bl = funTimeEventServiceEvent.highlighted;
        }
        if ((n3 & 0x40) != 0) {
            string2 = funTimeEventServiceEvent.timerIdentity;
        }
        return funTimeEventServiceEvent.copy(
                n, string, funTimeEventServiceStatus, n2, l, bl, string2);
    }
}
