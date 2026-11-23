package kotakbaz.rain.client;

import kotakbaz.rain.setting.Setting;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.List;

public final class ClickGuiSettings {
    @NotNull private static final AnimationUtil transparencyAnimation;
    @NotNull private static final BindSetting openKeySetting;
    @NotNull private static final BindSetting emoteWheelKeySetting;
    @NotNull private static final List<Setting<?>> settings;
    private static final float GUI_BASE_BLUR_MIX = 0.95f;
    private static final int DEFAULT_OPEN_KEY = 344;
    @NotNull public static final ClickGuiSettings INSTANCE;
    @NotNull private static final SliderSetting scaleSetting;
    @NotNull private static final BooleanSetting glowSetting;
    @NotNull private static final SliderSetting glowLevelSetting;
    private static final float HUD_BASE_BLUR_MIX = 0.9f;
    private static final float MIN_BLUR_MIX = 0.3f;
    @NotNull private static final SliderSetting backgroundTransparencySetting;
    private static final int DEFAULT_EMOTE_WHEEL_KEY = 66;
    @NotNull private static final BooleanSetting guiBackgroundSetting;
    @NotNull private static final ColorSetting themeColorSetting;
    @NotNull private static final SliderSetting hudScaleSetting;
    @NotNull private static final AnimationUtil scaleAnimation;

    @NotNull
    public final SliderSetting getHudScaleSetting() {
        return hudScaleSetting;
    }

    public final float scalePercentForProgress(float f) {
        float f2 = RangesKt.coerceIn(f, 0.0f, 1.0f);
        return scaleSetting.getMin() + (scaleSetting.getMax() - scaleSetting.getMin()) * f2;
    }

    public final float hudScaleProgress() {
        return hudScaleSetting.progress();
    }

    public final void setHudScalePercent(float f) {
        hudScaleSetting.setClamped(f);
    }

    public final float scale() {
        float f = ((Number) scaleSetting.getValue()).floatValue() / 100.0f;
        Easings easings = Easings.INSTANCE;
        return scaleAnimation.animate(f, 150.0f, new StandardDecelerateEasingAdapter(easings));
    }

    private ClickGuiSettings() {
        super();
    }

    public final int getEmoteWheelKey() {
        return this.resolvedKeys().getEmoteWheelKey();
    }

    @NotNull
    public final ColorSetting getThemeColorSetting() {
        return themeColorSetting;
    }

    @NotNull
    public final BooleanSetting getGuiBackgroundSetting() {
        return guiBackgroundSetting;
    }

    public final void resetBackgroundTransparency() {
        backgroundTransparencySetting.setClamped(backgroundTransparencySetting.getMin());
    }

    @NotNull
    public final BindSetting getEmoteWheelKeySetting() {
        return emoteWheelKeySetting;
    }

    public final float hudScale() {
        return ((Number) hudScaleSetting.getValue()).floatValue() / 100.0f;
    }

    private final boolean isEmoteWheelKeyAllowed(int n) {
        return this.isKeyboardKey(n) && n != 256;
    }

    public final boolean setOpenKey(int n) {
        if (!this.isOpenKeyAllowed(n)
                || n == ((Number) emoteWheelKeySetting.getValue()).intValue()) {
            return false;
        }
        openKeySetting.setKey(n);
        return true;
    }

    @NotNull
    public final SliderSetting getBackgroundTransparencySetting() {
        return backgroundTransparencySetting;
    }

    public final float guiBlurMix() {
        return this.blurMix(0.95f);
    }

    @NotNull
    public final BooleanSetting getGlowSetting() {
        return glowSetting;
    }

    public final void setScalePercent(float f) {
        scaleSetting.setClamped(f);
    }

    public final void toggleGuiBackground() {
        guiBackgroundSetting.toggle();
    }

    @NotNull
    public final SliderSetting getScaleSetting() {
        return scaleSetting;
    }

    public final void normalizeKeyBindings() {
        ClickGuiSettingsProtectedKeys clickGuiSettingsProtectedKeys = this.resolvedKeys();
        if (((Number) openKeySetting.getValue()).intValue()
                != clickGuiSettingsProtectedKeys.getOpenKey()) {
            openKeySetting.setKey(clickGuiSettingsProtectedKeys.getOpenKey());
        }
        if (((Number) emoteWheelKeySetting.getValue()).intValue()
                != clickGuiSettingsProtectedKeys.getEmoteWheelKey()) {
            emoteWheelKeySetting.setKey(clickGuiSettingsProtectedKeys.getEmoteWheelKey());
        }
    }

    public final void setHudScaleProgress(float f) {
        this.setHudScalePercent(this.hudScalePercentForProgress(f));
    }

    private static final float backgroundTransparencyFromLegacy$progress(Float f, float f2) {
        Float f3 = f;
        return f3 == null
                ? 0.0f
                : RangesKt.coerceIn((f3.floatValue() - f2) / (70.0f - f2), 0.0f, 1.0f);
    }

    public final boolean renderGuiBackground() {
        return (Boolean) guiBackgroundSetting.getValue();
    }

    @NotNull
    public final List<Setting<?>> getSettings() {
        return settings;
    }

    public final float backgroundTransparencyFromLegacy$rain_visuals(
            @Nullable Float f, @Nullable Float f2) {
        return backgroundTransparencySetting.clampValue(
                Math.max(
                                ClickGuiSettings.backgroundTransparencyFromLegacy$progress(
                                        f, 10.0f),
                                ClickGuiSettings.backgroundTransparencyFromLegacy$progress(
                                        f2, 5.0f))
                        * 100.0f);
    }

