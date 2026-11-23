package kotakbaz.rain.ui.menu.setting;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardEasingAdapter;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class ModeSettingComponent extends ModuleSettingComponent<ModeSetting> {
    private final float optionGap;
    private final float optionHeight;
    private final float iconRightOffsetExtra;
    private final float openDuration;
    @NotNull private final AnimationUtil openAnim;
    @NotNull private final HashMap<String, AnimationUtil> optionHoverAnims;
    private final float optionTextLeftPadding;
    private final float optionTextSize;
    private final float optionDuration;
    private final float optionTextToIconGap;
    @NotNull private final AnimationUtil selectorHoverAnim;
    private boolean open;
    private final float baseHeight;
    @NotNull private final HashMap<String, AnimationUtil> optionAnims;

    private final float openProgress() {
        Easings easings = Easings.INSTANCE;
        return this.openAnim.animate(
                this.open ? 1.0f : 0.0f, this.openDuration, new StandardEasingAdapter(easings));
    }

    @Override
    public float getComponentHeight() {
        float f = this.openProgress();
        float f2 =
                RangesKt.coerceAtLeast(
                        (float) ((ModeSetting) this.getSetting()).getModes().size()
                                        * (this.optionHeight + this.optionGap)
                                - this.optionGap,
                        0.0f);
        return this.baseHeight + (f2 + 4.0f) * f;
    }

    public ModeSettingComponent(@NotNull ModeSetting modeSetting) {
        this(prepareConstructor1(modeSetting), modeSetting);
    }

    private final Vector4f selectorRect(float f) {
        float f2;
        Float f3;
        float f4 = this.baseHeight * 0.7f;
        float f5 = f4 * 0.58f;
        float f6 =
                MsdfFont.getWidth$default(
                        this.getDefaultFont(),
                        ((ModeSetting) this.getSetting()).getDisplayValue(),
                        f5,
                        0.0f,
                        4,
                        null);
        Iterator iterator2 = ((Iterable) ((ModeSetting) this.getSetting()).getModes()).iterator();
        if (!iterator2.hasNext()) {
            f3 = null;
        } else {
            String string = (String) iterator2.next();
            boolean bl = false;
            f2 =
                    MsdfFont.getWidth$default(
                            this.getDefaultFont(),
                            ((ModeSetting) this.getSetting()).displayNameFor(string),
                            this.optionTextSize,
                            0.0f,
                            4,
                            null);
            while (iterator2.hasNext()) {
                String string2 = (String) iterator2.next();
                boolean bl2 = false;
                float f7 =
                        MsdfFont.getWidth$default(
                                this.getDefaultFont(),
                                ((ModeSetting) this.getSetting()).displayNameFor(string2),
                                this.optionTextSize,
                                0.0f,
                                4,
                                null);
                f2 = Math.max(f2, f7);
            }
            f3 = Float.valueOf(f2);
        }
        float f8 = f3 != null ? f3.floatValue() : 0.0f;
        float f9 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON(), "h", this.optionTextSize, 0.0f, 4, null);
        float f10 = this.iconRightOffsetExtra + this.getPadding();
        float f11 = f6 + this.getPadding() * 2.0f;
        f2 = this.optionTextLeftPadding + f8 + this.optionTextToIconGap + f9 + f10;
        float f12 = f11 + (f2 - f11) * f;
        float f13 = this.baseHeight * 0.42f;
        float f14 =
                MsdfFont.getWidth$default(
                        this.getDefaultFont(),
                        ((ModeSetting) this.getSetting()).getName(),
                        f13,
                        0.0f,
                        4,
                        null);
        float f15 = RangesKt.coerceAtLeast(this.getWidth() - this.getPadding() * 2.0f, 0.0f);
        float f16 = RangesKt.coerceAtMost(f11, f15);
        float f17 =
                RangesKt.coerceAtLeast(
                        Math.min(f15, this.getWidth() - (this.getPadding() * 3.0f + f14 + 6.0f)),
                        f16);
        float f18 = f <= 0.001f ? f16 : RangesKt.coerceIn(f12, f16, f17);
        float f19 = this.getX() + this.getWidth() - this.getPadding() - f18;
        float f20 = this.calcMidY(this.getY(), this.baseHeight, f4);
        return new Vector4f(f19, f20, f18, f4);
    }

    @Override
    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (var3 != 0) return;
        Vector4f rect = this.selectorRect(this.openProgress());
        if (var1 >= rect.x
                && var1 <= rect.x + rect.z
                && var2 >= rect.y
                && var2 <= rect.y + rect.w) {
            this.open = !this.open;
            return;
        }
        if (!this.open) return;
        float y = rect.y + rect.w + 2.0f;
        for (String option : this.getSetting().getModes()) {
            if (var1 >= rect.x + 2.0f
                    && var1 <= rect.x + rect.z - 2.0f
                    && var2 >= y
                    && var2 <= y + this.optionHeight) {
                this.getSetting().setMode(option);
                this.open = false;
                return;
            }
            y += this.optionHeight + this.optionGap;
        }
        if (!this.hovered(var1, var2)) this.open = false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void render(int n, int n2, float f) {
        boolean bl;
        super.render(n, n2, f);
        float f2 = this.openProgress();
        Color color = this.themedSurface(0.03f, 0.05f);
        Color color2 = this.themedBorder(0.05f, 0.08f);
        Color color3 = this.themedTitle(0.32f, 1.0f);
        Color color4 = this.themedValue(0.28f, 0.78f);
        Vector4f vector4f = this.selectorRect(f2);
        float f3 = vector4f.x;
        float f4 = vector4f.y;
        float f5 = vector4f.z;
        float f6 = vector4f.w;
        boolean bl2 =
                (float) n >= f3
                        && (float) n <= f3 + f5
                        && (float) n2 >= f4
                        && (float) n2 <= f4 + f6;
        Easings easings = Easings.INSTANCE;
        float f7 =
                RangesKt.coerceIn(
                        this.selectorHoverAnim.animate(
                                bl2 ? 1.0f : 0.0f,
                                170.0f,
                                new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        float f8 =
                RangesKt.coerceAtLeast(
                        (float) ((ModeSetting) this.getSetting()).getModes().size()
                                        * (this.optionHeight + this.optionGap)
                                - this.optionGap
                                + 4.0f,
                        0.0f);
        float f9 = f6 + f8 * f2;
        float f10 = this.getY() + 3.3f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(color)
                .round(3.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color2)
                .draw(this.getX(), this.getY(), this.getWidth(), this.getComponentHeight());
        float f11 = this.baseHeight * 0.42f;
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                ((ModeSetting) this.getSetting()).getName(),
                this.getX() + this.getPadding(),
                f10,
                f11,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        Color color5 =
                ThemeColors.INSTANCE.surface(
                        this.alphaByState(0.03f + 0.025f * f7, 0.05f + 0.025f * f7));
        Color color6 =
                ThemeColors.INSTANCE.title(
                        this.alphaByState(0.05f + 0.05f * f7, 0.08f + 0.05f * f7));
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(color5)
                .round(2.2f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color6)
                .draw(f3, f4, f5, f9);
        float f12 = f3 + 0.75f;
        float f13 = f4 + 0.75f;
        float f14 = RangesKt.coerceAtLeast(f5 - 1.5f, 0.0f);
        float f15 = RangesKt.coerceAtLeast(f9 - 1.5f, 0.0f);
        boolean bl3 = this.getParentOpenProgress() >= 0.999f;
        boolean bl4 = bl = bl3 && f14 > 0.0f && f15 > 0.0f;
        if (bl) {
            ScissorState.INSTANCE.start(f12, f13, f14, f15);
        }
        try {
            float f16 = f6 * 0.58f;
            String string = ((ModeSetting) this.getSetting()).getDisplayValue();
            float f17 =
                    MsdfFont.getWidth$default(this.getDefaultFont(), string, f16, 0.0f, 4, null);
            MsdfFont.drawText$default(
                    this.getDefaultFont().priority(this.textPipeline()),
                    string,
                    f3 + (f5 / 2.0f - f17 / 2.0f) * f2 + this.getPadding() * (1.0f - f2),
                    f10 + 0.5f,
                    f16,
                    color4,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
            if (f2 <= 0.01f) {
                return;
            }
            float f18 = RangesKt.coerceAtLeast(f5 - this.getPadding(), 0.0f);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.rectPipeline())
                    .color(ThemeColors.INSTANCE.surface(this.alphaByState(0.05f, 0.12f) * f2))
                    .round(0.5f)
                    .draw(f3 + this.getPadding() / 2.0f, f4 + 10.0f, f18, 1.5f);
            float f19 = 0.0f;
            f19 = f4 + f6 + 2.0f;
            Iterable iterable = ((ModeSetting) this.getSetting()).getModes();
            boolean bl5 = false;
            for (Object t : iterable) {
                Object object;
                Object object2;
                Object object3;
                String string2 = (String) t;
                boolean bl6 = false;
                String string3 = ((ModeSetting) this.getSetting()).displayNameFor(string2);
                Map map = this.optionAnims;
                Object object4 = string2;
                boolean bl7 = false;
                Object object5 = map.get(object4);
                if (object5 == null) {
                    boolean bl8 = false;
                    AnimationUtil animationUtil =
                            new AnimationUtil(
                                    StringsKt.equals(
                                                    string2,
                                                    (String)
                                                            ((ModeSetting) this.getSetting())
                                                                    .getValue(),
                                                    true)
                                            ? 1.0f
                                            : 0.0f);
                    map.put(object4, animationUtil);
                    object3 = animationUtil;
                } else {
                    object3 = object5;
                }
                AnimationUtil animationUtil = (AnimationUtil) object3;
                object4 = Easings.INSTANCE;
                float f20 =
                        animationUtil.animate(
                                StringsKt.equals(
                                                string2,
                                                (String)
                                                        ((ModeSetting) this.getSetting())
                                                                .getValue(),
                                                true)
                                        ? 1.0f
                                        : 0.0f,
                                this.optionDuration,
                                new StandardEasingAdapter((Easings) object4));
                boolean bl9 =
                        (float) n >= f3 + 2.0f
                                && (float) n <= f3 + f5 - 2.0f
                                && (float) n2 >= f19
                                && (float) n2 <= f19 + this.optionHeight;
                object5 = this.optionHoverAnims;
                String string4 = string2;
                boolean bl10 = false;
                Object v = ((Map) object5).get(string4);
                if (v == null) {
                    boolean bl11 = false;
                    object2 = new AnimationUtil(0.0f, 1, null);
                    ((Map) object5).put(string4, object2);
                    object = object2;
                } else {
                    object = v;
                }
                object5 = Easings.INSTANCE;
                float f21 =
                        RangesKt.coerceIn(
                                ((AnimationUtil) object)
                                        .animate(
                                                bl9 ? 1.0f : 0.0f,
                                                170.0f,
                                                new StandardDecelerateEasingAdapter(
                                                        (Easings) object5)),
                                0.0f,
                                1.0f);
                float f22 = this.alphaByState(0.26f, 0.62f);
                float f23 = this.alphaByState(0.4f, 0.9f);
                float f24 = Math.max(f20, f21 * 0.72f);
                float f25 = (f22 + (f23 - f22) * f24) * f2;
                object2 = ThemeColors.INSTANCE.title(f25);
                float f26 = this.iconRightOffsetExtra + this.getPadding();
                MsdfFont.drawText$default(
                        this.getDefaultFont().priority(this.textPipeline()),
                        string3,
                        f3 + this.optionTextLeftPadding + 2.0f * f2 * f24,
                        f19 + 2.0f,
                        this.optionTextSize,
                        (Color) object2,
                        0.0f,
                        0.0f,
                        0.0f,
                        0,
                        0.0f,
                        992,
                        null);
                MsdfFont.drawText$default(
                        FontRegistry.INSTANCE.getICON().priority(this.textPipeline()),
                        "h",
                        f3 + f5 - f26 + 2.0f * (1.0f - f20),
                        f19 + 3.0f,
                        this.optionTextSize,
                        ThemeColors.INSTANCE.icon(f25 * f2 * f20),
                        0.0f,
                        0.0f,
                        0.0f,
                        0,
                        0.0f,
                        992,
                        null);
                f19 += this.optionHeight + this.optionGap;
            }
        } finally {
            if (bl) {
                ScissorState.INSTANCE.end();
            }
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull ModeSetting modeSetting) {

        Intrinsics.checkNotNullParameter(modeSetting, "setting");

        return null;
    }

    private ModeSettingComponent(
            ConstructorPrelude1 constructorPrelude, @NotNull ModeSetting modeSetting) {
        super(modeSetting);
        this.baseHeight = 15.0f;
        this.optionHeight = 11.0f;
        this.optionGap = 2.0f;
        this.optionTextSize = 5.8f;
        this.optionTextLeftPadding = 5.0f;
        this.optionTextToIconGap = 4.0f;
        this.iconRightOffsetExtra = 5.0f;
        this.openDuration = 320.0f;
        this.optionDuration = 240.0f;
        this.openAnim = new AnimationUtil(0.0f, 1, null);
        this.optionAnims = new HashMap();
        this.optionHoverAnims = new HashMap();
        this.selectorHoverAnim = new AnimationUtil(0.0f, 1, null);
    }
}
