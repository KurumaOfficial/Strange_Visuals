package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.TextureSetup;

/**
 * The screen as it is just before a liquid glass panel is drawn: what the style 4 style's glass
 * refracts.
 *
 * <p>The reference copies its framebuffer as each glass panel is drawn, so a panel shows whatever
 * was drawn under it before it, GUI included. Vanilla draws the GUI later, in batches; the hooks
 * module therefore asks {@link #cuts} where the batches of glass panels are and, before each, ends
 * vanilla's render pass, has {@link #copy} take the screen, and goes on. Panels in one batch never
 * overlap (vanilla lifts an element that overlaps another to a later layer), so one copy serves a
 * whole batch exactly. Nothing is copied in a frame without glass. The texture follows the size of
 * the main render target and is replaced while the frame is still being built, so no element ever
 * holds a texture that has been closed. Render thread only.
 */
public final class GlassBackdrop {

    private static GpuTexture texture;
    private static GpuTextureView view;
    private static GpuSampler sampler;
    private static GpuTextureView boundTheme;
    private static GpuSampler boundThemeSampler;
    private static TextureSetup boundTextures;
    private static boolean requested;
    private static int[] cuts = new int[16];

    private GlassBackdrop() {
    }

    /** The screen copy, nearest and clamped as the reference's framebuffer, with the theme texture second. */
    static TextureSetup setup(GpuTextureView theme, GpuSampler themeSampler) {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (texture == null || texture.getWidth(0) != target.width || texture.getHeight(0) != target.height) {
            allocate(target.width, target.height);
        }
        if (boundTextures == null || boundTheme != theme || boundThemeSampler != themeSampler) {
            boundTheme = theme;
            boundThemeSampler = themeSampler;
            boundTextures = TextureSetup.doubleTexture(view, sampler, theme, themeSampler);
        }
        requested = true;
        return boundTextures;
    }

    /** Clears this frame's request when the GUI element pools are reset. */
    static void frameFinished() {
        requested = false;
    }

    /**
     * The indices in {@code [from, to)} of vanilla's draws that are glass, in order, or {@code null}
     * when there are none. The array is reused; its length is the count plus one, its last entry
     * {@code -1}.
     */
    public static int[] cuts(List<?> draws, int from, int to) {
        if (!requested) {
            return null;
        }
        int count = 0;
        for (int i = from; i < to; i++) {
            if (isGlass(((GuiRenderer.Draw) draws.get(i)).pipeline())) {
                if (count + 1 >= cuts.length) {
                    cuts = java.util.Arrays.copyOf(cuts, cuts.length * 2);
                }
                cuts[count++] = i;
            }
        }
        if (count == 0) {
            return null;
        }
        cuts[count] = -1;
        return cuts;
    }

    private static boolean isGlass(RenderPipeline pipeline) {
        return pipeline == GuiPipelines.STYLE4_GLASS;
    }

    /** Copies what {@code target} holds now into the glass texture; between vanilla's render passes. */
    public static void copy(RenderTarget target) {
        GpuTexture scene = target.getColorTexture();
        if (texture == null || scene == null || texture.getWidth(0) != target.width
            || texture.getHeight(0) != target.height) {
            return;
        }
        RenderSystem.getDevice().createCommandEncoder()
            .copyTextureToTexture(scene, texture, 0, 0, 0, 0, 0, target.width, target.height);
    }

    private static void allocate(int width, int height) {
        if (texture != null) {
            view.close();
            texture.close();
        }
        GpuDevice device = RenderSystem.getDevice();
        texture = device.createTexture(() -> "kuruma glass backdrop",
            GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8, width, height, 1, 1);
        view = device.createTextureView(texture);
        sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        boundTextures = null;
    }
}
