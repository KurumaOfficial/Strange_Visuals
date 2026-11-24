package dev.kuruma.render;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A PNG from a module's class path, for drawing into the world with a render type of its own.
 *
 * <p>Like {@link GuiTexture} it is read from the class path (no Fabric API, so module assets are
 * not resources); on first use, on the render thread, it is decoded, registered with the texture
 * manager under its own identifier and sampled with linear filtering. A texture that cannot be
 * read is reported once and then skipped.
 */
public final class WorldTexture {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/render");

    private final String resource;
    private final Identifier id;
    private final RenderType[] types = new RenderType[WorldPipelines.Blend.values().length * 2];
    private final RenderType[] cutoffTypes = new RenderType[WorldPipelines.Blend.values().length * 2];
    private boolean loaded;
    private boolean failed;

    private WorldTexture(String resource) {
        this.resource = resource;
        this.id = Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE,
            "world" + resource.toLowerCase(java.util.Locale.ROOT).replaceAll("[^a-z0-9/._-]", "_"));
    }

    /** A texture read from {@code resource}, an absolute class-path location. */
    public static WorldTexture classpath(String resource) {
        Objects.requireNonNull(resource, "resource");
        if (!resource.startsWith("/")) {
            throw new IllegalArgumentException("Texture location must be absolute: " + resource);
        }
        return new WorldTexture(resource);
    }

    /**
     * The texture's identifier with the texture manager, for vanilla render types that take one;
     * {@code null} when it cannot be loaded. Render thread only.
     */
    public Identifier id() {
        if (!loaded && (failed || !(loaded = load()))) {
            return null;
        }
        return id;
    }

    /** This texture added onto the scene, depth tested; {@code null} when it cannot be loaded. Render thread. */
    public RenderType glow() {
        return type(WorldPipelines.Blend.ADD, true);
    }

    /**
     * The render type for this texture with {@code blend}, depth tested or drawn over everything;
     * {@code null} when the texture cannot be loaded. Render thread only.
     */
    public RenderType type(WorldPipelines.Blend blend, boolean depthTested) {
        if (!loaded && (failed || !(loaded = load()))) {
            return null;
        }
        int index = blend.ordinal() * 2 + (depthTested ? 1 : 0);
        RenderType type = types[index];
        if (type == null) {
            type = WorldPipelines.texture(id, blend, depthTested,
                () -> RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            types[index] = type;
        }
        return type;
    }

    /**
     * Like {@link #type}, with the sixth style's texel cut-off ({@link WorldPipelines#textureCutoff});
     * {@code null} when the texture cannot be loaded. Render thread only.
     */
    public RenderType cutoff(WorldPipelines.Blend blend, boolean depthTested) {
        if (!loaded && (failed || !(loaded = load()))) {
            return null;
        }
        int index = blend.ordinal() * 2 + (depthTested ? 1 : 0);
        RenderType type = cutoffTypes[index];
        if (type == null) {
            type = WorldPipelines.textureCutoff(id, blend, depthTested,
                () -> RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            cutoffTypes[index] = type;
        }
        return type;
    }

    private boolean load() {
        RenderSystem.assertOnRenderThread();
        try (InputStream in = WorldTexture.class.getResourceAsStream(resource)) {
            if (in == null) {
                failed = true;
                LOGGER.error("World texture {} is missing; it is not drawn", resource);
                return false;
            }
            NativeImage image = NativeImage.read(NativeImage.Format.RGBA, in);
            Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(() -> "kuruma " + resource, image));
            return true;
        } catch (IOException e) {
            failed = true;
            LOGGER.error("World texture {} cannot be read; it is not drawn", resource, e);
            return false;
        }
    }

    @Override
    public String toString() {
        return "WorldTexture[" + resource + "]";
    }
}
