package dev.kuruma.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;

/**
 * Everything a GUI or HUD style draws: boxes, rings, shadows, text and sprites.
 *
 * <p>Coordinates and sizes are GUI units, transformed by the current pose of {@code graphics} and
 * clipped by its scissor exactly like vanilla's own drawing; elements interleave with vanilla's in
 * submission order. Colours are ARGB.
 *
 * <p>Every call submits one element borrowed from the frame's pool and allocates nothing in steady
 * state. Consecutive shapes - and consecutive text and sprites sharing a texture - reach the GPU
 * as one draw call, because vanilla batches elements with equal pipeline and texture.
 *
 * <p>Corners are always named explicitly: top-left, top-right, bottom-right, bottom-left. Style 1's
 * {@code round} vector is (top-right, bottom-right, top-left, bottom-left) and its gradient vector
 * (bottom-left, top-left, bottom-right, top-right); styles that reproduce style 1 map them when calling.
 */
public final class Draw {

    /** Colour of the box that replaces a texture that failed to load. */
    static final int MISSING = 0xFFFF00FF;

    private Draw() {
    }

    /** A filled rectangle. */
    public static void rect(GuiGraphics graphics, float x, float y, float width, float height, int color) {
        shape(graphics, x, y, width, height, 0, 0, 0, 0, 0, 0, color, color, color, color);
    }

    /** A filled box with one radius for every corner. */
    public static void roundRect(
        GuiGraphics graphics, float x, float y, float width, float height, float radius, int color
    ) {
        shape(graphics, x, y, width, height, radius, radius, radius, radius, 0, 0, color, color, color, color);
    }

    /** A filled box with a radius per corner. */
    public static void roundRect(
        GuiGraphics graphics, float x, float y, float width, float height,
        float topLeft, float topRight, float bottomRight, float bottomLeft, int color
    ) {
        shape(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, 0, 0,
            color, color, color, color);
    }

    /** A filled box whose colour blends between the four corner colours. */
    public static void gradientRect(
        GuiGraphics graphics, float x, float y, float width, float height, float radius,
        int topLeft, int topRight, int bottomRight, int bottomLeft
    ) {
        shape(graphics, x, y, width, height, radius, radius, radius, radius, 0, 0,
            topLeft, topRight, bottomRight, bottomLeft);
    }

    /** The outline of a box: a ring of {@code thickness} lying inside its edge. */
    public static void outline(
        GuiGraphics graphics, float x, float y, float width, float height, float radius, float thickness, int color
    ) {
        if (thickness <= 0) {
            return;
        }
        shape(graphics, x, y, width, height, radius, radius, radius, radius, 0, thickness,
            color, color, color, color);
    }

    /** A box whose edge fades out over {@code softness} GUI units: shadows and glows. */
    public static void shadow(
        GuiGraphics graphics, float x, float y, float width, float height, float radius, float softness, int color
    ) {
        shape(graphics, x, y, width, height, radius, radius, radius, radius, softness, 0,
            color, color, color, color);
    }

