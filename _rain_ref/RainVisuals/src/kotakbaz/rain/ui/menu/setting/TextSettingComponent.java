package kotakbaz.rain.ui.menu.setting;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.setting.impl.TextSetting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardEasingAdapter;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.Locale;

public final class TextSettingComponent extends ModuleSettingComponent<TextSetting> {
    @NotNull private final AnimationUtil widthAnim;
    private float lastInputWidth;
    private final float selectedExpand;
    @NotNull private final AnimationUtil focusAnim;
    private final float titleSize;
    private final float componentHeight;
    private final float boxTextPadding;
    private boolean editing;
    private float lastMaxInputWidth;
    private final float inputTextSize;
    private final float minInputWidth;

    public TextSettingComponent(@NotNull TextSetting textSetting) {
        this(prepareConstructor1(textSetting), textSetting);
    }

    @Override
    public void onKeyPress(int n, int n2, int n3) {
        super.onKeyPress(n, n2, n3);
        if (!this.editing) {
            return;
        }
        switch (n3) {
            case 256:
            case 257:
            case 335:
                {
                    this.editing = false;
                    return;
                }
            case 259:
                {
                    if (((CharSequence) ((TextSetting) this.getSetting()).getValue()).length()
                            > 0) {
                        ((TextSetting) this.getSetting())
                                .setText(
                                        StringsKt.dropLast(
                                                (String)
                                                        ((TextSetting) this.getSetting())
                                                                .getValue(),
                                                1));
                    }
                    return;
                }
            case 261:
                {
                    ((TextSetting) this.getSetting()).setText("");
                    return;
                }
            case 32:
                {
                    ((TextSetting) this.getSetting())
                            .setText(((TextSetting) this.getSetting()).getValue() + " ");
                    return;
                }
        }
        String string = GLFW.glfwGetKeyName(n3, 0);
        if (string == null) {
            return;
        }
        String string2 = string;
        if (string2.length() != 1
                || ((String) ((TextSetting) this.getSetting()).getValue()).length()
                        > ((TextSetting) this.getSetting()).getMaxLength()) {
            return;
        }
        TextSetting textSetting = (TextSetting) this.getSetting();
        Object t = ((TextSetting) this.getSetting()).getValue();
        String string3 = string2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
        textSetting.setText(t + string3);
    }

    private final Vector4f inputRect(String string) {
        float f;
        float f2 = RangesKt.coerceAtLeast(this.getWidth() - this.getPadding() * 2.0f, 0.0f);
        float f3 =
                MsdfFont.getWidth$default(
                        this.getDefaultFont(),
                        ((TextSetting) this.getSetting()).getName(),
                        this.titleSize,
                        0.0f,
                        4,
                        null);
        float f4 =
                RangesKt.coerceIn(
                        this.getWidth() - (this.getPadding() * 3.0f + f3 + 2.0f), 0.0f, f2);
        float f5 =
                MsdfFont.getWidth$default(
                        this.getDefaultFont(), string, this.inputTextSize, 0.0f, 4, null);
        float f6 = f5 + this.boxTextPadding * 2.0f;
        float f7 = f6 + (this.editing ? this.selectedExpand : 0.0f);
        float f8 = RangesKt.coerceAtMost(this.minInputWidth, f4);
        float f9 = f4 <= 0.0f ? 0.0f : RangesKt.coerceIn(f7, f8, f4);
        float f10 = f9 > this.lastInputWidth ? 70.0f : 240.0f;
        Easings easings = Easings.INSTANCE;
        this.lastInputWidth =
                f = this.widthAnim.animate(f9, f10, new StandardEasingAdapter(easings));
        this.lastMaxInputWidth = f4;
        float f11 = this.getComponentHeight() * 0.72f;
        float f12 = this.getX() + this.getWidth() - this.getPadding() - f;
        float f13 = this.calcMidY(this.getY(), this.getComponentHeight(), f11);
        return new Vector4f(f12, f13, f, f11);
    }

