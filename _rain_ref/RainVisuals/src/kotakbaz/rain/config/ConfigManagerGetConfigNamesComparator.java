package kotakbaz.rain.config;

import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

import java.util.Comparator;
import java.util.Locale;

public final class ConfigManagerGetConfigNamesComparator<T> implements Comparator<T> {
    public final int compare(T var1, T var2) {
        String var3 = (String) var1;
        boolean var4 = false;
        String var10000 = var3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        Comparable var8 = (Comparable) var10000;
        var3 = (String) var2;
        Comparable var5 = var8;
        var4 = false;
        var10000 = var3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        return ComparisonsKt.compareValues(var5, (Comparable) var10000);
    }
}
