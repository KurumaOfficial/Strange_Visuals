package dev.kuruma.render;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.kuruma.api.client.PanelTheme;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.texture.DynamicTexture;

/**
 * Drawing in the style 4 style: its shaded panels, light controls and text.
 *
 * <p>Panels and controls are shaded from the formulas of the reference's shaders (see
 * {@code style4_rect.fsh}); the {@linkplain #theme(PanelTheme) theme} is set once per frame before
 * anything is drawn and reaches the shader through a small texture that holds its floats bit for
 * bit. Text is Unbounded Medium, placed as the reference places it: the top of the em box at
 * {@code y}, exact advances, a tracking of {@value #TRACKING} units after every glyph (which the
 * reference leaves out when it measures, see {@link #textWidth}), white text shaded towards the
 * foot of each glyph and a soft shadow below it. Render thread only.
 */
public final class Style4Look {

    /** Space added after each glyph, in units: the reference's text tracking. */
    public static final float TRACKING = -0.3f;
    /** How far a panel's shadow reaches past it: offset 2 + blur 1.2 + edge 0.3. */
    private static final float PANEL_MARGIN = 3.5f;
    /** How far a light control's shadow reaches: offset 5 + blur 6 + edge 1 + 2. */
    private static final float CONTROL_MARGIN = 14.0f;
    /** The text shadow: nine taps a cross of 0.15 em wide, 0.1 em low, a quarter dark in all. */
    private static final float SHADOW_SPREAD = 0.15f;
    private static final float SHADOW_DROP = 0.1f;
    private static final float SHADOW_ALPHA = 0.25f;
    /** The reference's edge smoothing of text, in screen pixels of distance. */
    private static final float TEXT_SMOOTHNESS = 0.4f;
    private static final int THEME_TEXELS = 128;
    /** How far a glass panel's quad reaches past it: the reference's |shadow offset| + shadow blur + 2. */
    private static final float GLASS_MARGIN = Math.abs(2.0f) + 2.0f + 2.0f;
    /** The veil's quad: the reference adds the shadow's reach only with a shadow, so none. */
    private static final float VEIL_MARGIN = 0.0f;
    /** The reference's glass: smoothness, corner smoothness, distortion, blur, shadow offset, strength, blur. */
    private static final float[] GLASS_VALUES = {2.0f, 2.0f, 0.5f, 5.5f, 2.0f, 0.7f, 2.0f};
    /** The first texel of the veil's glass values (see {@link #veil}). */
    private static final int VEIL_TEXEL = 64;
    /**
     * The veil's glass: fresnel power, brightness, smoothness, corner smoothness, distortion, blur and
     * the shadow's offset, strength and blur. The reference builds it from fresnel 50, distortion 1,
     * blur 10 and smoothness 1 and leaves the rest at zero, which zeroes the brightness (a black veil)
     * and divides by a corner smoothness of zero; those two take the shader's own defaults, 1 and 4,
     * and the shadow stays off as there.
     */
    private static final float[] VEIL_VALUES = {50.0f, 1.0f, 1.0f, 4.0f, 1.0f, 10.0f, 0.0f, 0.0f, 8.0f};

    private static PanelTheme theme = PanelTheme.STANDARD;
    private static DynamicTexture themeTexture;
    private static TextureSetup themeSetup;
    private static PanelTheme uploaded;
    /** A text pass's element per atlas page; reused, a pass never runs inside another. */
    private static final Style4TextElement[] RUNS = new Style4TextElement[2];

    private Style4Look() {
    }

    /** Sets the theme of what is drawn from now on; call once per frame before drawing. */
    public static void theme(PanelTheme panelTheme) {
        theme = panelTheme;
    }

