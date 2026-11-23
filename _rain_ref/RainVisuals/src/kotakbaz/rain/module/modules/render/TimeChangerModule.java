package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.ModeSetting;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public final class TimeChangerModule extends ClientModule {
    @NotNull private static final String MODE_DAY = "Day";
    @NotNull private static final String MODE_MIDNIGHT = "Midnight";
    @NotNull private static final Map<String, String> timeLabels;
    @NotNull private static final String MODE_NIGHT = "Night";
    @NotNull private static final String MODE_DAWN = "Dawn";
    @NotNull private static final ModeSetting timeMode;
    @NotNull private static final String MODE_NOON = "Noon";
    @NotNull public static final TimeChangerModule INSTANCE;
    @NotNull private static final String MODE_DUSK = "Dusk";

    public final long modifyTime(long var1) {
        if (!this.isEnabled()) {
            return var1;
        }

        switch ((String) timeMode.getValue()) {
            case "Midnight":
                return 18000L;
            case "Day":
                return 1000L;
            case "Dawn":
                return 23041L;
            case "Dusk":
                return 12610L;
            case "Noon":
                return 6000L;
            case "Night":
                return 13000L;
        }

        return var1;
    }

    private TimeChangerModule() {
        super(
                "TimeChanger",
                ModuleCategories.getRENDER(),
                "Изменение визуального времени суток",
                "ModuleTimeChanger");
    }

    private final String displayNameForTime(String var1) {
        String var10000 = (String) timeLabels.get(var1);
        if (var10000 == null) {
            var10000 = var1;
        }

        return var10000;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static final /* synthetic */ String access$displayNameForTime(
            TimeChangerModule timeChangerModule, String string) {
        return timeChangerModule.displayNameForTime(string);
    }

    static {
        Pair[] var0 =
                new Pair[] {
                    TuplesKt.to("Dawn", "Рассвет"),
                    TuplesKt.to("Day", "День"),
                    TuplesKt.to("Noon", "Полдень"),
                    TuplesKt.to("Dusk", "Сумерки"),
                    TuplesKt.to("Night", "Ночь"),
                    TuplesKt.to("Midnight", "Полночь")
                };
        INSTANCE = new TimeChangerModule();
        timeLabels = MapsKt.mapOf(var0);
        TimeChangerModule var10000 = INSTANCE;
        String var10001 = "Время";
        String[] var1 = new String[] {"Dawn", "Day", "Noon", "Dusk", "Night", "Midnight"};
        List var10002 = CollectionsKt.listOf(var1);
        String var10004 = "timeMode";
        String[] var2 = new String[] {"dawn", "day", "noon", "dusk", "night", "midnight"};
        timeMode = var10000.mode(var10001, var10002, 1, var10004, CollectionsKt.listOf(var2));
        timeMode.withDisplayNameProvider(
                (Function1) (new TimeChangerModuleDisplayNameForTimeAdapter(INSTANCE)));
    }
}
