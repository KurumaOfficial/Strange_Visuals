package kotakbaz.rain.social.notification;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RemoteNotificationServiceRemoteAction {
    @NotNull private final String url;
    @NotNull private final String label;

    @NotNull
    public final RemoteNotificationServiceRemoteAction copy(
            @NotNull String var1, @NotNull String var2) {
        Intrinsics.checkNotNullParameter(var1, "label");
        Intrinsics.checkNotNullParameter(var2, "url");
        return new RemoteNotificationServiceRemoteAction(var1, var2);
    }

    @NotNull
    public final String component1() {
        return this.label;
    }

    @NotNull
    public String toString() {
        return this.label + this.url;
    }

    public RemoteNotificationServiceRemoteAction(@NotNull String var1, @NotNull String var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof RemoteNotificationServiceRemoteAction var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.label, var2.label)
                    ? false
                    : Intrinsics.areEqual(this.url, var2.url);
        }
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String component2() {
        return this.url;
    }

    public int hashCode() {
        int var1 = this.label.hashCode();
        return var1 * 31 + this.url.hashCode();
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2) {

        Intrinsics.checkNotNullParameter(var1, "label");
        Intrinsics.checkNotNullParameter(var2, "url");

        return null;
    }

    private RemoteNotificationServiceRemoteAction(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, @NotNull String var2) {
        super();
        this.label = var1;
        this.url = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ RemoteNotificationServiceRemoteAction copy$default(
            RemoteNotificationServiceRemoteAction remoteNotificationServiceRemoteAction,
            String string,
            String string2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = remoteNotificationServiceRemoteAction.label;
        }
        if ((n & 2) != 0) {
            string2 = remoteNotificationServiceRemoteAction.url;
        }
        return remoteNotificationServiceRemoteAction.copy(string, string2);
    }
}
