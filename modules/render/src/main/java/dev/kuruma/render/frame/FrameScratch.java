package dev.kuruma.render.frame;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.TextureFormat;

/**
 * Scratch colour textures shared by the frame's passes (ADR-0359). A pass {@linkplain #take takes} one for the
 * length of its own work and {@linkplain #give gives it back}; what it held is undefined when it is taken, and
 * another pass may overwrite it once it is given back. Two features that need a texture of the same size and format
 * (the volumetric weather and the volumetric fire, both at half resolution) therefore use the one texture. Nothing is
 * made until a pass takes one; a size nobody has taken for about three seconds is freed, and so is everything when
 * the world is left. Render thread only.
 */
public final class FrameScratch {

    /** About three seconds at sixty frames a second. */
    private static final long MAX_IDLE_FRAMES = 180;

    private static final IdlePool<Surface> POOL = new IdlePool<>(
        (width, height, format) -> Surface.create(RenderSystem.getDevice(), "kuruma frame scratch " + width + "x" + height,
            width, height, (TextureFormat) format),
        Surface::close, MAX_IDLE_FRAMES);

    private FrameScratch() {
    }

    /** A texture of this size and format; never null. Give it back with {@link #give}. */
    public static Surface take(int width, int height, TextureFormat format) {
        RenderSystem.assertOnRenderThread();
        return POOL.take(width, height, format);
    }

    public static void give(Surface surface) {
        POOL.give(surface);
    }

    /** Once per world frame: frees what has been idle too long. */
    public static void endFrame() {
        POOL.endFrame();
    }

    /** Frees every idle texture (the world is left, the window is rebuilt). */
    public static void releaseAll() {
        POOL.clear();
    }
}
