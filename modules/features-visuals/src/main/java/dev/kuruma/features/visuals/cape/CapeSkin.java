package dev.kuruma.features.visuals.cape;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;

/**
 * A picture cape made ready for the game's cape layer: its texture, registered under an identifier of
 * its own, and the skin patch that points the layer at it. A picture laid out like the game's capes
 * (64 by 32, any enlargement) is the texture as it is; an animated one, or one laid out otherwise, is
 * copied into a texture of the layout's size, an animated one frame by frame as {@link #update} is
 * told the time. Pixels are copied, never resampled. Render thread only; {@link #close()} frees it.
 */
public final class CapeSkin implements AutoCloseable {

    private final CapeCatalog.Entry entry;
    private final Identifier id;
    private final DynamicTexture texture;
    private final NativeImage sheet;
    private final PlayerSkin.Patch patch;
    private int shown = -1;

    private CapeSkin(CapeCatalog.Entry entry, Identifier id, DynamicTexture texture, NativeImage sheet) {
        this.entry = entry;
        this.id = id;
        this.texture = texture;
        this.sheet = sheet;
        this.patch = new PlayerSkin.Patch(Optional.empty(), Optional.of(new ClientAsset.ResourceTexture(id, id)),
            Optional.empty(), Optional.empty());
    }

    /**
     * Reads the cape's picture and registers its texture.
     *
     * @throws IOException when the picture is missing, unreadable or not the size the catalog says
     */
    public static CapeSkin open(CapeCatalog.Entry entry) throws IOException {
        RenderSystem.assertOnRenderThread();
        NativeImage image;
        try (InputStream in = CapeSkin.class.getResourceAsStream(entry.resource())) {
            if (in == null) {
                throw new IOException("Missing " + entry.resource());
            }
            image = NativeImage.read(NativeImage.Format.RGBA, in);
        }
        return of(entry, image);
    }

    /**
     * Makes the cape of {@code entry} from its picture, which the skin takes over (and frees when it is
     * closed, or at once when this throws).
     *
     * @throws IOException when the picture is not the size the entry says
     */
    public static CapeSkin of(CapeCatalog.Entry entry, NativeImage image) throws IOException {
        RenderSystem.assertOnRenderThread();
        if (image.getWidth() != entry.width() || image.getHeight() != entry.height()) {
            int w = image.getWidth();
            int h = image.getHeight();
            image.close();
            throw new IOException(entry.id() + " is " + w + "x" + h + ", not " + entry.width() + "x" + entry.height());
        }
        Identifier id = Identifier.fromNamespaceAndPath("kuruma", "cosmetics/capes/" + entry.id());
        String label = "kuruma cape " + entry.id();
        CapeSkin skin;
        if (entry.fitsLayout()) {
            skin = new CapeSkin(entry, id, new DynamicTexture(() -> label, image), null);
        } else {
            skin = new CapeSkin(entry, id,
                new DynamicTexture(() -> label, entry.canvasWidth(), entry.canvasHeight(), true), image);
            skin.copyFrame(0);
        }
        Minecraft.getInstance().getTextureManager().register(id, skin.texture);
        return skin;
    }

    public CapeCatalog.Entry entry() {
        return entry;
    }

    /** The patch that gives a skin this cape. */
    public PlayerSkin.Patch patch() {
        return patch;
    }

    /** Shows the frame due at {@code millis}; does nothing for a still cape or while the frame is the same. */
    public void update(long millis) {
        if (entry.frames() != null) {
            int frame = entry.frames().at(millis);
            if (frame != shown) {
                copyFrame(frame);
            }
        }
    }

    /** Which frame the texture holds, {@code -1} before the first copy. */
    public int shown() {
        return shown;
    }

    private void copyFrame(int frame) {
        if (sheet == null) {
            return;
        }
        NativeImage canvas = texture.getPixels();
        var frames = entry.frames();
        int width = frames != null ? frames.width() : entry.width();
        int height = frames != null ? frames.height() : entry.height();
        sheet.copyRect(canvas, 0, frames != null ? frame * frames.height() : 0, 0, 0,
            Math.min(width, canvas.getWidth()), Math.min(height, canvas.getHeight()), false, false);
        texture.upload();
        shown = frame;
    }

    @Override
    public void close() {
        Minecraft.getInstance().getTextureManager().release(id);
        if (sheet != null) {
            sheet.close();
        }
    }
}
