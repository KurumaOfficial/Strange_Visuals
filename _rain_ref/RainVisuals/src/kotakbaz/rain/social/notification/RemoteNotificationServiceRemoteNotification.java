package kotakbaz.rain.social.notification;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RemoteNotificationServiceRemoteNotification {
    @NotNull private final String level;
    @NotNull private final String message;
    @Nullable private final RemoteNotificationServiceRemoteAction action;
    @NotNull private final String title;
    private final long id;

    @Nullable
    public final RemoteNotificationServiceRemoteAction getAction() {
        return this.action;
    }

    public RemoteNotificationServiceRemoteNotification(
            long var1,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @Nullable RemoteNotificationServiceRemoteAction var6) {
        this(prepareConstructor1(var1, var3, var4, var5, var6), var1, var3, var4, var5, var6);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof RemoteNotificationServiceRemoteNotification var2)) {
            return false;
        } else if (this.id != var2.id) {
            return false;
        } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
        } else if (!Intrinsics.areEqual(this.message, var2.message)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.level, var2.level)
                    ? false
                    : Intrinsics.areEqual(this.action, var2.action);
        }
    }

    public final long component1() {
        return this.id;
    }

    @NotNull
    public final String getLevel() {
        return this.level;
    }

    @NotNull
    public final RemoteNotificationServiceRemoteNotification copy(
            long var1,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @Nullable RemoteNotificationServiceRemoteAction var6) {
        Intrinsics.checkNotNullParameter(var3, "title");
        Intrinsics.checkNotNullParameter(var4, "message");
        Intrinsics.checkNotNullParameter(var5, "level");
        return new RemoteNotificationServiceRemoteNotification(var1, var3, var4, var5, var6);
    }

    @NotNull
    public final String component4() {
        return this.level;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @Nullable
    public final RemoteNotificationServiceRemoteAction component5() {
        return this.action;
    }

    public int hashCode() {
        int var1 = Long.hashCode(this.id);
        var1 = var1 * 31 + this.title.hashCode();
        var1 = var1 * 31 + this.message.hashCode();
        var1 = var1 * 31 + this.level.hashCode();
        return var1 * 31 + (this.action == null ? 0 : this.action.hashCode());
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return this.id + this.title + this.message + this.level + this.action;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            long var1,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @Nullable RemoteNotificationServiceRemoteAction var6) {

        Intrinsics.checkNotNullParameter(var3, "title");
        Intrinsics.checkNotNullParameter(var4, "message");
        Intrinsics.checkNotNullParameter(var5, "level");

        return null;
    }

    private RemoteNotificationServiceRemoteNotification(
            ConstructorPrelude1 constructorPrelude,
            long var1,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            @Nullable RemoteNotificationServiceRemoteAction var6) {
        super();
        this.id = var1;
        this.title = var3;
        this.message = var4;
        this.level = var5;
        this.action = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ RemoteNotificationServiceRemoteNotification copy$default(
            RemoteNotificationServiceRemoteNotification remoteNotificationServiceRemoteNotification,
            long l,
            String string,
            String string2,
            String string3,
            RemoteNotificationServiceRemoteAction remoteNotificationServiceRemoteAction,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            l = remoteNotificationServiceRemoteNotification.id;
        }
        if ((n & 2) != 0) {
            string = remoteNotificationServiceRemoteNotification.title;
        }
        if ((n & 4) != 0) {
            string2 = remoteNotificationServiceRemoteNotification.message;
        }
        if ((n & 8) != 0) {
            string3 = remoteNotificationServiceRemoteNotification.level;
        }
        if ((n & 0x10) != 0) {
            remoteNotificationServiceRemoteAction =
                    remoteNotificationServiceRemoteNotification.action;
        }
        return remoteNotificationServiceRemoteNotification.copy(
                l, string, string2, string3, remoteNotificationServiceRemoteAction);
    }
}
