package dev.kuruma.render.menu;

import com.mojang.blaze3d.platform.NativeImage;
import dev.kuruma.render.GuiTexture;
import java.io.IOException;
import java.io.InputStream;

/**
 * One piece of style 6's mouse: a white fill that the menu tints, an outline sprite drawn over it,
 * and the shape of the fill, so that a click lands on the button and not on the empty corner of its
 * picture (ADR-0254).
 *
 * <p>The pieces are cut from a single drawing at {@link #SCALE} pixels to the screen unit and keep
 * the pixel size of the files, so a piece is as large as its picture says.
 */
final class MouseSprites {

    /** Picture pixels to a screen unit, from the sizes the first mouse drawing had at half a pixel. */
    static final float SCALE = 4.16f;
    /** Alpha above which a pixel belongs to the button. */
    private static final int SOLID = 30;
    private static final String ROOT = "/assets/kuruma/textures/style6/mouse/";

    final GuiTexture fill;
    final GuiTexture outline;
    final int pixelsWide;
    final int pixelsHigh;
    private final String name;
    private boolean[] shape;
    private boolean read;

    MouseSprites(String name, int pixelsWide, int pixelsHigh) {
        this.name = name;
        this.fill = GuiTexture.classpath(ROOT + name + ".png").mipmapped();
        this.outline = GuiTexture.classpath(ROOT + name + "_outline.png").mipmapped();
        this.pixelsWide = pixelsWide;
        this.pixelsHigh = pixelsHigh;
    }

    float width() {
        return pixelsWide / SCALE;
    }

    float height() {
        return pixelsHigh / SCALE;
    }

    /** Whether the point {@code (u, v)}, each from 0 to 1 over the picture, is on the button. */
    boolean solid(float u, float v) {
        if (!read) {
            read = true;
            shape = readShape();
        }
        if (shape == null) {
            return true;
        }
        int x = (int) (u * pixelsWide);
        int y = (int) (v * pixelsHigh);
        return x >= 0 && y >= 0 && x < pixelsWide && y < pixelsHigh && shape[y * pixelsWide + x];
    }

    private boolean[] readShape() {
        try (InputStream in = MouseSprites.class.getResourceAsStream(ROOT + name + ".png")) {
            if (in == null) {
                return null;
            }
            try (NativeImage image = NativeImage.read(NativeImage.Format.RGBA, in)) {
                if (image.getWidth() != pixelsWide || image.getHeight() != pixelsHigh) {
                    return null;
                }
                boolean[] result = new boolean[pixelsWide * pixelsHigh];
                for (int y = 0; y < pixelsHigh; y++) {
                    for (int x = 0; x < pixelsWide; x++) {
                        result[y * pixelsWide + x] = (image.getPixel(x, y) >>> 24) > SOLID;
                    }
                }
                return result;
            }
        } catch (IOException e) {
            return null;
        }
    }
}
