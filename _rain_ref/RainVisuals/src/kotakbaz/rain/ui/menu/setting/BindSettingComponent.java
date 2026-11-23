package kotakbaz.rain.ui.menu.setting;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.input.KeyNames;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardEasingAdapter;
import kotakbaz.rain.ui.hud.HudStyle;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

import java.awt.Color;

public final class BindSettingComponent extends ModuleSettingComponent<BindSetting> {
    private final float leadingIconGap;
    private final float minBindWidth;
    private final float componentHeight;
    private final boolean useMediumFont;
    private boolean listening;
    private final float boxTextPadding;
    private final float leadingIconSize;
    @Nullable private final String leadingIcon;
    private final float selectedExpand;
    @NotNull private final AnimationUtil focusAnim;
    private final float titleSize;
    @NotNull private final AnimationUtil widthAnim;
    private final float bindTextSize;
    private boolean drawBackground;
    private boolean grayStyle;
    @NotNull private final AnimationUtil textShiftAnim;

    public final boolean isListening() {
        return this.listening;
    }

    public /* synthetic */ BindSettingComponent(
            BindSetting bindSetting,
            boolean bl,
            String string,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                bindSetting,
                (((n & 2) != 0) ? (bl = false) : bl),
                (((n & 4) != 0) ? (string = null) : string));
    }

    public final boolean getDrawBackground() {
        return this.drawBackground;
    }

    private final String bindText() {
        return this.listening
                ? "Нажмите.."
                : (((BindSetting) this.getSetting()).hasBind()
                        ? this.keyName(
                                ((Number) ((BindSetting) this.getSetting()).getValue()).intValue())
                        : "Нету");
    }

    public BindSettingComponent(
            @NotNull BindSetting bindSetting, boolean bl, @Nullable String string) {
        this(prepareConstructor1(bindSetting, bl, string), bindSetting, bl, string);
    }

    private final float leadingIconWidth() {
        String string = this.leadingIcon;
        if (string == null) {
            return 0.0f;
        }
        String string2 = string;
        return MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON2(),
                        string2,
                        this.leadingIconSize,
                        0.0f,
                        4,
                        null)
                + this.leadingIconGap;
    }

    @Override
    public void onKeyPress(int n, int n2, int n3) {
        super.onKeyPress(n, n2, n3);
        if (!this.listening) {
            return;
        }
        switch (n3) {
            case 256:
            case 259:
            case 261:
                {
                    ((BindSetting) this.getSetting()).clear();
                    break;
                }
            default:
                {
                    ((BindSetting) this.getSetting()).setKey(n3);
                }
        }
        this.listening = false;
    }

    public final void cancelListening() {
        this.listening = false;
    }

    public final boolean getGrayStyle() {
        return this.grayStyle;
    }

    private final Vector4f bindRect(String string) {
        float f = RangesKt.coerceAtLeast(this.getWidth() - this.getPadding() * 2.0f, 0.0f);
        float f2 =
                MsdfFont.getWidth$default(
                        this.getTextFont(),
                        ((BindSetting) this.getSetting()).getName(),
                        this.titleSize,
                        0.0f,
                        4,
                        null);
        float f3 =
                RangesKt.coerceIn(
                        this.getWidth()
                                - (this.getPadding() * 3.0f + this.leadingIconWidth() + f2 + 8.0f),
                        0.0f,
                        f);
        float f4 =
                MsdfFont.getWidth$default(
                        this.getTextFont(), string, this.bindTextSize, 0.0f, 4, null);
        float f5 = f4 + this.boxTextPadding * 2.0f;
        float f6 = f5 + (this.listening ? this.selectedExpand : 0.0f);
        float f7 = RangesKt.coerceAtMost(this.minBindWidth, f3);
        float f8 = f3 <= 0.0f ? 0.0f : RangesKt.coerceIn(f6, f7, f3);
        Easings easings = Easings.INSTANCE;
        float f9 = this.widthAnim.animate(f8, 230.0f, new StandardEasingAdapter(easings));
        float f10 = this.getComponentHeight() * 0.72f;
        float f11 = this.getX() + this.getWidth() - this.getPadding() - f9;
        float f12 = this.calcMidY(this.getY(), this.getComponentHeight(), f10);
        return new Vector4f(f11, f12, f9, f10);
    }

    public final void setGrayStyle(boolean bl) {
        this.grayStyle = bl;
    }

    public final void setDrawBackground(boolean bl) {
        this.drawBackground = bl;
    }

    @Override
    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (!this.hovered(var1, var2)) {
            this.listening = false;
            return;
        }
        if (var3 == 0) this.listening = !this.listening;
        else if (var3 == 1) {
            this.getSetting().clear();
            this.listening = false;
        }
    }

    @Override
    public float getComponentHeight() {
        return this.componentHeight;
    }

    private final String keyName(int n) {
        return KeyNames.INSTANCE.getKey(n);
    }

    private final MsdfFont getTextFont() {
        return this.useMediumFont ? FontRegistry.INSTANCE.getGS_MEDIUM() : this.getDefaultFont();
    }

    @Override
    public void render(int n, int n2, float f) {
        super.render(n, n2, f);
        Easings easings = Easings.INSTANCE;
        float f2 =
                this.focusAnim.animate(
                        this.listening ? 1.0f : 0.0f, 220.0f, new StandardEasingAdapter(easings));
        Object object = Easings.INSTANCE;
        float f3 =
                this.textShiftAnim.animate(
                        this.listening ? 1.0f : 0.0f,
                        220.0f,
                        new StandardEasingAdapter((Easings) object));
        object = this.themedSurface(0.03f, 0.05f);
        Color color = this.themedBorder(0.05f, 0.08f);
        Color color2 =
                this.grayStyle ? this.themedValue(0.32f, 0.92f) : this.themedTitle(0.32f, 1.0f);
        Color color3 = this.themedValue(0.28f, 0.82f + 0.14f * f2);
        float f4 = this.leadingIconWidth();
        if (this.drawBackground) {
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(this.rectPipeline())
                    .color((Color) object)
                    .round(3.0f)
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .border(1.0f, color)
                    .draw(this.getX(), this.getY(), this.getWidth(), this.getComponentHeight());
        }
        String string = this.leadingIcon;
        if (string != null) {
            String string2 = string;
            boolean bl = false;
            Color color4 =
                    this.grayStyle
                            ? RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getICON_COLOR(), this.getAlpha() * 0.92f)
                            : RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getTITLE_COLOR(), this.getAlpha() * 0.92f);
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getICON2().priority(this.iconsPipeline()),
                    string2,
                    this.getX() + this.getPadding(),
                    this.calcMidY(
                            this.getY(),
                            this.getComponentHeight(),
                            FontRegistry.INSTANCE.getICON2().getHeight(this.leadingIconSize)),
                    this.leadingIconSize,
                    color4,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
        }
        MsdfFont.drawText$default(
                this.getTextFont().priority(this.textPipeline()),
                ((BindSetting) this.getSetting()).getName(),
                this.getX() + this.getPadding() + f4,
                this.getY() + 3.3f,
                this.titleSize,
                color2,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        String string3 = this.bindText();
        Vector4f vector4f = this.bindRect(string3);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color((Color) object)
                .round(2.2f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color)
                .draw(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
        float f5 =
                MsdfFont.getWidth$default(
                        this.getTextFont(), string3, this.bindTextSize, 0.0f, 4, null);
        float f6 = vector4f.x + (vector4f.z - f5) * 0.5f;
        float f7 = vector4f.y + 1.8f;
        MsdfFont.drawText$default(
                this.getTextFont().priority(this.textPipeline()),
                string3,
                f6 + 0.8f * f3,
                f7,
                this.bindTextSize,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull BindSetting bindSetting, boolean bl, @Nullable String string) {

        Intrinsics.checkNotNullParameter(bindSetting, "setting");

        return null;
    }

    private BindSettingComponent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull BindSetting bindSetting,
            boolean bl,
            @Nullable String string) {
        super(bindSetting);
        this.useMediumFont = bl;
        this.leadingIcon = string;
        this.componentHeight = 15.0f;
        this.drawBackground = true;
        this.titleSize = 6.6f;
        this.bindTextSize = 5.8f;
        this.boxTextPadding = 4.0f;
        this.selectedExpand = 6.0f;
        this.minBindWidth = 15.0f;
        this.leadingIconSize = 7.8f;
        this.leadingIconGap = 4.6f;
        this.widthAnim = new AnimationUtil(0.0f, 1, null);
        this.focusAnim = new AnimationUtil(0.0f, 1, null);
        this.textShiftAnim = new AnimationUtil(0.0f, 1, null);
    }
}
