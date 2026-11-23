package kotakbaz.rain.social.cloud;

import com.google.gson.JsonObject;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class OwnedCloudConfig {
    @NotNull private final String ownerName;
    private final boolean revoked;
    @NotNull private final String id;
    @NotNull private final String contentHash;
    @NotNull private final JsonObject payload;
    private final int revision;
    @NotNull private final String name;
    @NotNull private final List<CloudShareKey> keys;
    @NotNull private final String author;

    @NotNull
    public final List<CloudShareKey> getKeys() {
        return this.keys;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof OwnedCloudConfig var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
        } else if (!Intrinsics.areEqual(this.ownerName, var2.ownerName)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else if (!Intrinsics.areEqual(this.author, var2.author)) {
            return false;
        } else if (!Intrinsics.areEqual(this.contentHash, var2.contentHash)) {
            return false;
        } else if (!Intrinsics.areEqual(this.payload, var2.payload)) {
            return false;
        } else if (this.revision != var2.revision) {
            return false;
        } else {
            return this.revoked != var2.revoked ? false : Intrinsics.areEqual(this.keys, var2.keys);
        }
    }

    public final boolean component8() {
        return this.revoked;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public String toString() {
        return this.id
                + this.ownerName
                + this.name
                + this.author
                + this.contentHash
                + this.payload
                + this.revision
                + this.revoked
                + this.keys;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getContentHash() {
        return this.contentHash;
    }

    @NotNull
    public final String component2() {
        return this.ownerName;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final OwnedCloudConfig copy(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @NotNull JsonObject var6,
            int var7,
            boolean var8,
            @NotNull List<CloudShareKey> var9) {
        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "ownerName");
        Intrinsics.checkNotNullParameter(var3, "name");
        Intrinsics.checkNotNullParameter(var4, "author");
        Intrinsics.checkNotNullParameter(var5, "contentHash");
        Intrinsics.checkNotNullParameter(var6, "payload");
        Intrinsics.checkNotNullParameter(var9, "keys");
        return new OwnedCloudConfig(var1, var2, var3, var4, var5, var6, var7, var8, var9);
    }

    @NotNull
    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    public final List<CloudShareKey> component9() {
        return this.keys;
    }

    public OwnedCloudConfig(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @NotNull JsonObject var6,
            int var7,
            boolean var8,
            @NotNull List<CloudShareKey> var9) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6, var7, var8, var9),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var7,
                var8,
                var9);
    }

    public int hashCode() {
        int var1 = this.id.hashCode();
        var1 = var1 * 31 + this.ownerName.hashCode();
        var1 = var1 * 31 + this.name.hashCode();
        var1 = var1 * 31 + this.author.hashCode();
        var1 = var1 * 31 + this.contentHash.hashCode();
        var1 = var1 * 31 + this.payload.hashCode();
        var1 = var1 * 31 + Integer.hashCode(this.revision);
        var1 = var1 * 31 + Boolean.hashCode(this.revoked);
        return var1 * 31 + this.keys.hashCode();
    }

    @NotNull
    public final JsonObject getPayload() {
        return this.payload;
    }

    @NotNull
    public final String component4() {
        return this.author;
    }

    @NotNull
    public final JsonObject component6() {
        return this.payload;
    }

    @NotNull
    public final String component5() {
        return this.contentHash;
    }

    public final int getRevision() {
        return this.revision;
    }

    @NotNull
    public final String getOwnerName() {
        return this.ownerName;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final int component7() {
        return this.revision;
    }

    public final boolean getRevoked() {
        return this.revoked;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @NotNull JsonObject var6,
            int var7,
            boolean var8,
            @NotNull List<CloudShareKey> var9) {

        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "ownerName");
        Intrinsics.checkNotNullParameter(var3, "name");
        Intrinsics.checkNotNullParameter(var4, "author");
        Intrinsics.checkNotNullParameter(var5, "contentHash");
        Intrinsics.checkNotNullParameter(var6, "payload");
        Intrinsics.checkNotNullParameter(var9, "keys");

        return null;
    }

    private OwnedCloudConfig(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @NotNull JsonObject var6,
            int var7,
            boolean var8,
            @NotNull List<CloudShareKey> var9) {
        super();
        this.id = var1;
        this.ownerName = var2;
        this.name = var3;
        this.author = var4;
        this.contentHash = var5;
        this.payload = var6;
        this.revision = var7;
        this.revoked = var8;
        this.keys = var9;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ OwnedCloudConfig copy$default(
            OwnedCloudConfig ownedCloudConfig,
            String string,
            String string2,
            String string3,
            String string4,
            String string5,
            JsonObject jsonObject,
            int n,
            boolean bl,
            List list,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            string = ownedCloudConfig.id;
        }
        if ((n2 & 2) != 0) {
            string2 = ownedCloudConfig.ownerName;
        }
        if ((n2 & 4) != 0) {
            string3 = ownedCloudConfig.name;
        }
        if ((n2 & 8) != 0) {
            string4 = ownedCloudConfig.author;
        }
        if ((n2 & 0x10) != 0) {
            string5 = ownedCloudConfig.contentHash;
        }
        if ((n2 & 0x20) != 0) {
            jsonObject = ownedCloudConfig.payload;
        }
        if ((n2 & 0x40) != 0) {
            n = ownedCloudConfig.revision;
        }
        if ((n2 & 0x80) != 0) {
            bl = ownedCloudConfig.revoked;
        }
        if ((n2 & 0x100) != 0) {
            list = ownedCloudConfig.keys;
        }
        return ownedCloudConfig.copy(
                string, string2, string3, string4, string5, jsonObject, n, bl, list);
    }
}
