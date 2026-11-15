package dev.kuruma.render;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2fc;

/**
 * Computes GUI render-state bounds once at construction.
 *
 * <p>{@link ScreenRectangle#transformMaxBounds(Matrix3x2fc)} allocates a temporary rectangle and
 * four JOML vectors on every call. The GUI render tree calls {@code bounds()} repeatedly while it
 * inserts each element, and the HUD submits hundreds of elements per frame. This helper keeps the
 * exact vanilla semantics - snap the source edges to whole pixels, transform the four corners,
 * then floor/ceil the transformed maximum bounds - without the temporary objects.</p>
 */
public final class GuiBounds {
    private static boolean cachingEnabled = true;

    private GuiBounds() {
    }

    /**
     * Enables or disables the per-state bounds cache for A/B profiling.
     *
     * <p>When disabled, {@code bounds()} recomputes the vanilla rectangle on every call, exactly
     * like the pre-cache implementation. Client-thread confined.</p>
     *
     * @param enabled {@code true} to return the cached rectangle
     */
    public static void setCachingEnabled(boolean enabled) {
        cachingEnabled = enabled;
    }

    /**
     * Returns whether the per-state bounds cache is active.
     *
     * @return {@code true} when cached bounds are used
     */
    public static boolean cachingEnabled() {
        return cachingEnabled;
    }

    /**
     * Resolves a render state's bounds through the cache or recomputes them for A/B profiling.
     *
     * @param cached precomputed bounds
     * @param pose   GUI pose
     * @param x0     left edge
     * @param y0     top edge
     * @param x1     right edge
     * @param y1     bottom edge
     * @return cached or recomputed bounds
     */
    public static ScreenRectangle resolve(
        ScreenRectangle cached,
        Matrix3x2fc pose,
        float x0,
        float y0,
        float x1,
        float y1
    ) {
        return cachingEnabled ? cached : compute(pose, x0, y0, x1, y1);
    }

    /**
     * Returns the transformed screen bounds of a GUI rectangle.
     *
     * @param pose GUI pose
     * @param x0   left edge in GUI pixels
     * @param y0   top edge in GUI pixels
     * @param x1   right edge in GUI pixels
     * @param y1   bottom edge in GUI pixels
     * @return transformed bounds
     */
    public static ScreenRectangle compute(Matrix3x2fc pose, float x0, float y0, float x1, float y1) {
        int left = Mth.floor(x0);
        int top = Mth.floor(y0);
        int right = Mth.ceil(x1);
        int bottom = Mth.ceil(y1);

        float m00 = pose.m00();
        float m01 = pose.m01();
        float m10 = pose.m10();
        float m11 = pose.m11();
        float m20 = pose.m20();
        float m21 = pose.m21();

        if (m01 == 0.0f && m10 == 0.0f) {
            if (m00 == 1.0f && m11 == 1.0f) {
                int screenLeft = Mth.floor(left + m20);
                int screenTop = Mth.floor(top + m21);
                return new ScreenRectangle(
                    screenLeft,
                    screenTop,
                    right - left,
                    bottom - top
                );
            }
            float xA = m00 * left + m20;
            float xB = m00 * right + m20;
            float yA = m11 * top + m21;
            float yB = m11 * bottom + m21;
            float minX = Math.min(xA, xB);
            float maxX = Math.max(xA, xB);
            float minY = Math.min(yA, yB);
            float maxY = Math.max(yA, yB);
            int screenLeft = Mth.floor(minX);
            int screenTop = Mth.floor(minY);
            return new ScreenRectangle(
                screenLeft,
                screenTop,
                Mth.ceil(maxX - minX),
                Mth.ceil(maxY - minY)
            );
        }

        return general(left, top, right, bottom, m00, m01, m10, m11, m20, m21);
    }

