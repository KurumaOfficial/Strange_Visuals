package dev.kuruma.themes.gui;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

/**
 * Drawing-only view of the color window.
 *
 * <p>Keeping geometry out of {@link ColorPickerWindow} makes the input state easy to test and
 * keeps both classes below the project size limit. All methods are client-thread confined.</p>
 */
final class ColorPickerPainter {
    private static final Identifier HUE_TEXTURE = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/hue.png"
    );
    private static final Identifier ALPHA_TEXTURE = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/alpha.png"
    );
    private static final int HUE_TEXTURE_WIDTH = 276;
    private static final int HUE_TEXTURE_HEIGHT = 8;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int SELECTION_COLOR = 0xFF5585E8;
    private static final float OUTLINE_ALPHA = 0.8f;

    private ColorPickerPainter() {
    }

    static void paint(GuiGraphics graphics, ColorPickerWindow window, ThemePalette palette) {
        int x = window.x();
        int y = window.y();
        HsvColor color = window.hsv();

        GuiPaint.outlinedRoundedRect(
            graphics,
            x,
            y,
            ColorPickerGeometry.WIDTH,
            window.height(),
            6,
            1.0f,
            palette.mainGuiColor(),
            palette.outlineColor()
        );

        drawSaturationBrightness(graphics, x, y, color);
        drawStrips(graphics, x, y, color);
        drawCursors(graphics, x, y, color);
        drawHexRow(graphics, window, palette);
        drawSwatches(graphics, window);
    }

    private static void drawSaturationBrightness(
        GuiGraphics graphics,
        int x,
        int y,
        HsvColor color
    ) {
        int hue = HsvColor.hueColor(color.hue());
        float squareX = x + ColorPickerGeometry.SV_X;
        float squareY = y + ColorPickerGeometry.SV_Y;

        // White -> hue horizontally, then black with linear alpha vertically. Each layer is a true
        // linear gradient, so the composition is the same bilinear HSV square as Soup's shader
        // instead of the slightly darker two-triangle interpolation of a single quad.
        KurumaRender.gradientRoundedRect(
            graphics,
            squareX,
            squareY,
            ColorPickerGeometry.SV_WIDTH,
            ColorPickerGeometry.SV_HEIGHT,
            2,
            1.0f,
            0xFFFFFFFF,
            hue,
            0xFFFFFFFF,
            hue
        );
        KurumaRender.gradientRoundedRect(
            graphics,
            squareX,
            squareY,
            ColorPickerGeometry.SV_WIDTH,
            ColorPickerGeometry.SV_HEIGHT,
            2,
            1.0f,
            0x00000000,
            0x00000000,
            0xFF000000,
            0xFF000000
        );
    }

    private static void drawStrips(GuiGraphics graphics, int x, int y, HsvColor color) {
        GuiPaint.icon(
            graphics,
            HUE_TEXTURE,
            x + 6,
            y + 74,
            (int) ColorPickerGeometry.STRIP_WIDTH,
            3,
            HUE_TEXTURE_WIDTH,
            HUE_TEXTURE_HEIGHT,
            WHITE
        );

        graphics.pose().pushMatrix();
        graphics.pose().translate(0.0f, 0.5f);
        GuiPaint.icon(
            graphics,
            ALPHA_TEXTURE,
            x + 6,
            y + 83,
            (int) ColorPickerGeometry.STRIP_WIDTH,
            (int) ColorPickerGeometry.STRIP_HEIGHT,
            HUE_TEXTURE_WIDTH,
            HUE_TEXTURE_HEIGHT,
            WHITE
        );
        graphics.pose().popMatrix();

        int opaque = HsvColor.pack(color.hue(), color.saturation(), color.brightness(), 1.0f);
        KurumaRender.gradientRoundedRect(
            graphics,
            x + 6,
            y + ColorPickerGeometry.ALPHA_Y,
            ColorPickerGeometry.STRIP_WIDTH,
            ColorPickerGeometry.STRIP_HEIGHT,
            2,
            0.5f,
            0x08000000,
            opaque,
            0x80000000,
            opaque
        );
    }

    private static void drawCursors(GuiGraphics graphics, int x, int y, HsvColor color) {
        float svX = ColorPickerGeometry.clamp(
            x + ColorPickerGeometry.SV_X + ColorPickerGeometry.SV_WIDTH * color.saturation(),
            x + ColorPickerGeometry.SV_X,
            x + ColorPickerGeometry.SV_X + ColorPickerGeometry.SV_WIDTH - ColorPickerGeometry.SV_CURSOR_SIZE
        );
        float svY = ColorPickerGeometry.clamp(
            y + ColorPickerGeometry.SV_Y
                + ColorPickerGeometry.SV_HEIGHT * (1.0f - color.brightness()),
            y + ColorPickerGeometry.SV_Y,
            y + ColorPickerGeometry.SV_Y + ColorPickerGeometry.SV_HEIGHT - ColorPickerGeometry.SV_CURSOR_SIZE
        );
        int opaque = HsvColor.pack(color.hue(), color.saturation(), color.brightness(), 1.0f);
        drawRing(graphics, svX, svY, ColorPickerGeometry.SV_CURSOR_SIZE, opaque);

        float hueX = ColorPickerGeometry.clamp(
            x + ColorPickerGeometry.SV_X + ColorPickerGeometry.STRIP_WIDTH * color.hue(),
            x + ColorPickerGeometry.SV_X,
            x + ColorPickerGeometry.SV_X + ColorPickerGeometry.STRIP_WIDTH - ColorPickerGeometry.HUE_CURSOR_SIZE
        );
        drawRing(graphics, hueX, y + ColorPickerGeometry.HUE_Y, ColorPickerGeometry.HUE_CURSOR_SIZE, HsvColor.hueColor(color.hue()));

        float alphaX = ColorPickerGeometry.clamp(
            x + ColorPickerGeometry.SV_X + ColorPickerGeometry.STRIP_WIDTH * color.alpha(),
            x + ColorPickerGeometry.SV_X,
            x + ColorPickerGeometry.SV_X + ColorPickerGeometry.STRIP_WIDTH - ColorPickerGeometry.HUE_CURSOR_SIZE
        );
        drawRing(graphics, alphaX, y + ColorPickerGeometry.ALPHA_Y, ColorPickerGeometry.HUE_CURSOR_SIZE, opaque);
    }

    private static void drawRing(GuiGraphics graphics, float x, float y, float size, int innerColor) {
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            size,
            size,
            Math.round(size / 2.0f),
            1.0f,
            WHITE,
            WHITE,
            WHITE,
            WHITE
        );
        float inner = size - 2.0f;
        KurumaRender.gradientRoundedRect(
            graphics,
            x + 1.0f,
            y + 1.0f,
            inner,
            inner,
            Math.max(1, Math.round(inner / 2.0f)),
            0.5f,
            innerColor,
            innerColor,
            innerColor,
            innerColor
        );
    }

    private static void drawHexRow(GuiGraphics graphics, ColorPickerWindow window, ThemePalette palette) {
        int x = window.x();
        int y = window.y();
        int outline = GuiPaint.withAlpha(palette.outlineColor(), OUTLINE_ALPHA);

        GuiPaint.outlinedRoundedRect(
            graphics,
            x + ColorPickerGeometry.HEX_LABEL_X,
            y + ColorPickerGeometry.HEX_Y,
            ColorPickerGeometry.HEX_LABEL_WIDTH,
            ColorPickerGeometry.HEX_BOX_HEIGHT,
            2,
            1.0f,
            palette.rectColor(),
            outline
        );
        GuiPaint.outlinedRoundedRect(
            graphics,
            x + ColorPickerGeometry.HEX_FIELD_X,
            y + ColorPickerGeometry.HEX_Y,
            ColorPickerGeometry.HEX_FIELD_WIDTH,
            ColorPickerGeometry.HEX_BOX_HEIGHT,
            2,
            1.0f,
            palette.rectColor(),
            outline
        );
        GuiPaint.outlinedRoundedRect(
            graphics,
            x + ColorPickerGeometry.ALPHA_BOX_X,
            y + ColorPickerGeometry.HEX_Y,
            ColorPickerGeometry.ALPHA_BOX_WIDTH,
            ColorPickerGeometry.HEX_BOX_HEIGHT,
            2,
            1.0f,
            palette.rectColor(),
            outline
        );

        GuiPaint.text(
            graphics,
            window.hexLabel(),
            x + 10,
            y + 96,
            WHITE,
            ColorPickerGeometry.FONT_SIZE
        );
        if (window.hexHasSelection()) {
            float startX = x + 45 + window.hexSelectionStartWidth();
            float endX = x + 45 + window.hexSelectionEndWidth();
            if (endX > startX) {
                KurumaRender.gradientRoundedRect(
                    graphics,
                    startX,
                    y + 94,
                    endX - startX,
                    8.0f,
                    1,
                    0.5f,
                    SELECTION_COLOR,
                    SELECTION_COLOR,
                    SELECTION_COLOR,
                    SELECTION_COLOR
                );
            }
        }
        GuiPaint.text(
            graphics,
            window.hexDisplay(),
            x + 45,
            y + 95,
            window.isHexFocused() ? WHITE : palette.descriptionColor(),
            ColorPickerGeometry.FONT_SIZE
        );
        if (window.isHexFocused() && !window.hexHasSelection()
            && System.currentTimeMillis() % 1000L < 500L) {
            KurumaRender.gradientRoundedRect(
                graphics,
                x + 45 + window.hexCursorWidth(),
                y + 94,
                0.5f,
                7.0f,
                0,
                0.5f,
                WHITE,
                WHITE,
                WHITE,
                WHITE
            );
        }
        GuiPaint.centeredText(
            graphics,
            window.alphaLabel(),
            x + 133,
            y + 96,
            WHITE,
            ColorPickerGeometry.FONT_SIZE
        );
    }

    private static void drawSwatches(GuiGraphics graphics, ColorPickerWindow window) {
        int x = window.x();
        int y = window.y();
        GuiPaint.text(
            graphics,
            window.swatchesLabel(),
            x + 6,
            y + ColorPickerGeometry.SWATCH_LABEL_Y,
            WHITE,
            ColorPickerGeometry.SWATCH_FONT_SIZE
        );

        int[] presets = ColorPresets.DEFAULT;
        for (int i = 0; i < presets.length; i++) {
            int swatchX = x + 6 + (i % ColorPickerGeometry.SWATCH_COLUMNS) * ColorPickerGeometry.SWATCH_STEP;
            int swatchY = y + ColorPickerGeometry.SWATCHES_Y
                + (i / ColorPickerGeometry.SWATCH_COLUMNS) * ColorPickerGeometry.SWATCH_ROW_STEP;
            KurumaRender.roundedRect(
                graphics,
                swatchX,
                swatchY,
                ColorPickerGeometry.SWATCH_SIZE,
                ColorPickerGeometry.SWATCH_SIZE,
                2,
                0.5f,
                presets[i]
            );
        }
    }
}