    /**
     * The general box every other shape call reduces to.
     *
     * @param softness how far the edge fades outwards, in GUI units, at most 8
     * @param stroke ring width in GUI units; {@code 0} fills the box
     */
    public static void shape(
        GuiGraphics graphics, float x, float y, float width, float height,
        float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft,
        float softness, float stroke,
        int topLeft, int topRight, int bottomRight, int bottomLeft
    ) {
        if (width <= 0 || height <= 0 || (topLeft | topRight | bottomRight | bottomLeft) >>> 24 == 0) {
            return;
        }
        // One extra unit leaves room for the anti-aliased pixel at any GUI scale.
        float margin = Math.min(Math.max(softness, 0), ShapeFormat.MAX_SOFTNESS) + 1.0f;
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.SHAPE, TextureSetup.noTexture(), graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height,
            radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft,
            softness, stroke, margin, topLeft, topRight, bottomRight, bottomLeft)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * A filled box with a border band centred on its edge, as the reference's panels draw it:
     * the band is {@code thickness} screen pixels wide on each side of the edge, fades inwards over
     * its last two pixels and outwards over {@code softness} pixels, and the fill gives way to it.
     */
    public static void bordered(
        GuiGraphics graphics, float x, float y, float width, float height,
        float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft,
        float thickness, float softness,
        int topLeft, int topRight, int bottomRight, int bottomLeft, int border
    ) {
        if (width <= 0 || height <= 0) {
            return;
        }
        float pixel = 1.0f / guiScale();
        float soft = Math.min(Math.max(softness, 0), ShapeFormat.MAX_SOFTNESS);
        float margin = (Math.max(soft, thickness) + 1.0f) * pixel + 1.0f;
        ScreenRectangle scissor = GuiFrame.scissor(graphics);
        if ((topLeft | topRight | bottomRight | bottomLeft) >>> 24 != 0) {
            ShapeElement fill = GuiFrame.SHAPES.next();
            if (fill.set(GuiPipelines.SHAPE, TextureSetup.noTexture(), graphics.pose(), scissor,
                x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft,
                soft, thickness, margin, ShapeFormat.PROFILE_BORDER_FILL, topLeft, topRight, bottomRight, bottomLeft)) {
                GuiFrame.submit(graphics, fill);
            }
        }
        if (border >>> 24 != 0 && thickness > 0) {
            ShapeElement ring = GuiFrame.SHAPES.next();
            if (ring.set(GuiPipelines.SHAPE, TextureSetup.noTexture(), graphics.pose(), scissor,
                x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft,
                soft, thickness, margin, ShapeFormat.PROFILE_BORDER, border, border, border, border)) {
                GuiFrame.submit(graphics, ring);
            }
        }
    }

    /** A bordered box with one radius and one fill colour. */
    public static void bordered(
        GuiGraphics graphics, float x, float y, float width, float height, float radius,
        float thickness, float softness, int fill, int border
    ) {
        bordered(graphics, x, y, width, height, radius, radius, radius, radius, thickness, softness,
            fill, fill, fill, fill, border);
    }

    private static float guiScale() {
        return (float) net.minecraft.client.Minecraft.getInstance().getWindow().getGuiScale();
    }

    /**
     * A box showing the blurred scene behind it, tinted with {@code tint}: style 1's panel background.
     * The tint's alpha sets how much of the scene shows through.
     */
    public static void frosted(
        GuiGraphics graphics, float x, float y, float width, float height,
        float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int tint
    ) {
        if (width <= 0 || height <= 0) {
            return;
        }
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.FROSTED, Backdrop.request(), graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height, radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft,
            0, 0, 1.0f, tint, tint, tint, tint)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** A frosted box with one radius for every corner. */
    public static void frosted(
        GuiGraphics graphics, float x, float y, float width, float height, float radius, int tint
    ) {
        frosted(graphics, x, y, width, height, radius, radius, radius, radius, tint);
    }

