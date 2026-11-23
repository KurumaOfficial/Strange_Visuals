package kotakbaz.rain.ui.menu.setting;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.EmphasizedDecelerateEasingAdapter;
import kotakbaz.rain.ui.hud.HudElements;
import kotakbaz.rain.ui.hud.HudStyle;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class BooleanSettingComponent extends ModuleSettingComponent<BooleanSetting> {
    private boolean useMediumFont;
    @NotNull private final AnimationUtil toggleAnim;
    private final float titleSize;
    private final float leadingIconGap;
    @NotNull private MsdfFont leadingIconFont;
    private boolean grayStyle;
    @Nullable private String leadingIcon;
    private final float leadingIconSize;
    @Nullable private String customName;
    private boolean drawBackground;
    private final float componentHeight;

    public final boolean getGrayStyle() {
        return this.grayStyle;
    }

    @NotNull
    public final MsdfFont getLeadingIconFont() {
        return this.leadingIconFont;
    }

    public BooleanSettingComponent(@NotNull BooleanSetting booleanSetting) {
        this(prepareConstructor1(booleanSetting), booleanSetting);
    }

    @Nullable
    public final String getCustomName() {
        return this.customName;
    }

    public final void setGrayStyle(boolean bl) {
        this.grayStyle = bl;
    }

    public final void setDrawBackground(boolean bl) {
        this.drawBackground = bl;
    }

    public final void setLeadingIconFont(@NotNull MsdfFont msdfFont) {
        Intrinsics.checkNotNullParameter(msdfFont, "<set-?>");
        this.leadingIconFont = msdfFont;
    }

    @Nullable
    public final String getLeadingIcon() {
        return this.leadingIcon;
    }

    public final boolean getDrawBackground() {
        return this.drawBackground;
    }

    public final boolean getUseMediumFont() {
        return this.useMediumFont;
    }

    private final MsdfFont getTextFont() {
        return this.useMediumFont ? FontRegistry.INSTANCE.getGS_MEDIUM() : this.getDefaultFont();
    }

    public final void setUseMediumFont(boolean bl) {
        this.useMediumFont = bl;
    }

    @Override
    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (var3 == 0 && this.hovered(var1, var2)) this.getSetting().toggle();
    }

    @Override
    public void render(int n, int n2, float f) {
        String string;
        float f2;
        Object object;
        Color color;
        super.render(n, n2, f);
        Color color2 = this.themedSurface(0.03f, 0.05f);
        Color color3 = this.themedBorder(0.05f, 0.08f);
        Color color4 =
                color =
                        this.grayStyle
                                ? this.themedValue(0.32f, 0.92f)
                                : this.themedTitle(0.32f, 1.0f);
        if (this.drawBackground) {
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.rectPipeline())
                    .color(color2)
                    .round(3.0f)
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .border(1.0f, color3)
                    .draw(this.getX(), this.getY(), this.getWidth(), this.getComponentHeight());
        }
        if (this.leadingIcon != null) {
            object =
                    this.grayStyle
                            ? RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getICON_COLOR(), this.getAlpha() * 0.92f)
                            : RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getTITLE_COLOR(), this.getAlpha() * 0.92f);
            String string2 = this.leadingIcon;
            if (string2 != null) {
                String string3 = string2;
                boolean bl = false;
                MsdfFont.drawText$default(
                        this.leadingIconFont.priority(this.iconsPipeline()),
                        string3,
                        this.getX() + this.getPadding(),
                        this.calcMidY(
                                this.getY(),
                                this.getComponentHeight(),
                                this.leadingIconFont.getHeight(this.leadingIconSize)),
                        this.leadingIconSize,
                        (Color) object,
                        0.0f,
                        0.0f,
                        0.0f,
                        0,
                        0.0f,
                        992,
                        null);
            }
            String string4 = this.leadingIcon;
            Intrinsics.checkNotNull(string4);
            f2 =
                    MsdfFont.getWidth$default(
                                    this.leadingIconFont,
                                    string4,
                                    this.leadingIconSize,
                                    0.0f,
                                    4,
                                    null)
                            + this.leadingIconGap;
        } else {
            f2 = 0.0f;
        }
        if ((string = this.customName) == null) {
            string = ((BooleanSetting) this.getSetting()).getName();
        }
        object = string;
        MsdfFont.drawText$default(
                this.getTextFont().priority(this.textPipeline()),
                (String) object,
                this.getX() + this.getPadding() + f2,
                this.getY() + 3.3f,
                this.titleSize,
                color,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        Easings easings = Easings.INSTANCE;
        float f3 =
                this.toggleAnim.animate(
                        (Boolean) ((BooleanSetting) this.getSetting()).getValue() != false
                                ? 1.0f
                                : 0.0f,
                        180.0f,
                        new EmphasizedDecelerateEasingAdapter(easings));
        HudElements.INSTANCE.render(
                this.getX(),
                this.getY(),
                this.getWidth(),
                this.getComponentHeight(),
                this.getPadding(),
                f3,
                this.getAlpha(),
                this.getEnableProgress(),
                this.rectPipeline(),
                this.grayStyle);
    }

    public final void setLeadingIcon(@Nullable String string) {
        this.leadingIcon = string;
    }

    public final void setCustomName(@Nullable String string) {
        this.customName = string;
    }

    @Override
    public float getComponentHeight() {
        return this.componentHeight;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull BooleanSetting booleanSetting) {

        Intrinsics.checkNotNullParameter(booleanSetting, "setting");

        return null;
    }

    private BooleanSettingComponent(
            ConstructorPrelude1 constructorPrelude, @NotNull BooleanSetting booleanSetting) {
        super(booleanSetting);
        this.componentHeight = 15.0f;
        this.drawBackground = true;
        this.leadingIconFont = FontRegistry.INSTANCE.getICON();
        this.leadingIconSize = 7.8f;
        this.leadingIconGap = 4.6f;
        this.titleSize = 6.4f;
        this.toggleAnim =
                new AnimationUtil((Boolean) booleanSetting.getValue() != false ? 1.0f : 0.0f);
    }
}
