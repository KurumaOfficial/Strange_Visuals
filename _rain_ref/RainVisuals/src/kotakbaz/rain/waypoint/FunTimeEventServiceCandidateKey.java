package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventServiceCandidateKey {
    @NotNull private final String id;
    @NotNull private final String phase;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FunTimeEventServiceCandidateKey var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.id, var2.id)
                    ? false
                    : Intrinsics.areEqual(this.phase, var2.phase);
        }
    }

    public FunTimeEventServiceCandidateKey(@NotNull String var1, @NotNull String var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPhase() {
        return this.phase;
    }

    public int hashCode() {
        int var1 = this.id.hashCode();
        return var1 * 31 + this.phase.hashCode();
    }

    @NotNull
    public String toString() {
        return "CandidateKey(id=" + this.id + ", phase=" + this.phase + ")";
    }

    @NotNull
    public final String component2() {
        return this.phase;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final FunTimeEventServiceCandidateKey copy(@NotNull String var1, @NotNull String var2) {
        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "phase");
        return new FunTimeEventServiceCandidateKey(var1, var2);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2) {

        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "phase");

        return null;
    }

    private FunTimeEventServiceCandidateKey(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, @NotNull String var2) {
        super();
        this.id = var1;
        this.phase = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FunTimeEventServiceCandidateKey copy$default(
            FunTimeEventServiceCandidateKey funTimeEventServiceCandidateKey,
            String string,
            String string2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = funTimeEventServiceCandidateKey.id;
        }
        if ((n & 2) != 0) {
            string2 = funTimeEventServiceCandidateKey.phase;
        }
        return funTimeEventServiceCandidateKey.copy(string, string2);
    }
}
