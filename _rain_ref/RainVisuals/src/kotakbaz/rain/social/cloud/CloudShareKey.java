package kotakbaz.rain.social.cloud;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CloudShareKey {
    private final int usedActivations;
    @NotNull private final String id;
    private final boolean revoked;
    @Nullable private final Integer maxActivations;
    @Nullable private final Integer remainingActivations;
    @NotNull private final String key;

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final Integer component5() {
        return this.remainingActivations;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public int hashCode() {
        int var1 = this.id.hashCode();
        var1 = var1 * 31 + this.key.hashCode();
        var1 = var1 * 31 + (this.maxActivations == null ? 0 : this.maxActivations.hashCode());
        var1 = var1 * 31 + Integer.hashCode(this.usedActivations);
        var1 =
                var1 * 31
                        + (this.remainingActivations == null
                                ? 0
                                : this.remainingActivations.hashCode());
        return var1 * 31 + Boolean.hashCode(this.revoked);
    }

    public CloudShareKey(
            @NotNull String var1,
            @NotNull String var2,
            @Nullable Integer var3,
            int var4,
            @Nullable Integer var5,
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

    @Nullable
    public final Integer component3() {
        return this.maxActivations;
    }

    public final int component4() {
        return this.usedActivations;
    }

    @NotNull
    public String toString() {
        return this.id
                + this.key
                + this.maxActivations
                + this.usedActivations
                + this.remainingActivations
                + this.revoked;
    }

    public final boolean getRevoked() {
        return this.revoked;
    }

    @Nullable
    public final Integer getRemainingActivations() {
        return this.remainingActivations;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof CloudShareKey var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
        } else if (!Intrinsics.areEqual(this.key, var2.key)) {
            return false;
        } else if (!Intrinsics.areEqual(this.maxActivations, var2.maxActivations)) {
            return false;
        } else if (this.usedActivations != var2.usedActivations) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.remainingActivations, var2.remainingActivations)
                    ? false
                    : this.revoked == var2.revoked;
        }
    }

    public final int getUsedActivations() {
        return this.usedActivations;
    }

    @NotNull
    public final String component2() {
        return this.key;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Integer getMaxActivations() {
        return this.maxActivations;
    }

    public final boolean component6() {
        return this.revoked;
    }

    @NotNull
    public final CloudShareKey copy(
            @NotNull String var1,
            @NotNull String var2,
            @Nullable Integer var3,
            int var4,
            @Nullable Integer var5,
            boolean var6) {
        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "key");
        return new CloudShareKey(var1, var2, var3, var4, var5, var6);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull String var2,
            @Nullable Integer var3,
            int var4,
            @Nullable Integer var5,
            boolean var6) {

        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "key");

        return null;
    }

    private CloudShareKey(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @Nullable Integer var3,
            int var4,
            @Nullable Integer var5,
            boolean var6) {
        super();
        this.id = var1;
        this.key = var2;
        this.maxActivations = var3;
        this.usedActivations = var4;
        this.remainingActivations = var5;
        this.revoked = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ CloudShareKey copy$default(
            CloudShareKey cloudShareKey,
            String string,
            String string2,
            Integer n,
            int n2,
            Integer n3,
            boolean bl,
            int n4,
            Object object) {
        if ((n4 & 1) != 0) {
            string = cloudShareKey.id;
        }
        if ((n4 & 2) != 0) {
            string2 = cloudShareKey.key;
        }
        if ((n4 & 4) != 0) {
            n = cloudShareKey.maxActivations;
        }
        if ((n4 & 8) != 0) {
            n2 = cloudShareKey.usedActivations;
        }
        if ((n4 & 0x10) != 0) {
            n3 = cloudShareKey.remainingActivations;
        }
        if ((n4 & 0x20) != 0) {
            bl = cloudShareKey.revoked;
        }
        return cloudShareKey.copy(string, string2, n, n2, n3, bl);
    }
}