    /** {@code text} with the top of its line at {@code y}. */
    public static void text(
        GuiGraphics graphics, FontFamily family, float size, CharSequence text, float x, float y, int color
    ) {
        text = Fonts.filtered(text);
        if (text.isEmpty() || color >>> 24 == 0) {
            return;
        }
        GlyphAtlas atlas = Fonts.atlas(family, size);
        FontFace face = Fonts.face(family);
        float[] glyphs = atlas.glyphs();
        float toGui = size / atlas.pixelSize();
        float baseline = snapToPixel(graphics.pose(), y + face.ascent(size));
        TexturedElement element = GuiFrame.TEXTURED.next();
        ScreenRectangle scissor = GuiFrame.scissor(graphics);
        element.begin(graphics.pose(), scissor, atlas.texture(), color);
        float pen = x;
        int previous = -1;
        for (int index = 0, length = text.length(); index < length; ) {
            int codePoint = Character.codePointAt(text, index);
            index += Character.charCount(codePoint);
            pen += face.kerning(previous, codePoint, size);
            previous = codePoint;
            int slot = CharacterSet.slot(codePoint);
            int offset = GlyphAtlas.offset(slot);
            float x0 = glyphs[offset];
            float x1 = glyphs[offset + 2];
            if (x1 > x0) {
                element.add(
                    pen + x0 * toGui, baseline + glyphs[offset + 1] * toGui,
                    pen + x1 * toGui, baseline + glyphs[offset + 3] * toGui,
                    glyphs[offset + 4], glyphs[offset + 5], glyphs[offset + 6], glyphs[offset + 7]);
            }
            pen += face.advance(slot, size);
        }
        if (element.finish()) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * Styled text, such as a team-coloured name: every run takes its style's colour, or
     * {@code color} where it has none, with {@code color}'s alpha. Formatting other than colour is
     * ignored.
     *
     * @return the width drawn
     */
    public static float text(
        GuiGraphics graphics, FontFamily family, float size, net.minecraft.util.FormattedCharSequence text,
        float x, float y, int color
    ) {
        StringBuilder run = new StringBuilder();
        int[] runColor = {color};
        float[] pen = {x};
        text.accept((index, style, codePoint) -> {
            int glyphColor = style.getColor() == null ? color
                : color & 0xFF000000 | style.getColor().getValue() & 0xFFFFFF;
            if (glyphColor != runColor[0] && !run.isEmpty()) {
                text(graphics, family, size, run, pen[0], y, runColor[0]);
                pen[0] += Fonts.width(family, size, run);
                run.setLength(0);
            }
            runColor[0] = glyphColor;
            run.appendCodePoint(codePoint);
            return true;
        });
        if (!run.isEmpty()) {
            text(graphics, family, size, run, pen[0], y, runColor[0]);
            pen[0] += Fonts.width(family, size, run);
        }
        return pen[0] - x;
    }

    /** {@code text} horizontally centred on {@code centerX}. */
    public static void centeredText(
        GuiGraphics graphics, FontFamily family, float size, CharSequence text, float centerX, float y, int color
    ) {
        text(graphics, family, size, text, centerX - Fonts.width(family, size, text) * 0.5f, y, color);
    }

    /** A whole texture stretched over the box, tinted with {@code color}. */
    public static void sprite(
        GuiGraphics graphics, GuiTexture texture, float x, float y, float width, float height, int color
    ) {
        sprite(graphics, texture, x, y, width, height, 0, 0, 1, 1, color);
    }

    /** Part of a texture, given in normalised coordinates, stretched over the box. */
    public static void sprite(
        GuiGraphics graphics, GuiTexture texture, float x, float y, float width, float height,
        float u0, float v0, float u1, float v1, int color
    ) {
        if (width <= 0 || height <= 0 || color >>> 24 == 0) {
            return;
        }
        TextureSetup setup = texture.setup();
        if (setup == null) {
            rect(graphics, x, y, width, height, MISSING);
            return;
        }
        TexturedElement element = GuiFrame.TEXTURED.next();
        element.begin(graphics.pose(), GuiFrame.scissor(graphics), setup, color);
        element.add(x, y, x + width, y + height, u0, v0, u1, v1);
        if (element.finish()) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** The current picture of an animated texture stretched over the box, tinted with {@code color}. */
    public static void sprite(
        GuiGraphics graphics, FrameTexture texture, float x, float y, float width, float height, int color
    ) {
        TextureSetup setup = texture.setup();
        if (width <= 0 || height <= 0 || color >>> 24 == 0 || setup == null) {
            return;
        }
        TexturedElement element = GuiFrame.TEXTURED.next();
        element.begin(graphics.pose(), GuiFrame.scissor(graphics), setup, color);
        element.add(x, y, x + width, y + height, 0, 0, 1, 1);
        if (element.finish()) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * A whole texture stretched over a box with rounded corners, tinted with {@code color}; the
     * corners are cut with the shapes' anti-aliased edge ({@link GuiPipelines#ROUND_SPRITE}).
     */
    public static void roundSprite(
        GuiGraphics graphics, GuiTexture texture, float x, float y, float width, float height, float radius, int color
    ) {
        if (width <= 0 || height <= 0 || color >>> 24 == 0) {
            return;
        }
        TextureSetup setup = texture.setup();
        if (setup == null) {
            roundRect(graphics, x, y, width, height, radius, MISSING);
            return;
        }
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.ROUND_SPRITE, setup, graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height, radius, radius, radius, radius, 0, 0, 1.0f, color, color, color, color)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * A texture registered with the game, such as a track's cover (ADR-0466), stretched over a box with rounded
     * corners and tinted with {@code color}: {@link #roundSprite} for an {@link net.minecraft.resources.Identifier}.
     */
    public static void roundPicture(
        GuiGraphics graphics, net.minecraft.resources.Identifier picture, float x, float y, float width, float height,
        float radius, int color
    ) {
        if (picture == null || width <= 0 || height <= 0 || color >>> 24 == 0) {
            return;
        }
        var texture = Minecraft.getInstance().getTextureManager().getTexture(picture);
        TextureSetup setup = TextureSetup.singleTexture(texture.getTextureView(),
            com.mojang.blaze3d.systems.RenderSystem.getSamplerCache().getClampToEdge(com.mojang.blaze3d.textures.FilterMode.LINEAR));
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.ROUND_SPRITE, setup, graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height, radius, radius, radius, radius, 0, 0, 1.0f, color, color, color, color)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** A whole texture over the box with {@code pipeline}, which takes position, texture and colour. */
    static void textureQuad(GuiGraphics graphics, com.mojang.blaze3d.pipeline.RenderPipeline pipeline, TextureSetup setup,
                            float x, float y, float width, float height, int color) {
        if (width <= 0 || height <= 0 || color >>> 24 == 0) {
            return;
        }
        TexturedElement element = GuiFrame.TEXTURED.next();
        element.begin(pipeline, graphics.pose(), GuiFrame.scissor(graphics), setup, color);
        element.add(x, y, x + width, y + height, 0, 0, 1, 1);
        if (element.finish()) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** A rectangle inverting the colours behind it, as vanilla's crosshair. */
    public static void invertedRect(GuiGraphics graphics, float x, float y, float width, float height) {
        if (width <= 0 || height <= 0) {
            return;
        }
        int white = 0xFFFFFFFF;
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.SHAPE_INVERT, TextureSetup.noTexture(), graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height, 0, 0, 0, 0, 0, 0, 1.0f, white, white, white, white)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** Draws a coloured sprite with its centre at {@code x, y}, rotated by {@code radians}. */
    public static void rotatedGradientSprite(GuiGraphics graphics, GuiTexture texture, float x, float y, float size,
                                    float radians, int top, int bottom) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().rotate(radians);
        float half = size / 2;
        gradientSprite(graphics, texture, -half, -half, size, size, top, bottom, false);
        graphics.pose().popMatrix();
    }

    /**
     * Puts a compass label outside the arrow ring horizontally and inside the viewport.
     * Near the vertical axis, the label is centred under the arrow.
     */
    public static float compassLabelLeft(float x, float middleX, float width) {
        float left = Math.abs(x - middleX) < 5.0f ? x - width / 2.0f : x < middleX ? x - width - 8 : x + 8;
        return Math.clamp(left, 2, Math.max(2, middleX * 2 - width - 2));
    }

    /** A straight line {@code width} GUI units thick with round ends. */
    public static void line(GuiGraphics graphics, float x1, float y1, float x2, float y2, float width, int color) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = (float) Math.sqrt(dx * dx + dy * dy);
        if (length <= 0 || width <= 0 || color >>> 24 == 0) {
            return;
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(x1, y1);
        graphics.pose().rotate((float) Math.atan2(dy, dx));
        float half = width * 0.5f;
        shape(graphics, -half, -half, length + width, width, half, half, half, half, 0, 0, color, color, color, color);
        graphics.pose().popMatrix();
    }

    /**
     * A texture centred on ({@code centerX}, {@code centerY}), {@code size} wide, turned by
     * {@code degrees} and added onto what is behind it: brighter where it overlaps, as glowing
     * particles look.
     */
    public static void glowSprite(
        GuiGraphics graphics, GuiTexture texture, float centerX, float centerY, float size, float degrees, int color
    ) {
        if (size <= 0 || color >>> 24 == 0) {
            return;
        }
        TextureSetup setup = texture.setup();
        if (setup == null) {
            return;
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(centerX, centerY);
        graphics.pose().rotate((float) Math.toRadians(degrees));
        TexturedElement element = GuiFrame.TEXTURED.next();
        element.begin(GuiPipelines.GLOW_SPRITE, graphics.pose(), GuiFrame.scissor(graphics), setup, color);
        float half = size * 0.5f;
        element.add(-half, -half, half, half, 0, 0, 1, 1);
        if (element.finish()) {
            GuiFrame.submit(graphics, element);
        }
        graphics.pose().popMatrix();
    }

    /**
     * A whole texture stretched over the box and screened onto what is behind it
     * ({@link GuiPipelines#SCREEN_SPRITE}); the colour's alpha only decides whether it draws.
     */
    public static void screenSprite(
        GuiGraphics graphics, GuiTexture texture, float x, float y, float width, float height, int color
    ) {
        if (width <= 0 || height <= 0 || color >>> 24 == 0) {
            return;
        }
        TextureSetup setup = texture.setup();
        if (setup == null) {
            return;
        }
        TexturedElement element = GuiFrame.TEXTURED.next();
        element.begin(GuiPipelines.SCREEN_SPRITE, graphics.pose(), GuiFrame.scissor(graphics), setup, color);
        element.add(x, y, x + width, y + height, 0, 0, 1, 1);
        if (element.finish()) {
            GuiFrame.submit(graphics, element);
        }
    }

    // --- style 2 edges -----------------------------------------------------------------

    /**
     * A box as the style 2 style fills one: everything is measured from the box shrunk by
     * one GUI unit, and the last {@code smoothness} units before that edge fade out (that style
     * uses 1). The radius is not limited to the box.
     */
    public static void insetRect(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                 float smoothness, int color) {
        style2(graphics, x, y, width, height, radius, smoothness, 0, 0, ShapeFormat.MODE_INSET_FILL, color);
    }

    /**
     * A box outline as the style 2 style draws one: a line {@code thickness} wide on the
     * box shrunk by one GUI unit, fading one unit to either side.
     */
    public static void insetBorder(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                   float thickness, int color) {
        style2(graphics, x, y, width, height, radius, 0, thickness, 0, ShapeFormat.MODE_INSET_BORDER, color);
    }

    /**
     * A shadow as the style 2 style draws one: only outside the box shrunk by one GUI unit,
     * fading out over {@code blur} units.
     */
    public static void outerShadow(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                   float blur, int color) {
        style2(graphics, x, y, width, height, radius, 1, blur, blur, ShapeFormat.MODE_OUTER_SHADOW, color);
    }

    /**
     * A glow as the style 6 style draws its shadows and lights: the box filled, then fading to
     * nothing over {@code blur} units outside it (smoothstep), corner colours blended as a
     * gradient.
     */
    public static void glow(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                            float blur, int topLeft, int topRight, int bottomRight, int bottomLeft) {
        if (width <= 0 || height <= 0 || (topLeft | topRight | bottomRight | bottomLeft) >>> 24 == 0) {
            return;
        }
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.SHAPE, TextureSetup.noTexture(), graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height, radius, radius, radius, radius, 0, blur, blur + 1.0f,
            topLeft, topRight, bottomRight, bottomLeft)) {
            element.mode(ShapeFormat.MODE_GLOW);
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * The style 6 style's soft light of radius {@code radius} round a point: a dot half a unit
     * wide whose glow fades over twice the radius, as that style draws its circle lights.
     */
    public static void glowDot(GuiGraphics graphics, float centerX, float centerY, float radius, int color) {
        glow(graphics, centerX - 0.5f, centerY - 0.5f, 1, 1, 0.5f, radius * 2, color, color, color, color);
    }

    /**
     * A round light of radius {@code radius} round a point, blended over what is behind it: full
     * colour at the centre, falling off as f²(0.6 + 0.4 f) to nothing at the radius.
     */
    public static void radialGlow(GuiGraphics graphics, float centerX, float centerY, float radius, int color) {
        if (radius <= 0 || color >>> 24 == 0) {
            return;
        }
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.SHAPE, TextureSetup.noTexture(), graphics.pose(), GuiFrame.scissor(graphics),
            centerX - radius, centerY - radius, radius * 2, radius * 2, 0, 0, 0, 0, 0, 0, 0, color, color, color, color)) {
            element.mode(ShapeFormat.MODE_RADIAL);
            GuiFrame.submit(graphics, element);
        }
    }

    /** The scene behind the box, blurred and untinted, with the frosted panels' blur. */
    public static void blurred(GuiGraphics graphics, float x, float y, float width, float height, float radius) {
        blurred(graphics, x, y, width, height, radius, 1.0f);
    }

    /** {@link #blurred(GuiGraphics, float, float, float, float, float)} shown at {@code opacity}. */
    public static void blurred(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                               float opacity) {
        blurred(graphics, x, y, width, height, radius, opacity, 0xFFFFFF);
    }

    /**
     * The scene behind the box blurred, multiplied by {@code tint} ({@code 0xRRGGBB}; white leaves it
     * untinted) and shown at {@code opacity}: tinted glass.
     */
    public static void blurred(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                               float opacity, int tint) {
        int alpha = Math.round(Math.max(0, Math.min(1, opacity)) * 255);
        if (width <= 0 || height <= 0 || alpha == 0) {
            return;
        }
        int white = alpha << 24 | tint & 0xFFFFFF;
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.FROSTED, Backdrop.request(), graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height, radius, radius, radius, radius, 0, 0, 1.0f, white, white, white, white)) {
            element.mode(ShapeFormat.MODE_PLAIN_BLUR);
            GuiFrame.submit(graphics, element);
        }
    }

    private static void style2(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                float softness, float stroke, float margin, int mode, int color) {
        if (width <= 0 || height <= 0 || color >>> 24 == 0) {
            return;
        }
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(GuiPipelines.SHAPE, TextureSetup.noTexture(), graphics.pose(), GuiFrame.scissor(graphics),
            x, y, width, height, radius, radius, radius, radius, softness, stroke, margin, color, color, color, color)) {
            element.mode(mode);
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * Text placed by its baseline, as the style 2 style places it: {@code y} is where the
     * letters stand.
     */
    public static void baselineText(GuiGraphics graphics, FontFamily family, float size, CharSequence text,
                                    float x, float y, int color) {
        text(graphics, family, size, text, x, y - Fonts.ascent(family, size), color);
    }

    /**
     * The front of the head from the skin {@code skin} (a 64x64 player skin) in a rounded box,
     * tinted with {@code tint}: the hat layer over the face, pixels kept sharp.
     */
    public static void face(
        GuiGraphics graphics, net.minecraft.resources.Identifier skin, float x, float y, float size, float radius, int tint
    ) {
        face(graphics, skin, x, y, size, radius, tint, true);
    }

    /**
     * {@link #face}, with the hat layer only when {@code hat}. Without it this is style 4's face:
     * the reference's own texture shader on the bare face, its edge smoothed over the outer unit.
     */
    public static void face(
        GuiGraphics graphics, net.minecraft.resources.Identifier skin, float x, float y, float size, float radius, int tint,
        boolean hat
    ) {
        if (size <= 0 || tint >>> 24 == 0) {
            return;
        }
        var texture = Minecraft.getInstance().getTextureManager().getTexture(skin);
        TextureSetup setup = TextureSetup.singleTexture(texture.getTextureView(),
            com.mojang.blaze3d.systems.RenderSystem.getSamplerCache().getClampToEdge(com.mojang.blaze3d.textures.FilterMode.NEAREST));
        ShapeElement element = GuiFrame.SHAPES.next();
        if (element.set(hat ? GuiPipelines.FACE : GuiPipelines.STYLE4_FACE, setup, graphics.pose(),
            GuiFrame.scissor(graphics), x, y, size, size, radius, radius, radius, radius, 0, 0, hat ? 1.0f : 0.0f,
            tint, tint, tint, tint)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * A whole texture stretched over the box, its colour going from {@code top} to {@code bottom};
     * when {@code glow}, added onto what is behind it instead of blended over it.
     */
    public static void gradientSprite(
        GuiGraphics graphics, GuiTexture texture, float x, float y, float width, float height, int top, int bottom,
        boolean glow
    ) {
        if (width <= 0 || height <= 0 || (top | bottom) >>> 24 == 0) {
            return;
        }
        TextureSetup setup = texture.setup();
        if (setup == null) {
            return;
        }
        TexturedElement element = GuiFrame.TEXTURED.next();
        element.begin(glow ? GuiPipelines.GLOW_SPRITE : net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED,
            graphics.pose(), GuiFrame.scissor(graphics), setup, top);
        element.bottomColor(bottom);
        element.add(x, y, x + width, y + height, 0, 0, 1, 1);
        if (element.finish()) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * {@code value}, a height in the pose's units, moved to the nearest whole screen pixel once the
     * pose has placed it: a pose that scales the GUI, as style 6's unit does, keeps text on the
     * pixel grid of the screen rather than of its own units.
     */
    private static float snapToPixel(org.joml.Matrix3x2fc pose, float value) {
        double scale = Minecraft.getInstance().getWindow().getGuiScale();
        float yScale = pose.m11();
        if (yScale == 0 || pose.m01() != 0) {
            return (float) (Math.round(value * scale) / scale);
        }
        double screen = (value * yScale + pose.m21()) * scale;
        return (float) ((Math.round(screen) / scale - pose.m21()) / yScale);
    }

    /**
     * A progress arc: a band from {@code inner} to {@code outer} round the centre, filled from the left
     * edge down through the bottom for {@code progress} of a turn, its colour going from {@code from} to
     * {@code to} and back over the turn (the style 1 reference's).
     */
    public static void progressArc(GuiGraphics graphics, float cx, float cy, float inner, float outer, float progress, int from, int to) {
        int segments = 64;
        int filled = Math.round(segments * Math.clamp(progress, 0, 1));
        float radius = (inner + outer) / 2;
        float thickness = outer - inner;
        for (int i = 0; i < filled; i++) {
            double a0 = Math.PI + 2 * Math.PI * i / segments;
            double a1 = Math.PI + 2 * Math.PI * (i + 1) / segments;
            float degrees = (float) (360.0 * (i + 0.5) / segments);
            float swing = degrees >= 180 ? (360 - degrees) * 2 : degrees * 2;
            line(graphics, cx + (float) Math.cos(a0) * radius, cy - (float) Math.sin(a0) * radius,
                cx + (float) Math.cos(a1) * radius, cy - (float) Math.sin(a1) * radius, thickness, Argb.mixFloor(from, to, swing / 360));
        }
    }
}
