package dev.kuruma.render;

import net.minecraft.client.gui.GuiGraphics;

/**
 * A selection wheel drawn per pixel: a ring cut into equal sectors with an angular gap between
 * them and a disc cursor, each edge anti-aliased over one screen pixel.
 *
 * <p>Sector {@code i} of {@code count} spans the angles from {@code -π/2 + i·2π/count} clockwise
 * (y down), so the first one starts at the top. A pixel is in a sector when it lies between the
 * radii and further than {@code gap} radians of arc from the sector's sides, which keeps the gap's
 * angular width the same at every radius.
 */
public final class Wheel {

    private Wheel() {
    }

    /** Sector {@code index} of a ring of {@code count}; one sector alone is the whole ring, without a gap. */
    public static void sector(GuiGraphics graphics, float centerX, float centerY, float innerRadius, float outerRadius,
                              int index, int count, float gap, int color) {
        if (outerRadius <= 0 || color >>> 24 == 0 || count <= 0) {
            return;
        }
        float per = (float) (2 * Math.PI / count);
        float direction = (float) (-Math.PI / 2) + (index + 0.5f) * per;
        int kind = count == 1 ? WheelElement.RING : WheelElement.SECTOR;
        submit(graphics, centerX, centerY, innerRadius, outerRadius, kind, direction, per * 0.5f - gap, color);
    }

    /** A filled disc. */
    public static void disc(GuiGraphics graphics, float centerX, float centerY, float radius, int color) {
        if (radius <= 0 || color >>> 24 == 0) {
            return;
        }
        submit(graphics, centerX, centerY, 0, radius, WheelElement.DISC, 0, 0, color);
    }

    private static void submit(GuiGraphics graphics, float centerX, float centerY, float inner, float outer, int kind,
                               float direction, float halfOpen, int color) {
        WheelElement element = GuiFrame.WHEEL.next();
        if (element.set(graphics.pose(), GuiFrame.scissor(graphics), centerX, centerY, inner, outer, kind, direction,
            halfOpen, color)) {
            GuiFrame.submit(graphics, element);
        }
    }
}
