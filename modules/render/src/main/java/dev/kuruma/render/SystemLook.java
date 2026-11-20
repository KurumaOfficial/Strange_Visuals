package dev.kuruma.render;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.kuruma.api.client.PanelTheme;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.joml.Matrix3x2fc;

/**
 * Drawing in the System style: its shaded panels, light controls and text.
 *
 * <p>Panels and controls are shaded from the formulas of the reference's shaders (see
 * {@code system_rect.fsh}); the {@linkplain #theme(PanelTheme) theme} is set once per frame before
 * anything is drawn and reaches the shader through a small texture that holds its floats bit for
 * bit. Text is Unbounded Medium, placed as the reference places it: the top of the em box at
 * {@code y}, exact advances, a tracking of {@value #TRACKING} units after every glyph (which the
 * reference leaves out when it measures, see {@link #textWidth}), white text shaded towards the
 * foot of each glyph and a soft shadow below it. Render thread only.
 */
public final class SystemLook {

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
    /** Half the reference atlas's distance range, per em: its glyph boxes reach this far past the ink. */
    private static final float BOX_PADDING = 6.0f / 64.0f;
    /** The reference atlas's pixels per em; its glyph boxes are whole pixels of it. */
    private static final float BOX_PIXELS = 64.0f;
    private static final int THEME_TEXELS = 64;

    private static PanelTheme theme = PanelTheme.STANDARD;
    private static DynamicTexture themeTexture;
    private static TextureSetup themeSetup;
    private static PanelTheme uploaded;

    private SystemLook() {
    }

    /** Sets the theme of what is drawn from now on; call once per frame before drawing. */
    public static void theme(PanelTheme panelTheme) {
        theme = panelTheme;
    }

    /** The theme in effect. */
    public static PanelTheme theme() {
        return theme;
    }

    /** A panel: the theme's gradient, border and shadow; {@code alpha} fades all of it. */
    public static void panel(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha) {
        rect(graphics, x, y, width, height, radius, alpha, 0, PANEL_MARGIN, 0);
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

    private static void rect(GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float alpha, int kind, float margin, int color) {
        if (alpha <= 0.0f || width <= 0.0f || height <= 0.0f) {
            return;
        }
        SystemRectElement element = GuiFrame.SYSTEM_RECTS.next();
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
        FontFace face = Fonts.face(FontFamily.UNBOUNDED_MEDIUM);
        float width = 0;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            width += face.advance(CharacterSet.slot(codePoint), size);
        }
        return width;
    }

    /** Width of {@code text} as drawn: the advances and the tracking. */
    public static float drawnWidth(float size, CharSequence text) {
        return textWidth(size, text) + TRACKING * Fonts.filtered(text).codePoints().count();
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
            float tap = size * SHADOW_SPREAD * 0.5f;
            float shadowAlpha = alpha * SHADOW_ALPHA / 9.0f;
            for (int i = 0; i < 9; i++) {
                int row = i / 3 - 1;
                int column = i % 3 - 1;
                run(graphics, size, text, x + column * tap, y + size * SHADOW_DROP + row * tap, 0xFF000000, false,
                    shadowAlpha);
            }
        }
        run(graphics, size, text, x, y, color, shaded, alpha);
    }

    private static void run(GuiGraphics graphics, float size, CharSequence text, float x, float y, int color,
        boolean shaded, float alpha) {
        Matrix3x2fc pose = graphics.pose();
        float poseScale = (float) Math.hypot(pose.m00(), pose.m01());
        double guiScale = Minecraft.getInstance().getWindow().getGuiScale();
        GlyphAtlas atlas = Fonts.atlasPixels(FontFamily.UNBOUNDED_MEDIUM, (int) Math.round(size * guiScale * poseScale));
        FontFace face = Fonts.face(FontFamily.UNBOUNDED_MEDIUM);
        float[] glyphs = atlas.glyphs();
        float pixels = atlas.pixelSize();
        float toUnits = size / pixels;
        // The baseline on the pixel grid, so raster glyphs stay sharp.
        float pixelPerUnit = (float) (guiScale * poseScale);
        float originY = pose.m21() * (float) guiScale;
        float baseline = y + face.ascent(size);
        baseline = (Math.round(baseline * pixelPerUnit + originY) - originY) / pixelPerUnit;
        ScreenRectangle scissor = GuiFrame.scissor(graphics);
        SystemTextElement element = GuiFrame.SYSTEM_TEXTS.next();
        element.begin(pose, scissor, atlas.texture(), color, shaded, alpha);
        float pen = x;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            int slot = CharacterSet.slot(codePoint);
            int offset = GlyphAtlas.offset(slot);
            float x0 = glyphs[offset];
            float x1 = glyphs[offset + 2];
            if (x1 > x0) {
                float y0 = glyphs[offset + 1];
                float y1 = glyphs[offset + 3];
                // The glyph's box in the reference atlas, per em with y up: the ink grown by half
                // the distance range, then widened evenly to whole atlas pixels.
                float inkLeft = face.inkEm(slot, 0);
                float inkBottom = face.inkEm(slot, 1);
                float boxWidth = (face.inkEm(slot, 2) - inkLeft + 2 * BOX_PADDING) * BOX_PIXELS;
                float boxHeight = (face.inkEm(slot, 3) - inkBottom + 2 * BOX_PADDING) * BOX_PIXELS;
                float wholeWidth = (float) Math.ceil(boxWidth - 1e-4f);
                float wholeHeight = (float) Math.ceil(boxHeight - 1e-4f);
                float left = inkLeft - BOX_PADDING - (wholeWidth - boxWidth) / (2 * BOX_PIXELS);
                float bottom = inkBottom - BOX_PADDING - (wholeHeight - boxHeight) / (2 * BOX_PIXELS);
                float width = wholeWidth / BOX_PIXELS;
                float height = wholeHeight / BOX_PIXELS;
                float top = bottom + height;
                float placeX0 = (x0 / pixels - left) / width;
                float placeX1 = (x1 / pixels - left) / width;
                float placeY0 = (top + y0 / pixels) / height;
                float placeY1 = (top + y1 / pixels) / height;
                element.add(
                    pen + x0 * toUnits, baseline + y0 * toUnits, pen + x1 * toUnits, baseline + y1 * toUnits,
                    glyphs[offset + 4], glyphs[offset + 5], glyphs[offset + 6], glyphs[offset + 7],
                    placeX0, placeY0, placeX1, placeY1);
            }
            pen += face.advance(slot, size) + TRACKING;
        }
        if (element.finish()) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** The theme texture, uploaded again whenever the theme changed. */
    private static TextureSetup themeSetup() {
        RenderSystem.assertOnRenderThread();
        if (themeTexture == null) {
            themeTexture = new DynamicTexture(() -> "kuruma system theme", THEME_TEXELS, 1, false);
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
            pixels.setPixel(texel, 0, bitsAsArgb(theme.noise()));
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
