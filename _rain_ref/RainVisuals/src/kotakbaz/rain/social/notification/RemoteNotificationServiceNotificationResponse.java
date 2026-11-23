package kotakbaz.rain.social.notification;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class RemoteNotificationServiceNotificationResponse {
    private final long nextCursor;
    private final long latestId;
    private final boolean hasMore;
    @NotNull private final List<RemoteNotificationServiceRemoteNotification> notifications;

    @NotNull
    public final List<RemoteNotificationServiceRemoteNotification> getNotifications() {
        return this.notifications;
    }

    public final long getLatestId() {
        return this.latestId;
    }

    @NotNull
    public final List<RemoteNotificationServiceRemoteNotification> component1() {
        return this.notifications;
    }

    public final long component3() {
        return this.latestId;
    }

    public final long getNextCursor() {
        return this.nextCursor;
    }

    public final boolean component4() {
        return this.hasMore;
    }

    @NotNull
    public final RemoteNotificationServiceNotificationResponse copy(
            @NotNull List<RemoteNotificationServiceRemoteNotification> var1,
            long var2,
            long var4,
            boolean var6) {
        Intrinsics.checkNotNullParameter(var1, "notifications");
        return new RemoteNotificationServiceNotificationResponse(var1, var2, var4, var6);
    }

    @NotNull
    public String toString() {
        return "" + this.notifications + this.nextCursor + this.latestId + this.hasMore;
    }

    public int hashCode() {
        int var1 = this.notifications.hashCode();
        var1 = var1 * 31 + Long.hashCode(this.nextCursor);
        var1 = var1 * 31 + Long.hashCode(this.latestId);
        return var1 * 31 + Boolean.hashCode(this.hasMore);
    }

    public final long component2() {
        return this.nextCursor;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof RemoteNotificationServiceNotificationResponse var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.notifications, var2.notifications)) {
            return false;
        } else if (this.nextCursor != var2.nextCursor) {
            return false;
        } else {
            return this.latestId != var2.latestId ? false : this.hasMore == var2.hasMore;
        }
    }

    public RemoteNotificationServiceNotificationResponse(
            @NotNull List<RemoteNotificationServiceRemoteNotification> var1,
            long var2,
            long var4,
            boolean var6) {
        this(prepareConstructor1(var1, var2, var4, var6), var1, var2, var4, var6);
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull List<RemoteNotificationServiceRemoteNotification> var1,
            long var2,
            long var4,
            boolean var6) {

        Intrinsics.checkNotNullParameter(var1, "notifications");

        return null;
    }

    private RemoteNotificationServiceNotificationResponse(
            ConstructorPrelude1 constructorPrelude,
            @NotNull List<RemoteNotificationServiceRemoteNotification> var1,
            long var2,
            long var4,
            boolean var6) {
        super();
        this.notifications = var1;
        this.nextCursor = var2;
        this.latestId = var4;
        this.hasMore = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ RemoteNotificationServiceNotificationResponse copy$default(
            RemoteNotificationServiceNotificationResponse
                    remoteNotificationServiceNotificationResponse,
            List list,
            long l,
            long l2,
            boolean bl,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            list = remoteNotificationServiceNotificationResponse.notifications;
        }
        if ((n & 2) != 0) {
            l = remoteNotificationServiceNotificationResponse.nextCursor;
        }
        if ((n & 4) != 0) {
            l2 = remoteNotificationServiceNotificationResponse.latestId;
        }
        if ((n & 8) != 0) {
            bl = remoteNotificationServiceNotificationResponse.hasMore;
        }
        return remoteNotificationServiceNotificationResponse.copy(list, l, l2, bl);
    }
}
