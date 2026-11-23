package kotakbaz.rain.ui.menu.catalog;

import kotakbaz.rain.avatar.AvatarInstallerAvatarEntry;

import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

import java.util.Comparator;
import java.util.Locale;

public final class AvatarCatalogModelRefreshAvatarsIfNeededComparator<T> implements Comparator<T> {
    public final int compare(T var1, T var2) {
        AvatarInstallerAvatarEntry var3 = (AvatarInstallerAvatarEntry) var1;
        boolean var4 = false;
        String var10000 = var3.name();
        Intrinsics.checkNotNullExpressionValue(var10000, "name(...)");
        var10000 = var10000.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        Comparable var9 = (Comparable) var10000;
        var3 = (AvatarInstallerAvatarEntry) var2;
        Comparable var5 = var9;
        var4 = false;
        var10000 = var3.name();
        Intrinsics.checkNotNullExpressionValue(var10000, "name(...)");
        var10000 = var10000.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        return ComparisonsKt.compareValues(var5, (Comparable) var10000);
    }
}
