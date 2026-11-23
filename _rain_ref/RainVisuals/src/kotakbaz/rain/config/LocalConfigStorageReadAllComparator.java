package kotakbaz.rain.config;

import kotakbaz.rain.ui.inventory.InventoryPreset;

import kotlin.comparisons.ComparisonsKt;

import java.util.Comparator;

public final class LocalConfigStorageReadAllComparator<T> implements Comparator<T> {
    public final int compare(T var1, T var2) {
        InventoryPreset var3 = (InventoryPreset) var1;
        boolean var4 = false;
        Comparable var10000 = (Comparable) var3.getCreatedAt();
        var3 = (InventoryPreset) var2;
        Comparable var5 = var10000;
        var4 = false;
        return ComparisonsKt.compareValues(var5, (Comparable) var3.getCreatedAt());
    }
}
