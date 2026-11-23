package kotakbaz.rain.social.cloud;

import com.google.gson.JsonObject;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ReceivedCloudConfig {
    @NotNull private final String configId;
    @NotNull private final String name;
    private final boolean alreadyActivated;
    @NotNull private final String ownerName;
    @NotNull private final JsonObject payload;
    @NotNull private final String author;
    @NotNull private final String contentHash;

    @NotNull
    public final String getConfigId() {
        return this.configId;
    }

    @NotNull
    public String toString() {
        return this.configId
                + this.name
                + this.author
                + this.ownerName
                + this.contentHash
                + this.payload
                + this.alreadyActivated;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final boolean component7() {
        return this.alreadyActivated;
    }

    @NotNull
    public final String getOwnerName() {
        return this.ownerName;
    }

    @NotNull
    public final String component3() {
        return this.author;
    }

    @NotNull
    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String component4() {
        return this.ownerName;
    }

    @NotNull
    public final JsonObject getPayload() {
        return this.payload;
    }

    @NotNull
    public final String component5() {
        return this.contentHash;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ReceivedCloudConfig var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.configId, var2.configId)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else if (!Intrinsics.areEqual(this.author, var2.author)) {
            return false;
        } else if (!Intrinsics.areEqual(this.ownerName, var2.ownerName)) {
            return false;
        } else if (!Intrinsics.areEqual(this.contentHash, var2.contentHash)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.payload, var2.payload)
                    ? false
                    : this.alreadyActivated == var2.alreadyActivated;
        }
    }

    @NotNull
    public final String getContentHash() {
        return this.contentHash;
    }

    @NotNull
    public final JsonObject component6() {
        return this.payload;
    }

    public final boolean getAlreadyActivated() {
        return this.alreadyActivated;
    }

    public ReceivedCloudConfig(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @NotNull JsonObject var6,
            boolean var7) {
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

    public int hashCode() {
        int var1 = this.configId.hashCode();
        var1 = var1 * 31 + this.name.hashCode();
        var1 = var1 * 31 + this.author.hashCode();
        var1 = var1 * 31 + this.ownerName.hashCode();
        var1 = var1 * 31 + this.contentHash.hashCode();
        var1 = var1 * 31 + this.payload.hashCode();
        return var1 * 31 + Boolean.hashCode(this.alreadyActivated);
    }

    @NotNull
    public final ReceivedCloudConfig copy(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @NotNull JsonObject var6,
            boolean var7) {
        Intrinsics.checkNotNullParameter(var1, "configId");
        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "author");
        Intrinsics.checkNotNullParameter(var4, "ownerName");
        Intrinsics.checkNotNullParameter(var5, "contentHash");
        Intrinsics.checkNotNullParameter(var6, "payload");
        return new ReceivedCloudConfig(var1, var2, var3, var4, var5, var6, var7);
    }

    @NotNull
    public final String component1() {
        return this.configId;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @NotNull JsonObject var6,
            boolean var7) {

        Intrinsics.checkNotNullParameter(var1, "configId");
        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "author");
        Intrinsics.checkNotNullParameter(var4, "ownerName");
        Intrinsics.checkNotNullParameter(var5, "contentHash");
        Intrinsics.checkNotNullParameter(var6, "payload");

        return null;
    }

    private ReceivedCloudConfig(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @NotNull JsonObject var6,
            boolean var7) {
        super();
        this.configId = var1;
        this.name = var2;
        this.author = var3;
        this.ownerName = var4;
        this.contentHash = var5;
        this.payload = var6;
        this.alreadyActivated = var7;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ReceivedCloudConfig copy$default(
            ReceivedCloudConfig receivedCloudConfig,
            String string,
            String string2,
            String string3,
            String string4,
            String string5,
            JsonObject jsonObject,
            boolean bl,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = receivedCloudConfig.configId;
        }
        if ((n & 2) != 0) {
            string2 = receivedCloudConfig.name;
        }
        if ((n & 4) != 0) {
            string3 = receivedCloudConfig.author;
        }
        if ((n & 8) != 0) {
            string4 = receivedCloudConfig.ownerName;
        }
        if ((n & 0x10) != 0) {
            string5 = receivedCloudConfig.contentHash;
        }
        if ((n & 0x20) != 0) {
            jsonObject = receivedCloudConfig.payload;
        }
        if ((n & 0x40) != 0) {
            bl = receivedCloudConfig.alreadyActivated;
        }
        return receivedCloudConfig.copy(string, string2, string3, string4, string5, jsonObject, bl);
    }
}
