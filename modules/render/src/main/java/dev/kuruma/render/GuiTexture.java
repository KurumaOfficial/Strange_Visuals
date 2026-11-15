package dev.kuruma.render;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A PNG from a module's class path, drawn with {@link Draw#sprite}.
 *
 * <p>Without Fabric API a mod's assets are not part of the resource manager, so the image is read
 * straight from the class path. Creating the handle is free; the image is decoded and uploaded on
 * the first draw, on the render thread, and kept for the session. An image that cannot be read is
 * reported once and drawn as a magenta box (ADR-0007), so the gap is visible and the cause is in the
 * log.
 */
public final class GuiTexture {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/render");

    private final String resource;
    private TextureSetup setup;
    private boolean failed;

    private GuiTexture(String resource) {
        this.resource = resource;
    }

    /**
     * A texture read from {@code resource}, an absolute class-path location such as
     * {@code /assets/kuruma/textures/gui/search.png}.
     */
    public static GuiTexture classpath(String resource) {
        Objects.requireNonNull(resource, "resource");
        if (!resource.startsWith("/")) {
            throw new IllegalArgumentException("Texture location must be absolute: " + resource);
        }
        return new GuiTexture(resource);
    }

    /** The texture to sample, or {@code null} when it cannot be loaded. Render thread only. */
    TextureSetup setup() {
        if (setup == null && !failed) {
            load();
        }
        return setup;
    }

    private void load() {
        RenderSystem.assertOnRenderThread();
        try (InputStream in = GuiTexture.class.getResourceAsStream(resource)) {
            if (in == null) {
                fail(null);
                return;
            }
            NativeImage image = NativeImage.read(NativeImage.Format.RGBA, in);
            DynamicTexture texture = new DynamicTexture(() -> "kuruma " + resource, image);
            setup = TextureSetup.singleTexture(
                texture.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
        } catch (IOException e) {
            fail(e);
        }
    }

    private void fail(IOException cause) {
        failed = true;
        if (cause == null) {
            LOGGER.error("GUI texture {} is missing; it is drawn as a magenta box", resource);
        } else {
            LOGGER.error("GUI texture {} cannot be read; it is drawn as a magenta box", resource, cause);
        }
    }

    @Override
    public String toString() {
        return "GuiTexture[" + resource + ']';
    }
}
