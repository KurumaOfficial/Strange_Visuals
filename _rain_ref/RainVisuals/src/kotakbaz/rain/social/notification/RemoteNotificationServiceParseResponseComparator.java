package kotakbaz.rain.social.notification;

import kotlin.comparisons.ComparisonsKt;

import java.util.Comparator;

public final class RemoteNotificationServiceParseResponseComparator<T> implements Comparator<T> {
    public final int compare(T var1, T var2) {
        RemoteNotificationServiceRemoteNotification var3 =
                (RemoteNotificationServiceRemoteNotification) var1;
        boolean var4 = false;
        Comparable var10000 = (Comparable) var3.getId();
        var3 = (RemoteNotificationServiceRemoteNotification) var2;
        Comparable var5 = var10000;
        var4 = false;
        return ComparisonsKt.compareValues(var5, (Comparable) var3.getId());
    }
}
