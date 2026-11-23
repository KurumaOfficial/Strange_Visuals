package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.PotionEffectsModule;
import kotakbaz.rain.setting.impl.BooleanSetting;

import org.jetbrains.annotations.NotNull;

public final class RenderTweaksModule extends ClientModule {
    @NotNull private static final BooleanSetting removeVignette;
    @NotNull private static final BooleanSetting noBossBar;
    @NotNull private static final BooleanSetting noFire;
    @NotNull private static final BooleanSetting noTotemAnimation;
    @NotNull private static final BooleanSetting noHurtCam;
    @NotNull private static final BooleanSetting noStatusEffects;
    @NotNull private static final BooleanSetting hideMobs;
    @NotNull public static final RenderTweaksModule INSTANCE;
    @NotNull private static final BooleanSetting noBlackHearts;
    @NotNull private static final BooleanSetting noHandSway;
    @NotNull private static final BooleanSetting noGlow;

    @NotNull
    public final BooleanSetting getNoGlow() {
        return noGlow;
    }

    @NotNull
    public final BooleanSetting getNoFire() {
        return noFire;
    }

    private static final boolean noStatusEffects$lambda$0() {
        return !PotionEffectsModule.INSTANCE.isEnabled();
    }

    @NotNull
    public final BooleanSetting getHideMobs() {
        return hideMobs;
    }

    @NotNull
    public final BooleanSetting getNoHandSway() {
        return noHandSway;
    }

    @NotNull
    public final BooleanSetting getNoBlackHearts() {
        return noBlackHearts;
    }

    private RenderTweaksModule() {
        super(
                "RenderTweaks",
                ModuleCategories.getRENDER(),
                "Разные настройки рендера",
                "RenderTweaksModule");
    }

    @NotNull
    public final BooleanSetting getNoHurtCam() {
        return noHurtCam;
    }

    @NotNull
    public final BooleanSetting getRemoveVignette() {
        return removeVignette;
    }

    @NotNull
    public final BooleanSetting getNoTotemAnimation() {
        return noTotemAnimation;
    }

    @NotNull
    public final BooleanSetting getNoBossBar() {
        return noBossBar;
    }

    @NotNull
    public final BooleanSetting getNoStatusEffects() {
        return noStatusEffects;
    }

    static {
        INSTANCE = new RenderTweaksModule();
        noHurtCam =
                RenderTweaksModule.INSTANCE.booleanSetting(
                        "Убрать тряску экрана", false, "noHurtCam");
        noHandSway = INSTANCE.booleanSetting("Убрать тряску рук", false, "noHandSway");
        noFire = RenderTweaksModule.INSTANCE.booleanSetting("Убрать огонь", false, "noFire");
        noStatusEffects =
                RenderTweaksModule.INSTANCE
                        .booleanSetting("Убрать ванильные эффекты", false, "noStatusEffects")
                        .setVisible(RenderTweaksModule::noStatusEffects$lambda$0);
        removeVignette =
                RenderTweaksModule.INSTANCE.booleanSetting(
                        "Отключить виньетку", false, "removeVignette");
        noGlow = INSTANCE.booleanSetting("Убрать свечение", false, "noGlow");
        hideMobs = RenderTweaksModule.INSTANCE.booleanSetting("Убрать мобов", false, "hideMobs");
        noBlackHearts = INSTANCE.booleanSetting("Убрать чёрные сердца", false, "noBlackHearts");
        noTotemAnimation =
                RenderTweaksModule.INSTANCE.booleanSetting(
                        "Отключить анимацию тотема", false, "noTotemAnimation");
        noBossBar =
                RenderTweaksModule.INSTANCE.booleanSetting("Убрать босс бар", false, "noBossBar");
    }
}
