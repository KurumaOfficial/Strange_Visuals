package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventServiceRawEvent {
    @NotNull private final String type;
    private final int secondsLeft;
    @Nullable private final String phase;
    @Nullable private final String loot;
    @Nullable private final String id;

    @NotNull
    public String toString() {
        return "RawEvent(type="
                + this.type
                + ", id="
                + this.id
                + ", phase="
                + this.phase
                + ", secondsLeft="
                + this.secondsLeft
                + ", loot="
                + this.loot
                + ")";
    }

    @NotNull
    public final FunTimeEventServiceRawEvent copy(
            @NotNull String var1,
            @Nullable String var2,
            @Nullable String var3,
            int var4,
            @Nullable String var5) {
        Intrinsics.checkNotNullParameter(var1, "type");
        return new FunTimeEventServiceRawEvent(var1, var2, var3, var4, var5);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FunTimeEventServiceRawEvent var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.type, var2.type)) {
            return false;
        } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
        } else if (!Intrinsics.areEqual(this.phase, var2.phase)) {
            return false;
        } else {
            return this.secondsLeft != var2.secondsLeft
                    ? false
                    : Intrinsics.areEqual(this.loot, var2.loot);
        }
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final int getSecondsLeft() {
        return this.secondsLeft;
    }

    public FunTimeEventServiceRawEvent(
            @NotNull String var1,
            @Nullable String var2,
            @Nullable String var3,
            int var4,
            @Nullable String var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @Nullable
    public final String component5() {
        return this.loot;
    }

    public final int component4() {
        return this.secondsLeft;
    }

    @Nullable
    public final String getLoot() {
        return this.loot;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int var1 = this.type.hashCode();
        var1 = var1 * 31 + (this.id == null ? 0 : this.id.hashCode());
        var1 = var1 * 31 + (this.phase == null ? 0 : this.phase.hashCode());
        var1 = var1 * 31 + Integer.hashCode(this.secondsLeft);
        return var1 * 31 + (this.loot == null ? 0 : this.loot.hashCode());
    }

    @Nullable
    public final String component3() {
        return this.phase;
    }

    @Nullable
    public final String getPhase() {
        return this.phase;
    }

    @Nullable
    public final String component2() {
        return this.id;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @Nullable String var2,
            @Nullable String var3,
            int var4,
            @Nullable String var5) {

        Intrinsics.checkNotNullParameter(var1, "type");

        return null;
    }

    private FunTimeEventServiceRawEvent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @Nullable String var2,
            @Nullable String var3,
            int var4,
            @Nullable String var5) {
        super();
        this.type = var1;
        this.id = var2;
        this.phase = var3;
        this.secondsLeft = var4;
        this.loot = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventServiceRawEvent copy$default(
            FunTimeEventServiceRawEvent funTimeEventServiceRawEvent,
            String string,
            String string2,
            String string3,
            int n,
            String string4,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            string = funTimeEventServiceRawEvent.type;
        }
        if ((n2 & 2) != 0) {
            string2 = funTimeEventServiceRawEvent.id;
        }
        if ((n2 & 4) != 0) {
            string3 = funTimeEventServiceRawEvent.phase;
        }
        if ((n2 & 8) != 0) {
            n = funTimeEventServiceRawEvent.secondsLeft;
        }
        if ((n2 & 0x10) != 0) {
            string4 = funTimeEventServiceRawEvent.loot;
        }
        return funTimeEventServiceRawEvent.copy(string, string2, string3, n, string4);
    }
}
