package kotakbaz.rain.ui.menu.setting;

import kotakbaz.rain.audio.ClientSounds;
import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

import net.minecraft.client.sound.PositionedSoundInstance;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.text.DecimalFormat;

public final class SliderSettingComponent extends ModuleSettingComponent<SliderSetting> {
    private boolean dragging;
    private boolean applyOnRelease;
    @Nullable private String customName;
    private boolean grayStyle;
    private final float leadingIconGap;
    @Nullable private Float pendingValue;
    private final float leadingIconSize;
    @NotNull private final AnimationUtil progressAnim;
    @NotNull private final DecimalFormat valueFormat;
    private boolean drawBackground;
    private boolean compactStyle;
    private boolean showPercent;
    @NotNull private MsdfFont leadingIconFont;
    private final float titleSize;
    private boolean useMediumFont;
    @Nullable private String leadingIcon;

    public final boolean getGrayStyle() {
        return this.grayStyle;
    }

    public final void setLeadingIconFont(@NotNull MsdfFont msdfFont) {
        Intrinsics.checkNotNullParameter(msdfFont, "<set-?>");
        this.leadingIconFont = msdfFont;
    }

    @Override
    public void render(int n, int n2, float f) {
        String string;
        float f2;
        Object object;
        super.render(n, n2, f);
        if (this.dragging && !this.isLeftMousePressed()) {
            this.finishDragging(n);
        }
        Color color = this.themedSurface(0.03f, 0.05f);
        Color color2 = this.themedBorder(0.05f, 0.08f);
        Color color3 =
                this.grayStyle ? this.themedValue(0.32f, 0.92f) : this.themedTitle(0.32f, 1.0f);
        Color color4 = this.themedValue(0.28f, 0.78f);
        Color color5 = this.themedValue(0.05f, 0.12f);
        Color color6 = this.themedTitle(0.18f, 0.44f);
        Color color7 = this.themedTitle(0.5f, 0.95f);
        if (this.drawBackground) {
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.rectPipeline())
                    .color(color)
                    .round(3.0f)
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .border(1.0f, color2)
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
            string = ((SliderSetting) this.getSetting()).getName();
        }
        object = string;
        float f3 = this.getY() + 3.3f;
        MsdfFont.drawText$default(
                this.getTextFont().priority(this.textPipeline()),
                (String) object,
                this.getX() + this.getPadding() + f2,
                f3,
                this.titleSize,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f4 =
                ((SliderSetting) this.getSetting()).getMax()
                        - ((SliderSetting) this.getSetting()).getMin();
        float f5 =
                f4 > 0.0f
                        ? RangesKt.coerceIn(
                                (this.getDisplayedValue()
                                                - ((SliderSetting) this.getSetting()).getMin())
                                        / f4,
                                0.0f,
                                1.0f)
                        : 0.0f;
        Object object2 = Easings.INSTANCE;
        float f6 =
                this.progressAnim.animate(
                        f5, 120.0f, new StandardDecelerateEasingAdapter((Easings) object2));
        if (this.compactStyle) {
            float f7 = 34.0f;
            float f8 = 2.4f;
            float f9 = this.getX() + this.getWidth() - this.getPadding() - f7;
            float f10 = this.getY() + (this.getComponentHeight() - f8) * 0.5f;
            float f11 = f7 * f6;
            String string5 =
                    this.showPercent
                            ? MathKt.roundToInt(this.getDisplayedValue()) + "%"
                            : this.valueFormat.format(Float.valueOf(this.getDisplayedValue()));
            float f12 = 5.8f;
            MsdfFont msdfFont = this.getTextFont();
            Intrinsics.checkNotNull(string5);
            float f13 = MsdfFont.getWidth$default(msdfFont, string5, f12, 0.0f, 4, null);
            float f14 = f9 - 5.0f - f13;
            float f15 = this.getY() + 3.6f;
            MsdfFont.drawText$default(
                    this.getTextFont().priority(this.textPipeline()),
                    string5,
                    f14,
                    f15,
                    f12,
                    color4,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
            float f16 = 0.5f;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.rectPipeline())
                    .color(color5)
                    .round(f16)
                    .draw(f9, f10, f7, f8);
            if (f11 > 0.0f) {
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.rectPipeline())
                        .color(color6)
                        .round(f16)
                        .draw(f9, f10, f11, f8);
            }
            float f17 = this.dragging ? 5.6f : 5.0f;
            float f18 =
                    RangesKt.coerceIn(f9 + f11 - f17 * 0.5f, f9 - f17 * 0.5f, f9 + f7 - f17 * 0.5f);
            float f19 = f10 + f8 * 0.5f - f17 * 0.5f;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.rectPipeline())
                    .color(color7)
                    .round(f17 / 3.0f)
                    .draw(f18, f19, f17, f17);
            if (this.dragging) {
                this.updateFromMouse(n, f9, f7);
            }
        } else {
            object2 = this.valueFormat.format(Float.valueOf(this.getDisplayedValue()));
            float f20 = 6.2f;
            MsdfFont msdfFont = this.getTextFont();
            Intrinsics.checkNotNull(object2);
            float f21 = MsdfFont.getWidth$default(msdfFont, (String) object2, f20, 0.0f, 4, null);
            MsdfFont.drawText$default(
                    this.getTextFont().priority(this.textPipeline()),
                    (String) object2,
                    this.getX() + this.getWidth() - this.getPadding() - f21,
                    f3,
                    f20,
                    color4,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
            float f22 = this.getX() + this.getPadding();
            float f23 = RangesKt.coerceAtLeast(this.getWidth() - this.getPadding() * 2.0f, 0.0f);
            float f24 = 3.0f;
            float f25 = this.getY() + this.getComponentHeight() - f24 - 4.2f;
            float f26 = f23 * f6;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.rectPipeline())
                    .color(color5)
                    .round(0.5f)
                    .draw(f22, f25, f23, f24);
            if (f26 > 0.0f) {
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.rectPipeline())
                        .color(color6)
                        .round(0.5f)
                        .draw(f22, f25, f26, f24);
            }
            float f27 = this.dragging ? 5.6f : 5.0f;
            float f28 =
                    RangesKt.coerceIn(
                            f22 + f26 - f27 * 0.5f, f22 - f27 * 0.5f, f22 + f23 - f27 * 0.5f);
            float f29 = f25 + f24 * 0.5f - f27 * 0.5f;
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.rectPipeline())
                    .color(color7)
                    .round(f27 / 3.0f)
                    .draw(f28, f29, f27, f27);
            if (this.dragging) {
                this.updateFromMouse(n, f22, f23);
            }
        }
    }

    public final boolean getApplyOnRelease() {
        return this.applyOnRelease;
    }

    private final boolean isLeftMousePressed() {
        return GLFW.glfwGetMouseButton(MinecraftAccess.getMc().getWindow().getHandle(), 0) == 1;
    }

    public final void cancelDragging() {
        this.dragging = false;
        this.pendingValue = null;
    }

    public final boolean getDrawBackground() {
        return this.drawBackground;
    }

    @Override
    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (var3 != 0 || !this.hovered(var1, var2)) return;
        float width =
                this.compactStyle
                        ? 34.0f
                        : Math.max(this.getWidth() - this.getPadding() * 2.0f, 0.0f);
        float x =
                this.compactStyle
                        ? this.getX() + this.getWidth() - this.getPadding() - width
                        : this.getX() + this.getPadding();
        if (var1 < x - 3.0f || var1 > x + width + 3.0f || width <= 0.0f) return;
        this.dragging = true;
        this.updateFromMouse(var1, x, width);
    }

    public final boolean getCompactStyle() {
        return this.compactStyle;
    }

    @Override
    public void onMouseRelease(int n, int n2, int n3) {
        super.onMouseRelease(n, n2, n3);
        if (n3 == 0) {
            this.finishDragging(n);
        }
    }

    public SliderSettingComponent(@NotNull SliderSetting sliderSetting) {
        this(prepareConstructor1(sliderSetting), sliderSetting);
    }

    @NotNull
    public final MsdfFont getLeadingIconFont() {
        return this.leadingIconFont;
    }

    public final void setCompactStyle(boolean bl) {
        this.compactStyle = bl;
    }

    public final boolean getUseMediumFont() {
        return this.useMediumFont;
    }

    public final void setDrawBackground(boolean bl) {
        this.drawBackground = bl;
    }

    public final void setCustomName(@Nullable String string) {
        this.customName = string;
    }

    private final float getDisplayedValue() {
        Float f = this.pendingValue;
        return f != null
                ? f.floatValue()
                : ((Number) ((SliderSetting) this.getSetting()).getValue()).floatValue();
    }

    public final void setShowPercent(boolean bl) {
        this.showPercent = bl;
    }

    private final MsdfFont getTextFont() {
        return this.useMediumFont ? FontRegistry.INSTANCE.getGS_MEDIUM() : this.getDefaultFont();
    }

    private final void finishDragging(int n) {
        if (!this.dragging) {
            return;
        }
        if (this.applyOnRelease) {
            float f = this.compactStyle ? 34.0f : this.getWidth() - this.getPadding() * 2.0f;
            float f2 =
                    this.compactStyle
                            ? this.getX() + this.getWidth() - this.getPadding() - f
                            : this.getX() + this.getPadding();
            this.updateFromMouse(n, f2, f);
        }
        Float f = this.pendingValue;
        this.cancelDragging();
        if (f != null) {
            ((SliderSetting) this.getSetting()).setClamped(f.floatValue());
        }
    }

    private final void updateFromMouse(int n, float f, float f2) {
        if (f2 <= 0.0f) {
            return;
        }
        float f3 = RangesKt.coerceIn(((float) n - f) / f2, 0.0f, 1.0f);
        float f4 =
                ((SliderSetting) this.getSetting())
                        .clampValue(
                                ((SliderSetting) this.getSetting()).getMin()
                                        + (((SliderSetting) this.getSetting()).getMax()
                                                        - ((SliderSetting) this.getSetting())
                                                                .getMin())
                                                * f3);
        float f5 = this.getDisplayedValue();
        if (this.applyOnRelease) {
            this.pendingValue = Float.valueOf(f4);
        } else {
            ((SliderSetting) this.getSetting()).setClamped(f4);
        }
        if (!(this.getDisplayedValue() == f5)) {
            MinecraftAccess.getMc()
                    .getSoundManager()
                    .play(
                            PositionedSoundInstance.ui(
                                    ClientSounds.INSTANCE.getSLIDER(), 1.0f, 1.0f));
        }
    }

    @Nullable
    public final String getLeadingIcon() {
        return this.leadingIcon;
    }

    public final void setApplyOnRelease(boolean bl) {
        this.applyOnRelease = bl;
    }

    public final void setLeadingIcon(@Nullable String string) {
        this.leadingIcon = string;
    }

    public final boolean getShowPercent() {
        return this.showPercent;
    }

    @Nullable
    public final String getCustomName() {
        return this.customName;
    }

    @Override
    public float getComponentHeight() {
        return this.compactStyle ? 15.0f : 22.0f;
    }

    public final void setGrayStyle(boolean bl) {
        this.grayStyle = bl;
    }

    public final void setUseMediumFont(boolean bl) {
        this.useMediumFont = bl;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull SliderSetting sliderSetting) {

        Intrinsics.checkNotNullParameter(sliderSetting, "setting");

        return null;
    }

    private SliderSettingComponent(
            ConstructorPrelude1 constructorPrelude, @NotNull SliderSetting sliderSetting) {
        super(sliderSetting);
        this.drawBackground = true;
        this.leadingIconFont = FontRegistry.INSTANCE.getICON();
        this.leadingIconSize = 7.8f;
        this.leadingIconGap = 4.6f;
        this.titleSize = 6.4f;
        this.valueFormat = new DecimalFormat("0.##");
        this.progressAnim = new AnimationUtil(sliderSetting.progress());
    }
}
