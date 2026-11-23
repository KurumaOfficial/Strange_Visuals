package kotakbaz.rain.social.cloud;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class CloudConfigLibrary {
    private final boolean receivedSupported;
    @NotNull private final List<ReceivedCloudConfig> received;
    @NotNull private final List<OwnedCloudConfig> owned;

    public final boolean component2() {
        return this.receivedSupported;
    }

    public CloudConfigLibrary(
            @NotNull List<OwnedCloudConfig> var1,
            boolean var2,
            @NotNull List<ReceivedCloudConfig> var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public int hashCode() {
        int var1 = this.owned.hashCode();
        var1 = var1 * 31 + Boolean.hashCode(this.receivedSupported);
        return var1 * 31 + this.received.hashCode();
    }

    public final boolean getReceivedSupported() {
        return this.receivedSupported;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof CloudConfigLibrary var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.owned, var2.owned)) {
            return false;
        } else {
            return this.receivedSupported != var2.receivedSupported
                    ? false
                    : Intrinsics.areEqual(this.received, var2.received);
        }
    }

    @NotNull
    public final CloudConfigLibrary copy(
            @NotNull List<OwnedCloudConfig> var1,
            boolean var2,
            @NotNull List<ReceivedCloudConfig> var3) {
        Intrinsics.checkNotNullParameter(var1, "owned");
        Intrinsics.checkNotNullParameter(var3, "received");
        return new CloudConfigLibrary(var1, var2, var3);
    }

    @NotNull
    public final List<ReceivedCloudConfig> getReceived() {
        return this.received;
    }

    @NotNull
    public String toString() {
        return "" + this.owned + this.receivedSupported + this.received;
    }

    @NotNull
    public final List<ReceivedCloudConfig> component3() {
        return this.received;
    }

    @NotNull
    public final List<OwnedCloudConfig> component1() {
        return this.owned;
    }

    @NotNull
    public final List<OwnedCloudConfig> getOwned() {
        return this.owned;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull List<OwnedCloudConfig> var1,
            boolean var2,
            @NotNull List<ReceivedCloudConfig> var3) {

        Intrinsics.checkNotNullParameter(var1, "owned");
        Intrinsics.checkNotNullParameter(var3, "received");

        return null;
    }

    private CloudConfigLibrary(
            ConstructorPrelude1 constructorPrelude,
            @NotNull List<OwnedCloudConfig> var1,
            boolean var2,
            @NotNull List<ReceivedCloudConfig> var3) {
        super();
        this.owned = var1;
        this.receivedSupported = var2;
        this.received = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ CloudConfigLibrary copy$default(
            CloudConfigLibrary cloudConfigLibrary,
            List list,
            boolean bl,
            List list2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            list = cloudConfigLibrary.owned;
        }
        if ((n & 2) != 0) {
            bl = cloudConfigLibrary.receivedSupported;
        }
        if ((n & 4) != 0) {
            list2 = cloudConfigLibrary.received;
        }
        return cloudConfigLibrary.copy(list, bl, list2);
    }
}
