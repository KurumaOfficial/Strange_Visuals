package kotakbaz.rain.waypoint;

import kotlin.comparisons.ComparisonsKt;

import java.util.Comparator;

public final class FunTimeEventServiceApplyLiveOverridesComparator<T> implements Comparator<T> {
    public final int compare(T var1, T var2) {
        FunTimeEventServiceEvent var3 = (FunTimeEventServiceEvent) var1;
        boolean var4 = false;
        Comparable var10000 = (Comparable) var3.getAnarchy();
        var3 = (FunTimeEventServiceEvent) var2;
        Comparable var5 = var10000;
        var4 = false;
        return ComparisonsKt.compareValues(var5, (Comparable) var3.getAnarchy());
    }
}
