package kotakbaz.rain.setting;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

import java.util.Collection;
import java.util.List;

public final class ModeSettingCompanion {
    private ModeSettingCompanion() {}

    private final String initialMode(List<String> var1, int var2) {
        if (((Collection) var1).isEmpty()) {
            boolean var3 = false;
            String var4 = "modes cannot be empty";
            throw new IllegalArgumentException(var4.toString());
        } else {
            return (String) var1.get(RangesKt.coerceIn(var2, 0, var1.size() - 1));
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ ModeSettingCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ String access$initialMode(
            ModeSettingCompanion modeSettingCompanion, List list, int n) {
        return modeSettingCompanion.initialMode(list, n);
    }
}
