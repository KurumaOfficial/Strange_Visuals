package kotakbaz.rain.config;

import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

import java.util.Comparator;
import java.util.Locale;

public final class ConfigManagerLoadVisibleConfigsComparator<T> implements Comparator<T> {
    public final int compare(T var1, T var2) {
        Pair var3 = (Pair) var1;
        boolean var4 = false;
        String var5 = (String) var3.component1();
        String var10000 = var5.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        Comparable var10 = (Comparable) var10000;
        var3 = (Pair) var2;
        Comparable var6 = var10;
        var4 = false;
        var5 = (String) var3.component1();
        var10000 = var5.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        return ComparisonsKt.compareValues(var6, (Comparable) var10000);
    }
}
