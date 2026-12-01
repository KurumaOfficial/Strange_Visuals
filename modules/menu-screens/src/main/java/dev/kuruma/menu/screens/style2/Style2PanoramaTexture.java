package dev.kuruma.menu.screens.style2;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.renderer.texture.CubeMapTexture;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

/**
 * The six faces of style 2's panorama, read from the module's class path.
 *
 * <p>Without Fabric API a mod's assets are not in the game's resource manager, so the game's own cube
 * map texture cannot find them; this one reads the files itself and hands the game the same single
 * image (the faces one under another, in the order the cube map samples them) that its own would.
 */
final class Style2PanoramaTexture extends CubeMapTexture {

    private static final String ROOT = "/assets/kuruma/textures/start/style2/panorama/panorama_";
    /** The file number of each slot, in the order the cube map samples its layers. */
    static final int[] SLOTS = {1, 3, 5, 4, 0, 2};

    Style2PanoramaTexture(Identifier id) {
        super(id);
    }

    @Override
    public TextureContents loadContents(ResourceManager manager) throws IOException {
        NativeImage[] faces = new NativeImage[SLOTS.length];
        try {
            for (int slot = 0; slot < SLOTS.length; slot++) {
                faces[slot] = read(SLOTS[slot]);
            }
            int width = faces[0].getWidth();
            int height = faces[0].getHeight();
            for (int slot = 1; slot < faces.length; slot++) {
                if (faces[slot].getWidth() != width || faces[slot].getHeight() != height) {
                    throw new IOException("Panorama face " + SLOTS[slot] + " is " + faces[slot].getWidth() + "x"
                        + faces[slot].getHeight() + ", the first is " + width + "x" + height);
                }
            }
            NativeImage stacked = new NativeImage(width, height * SLOTS.length, false);
            for (int slot = 0; slot < faces.length; slot++) {
                faces[slot].copyRect(stacked, 0, 0, 0, slot * height, width, height, false, true);
            }
            return new TextureContents(stacked, new TextureMetadataSection(true, false, MipmapStrategy.MEAN, 0.0f));
        } finally {
            for (NativeImage face : faces) {
                if (face != null) {
                    face.close();
                }
            }
        }
    }

    private static NativeImage read(int number) throws IOException {
        String path = ROOT + number + ".png";
        try (InputStream in = Style2PanoramaTexture.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IOException("Missing panorama face " + path);
            }
            return NativeImage.read(in);
        }
    }
}
