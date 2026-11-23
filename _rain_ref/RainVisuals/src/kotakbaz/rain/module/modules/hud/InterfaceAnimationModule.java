package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;

import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class InterfaceAnimationModule extends ClientModule {
    @NotNull public static final InterfaceAnimationModule INSTANCE;
    @NotNull private static final BooleanSetting animateChat;
    @NotNull private static final BooleanSetting smoothTab;
    @NotNull private static final BooleanSetting animateInventory;
    @NotNull private static final BooleanSetting animateHotbar;
    private static float tabProgress;

    public final float getTabProgress() {
        return tabProgress;
    }

    @NotNull
    public final BooleanSetting getSmoothTab() {
        return smoothTab;
    }

    @NotNull
    public final BooleanSetting getAnimateChat() {
        return animateChat;
    }

    public final void setTabProgress(float var1) {
        tabProgress = RangesKt.coerceIn(var1, 0.0F, 1.0F);
    }

    @NotNull
    public final BooleanSetting getAnimateHotbar() {
        return animateHotbar;
    }

    private InterfaceAnimationModule() {
        super(
                "BetterHUD",
                ModuleCategories.getRENDER(),
                "Планые анимации интерйфейса",
                "BetterHudModule");
    }

    @NotNull
    public final BooleanSetting getAnimateInventory() {
        return animateInventory;
    }

    static {
        INSTANCE = new InterfaceAnimationModule();
        animateHotbar = INSTANCE.booleanSetting("Анимировать хотбар", false, "animateHotbar");
        animateChat = INSTANCE.booleanSetting("Анимировать чат", true, "animateChat");
        smoothTab = INSTANCE.booleanSetting("Анимировать таб", true, "smoothTab");
        animateInventory =
                INSTANCE.booleanSetting("Анимировать инвентарь", true, "animateInventory");
    }
}