    @Override
    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        Vector4f input = this.inputRect(this.displayTextForSizing());
        boolean inside =
                var1 >= input.x
                        && var1 <= input.x + input.z
                        && var2 >= input.y
                        && var2 <= input.y + input.w;
        this.editing = var3 == 0 && inside;
    }

    @Override
    public float getComponentHeight() {
        return this.componentHeight;
    }

    private final String trimToFit(String string, float f, float f2) {
        if (f <= 0.0f) {
            return "";
        }
        String string2 = string;
        while (((CharSequence) string2).length() > 0
                && MsdfFont.getWidth$default(this.getDefaultFont(), string2, f2, 0.0f, 4, null)
                        > f) {
            string2 = StringsKt.dropLast(string2, 1);
        }
        return string2;
    }

    @Override
    public void render(int n, int n2, float f) {
        super.render(n, n2, f);
        Object object = Easings.INSTANCE;
        float f2 =
                this.focusAnim.animate(
                        this.editing ? 1.0f : 0.0f,
                        220.0f,
                        new StandardEasingAdapter((Easings) object));
        object = this.themedSurface(0.03f, 0.05f);
        Color color = this.themedBorder(0.05f, 0.08f);
        Color color2 = this.themedTitle(0.32f, 1.0f);
        Color color3 = this.themedValue(0.3f, 0.82f + 0.1f * f2);
        Color color4 = this.themedValue(0.18f, 0.42f);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color((Color) object)
                .round(3.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color)
                .draw(this.getX(), this.getY(), this.getWidth(), this.getComponentHeight());
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                ((TextSetting) this.getSetting()).getName(),
                this.getX() + this.getPadding(),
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
        String string = this.displayTextForSizing();
        Vector4f vector4f = this.inputRect(string);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color((Color) object)
                .round(2.2f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color)
                .draw(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
        String string2 =
                ((CharSequence) ((TextSetting) this.getSetting()).getValue()).length() > 0
                        ? (String) ((TextSetting) this.getSetting()).getValue()
                        : (!this.editing ? "Text.." : "");
        float f3 = RangesKt.coerceAtLeast(vector4f.z - this.boxTextPadding * 2.0f - 1.0f, 0.0f);
        boolean bl = vector4f.z >= this.lastMaxInputWidth - 1.0f;
        String string3 = bl ? this.trimToFit(string2, f3, this.inputTextSize) : string2;
        boolean bl2 = this.editing && System.currentTimeMillis() / 450L % 2L == 0L;
        Color color5 =
                ((CharSequence) ((TextSetting) this.getSetting()).getValue()).length() > 0
                        ? color3
                        : color4;
        float f4 =
                this.editing
                        ? MsdfFont.getWidth$default(
                                        this.getDefaultFont(),
                                        "|",
                                        this.inputTextSize,
                                        0.0f,
                                        4,
                                        null)
                                + 0.5f
                        : 0.0f;
        float f5 =
                MsdfFont.getWidth$default(
                        this.getDefaultFont(), string3, this.inputTextSize, 0.0f, 4, null);
        float f6 = f5 + f4;
        float f7 = vector4f.x + (vector4f.z - f6) * 0.5f;
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                string3,
                f7,
                vector4f.y + 1.8f,
                this.inputTextSize,
                color5,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        if (bl2) {
            MsdfFont.drawText$default(
                    this.getDefaultFont().priority(this.textPipeline()),
                    "|",
                    f7 + f5 + 0.5f,
                    vector4f.y + 1.8f,
                    this.inputTextSize,
                    color5,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
        }
    }

    private final String displayTextForSizing() {
        CharSequence charSequence;
        CharSequence charSequence2 = (CharSequence) ((TextSetting) this.getSetting()).getValue();
        if (charSequence2.length() == 0) {
            boolean bl = false;
            charSequence = "Text..";
        } else {
            charSequence = charSequence2;
        }
        return (String) charSequence;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull TextSetting textSetting) {

        Intrinsics.checkNotNullParameter(textSetting, "setting");

        return null;
    }

    private TextSettingComponent(
            ConstructorPrelude1 constructorPrelude, @NotNull TextSetting textSetting) {
        super(textSetting);
        this.componentHeight = 15.0f;
        this.titleSize = 6.6f;
        this.inputTextSize = 5.9f;
        this.boxTextPadding = 4.0f;
        this.selectedExpand = 6.0f;
        this.minInputWidth = 26.0f;
        this.widthAnim = new AnimationUtil(0.0f, 1, null);
        this.focusAnim = new AnimationUtil(0.0f, 1, null);
        this.lastInputWidth = this.minInputWidth;
        this.lastMaxInputWidth = this.minInputWidth;
    }
}
