package kotakbaz.rain.social.cloud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CloudConfigOrigin {
    private final boolean accountSynced;
    private final boolean shared;
    @NotNull private final String ownerName;
    private final long importedAt;
    @NotNull private final String contentHash;
    private final int revision;
    @NotNull private final String configId;
    private final boolean owned;
    @Nullable private final String cloudName;

    public final boolean component8() {
        return this.shared;
    }

    public CloudConfigOrigin(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            long var4,
            boolean var6,
            int var7,
            @Nullable String var8,
            boolean var9,
            boolean var10) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var6, var7, var8, var9, var10),
                var1,
                var2,
                var3,
                var4,
                var6,
                var7,
                var8,
                var9,
                var10);
    }

    @NotNull
    public final String getContentHash() {
        return this.contentHash;
    }

    public final boolean component9() {
        return this.accountSynced;
    }

    @Nullable
    public final String getCloudName() {
        return this.cloudName;
    }

    public final long component4() {
        return this.importedAt;
    }

    public final int getRevision() {
        return this.revision;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof CloudConfigOrigin var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.configId, var2.configId)) {
            return false;
        } else if (!Intrinsics.areEqual(this.ownerName, var2.ownerName)) {
            return false;
        } else if (!Intrinsics.areEqual(this.contentHash, var2.contentHash)) {
            return false;
        } else if (this.importedAt != var2.importedAt) {
            return false;
        } else if (this.owned != var2.owned) {
            return false;
        } else if (this.revision != var2.revision) {
            return false;
        } else if (!Intrinsics.areEqual(this.cloudName, var2.cloudName)) {
            return false;
        } else {
            return this.shared != var2.shared ? false : this.accountSynced == var2.accountSynced;
        }
    }

    @NotNull
    public final String component2() {
        return this.ownerName;
    }

    public final boolean getOwned() {
        return this.owned;
    }

    @NotNull
    public final String getConfigId() {
        return this.configId;
    }

    public final int component6() {
        return this.revision;
    }

    @NotNull
    public String toString() {
        return this.configId
                + this.ownerName
                + this.contentHash
                + this.importedAt
                + this.owned
                + this.revision
                + this.cloudName
                + this.shared
                + this.accountSynced;
    }

    public final boolean getShared() {
        return this.shared;
    }

    @Nullable
    public final String component7() {
        return this.cloudName;
    }

    public final long getImportedAt() {
        return this.importedAt;
    }

    @NotNull
    public final String component1() {
        return this.configId;
    }

    @NotNull
    public final CloudConfigOrigin copy(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            long var4,
            boolean var6,
            int var7,
            @Nullable String var8,
            boolean var9,
            boolean var10) {
        Intrinsics.checkNotNullParameter(var1, "configId");
        Intrinsics.checkNotNullParameter(var2, "ownerName");
        Intrinsics.checkNotNullParameter(var3, "contentHash");
        return new CloudConfigOrigin(var1, var2, var3, var4, var6, var7, var8, var9, var10);
    }

    public final boolean getAccountSynced() {
        return this.accountSynced;
    }

    @NotNull
    public final String getOwnerName() {
        return this.ownerName;
    }

    public int hashCode() {
        int var1 = this.configId.hashCode();
        var1 = var1 * 31 + this.ownerName.hashCode();
        var1 = var1 * 31 + this.contentHash.hashCode();
        var1 = var1 * 31 + Long.hashCode(this.importedAt);
        var1 = var1 * 31 + Boolean.hashCode(this.owned);
        var1 = var1 * 31 + Integer.hashCode(this.revision);
        var1 = var1 * 31 + (this.cloudName == null ? 0 : this.cloudName.hashCode());
        var1 = var1 * 31 + Boolean.hashCode(this.shared);
        return var1 * 31 + Boolean.hashCode(this.accountSynced);
    }

    public final boolean component5() {
        return this.owned;
    }

    @NotNull
    public final String component3() {
        return this.contentHash;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            long var4,
            boolean var6,
            int var7,
            @Nullable String var8,
            boolean var9,
            boolean var10) {

        Intrinsics.checkNotNullParameter(var1, "configId");
        Intrinsics.checkNotNullParameter(var2, "ownerName");
        Intrinsics.checkNotNullParameter(var3, "contentHash");

        return null;
    }

    private CloudConfigOrigin(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            long var4,
            boolean var6,
            int var7,
            @Nullable String var8,
            boolean var9,
            boolean var10) {
        super();
        this.configId = var1;
        this.ownerName = var2;
        this.contentHash = var3;
        this.importedAt = var4;
        this.owned = var6;
        this.revision = var7;
        this.cloudName = var8;
        this.shared = var9;
        this.accountSynced = var10;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ CloudConfigOrigin(
            String string,
            String string2,
            String string3,
            long l,
            boolean bl,
            int n,
            String string4,
            boolean bl2,
            boolean bl3,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                string2,
                string3,
                l,
                (((n2 & 0x10) != 0) ? (bl = false) : bl),
                (((n2 & 0x20) != 0) ? (n = 0) : n),
                (((n2 & 0x40) != 0) ? (string4 = null) : string4),
                (((n2 & 0x80) != 0) ? (bl2 = false) : bl2),
                (((n2 & 0x100) != 0) ? (bl3 = false) : bl3));
    }

    public static /* synthetic */ CloudConfigOrigin copy$default(
            CloudConfigOrigin cloudConfigOrigin,
            String string,
            String string2,
            String string3,
            long l,
            boolean bl,
            int n,
            String string4,
            boolean bl2,
            boolean bl3,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            string = cloudConfigOrigin.configId;
        }
        if ((n2 & 2) != 0) {
            string2 = cloudConfigOrigin.ownerName;
        }
        if ((n2 & 4) != 0) {
            string3 = cloudConfigOrigin.contentHash;
        }
        if ((n2 & 8) != 0) {
            l = cloudConfigOrigin.importedAt;
        }
        if ((n2 & 0x10) != 0) {
            bl = cloudConfigOrigin.owned;
        }
        if ((n2 & 0x20) != 0) {
            n = cloudConfigOrigin.revision;
        }
        if ((n2 & 0x40) != 0) {
            string4 = cloudConfigOrigin.cloudName;
        }
        if ((n2 & 0x80) != 0) {
            bl2 = cloudConfigOrigin.shared;
        }
        if ((n2 & 0x100) != 0) {
            bl3 = cloudConfigOrigin.accountSynced;
        }
        return cloudConfigOrigin.copy(string, string2, string3, l, bl, n, string4, bl2, bl3);
    }
}