    /** Whether style 4's font has every character of {@code text}. */
    public static boolean covers(CharSequence text) {
        SdfFont font = SdfFont.UNBOUNDED_MEDIUM;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            if (font.find(codePoint) < 0) {
                return false;
            }
        }
        return true;
    }

    /** The theme in effect. */
    public static PanelTheme theme() {
        return theme;
    }

    /**
     * A panel: the theme's gradient, border and shadow; {@code alpha} fades all of it. In the
     * LiquidGlass theme it is the reference's glass instead: the screen behind it refracted towards
     * its edges, blurred and lit by the theme's brightness, with a soft shadow below.
     */
    public static void panel(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha) {
        if (theme.liquidGlass()) {
            glass(graphics, x, y, width, height, radius, alpha);
            return;
        }
        rect(graphics, x, y, width, height, radius, alpha, 0, PANEL_MARGIN, 0);
    }

    /**
     * The reference's glass panel: its quad reaches the shadow's offset, blur and two more (6) past
     * the box, and its opacity reaches the shader as a float, as the reference passes it.
     */
    private static void glass(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha) {
        if (alpha <= 0.0f || width <= 0.0f || height <= 0.0f) {
            return;
        }
        themeSetup();
        Style4RectElement element = GuiFrame.STYLE4_RECTS.next();
        if (element.set(GuiPipelines.STYLE4_GLASS, GlassBackdrop.setup(themeTexture.getTextureView(), themeSampler()),
            graphics.pose(), GuiFrame.scissor(graphics), x, y, width, height, radius, 0, GLASS_MARGIN, alpha, 0)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * The glass veil the reference lays over a card while a key is bound: the screen behind refracted
     * hard at the edges (fresnel 50, distortion 1) and blurred by 10, at full brightness, without a
     * shadow, whatever the panel theme. Its quad reaches 2 past the box (no shadow).
     */
    public static void veil(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha) {
        if (alpha <= 0.0f || width <= 0.0f || height <= 0.0f) {
            return;
        }
        themeSetup();
        Style4RectElement element = GuiFrame.STYLE4_RECTS.next();
        if (element.set(GuiPipelines.STYLE4_GLASS, GlassBackdrop.setup(themeTexture.getTextureView(), themeSampler()),
            graphics.pose(), GuiFrame.scissor(graphics), x, y, width, height, radius, 1, VEIL_MARGIN, alpha, 0)) {
            GuiFrame.submit(graphics, element);
        }
    }

    private static com.mojang.blaze3d.textures.GpuSampler themeSampler() {
        return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
    }

    /** A light control (a switch's knob, a slider's fill): its own gradient with a white rim. */
    public static void control(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha) {
        rect(graphics, x, y, width, height, radius, alpha, 1, CONTROL_MARGIN, 0);
    }

    /**
     * The bracket that joins a sub-category to its parent: a 1.5 wide stroke down the left of the box,
     * round its bottom-left corner with {@code radius} and along its bottom.
     */
    public static void bracket(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha) {
        rect(graphics, x, y, width, height, radius, alpha, 2, 2.0f, 0);
    }

    /** A colour swatch: the colour (its alpha not shown) with a rim 0.15 lighter, corners of 4. */
    public static void swatch(GuiGraphics graphics, float x, float y, float width, float height, int argb,
        float alpha) {
        rect(graphics, x, y, width, height, 4.0f, alpha, 3, 2.3f, argb);
    }

    /**
     * A plain quad of {@code rgb} at {@code alpha} with hard edges, as the reference draws its
     * lines: it covers exactly the pixels whose centres lie inside it.
     */
    public static void flat(GuiGraphics graphics, float x, float y, float width, float height, int rgb, float alpha) {
        rect(graphics, x, y, width, height, 0.0f, alpha, 4, 0.0f, rgb | 0xFF000000);
    }

    /**
     * The reference's outline: a white border 0.3 thick softened over 1 around the box (inside and
     * out), {@code radius} round; the opacity counts twice, as there.
     */
    public static void outline(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha) {
        rect(graphics, x, y, width, height, radius, alpha, 5, 0.3f + 1.0f + 2.0f, 0);
    }

    private static void rect(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha, int kind, float margin, int color) {
        if (alpha <= 0.0f || width <= 0.0f || height <= 0.0f) {
            return;
        }
        Style4RectElement element = GuiFrame.STYLE4_RECTS.next();
        if (element.set(themeSetup(), graphics.pose(), GuiFrame.scissor(graphics), x, y, width, height, radius,
            kind, margin, alpha, color)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * The scene behind the box blurred as the reference's menu backdrop: its disc of samples
     * {@code radius} screen pixels wide. A radius of half a pixel or less draws nothing, as there.
     */
    public static void blur(GuiGraphics graphics, float x, float y, float width, float height, float radius) {
        if (radius <= 0.5f || width <= 0.0f || height <= 0.0f) {
            return;
        }
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.FROSTED, Backdrop.request(), graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height, 0, 0, 0, 0, 0, radius, 1.0f, -1, -1, -1, -1)) {
            element.mode(ShapeFormat.MODE_PLAIN_BLUR);
            GuiFrame.submit(graphics, element);
        }
    }

    /** Width of {@code text} at {@code size} as the reference measures it: advances only. */
    public static float textWidth(float size, CharSequence text) {
        text = Fonts.filtered(text);
        SdfFont font = SdfFont.UNBOUNDED_MEDIUM;
        float width = 0;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            int at = font.find(codePoint);
            if (at >= 0) {
                width += font.advance(at) * size;
            }
        }
        return width;
    }

    /** Width of {@code text} as drawn: the advances and the tracking. */
    public static float drawnWidth(float size, CharSequence text) {
        text = Fonts.filtered(text);
        SdfFont font = SdfFont.UNBOUNDED_MEDIUM;
        float width = 0;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            int at = font.find(codePoint);
            if (at >= 0) {
                width += font.advance(at) * size + TRACKING;
            }
        }
        return width;
    }

    /**
     * {@code text} with the top of its em box at {@code y}, in {@code color} (ARGB); white is
     * shaded as the reference shades it. {@code alpha} fades it, shadow included.
     */
    public static void text(GuiGraphics graphics, float size, CharSequence text, float x, float y, int color,
        float alpha) {
        text = Fonts.filtered(text);
        if (text.isEmpty() || alpha <= 0.0f || color >>> 24 == 0) {
            return;
        }
        boolean shaded = (color & 0xFFFFFF) == 0xFFFFFF;
        if (theme.textShadow()) {
            // The reference's shadow: nine copies a cross of 0.15 em wide, 0.1 em lower, a quarter
            // dark between them, their edges smoothed 0.3 wider.
            float tap = SHADOW_SPREAD * size * 0.5f;
            float shadowAlpha = SHADOW_ALPHA * alpha / 9;
            float smoothness = TEXT_SMOOTHNESS + SHADOW_SPREAD * 2.0f;
            for (int i = 0; i < 9; i++) {
                int row = i / 3 - 1;
                int column = i % 3 - 1;
                float dx = column * SHADOW_SPREAD * size * 0.5f;
                float dy = row * SHADOW_SPREAD * size * 0.5f;
                run(graphics, size, text, x + 0.0f * size + dx, y + SHADOW_DROP * size + dy, 0xFF000000, false,
                    shadowAlpha, smoothness);
            }
        }
        run(graphics, size, text, x, y, color, shaded, alpha, TEXT_SMOOTHNESS);
    }

    /** The style 4 face on another layout, without dependence on the active style 4 panel theme. */
    static void designText(GuiGraphics graphics, float size, CharSequence text, float x, float y, int color) {
        text = Fonts.filtered(text);
        if (!text.isEmpty() && color >>> 24 != 0) {
            run(graphics, size, text, x, y, color, (color & 0xFFFFFF) == 0xFFFFFF, 1, TEXT_SMOOTHNESS);
        }
    }

    /**
     * One pass of the text, placed as the reference places it: each glyph's box starts at the pen
     * (the reference does not move it by the box's left edge), its top at the baseline less the
     * box's top, the pen moving by the advance and the tracking.
     */
    private static void run(GuiGraphics graphics, float size, CharSequence text, float x, float y, int color,
        boolean shaded, float alpha, float smoothness) {
        SdfFont font = SdfFont.UNBOUNDED_MEDIUM;
        Style4TextElement[] runs = RUNS;
        runs[0] = null;
        runs[1] = null;
        float baseline = y + font.ascender * size;
        float pen = x;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            int at = font.find(codePoint);
            if (at < 0) {
                continue;
            }
            if (font.inked(at)) {
                int page = font.pageIndex(at);
                Style4TextElement element = runs[page];
                if (element == null) {
                    TextureSetup setup = font.page(at).setup();
                    if (setup == null) {
                        pen += font.advance(at) * size + 0.0f + TRACKING;
                        continue;
                    }
                    element = GuiFrame.STYLE4_TEXTS.next();
                    element.begin(graphics.pose(), GuiFrame.scissor(graphics), setup, color, shaded, alpha, smoothness);
                    runs[page] = element;
                }
                float top = baseline - font.value(at, 3) * size;
                float width = (font.value(at, 2) - font.value(at, 0)) * size;
                float height = (font.value(at, 3) - font.value(at, 1)) * size;
                element.add(pen, top, pen + width, top + height,
                    font.value(at, 4), font.value(at, 5), font.value(at, 6), font.value(at, 7));
            }
            pen += font.advance(at) * size + 0.0f + TRACKING;
        }
        for (int page = 0; page < runs.length; page++) {
            Style4TextElement element = runs[page];
            runs[page] = null;
            if (element != null && element.finish()) {
                GuiFrame.submit(graphics, element);
            }
        }
    }

    /** The theme texture, uploaded again whenever the theme changed. */
    private static TextureSetup themeSetup() {
        RenderSystem.assertOnRenderThread();
        if (themeTexture == null) {
            themeTexture = new DynamicTexture(() -> "kuruma style4 theme", THEME_TEXELS, 1, false);
            themeSetup = TextureSetup.singleTexture(themeTexture.getTextureView(),
                RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
        }
        if (uploaded != theme) {
            NativeImage pixels = themeTexture.getPixels();
            float[] colors = theme.colors();
            int texel = 0;
            for (float component : colors) {
                pixels.setPixel(texel++, 0, bitsAsArgb(component));
            }
            pixels.setPixel(texel++, 0, bitsAsArgb(theme.centerX()));
            pixels.setPixel(texel++, 0, bitsAsArgb(theme.centerY()));
            pixels.setPixel(texel++, 0, bitsAsArgb(theme.scaleX()));
            pixels.setPixel(texel++, 0, bitsAsArgb(theme.scaleY()));
            pixels.setPixel(texel++, 0, bitsAsArgb(theme.radius()));
            pixels.setPixel(texel++, 0, bitsAsArgb(theme.noise()));
            pixels.setPixel(texel++, 0, bitsAsArgb(theme.fresnel()));
            pixels.setPixel(texel++, 0, bitsAsArgb(theme.brightness()));
            // The glass's fixed values, which the reference passes as uniforms (see style4_glass.fsh).
            for (float value : GLASS_VALUES) {
                pixels.setPixel(texel++, 0, bitsAsArgb(value));
            }
            texel = VEIL_TEXEL;
            for (float value : VEIL_VALUES) {
                pixels.setPixel(texel++, 0, bitsAsArgb(value));
            }
            themeTexture.upload();
            uploaded = theme;
        }
        return themeSetup;
    }

    /** A float's bits as an ARGB pixel whose red byte holds the lowest eight bits. */
    static int bitsAsArgb(float value) {
        int bits = Float.floatToRawIntBits(value);
        return bits >>> 24 << 24 | (bits & 0xFF) << 16 | (bits >>> 8 & 0xFF) << 8 | bits >>> 16 & 0xFF;
    }
}