    /**
     * Writes the transformed screen bounds into a caller-owned array.
     *
     * <p>The output is {@code left, top, right, bottom} in screen pixels. The fast paths cover
     * translation-only and axis-aligned poses, which are the HUD norm; rotated poses use the same
     * four-corner transform as {@link #compute(Matrix3x2fc, float, float, float, float)}.</p>
     *
     * @param pose GUI pose
     * @param x0   left edge in GUI pixels
     * @param y0   top edge in GUI pixels
     * @param x1   right edge in GUI pixels
     * @param y1   bottom edge in GUI pixels
     * @param out  four-element destination array
     */
    public static void computeInto(
        Matrix3x2fc pose,
        float x0,
        float y0,
        float x1,
        float y1,
        int[] out
    ) {
        int left = Mth.floor(x0);
        int top = Mth.floor(y0);
        int right = Mth.ceil(x1);
        int bottom = Mth.ceil(y1);

        float m00 = pose.m00();
        float m01 = pose.m01();
        float m10 = pose.m10();
        float m11 = pose.m11();
        float m20 = pose.m20();
        float m21 = pose.m21();

        int screenLeft;
        int screenTop;
        int screenRight;
        int screenBottom;
        if (m01 == 0.0f && m10 == 0.0f) {
            if (m00 == 1.0f && m11 == 1.0f) {
                screenLeft = Mth.floor(left + m20);
                screenTop = Mth.floor(top + m21);
                screenRight = screenLeft + (right - left);
                screenBottom = screenTop + (bottom - top);
            } else {
                float xA = m00 * left + m20;
                float xB = m00 * right + m20;
                float yA = m11 * top + m21;
                float yB = m11 * bottom + m21;
                float minX = Math.min(xA, xB);
                float maxX = Math.max(xA, xB);
                float minY = Math.min(yA, yB);
                float maxY = Math.max(yA, yB);
                screenLeft = Mth.floor(minX);
                screenTop = Mth.floor(minY);
                screenRight = screenLeft + Mth.ceil(maxX - minX);
                screenBottom = screenTop + Mth.ceil(maxY - minY);
            }
        } else {
            float x00 = m00 * left + m10 * top + m20;
            float y00 = m01 * left + m11 * top + m21;
            float x10 = m00 * right + m10 * top + m20;
            float y10 = m01 * right + m11 * top + m21;
            float x01 = m00 * left + m10 * bottom + m20;
            float y01 = m01 * left + m11 * bottom + m21;
            float x11 = m00 * right + m10 * bottom + m20;
            float y11 = m01 * right + m11 * bottom + m21;

            float minX = Math.min(Math.min(x00, x10), Math.min(x01, x11));
            float maxX = Math.max(Math.max(x00, x10), Math.max(x01, x11));
            float minY = Math.min(Math.min(y00, y10), Math.min(y01, y11));
            float maxY = Math.max(Math.max(y00, y10), Math.max(y01, y11));
            screenLeft = Mth.floor(minX);
            screenTop = Mth.floor(minY);
            screenRight = screenLeft + Mth.ceil(maxX - minX);
            screenBottom = screenTop + Mth.ceil(maxY - minY);
        }
        out[0] = screenLeft;
        out[1] = screenTop;
        out[2] = screenRight;
        out[3] = screenBottom;
    }

    private static ScreenRectangle general(
        int left,
        int top,
        int right,
        int bottom,
        float m00,
        float m01,
        float m10,
        float m11,
        float m20,
        float m21
    ) {
        float x00 = m00 * left + m10 * top + m20;
        float y00 = m01 * left + m11 * top + m21;
        float x10 = m00 * right + m10 * top + m20;
        float y10 = m01 * right + m11 * top + m21;
        float x01 = m00 * left + m10 * bottom + m20;
        float y01 = m01 * left + m11 * bottom + m21;
        float x11 = m00 * right + m10 * bottom + m20;
        float y11 = m01 * right + m11 * bottom + m21;

        float minX = Math.min(Math.min(x00, x10), Math.min(x01, x11));
        float maxX = Math.max(Math.max(x00, x10), Math.max(x01, x11));
        float minY = Math.min(Math.min(y00, y10), Math.min(y01, y11));
        float maxY = Math.max(Math.max(y00, y10), Math.max(y01, y11));

        int screenLeft = Mth.floor(minX);
        int screenTop = Mth.floor(minY);
        return new ScreenRectangle(
            screenLeft,
            screenTop,
            Mth.ceil(maxX - minX),
            Mth.ceil(maxY - minY)
        );
    }
}
