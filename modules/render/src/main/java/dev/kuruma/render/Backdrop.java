package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.TextureSetup;

/**
 * A copy of the scene as it is just before the GUI is drawn: what frosted panels blur.
 *
 * <p>Nothing is copied in a frame without frosted panels. Submitting one {@linkplain #request()
 * requests} the copy; the hooks module calls {@link #capture()} when vanilla starts drawing the GUI,
 * and the copy is made then, once, before any GUI element reaches the screen. The texture follows
 * the size of the main render target; it is replaced while the frame is still being built, so no
 * element ever holds a texture that has been closed.
 */
public final class Backdrop {

    private static GpuTexture texture;
    private static GpuTextureView view;
    private static TextureSetup setup;
    private static boolean requested;

    private Backdrop() {
    }

    /** The texture frosted panels sample; marks the copy as needed for this frame. Render thread only. */
    static TextureSetup request() {
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        if (texture == null || texture.getWidth(0) != target.width || texture.getHeight(0) != target.height) {
            allocate(target.width, target.height);
        }
        requested = true;
        return setup;
    }

    /**
     * Copies the scene into the backdrop if a frosted panel asked for it. Called by the hooks module
     * at the start of vanilla's GUI draw. Render thread only.
     */
    public static void capture() {
        Style7Blur.capture();
        if (!requested) {
            return;
        }
        requested = false;
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTexture scene = target.getColorTexture();
        if (scene == null || texture.getWidth(0) != target.width || texture.getHeight(0) != target.height) {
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
        texture = device.createTexture(() -> "kuruma backdrop",
            GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8, width, height, 1, 1);
        view = device.createTextureView(texture);
        setup = TextureSetup.singleTexture(view, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
    }
}