    @NotNull
    public final BindSetting getOpenKeySetting() {
        return openKeySetting;
    }

    static {
        Setting[] settingArray;
        BindSetting keySetting;
        INSTANCE = new ClickGuiSettings();
        scaleSetting = new SliderSetting("GUI Size", 120.0f, 75.0f, 150.0f, 1.0f, "guiScale");
        hudScaleSetting = new SliderSetting("HUD Size", 120.0f, 50.0f, 200.0f, 1.0f, "hudScale");
        BindSetting keySettingAlias =
                keySetting = new BindSetting("Кнопка эмоций", 66, "emoteWheelKey");
        boolean bl = false;
        String[] stringArray = new String[1];
        stringArray[0] = "Emote Wheel Key";
        keySettingAlias.withConfigAliases(stringArray);
        emoteWheelKeySetting = keySetting;
        keySettingAlias = keySetting = new BindSetting("Кнопка GUI", 344, "openKey");
        bl = false;
        stringArray = new String[1];
        stringArray[0] = "Open GUI Key";
        keySettingAlias.withConfigAliases(stringArray);
        openKeySetting = keySetting;
        guiBackgroundSetting = new BooleanSetting("GUI Background", false, "background");
        glowSetting = new BooleanSetting("Свечение", false, "glow");
        glowLevelSetting =
                new SliderSetting("Уровень свечения", 1.0f, 1.0f, 3.0f, 1.0f, "glowLevel")
                        .setVisible(ClickGuiSettings::glowLevelSetting$lambda$0);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        themeColorSetting = new ColorSetting("Theme", color, "themeColor");
        backgroundTransparencySetting =
                new SliderSetting(
                        "Прозрачность", 0.0f, 0.0f, 50.0f, 5.0f, "backgroundTransparency");
        scaleAnimation = new AnimationUtil(1.0f);
        transparencyAnimation = new AnimationUtil(0.0f, 1, null);
        settingArray = new Setting[9];
        settingArray[0] = scaleSetting;
        settingArray[1] = hudScaleSetting;
        settingArray[2] = emoteWheelKeySetting;
        settingArray[3] = openKeySetting;
        settingArray[4] = guiBackgroundSetting;
        settingArray[5] = glowSetting;
        settingArray[6] = glowLevelSetting;
        settingArray[7] = themeColorSetting;
        settingArray[8] = backgroundTransparencySetting;
        settings = CollectionsKt.listOf(settingArray);
    }

    private final float blurMix(float f) {
        Easings easings = Easings.INSTANCE;
        float f2 =
                transparencyAnimation.animate(
                        ((Number) backgroundTransparencySetting.getValue()).floatValue() / 100.0f,
                        150.0f,
                        new StandardDecelerateEasingAdapter(easings));
        return f + (0.3f - f) * RangesKt.coerceIn(f2, 0.0f, 1.0f);
    }

    public final void setScaleProgress(float f) {
        this.setScalePercent(this.scalePercentForProgress(f));
    }

    public final boolean setEmoteWheelKey(int n) {
        if (!this.isEmoteWheelKeyAllowed(n)
                || n == ((Number) openKeySetting.getValue()).intValue()) {
            return false;
        }
        emoteWheelKeySetting.setKey(n);
        return true;
    }

    public final float hudScalePercentForProgress(float f) {
        float f2 = RangesKt.coerceIn(f, 0.0f, 1.0f);
        return hudScaleSetting.getMin()
                + (hudScaleSetting.getMax() - hudScaleSetting.getMin()) * f2;
    }

    public final float scalePercent() {
        return ((Number) scaleSetting.getValue()).floatValue();
    }

    public final float scaleProgress() {
        return scaleSetting.progress();
    }

    private final ClickGuiSettingsProtectedKeys resolvedKeys() {
        int n;
        Object t = openKeySetting.getValue();
        int n2 = ((Number) t).intValue();
        int n3 = 0;
        Integer n4 = (Integer) (this.isOpenKeyAllowed(n2) ? t : null);
        int n5 = n4 != null ? n4 : 344;
        Object t2 = emoteWheelKeySetting.getValue();
        n3 = ((Number) t2).intValue();
        boolean bl = false;
        Integer n6 = (Integer) (this.isEmoteWheelKeyAllowed(n3) ? t2 : null);
        int n7 = n = n6 != null ? n6 : 66;
        if (n5 == n) {
            if (n5 == 344) {
                n = 66;
            } else {
                n5 = 344;
            }
        }
        if (n5 == n) {
            n5 = 344;
            n = 66;
        }
        return new ClickGuiSettingsProtectedKeys(n5, n);
    }

    private final boolean isOpenKeyAllowed(int n) {
        return this.isKeyboardKey(n) && n != 256;
    }

    private static final boolean glowLevelSetting$lambda$0() {
        return (Boolean) glowSetting.getValue();
    }

    private final boolean isKeyboardKey(int n) {
        return 32 <= n ? n < 349 : false;
    }

    public final float hudBlurMix() {
        return this.blurMix(0.9f);
    }

    @NotNull
    public final SliderSetting getGlowLevelSetting() {
        return glowLevelSetting;
    }

    public final float hudScalePercent() {
        return ((Number) hudScaleSetting.getValue()).floatValue();
    }

    public final int getOpenKey() {
        return this.resolvedKeys().getOpenKey();
    }
}
