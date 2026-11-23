package kotakbaz.rain.friend;

import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

import java.util.Comparator;
import java.util.Locale;

public final class FriendManagerSortedEntriesComparator<T> implements Comparator<T> {
    public final int compare(T var1, T var2) {
        FriendManagerFriendEntry var3 = (FriendManagerFriendEntry) var1;
        boolean var4 = false;
        String var5 = var3.getName();
        Locale var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var10 = var5.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var10, "toLowerCase(...)");
        Comparable var11 = (Comparable) var10;
        var3 = (FriendManagerFriendEntry) var2;
        Comparable var6 = var11;
        var4 = false;
        var5 = var3.getName();
        var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var13 = var5.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var13, "toLowerCase(...)");
        return ComparisonsKt.compareValues(var6, (Comparable) var13);
    }
}
