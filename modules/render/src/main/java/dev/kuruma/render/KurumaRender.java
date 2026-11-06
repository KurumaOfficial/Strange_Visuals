package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry points for Kuruma render primitives.
 *
 * <p>All methods are client-thread confined. The first draw warms up the pipeline and reports an
 * explicit error if the shader cannot be compiled.</p>
 */
public final class KurumaRender {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/render");

    private static boolean warmedUp;
    private static boolean warmUpFailed;

    private KurumaRender() {
    }

    /**
     * Draws a solid ARGB rectangle through the Kuruma GUI pipeline.
     *
     * @param graphics target GUI graphics
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param width    width in GUI pixels
     * @param height   height in GUI pixels
     * @param argb     ARGB color
     * @return {@code true} when the rectangle was submitted
     */
    public static boolean fill(
        GuiGraphics graphics,
        int x,
        int y,
        int width,
        int height,
        int argb
    ) {
        if (width <= 0 || height <= 0) {
            return false;
        }
        if (!warmUp()) {
            return false;
        }
        graphics.fill(Pipelines.GUI_SOLID, x, y, x + width, y + height, argb);
        return true;
    }

    /**
     * Compiles the GUI pipeline once.
     *
     * @return {@code true} when the pipeline is ready for drawing
     */
    public static boolean warmUp() {
        if (warmedUp) {
            return true;
        }
        if (warmUpFailed) {
            return false;
        }

        GpuDevice device = RenderSystem.getDevice();
        if (device == null) {
            warmUpFailed = true;
            LOGGER.error("Cannot warm up Kuruma render pipelines: GPU device is not available");
            return false;
        }

        try {
            CompiledRenderPipeline compiled = device.precompilePipeline(Pipelines.GUI_SOLID);
            if (!compiled.isValid()) {
                warmUpFailed = true;
                LOGGER.error("Kuruma pipeline {} failed to compile", Pipelines.GUI_SOLID.getLocation());
                return false;
            }
            warmedUp = true;
            LOGGER.info("Kuruma render pipeline warmed up: {}", Pipelines.GUI_SOLID.getLocation());
            return true;
        } catch (RuntimeException exception) {
            warmUpFailed = true;
            LOGGER.error("Kuruma pipeline {} warm-up failed", Pipelines.GUI_SOLID.getLocation(), exception);
            return false;
        }
    }
}
