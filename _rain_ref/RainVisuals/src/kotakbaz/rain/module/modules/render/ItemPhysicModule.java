package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.ModeSetting;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class ItemPhysicModule extends ClientModule {
    @NotNull private static final String MODE_2D = "2Д";
    @NotNull private static final ModeSetting modeSetting;
    @NotNull public static final ItemPhysicModule INSTANCE;
    @NotNull private static final String MODE_PHYSICS = "Физика";

    public final boolean isPhysicsMode() {
        return this.isEnabled() && Intrinsics.areEqual(modeSetting.getValue(), MODE_PHYSICS);
    }

    public final boolean is2DMode() {
        return this.isEnabled() && Intrinsics.areEqual(modeSetting.getValue(), MODE_2D);
    }

    private ItemPhysicModule() {
        super(
                "ItemPhysic",
                ModuleCategories.getRENDER(),
                "Изменяет способ отображения предметов",
                "ItemPhysicModule");
    }

    static {
        INSTANCE = new ItemPhysicModule();
        String[] stringArray = new String[2];
        stringArray[0] = MODE_PHYSICS;
        stringArray[1] = MODE_2D;
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "physics";
        stringArray[1] = "flat2d";
        modeSetting =
                ClientModule.mode$default(
                        INSTANCE,
                        "Режим",
                        list,
                        0,
                        "modeSetting",
                        CollectionsKt.listOf(stringArray),
                        4,
                        null);
    }
}
