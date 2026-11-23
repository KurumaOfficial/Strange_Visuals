package kotakbaz.rain.ui.menu.setting;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.render.texture.RainGlTexture;
import kotakbaz.rain.render.texture.TextureLoader;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;

import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class ColorSettingComponent extends ModuleSettingComponent<ColorSetting> {
    @NotNull private static final String HUE_TEXTURE_KEY = "interface_hue";
    private final float alphaHeight;
    @NotNull private final AnimationUtil pasteHoverAnim;
    @NotNull public static final ColorSettingComponentCompanion Companion;
    private final float rowHeight;
    private final float pickerHeight;
    @Nullable private static Color copiedColor;
    private boolean draggingAlpha;
    @NotNull private final AnimationUtil copyHoverAnim;
    private float hue;
    @NotNull private final AnimationUtil openAnim;
    private float brightness;
    private boolean initialized;
    private float alphaValue;
    private final float buttonHeight;
    private float saturation;
    @NotNull private Color lastColor;
    private final float gap;
    private final float hueHeight;
    private boolean draggingPicker;
    private boolean open;
    private boolean draggingHue;

    public ColorSettingComponent(@NotNull ColorSetting colorSetting) {
        this(prepareConstructor1(colorSetting), colorSetting);
    }

    private final void updateHue(float f, ColorSettingComponentRect colorSettingComponentRect) {
        if (colorSettingComponentRect.getWidth() <= 0.0f) {
            return;
        }
        this.hue =
                RangesKt.coerceIn(
                        (f - colorSettingComponentRect.getX())
                                / colorSettingComponentRect.getWidth(),
                        0.0f,
                        1.0f);
        this.applyCurrentHSB();
    }

    @Override
    public void onMouseRelease(int n, int n2, int n3) {
        super.onMouseRelease(n, n2, n3);
        if (n3 == 0) {
            this.stopDragging();
        }
    }

    private final void applyColor(Color color) {
        ((ColorSetting) this.getSetting()).setColor(color);
        this.lastColor = color;
        this.initialized = false;
        this.syncFromSetting();
    }

    private final ColorSettingComponentLayout expandedLayout() {
        float f = this.getX() + this.getPadding();
        float f2 = RangesKt.coerceAtLeast(this.getWidth() - this.getPadding() * 2.0f, 0.0f);
        float f3 = this.getY() + this.rowHeight + this.gap;
        float f4 = f3 + this.pickerHeight + this.gap;
        float f5 = f4 + this.hueHeight + this.gap;
        float f6 = f5 + this.alphaHeight + this.gap;
        float f7 = RangesKt.coerceAtLeast(f2 - this.gap, 0.0f) * 0.5f;
        return new ColorSettingComponentLayout(
                new ColorSettingComponentRect(f, f3, f2, this.pickerHeight),
                new ColorSettingComponentRect(f, f4, f2, this.hueHeight),
                new ColorSettingComponentRect(f, f5, f2, this.alphaHeight),
                new ColorSettingComponentRect(f, f6, f7, this.buttonHeight),
                new ColorSettingComponentRect(f + f7 + this.gap, f6, f7, this.buttonHeight));
    }

    @Override
    public float getComponentHeight() {
        return this.rowHeight + this.expandedSectionHeight() * this.openProgress();
    }

    private final boolean contains(
            ColorSettingComponentRect colorSettingComponentRect, int n, int n2) {
        return (float) n >= colorSettingComponentRect.getX()
                && (float) n
                        <= colorSettingComponentRect.getX() + colorSettingComponentRect.getWidth()
                && (float) n2 >= colorSettingComponentRect.getY()
                && (float) n2
                        <= colorSettingComponentRect.getY() + colorSettingComponentRect.getHeight();
    }

    private final void updateAlpha(float f, ColorSettingComponentRect colorSettingComponentRect) {
        if (colorSettingComponentRect.getWidth() <= 0.0f) {
            return;
        }
        this.alphaValue =
                RangesKt.coerceIn(
                        (f - colorSettingComponentRect.getX())
                                / colorSettingComponentRect.getWidth(),
                        0.0f,
                        1.0f);
        this.applyCurrentHSB();
    }

    private final ColorSettingComponentRect previewRect() {
        float f = 16.0f;
        float f2 = 9.0f;
        float f3 = this.getX() + this.getWidth() - this.getPadding() - f;
        float f4 = this.calcMidY(this.getY(), this.rowHeight, f2);
        return new ColorSettingComponentRect(f3, f4, f, f2);
    }

    private final void stopDragging() {
        this.draggingPicker = false;
        this.draggingHue = false;
        this.draggingAlpha = false;
    }

    private final void applyCurrentHSB() {
        int n = Color.HSBtoRGB(this.hue, this.saturation, this.brightness);
        int n2 = n >> 16 & 0xFF;
        int n3 = n >> 8 & 0xFF;
        int n4 = n & 0xFF;
        int n5 = RangesKt.coerceIn(MathKt.roundToInt(this.alphaValue * 255.0f), 0, 255);
        Color color = new Color(n2, n3, n4, n5);
        ((ColorSetting) this.getSetting()).setColor(color);
        this.lastColor = color;
        this.initialized = true;
    }

    @Override
    public void onMouseClick(int var1, int var2, int var3) {
        super.onMouseClick(var1, var2, var3);
        if (var3 != 0) return;
        this.syncFromSetting();
        if (this.contains(this.previewRect(), var1, var2)) {
            this.open = !this.open;
            if (!this.open) this.stopDragging();
            return;
        }
        if (!this.open) return;
        ColorSettingComponentLayout layout = this.expandedLayout();
        if (this.contains(layout.getPicker(), var1, var2)) {
            this.draggingPicker = true;
            this.updatePicker(var1, var2, layout.getPicker());
        } else if (this.contains(layout.getHue(), var1, var2)) {
            this.draggingHue = true;
            this.updateHue(var1, layout.getHue());
        } else if (this.contains(layout.getAlpha(), var1, var2)) {
            this.draggingAlpha = true;
            this.updateAlpha(var1, layout.getAlpha());
        } else if (this.contains(layout.getCopyButton(), var1, var2)) {
            copiedColor = this.getSetting().getValue();
        } else if (this.contains(layout.getPasteButton(), var1, var2) && copiedColor != null) {
            this.applyColor(copiedColor);
        }
    }

    private final void drawHueBar(
            ColorSettingComponentRect colorSettingComponentRect, float f, float f2) {
        RainGlTexture rainGlTexture = TextureLoader.INSTANCE.get(HUE_TEXTURE_KEY);
        if (rainGlTexture != null) {
            TextureRectRenderer textureRectRenderer =
                    Renderers.INSTANCE
                            .getTEXTURE_RECT()
                            .priority(this.rectPipeline())
                            .texture(rainGlTexture);
            float f3 = colorSettingComponentRect.getX();
            float f4 = colorSettingComponentRect.getY();
            float f5 = colorSettingComponentRect.getWidth();
            float f6 = colorSettingComponentRect.getHeight();
            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color, "WHITE");
            TextureRectRenderer.draw$default(
                    textureRectRenderer,
                    f3,
                    f4,
                    f5,
                    f6,
                    color,
                    1.4f,
                    0.0f,
                    0.0f,
                    0.0f,
                    0.0f,
                    0.0f,
                    f,
                    1920,
                    null);
        }
        float f7 =
                RangesKt.coerceIn(
                        colorSettingComponentRect.getX()
                                + this.hue * colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getX() + colorSettingComponentRect.getWidth());
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        Color color2 = RenderColors.INSTANCE.setAlpha(color, 0.92f * f);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color2)
                .round(0.8f)
                .draw(
                        f7 - 1.0f,
                        colorSettingComponentRect.getY() - 1.0f,
                        2.0f,
                        colorSettingComponentRect.getHeight() + 2.0f);
    }

    private final void updatePicker(
            float f, float f2, ColorSettingComponentRect colorSettingComponentRect) {
        if (colorSettingComponentRect.getWidth() <= 0.0f
                || colorSettingComponentRect.getHeight() <= 0.0f) {
            return;
        }
        this.saturation =
                RangesKt.coerceIn(
                        (f - colorSettingComponentRect.getX())
                                / colorSettingComponentRect.getWidth(),
                        0.0f,
                        1.0f);
        this.brightness =
                RangesKt.coerceIn(
                        1.0f
                                - (f2 - colorSettingComponentRect.getY())
                                        / colorSettingComponentRect.getHeight(),
                        0.0f,
                        1.0f);
        this.applyCurrentHSB();
    }

    private final void syncFromSetting() {
        if (!this.initialized
                || !Intrinsics.areEqual(
                        ((ColorSetting) this.getSetting()).getValue(), this.lastColor)) {
            Color color = (Color) ((ColorSetting) this.getSetting()).getValue();
            float[] fArray =
                    Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
            this.hue = fArray[0];
            this.saturation = fArray[1];
            this.brightness = fArray[2];
            this.alphaValue = (float) color.getAlpha() / 255.0f;
            this.lastColor = color;
            this.initialized = true;
        }
    }

    private final Color withUiAlpha(Color color, float f) {
        float f2 = RangesKt.coerceIn(f, 0.0f, 1.0f);
        int n = RangesKt.coerceIn(MathKt.roundToInt((float) color.getAlpha() * f2), 0, 255);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void render(int n, int n2, float f) {
        super.render(n, n2, f);
        this.syncFromSetting();
        float f2 = this.openProgress();
        Color color = this.themedSurface(0.03f, 0.05f);
        Color color2 = this.themedBorder(0.05f, 0.08f);
        Color color3 = this.themedTitle(0.32f, 1.0f);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(color)
                .round(3.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color2)
                .draw(this.getX(), this.getY(), this.getWidth(), this.getComponentHeight());
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                ((ColorSetting) this.getSetting()).getName(),
                this.getX() + this.getPadding(),
                this.getY() + 3.3f,
                6.6f,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        ColorSettingComponentRect colorSettingComponentRect = this.previewRect();
        Color color4 =
                RenderColors.INSTANCE.setAlpha(
                        new Color(28, 28, 28), this.alphaByState(0.16f, 0.28f));
        Color color5 =
                RenderColors.INSTANCE.setAlpha(
                        new Color(85, 85, 85), this.alphaByState(0.16f, 0.28f));
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color4, color5, color4, color5)
                .round(2.0f)
                .draw(
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getY(),
                        colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getHeight());
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(
                        this.withUiAlpha(
                                (Color) ((ColorSetting) this.getSetting()).getValue(),
                                this.getAlpha()))
                .round(2.0f)
                .draw(
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getY(),
                        colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getHeight());
        if (f2 <= 0.001f) {
            return;
        }
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(ThemeColors.INSTANCE.surface(this.alphaByState(0.05f, 0.12f) * f2))
                .round(0.5f)
                .draw(
                        this.getX() + this.getPadding() + this.getWidth() / 2.0f * (1.0f - f2),
                        this.getY() + 13.5f,
                        (this.getWidth() - this.getPadding() * 2.0f) * f2,
                        1.5f);
        ColorSettingComponentLayout colorSettingComponentLayout = this.expandedLayout();
        if (this.draggingPicker) {
            this.updatePicker(n, n2, colorSettingComponentLayout.getPicker());
        }
        if (this.draggingHue) {
            this.updateHue(n, colorSettingComponentLayout.getHue());
        }
        if (this.draggingAlpha) {
            this.updateAlpha(n, colorSettingComponentLayout.getAlpha());
        }
        float f3 = RangesKt.coerceIn(this.getAlpha() * f2, 0.0f, 1.0f);
        float f4 = this.getY() + this.rowHeight;
        float f5 = this.expandedSectionHeight() * f2;
        if (f5 > 0.0f) {
            ScissorState.INSTANCE.start(this.getX(), f4, this.getWidth(), f5);
        }
        try {
            this.drawPicker(colorSettingComponentLayout.getPicker(), f3, f2);
            this.drawHueBar(colorSettingComponentLayout.getHue(), f3, f2);
            this.drawAlphaBar(colorSettingComponentLayout.getAlpha(), f3, f2);
            Easings easings = Easings.INSTANCE;
            float f6 =
                    this.copyHoverAnim.animate(
                            this.contains(colorSettingComponentLayout.getCopyButton(), n, n2)
                                    ? 1.0f
                                    : 0.0f,
                            170.0f,
                            new StandardDecelerateEasingAdapter(easings));
            Easings easings2 = Easings.INSTANCE;
            float f7 =
                    this.pasteHoverAnim.animate(
                            this.contains(colorSettingComponentLayout.getPasteButton(), n, n2)
                                    ? 1.0f
                                    : 0.0f,
                            170.0f,
                            new StandardDecelerateEasingAdapter(easings2));
            this.drawButton(colorSettingComponentLayout.getCopyButton(), "Копировать", f2, f6);
            this.drawButton(colorSettingComponentLayout.getPasteButton(), "Вставить", f2, f7);
        } finally {
            if (f5 > 0.0f) {
                ScissorState.INSTANCE.end();
            }
        }
    }

    private final void drawButton(
            ColorSettingComponentRect colorSettingComponentRect, String string, float f, float f2) {
        float f3 = 0.05f * RangesKt.coerceIn(f2, 0.0f, 1.0f);
        Color color = ThemeColors.INSTANCE.surface(this.alphaByState(0.04f + f3, 0.09f + f3) * f);
        Color color2 = ThemeColors.INSTANCE.title(this.alphaByState(0.06f + f3, 0.13f + f3) * f);
        Color color3 = ThemeColors.INSTANCE.title(this.alphaByState(0.24f + f3, 0.72f + f3) * f);
        float f4 = 5.6f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(color)
                .round(2.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color2)
                .draw(
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getY(),
                        colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getHeight());
        float f5 = MsdfFont.getWidth$default(this.getDefaultFont(), string, f4, 0.0f, 4, null);
        float f6 =
                colorSettingComponentRect.getX()
                        + (colorSettingComponentRect.getWidth() - f5) * 0.5f;
        float f7 =
                this.calcMidY(
                                colorSettingComponentRect.getY(),
                                colorSettingComponentRect.getHeight(),
                                this.getDefaultFont().getHeight(f4))
                        - 0.7f;
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                string,
                f6,
                f7,
                f4,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final void drawPicker(
            ColorSettingComponentRect colorSettingComponentRect, float f, float f2) {
        Color color = Color.getHSBColor(this.hue, 1.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(color, "getHSBColor(...)");
        Color color2 = this.withUiAlpha(color, f);
        Color color3 =
                new Color(255, 255, 255, RangesKt.coerceIn(MathKt.roundToInt(255.0f * f), 0, 255));
        Color color4 = new Color(0, 0, 0, RangesKt.coerceIn(MathKt.roundToInt(255.0f * f), 0, 255));
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color2, color3, color4, color4)
                .round(2.0f)
                .draw(
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getY(),
                        colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getHeight());
        float f3 =
                RangesKt.coerceIn(
                        colorSettingComponentRect.getX()
                                + this.saturation * colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getX() + colorSettingComponentRect.getWidth());
        float f4 =
                RangesKt.coerceIn(
                        colorSettingComponentRect.getY()
                                + (1.0f - this.brightness) * colorSettingComponentRect.getHeight(),
                        colorSettingComponentRect.getY(),
                        colorSettingComponentRect.getY() + colorSettingComponentRect.getHeight());
        Color color5 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color5, "WHITE");
        Color color6 = RenderColors.INSTANCE.setAlpha(color5, 0.96f * f);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color6)
                .round(1.5f)
                .draw(f3 - 2.5f, f4 - 2.5f, 5.0f, 5.0f);
    }

    private final float expandedSectionHeight() {
        return this.gap
                + this.pickerHeight
                + this.gap
                + this.hueHeight
                + this.gap
                + this.alphaHeight
                + this.gap
                + this.buttonHeight
                + this.gap;
    }

    private final void drawAlphaBar(
            ColorSettingComponentRect colorSettingComponentRect, float f, float f2) {
        Color color = RenderColors.INSTANCE.setAlpha(new Color(30, 30, 30), 0.32f * f);
        Color color2 = RenderColors.INSTANCE.setAlpha(new Color(100, 100, 100), 0.32f * f);
        Color color3 = (Color) ((ColorSetting) this.getSetting()).getValue();
        Color color4 = new Color(color3.getRed(), color3.getGreen(), color3.getBlue(), 0);
        Color color5 =
                this.withUiAlpha(
                        new Color(color3.getRed(), color3.getGreen(), color3.getBlue(), 255), f);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color, color2, color, color2)
                .round(1.4f)
                .draw(
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getY(),
                        colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getHeight());
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color5, color4, color5, color4)
                .round(1.4f)
                .draw(
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getY(),
                        colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getHeight());
        float f3 =
                RangesKt.coerceIn(
                        colorSettingComponentRect.getX()
                                + this.alphaValue * colorSettingComponentRect.getWidth(),
                        colorSettingComponentRect.getX(),
                        colorSettingComponentRect.getX() + colorSettingComponentRect.getWidth());
        Color color6 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color6, "WHITE");
        Color color7 = RenderColors.INSTANCE.setAlpha(color6, 0.92f * f);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color7)
                .round(0.8f)
                .draw(
                        f3 - 1.0f,
                        colorSettingComponentRect.getY() - 1.0f,
                        2.0f,
                        colorSettingComponentRect.getHeight() + 2.0f);
    }

    private final float openProgress() {
        Easings easings = Easings.INSTANCE;
        return this.openAnim.animate(
                this.open ? 1.0f : 0.0f, 240.0f, new StandardDecelerateEasingAdapter(easings));
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull ColorSetting colorSetting) {

        Intrinsics.checkNotNullParameter(colorSetting, "setting");

        return null;
    }

    private ColorSettingComponent(
            ConstructorPrelude1 constructorPrelude, @NotNull ColorSetting colorSetting) {
        super(colorSetting);
        this.rowHeight = 15.0f;
        this.gap = 2.0f;
        this.pickerHeight = 34.0f;
        this.hueHeight = 5.0f;
        this.alphaHeight = 5.0f;
        this.buttonHeight = 8.5f;
        this.openAnim = new AnimationUtil(0.0f, 1, null);
        this.copyHoverAnim = new AnimationUtil(0.0f, 1, null);
        this.pasteHoverAnim = new AnimationUtil(0.0f, 1, null);
        this.saturation = 1.0f;
        this.brightness = 1.0f;
        this.alphaValue = 1.0f;
        this.lastColor = (Color) colorSetting.getValue();
    }

    static {
        Companion = new ColorSettingComponentCompanion(null);
    }
}
