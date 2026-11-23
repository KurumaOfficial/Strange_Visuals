package kotakbaz.rain.client;

import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.ui.hud.HudStyle;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class ThemeColors {
    @NotNull public static final ThemeColors INSTANCE;

    @NotNull
    public final Color value(float var1) {
        return RenderColors.INSTANCE.setAlpha(this.getValueBase(), var1);
    }

    @NotNull
    public final Color surface(float var1) {
        return RenderColors.INSTANCE.setAlpha(this.getSurfaceBase(), var1);
    }

    @NotNull
    public final Color getPanelBase() {
        return HudStyle.INSTANCE.getPANEL_COLOR();
    }

    public final float getBLUR_MIX() {
        return ClickGuiSettings.INSTANCE.guiBlurMix();
    }

    @NotNull
    public final Color getValueBase() {
        return HudStyle.INSTANCE.getVALUE_COLOR();
    }

    @NotNull
    public final Color getSurfaceBase() {
        return HudStyle.INSTANCE.getHEADER_COLOR();
    }

    @NotNull
    public final Color getTitleBase() {
        return HudStyle.INSTANCE.getTITLE_COLOR();
    }

    @NotNull
    public final Color accent(float var1) {
        RenderColors var10000 = RenderColors.INSTANCE;
        RenderColors var10001 = RenderColors.INSTANCE;
        Color var10002 = ClientTheme.INSTANCE.getDisplayColor();
        Color var10003 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        return var10000.setAlpha(var10001.interpolateColor(var10002, var10003, 0.18F), var1);
    }

    @NotNull
    public final Color icon(float var1) {
        return RenderColors.INSTANCE.setAlpha(this.getIconBase(), var1);
    }

    @NotNull
    public final Color title(float var1) {
        return RenderColors.INSTANCE.setAlpha(this.getTitleBase(), var1);
    }

    @NotNull
    public final Color getIconBase() {
        return HudStyle.INSTANCE.getICON_COLOR();
    }

    private ThemeColors() {}

    @NotNull
    public final Color panel(float var1) {
        return RenderColors.INSTANCE.setAlpha(this.getPanelBase(), var1);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ Color icon$default(
            ThemeColors themeColors, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = (float) themeColors.getIconBase().getAlpha() / 255.0f;
        }
        return themeColors.icon(f);
    }

    public static /* synthetic */ Color accent$default(
            ThemeColors themeColors, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = 1.0f;
        }
        return themeColors.accent(f);
    }

    public static /* synthetic */ Color panel$default(
            ThemeColors themeColors, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = (float) themeColors.getPanelBase().getAlpha() / 255.0f;
        }
        return themeColors.panel(f);
    }

    public static /* synthetic */ Color title$default(
            ThemeColors themeColors, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = (float) themeColors.getTitleBase().getAlpha() / 255.0f;
        }
        return themeColors.title(f);
    }

    public static /* synthetic */ Color value$default(
            ThemeColors themeColors, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = (float) themeColors.getValueBase().getAlpha() / 255.0f;
        }
        return themeColors.value(f);
    }

    public static /* synthetic */ Color surface$default(
            ThemeColors themeColors, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = ((float) themeColors.getSurfaceBase().getAlpha() + 5.0f) / 255.0f;
        }
        return themeColors.surface(f);
    }

    static {
        INSTANCE = new ThemeColors();
    }
}
