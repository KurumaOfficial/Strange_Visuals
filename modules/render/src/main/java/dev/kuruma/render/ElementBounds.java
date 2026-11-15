package dev.kuruma.render;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2fc;

/**
 * The screen rectangle an element covers, as vanilla's GUI layering needs it.
 *
 * <p>The rectangle is the axis-aligned hull of the transformed quad, clipped by the scissor. A
 * {@link ScreenRectangle} is immutable, so the previous frame's one is returned whenever the
 * element has not moved: a static GUI allocates no rectangles at all.
 */
final class ElementBounds {

    private ElementBounds() {
    }

    /**
     * @param previous the rectangle this element reported last time, or {@code null}
     * @return the covered rectangle, or {@code null} when the scissor hides the element entirely
     */
    static ScreenRectangle of(
        Matrix3x2fc pose, float left, float top, float right, float bottom,
        ScreenRectangle scissor, ScreenRectangle previous
    ) {
        float x0 = pose.m00() * left + pose.m10() * top + pose.m20();
        float y0 = pose.m01() * left + pose.m11() * top + pose.m21();
        float x1 = pose.m00() * right + pose.m10() * top + pose.m20();
        float y1 = pose.m01() * right + pose.m11() * top + pose.m21();
        float x2 = pose.m00() * right + pose.m10() * bottom + pose.m20();
        float y2 = pose.m01() * right + pose.m11() * bottom + pose.m21();
        float x3 = pose.m00() * left + pose.m10() * bottom + pose.m20();
        float y3 = pose.m01() * left + pose.m11() * bottom + pose.m21();
        int minX = (int) Math.floor(Math.min(Math.min(x0, x1), Math.min(x2, x3)));
        int minY = (int) Math.floor(Math.min(Math.min(y0, y1), Math.min(y2, y3)));
        int maxX = (int) Math.ceil(Math.max(Math.max(x0, x1), Math.max(x2, x3)));
        int maxY = (int) Math.ceil(Math.max(Math.max(y0, y1), Math.max(y2, y3)));
        if (scissor != null) {
            minX = Math.max(minX, scissor.left());
            minY = Math.max(minY, scissor.top());
            maxX = Math.min(maxX, scissor.right());
            maxY = Math.min(maxY, scissor.bottom());
            if (maxX <= minX || maxY <= minY) {
                return null;
            }
        }
        if (previous != null && previous.left() == minX && previous.top() == minY
            && previous.right() == maxX && previous.bottom() == maxY) {
            return previous;
        }
        return new ScreenRectangle(minX, minY, maxX - minX, maxY - minY);
    }
}
