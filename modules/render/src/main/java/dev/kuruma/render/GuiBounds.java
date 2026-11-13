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

        float x00 = pose.m00() * left + pose.m10() * top + pose.m20();
        float y00 = pose.m01() * left + pose.m11() * top + pose.m21();
        float x10 = pose.m00() * right + pose.m10() * top + pose.m20();
        float y10 = pose.m01() * right + pose.m11() * top + pose.m21();
        float x01 = pose.m00() * left + pose.m10() * bottom + pose.m20();
        float y01 = pose.m01() * left + pose.m11() * bottom + pose.m21();
        float x11 = pose.m00() * right + pose.m10() * bottom + pose.m20();
        float y11 = pose.m01() * right + pose.m11() * bottom + pose.m21();

        float minX = Math.min(Math.min(x00, x10), Math.min(x01, x11));
        float maxX = Math.max(Math.max(x00, x10), Math.max(x01, x11));
        float minY = Math.min(Math.min(y00, y10), Math.min(y01, y11));
        float maxY = Math.max(Math.max(y00, y10), Math.max(y01, y11));

        return new ScreenRectangle(
            Mth.floor(minX),
            Mth.floor(minY),
            Mth.ceil(maxX - minX),
            Mth.ceil(maxY - minY)
        );
    }
}
