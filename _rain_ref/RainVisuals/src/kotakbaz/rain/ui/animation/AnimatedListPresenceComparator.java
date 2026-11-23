package kotakbaz.rain.ui.animation;

import kotlin.comparisons.ComparisonsKt;

import java.util.Comparator;

public final class AnimatedListPresenceComparator<T> implements Comparator<T> {
    public final int compare(T var1, T var2) {
        int var3 = this.$this_thenByDescending.compare(var1, var2);
        int var10000;
        if (var3 != 0) {
            var10000 = var3;
        } else {
            AnimatedListItem var4 = (AnimatedListItem) var2;
            boolean var5 = false;
            Comparable var9 = (Comparable) var4.getPresent();
            var4 = (AnimatedListItem) var1;
            Comparable var6 = var9;
            var5 = false;
            var10000 = ComparisonsKt.compareValues(var6, (Comparable) var4.getPresent());
        }

        return var10000;
    }

    public AnimatedListPresenceComparator(Comparator var1) {
        this.$this_thenByDescending = var1;
    }

    final java.util.Comparator $this_thenByDescending;
}
