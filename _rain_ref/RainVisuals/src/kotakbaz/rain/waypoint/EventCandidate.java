package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EventCandidate {
    @NotNull private final String id;
    @NotNull private final String phase;
    @NotNull private final FunTimeEventServiceStatus status;
    private final int secondsLeft;
    private final boolean system;
    @Nullable private final String loot;

    @NotNull
    public String toString() {
        return "Candidate(id="
                + this.id
                + ", phase="
                + this.phase
                + ", status="
                + this.status
                + ", secondsLeft="
                + this.secondsLeft
                + ", loot="
                + this.loot
                + ", system="
                + this.system
                + ")";
    }

    @NotNull
    public final FunTimeEventServiceStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getPhase() {
        return this.phase;
    }

    public EventCandidate(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            int var4,
            @Nullable String var5,
            boolean var6) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6);
    }

    public final int getSecondsLeft() {
        return this.secondsLeft;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @Nullable
    public final String getLoot() {
        return this.loot;
    }

    @NotNull
    public final String component2() {
        return this.phase;
    }

    public final boolean getSystem() {
        return this.system;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof EventCandidate var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
        } else if (!Intrinsics.areEqual(this.phase, var2.phase)) {
            return false;
        } else if (this.status != var2.status) {
            return false;
        } else if (this.secondsLeft != var2.secondsLeft) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.loot, var2.loot) ? false : this.system == var2.system;
        }
    }

    public final boolean component6() {
        return this.system;
    }

    public final int component4() {
        return this.secondsLeft;
    }

    public int hashCode() {
        int var1 = this.id.hashCode();
        var1 = var1 * 31 + this.phase.hashCode();
        var1 = var1 * 31 + this.status.hashCode();
        var1 = var1 * 31 + Integer.hashCode(this.secondsLeft);
        var1 = var1 * 31 + (this.loot == null ? 0 : this.loot.hashCode());
        return var1 * 31 + Boolean.hashCode(this.system);
    }

    @NotNull
    public final EventCandidate copy(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            int var4,
            @Nullable String var5,
            boolean var6) {
        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "phase");
        Intrinsics.checkNotNullParameter(var3, "status");
        return new EventCandidate(var1, var2, var3, var4, var5, var6);
    }

    @Nullable
    public final String component5() {
        return this.loot;
    }

    @NotNull
    public final FunTimeEventServiceStatus component3() {
        return this.status;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            int var4,
            @Nullable String var5,
            boolean var6) {

        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "phase");
        Intrinsics.checkNotNullParameter(var3, "status");

        return null;
    }

    private EventCandidate(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            int var4,
            @Nullable String var5,
            boolean var6) {
        super();
        this.id = var1;
        this.phase = var2;
        this.status = var3;
        this.secondsLeft = var4;
        this.loot = var5;
        this.system = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ EventCandidate copy$default(
            EventCandidate eventCandidate,
            String string,
            String string2,
            FunTimeEventServiceStatus funTimeEventServiceStatus,
            int n,
            String string3,
            boolean bl,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            string = eventCandidate.id;
        }
        if ((n2 & 2) != 0) {
            string2 = eventCandidate.phase;
        }
        if ((n2 & 4) != 0) {
            funTimeEventServiceStatus = eventCandidate.status;
        }
        if ((n2 & 8) != 0) {
            n = eventCandidate.secondsLeft;
        }
        if ((n2 & 0x10) != 0) {
            string3 = eventCandidate.loot;
        }
        if ((n2 & 0x20) != 0) {
            bl = eventCandidate.system;
        }
        return eventCandidate.copy(string, string2, funTimeEventServiceStatus, n, string3, bl);
    }
}
