package kotakbaz.rain.config;

import kotlin.comparisons.ComparisonsKt;

import java.util.Comparator;
import java.util.Map;

public final class ConfigManagerCanonicalJsonComparator<T> implements Comparator<T> {
    public ConfigManagerCanonicalJsonComparator() {
        super();
    }

    @Override
    public final int compare(T t, T t2) {
        Map.Entry entry = (Map.Entry) t;
        boolean bl = false;
        Comparable comparable = (Comparable) ((Object) ((String) entry.getKey()));
        entry = (Map.Entry) t2;
        Comparable comparable2 = comparable;
        bl = false;
        return ComparisonsKt.compareValues(
                comparable2, (Comparable) ((Object) ((String) entry.getKey())));
    }
}
