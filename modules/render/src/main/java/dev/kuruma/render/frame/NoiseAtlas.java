package dev.kuruma.render.frame;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryUtil;

/**
 * The noise volume for shaders, as a 2D atlas (ADR-0359): this game's pipelines sample 2D textures only. Slice
 * {@code z} of the 64 x 64 x 64 volume is a 66 x 66 tile at column {@code z % 8}, row {@code z / 8}: the 64 x 64
 * voxels and a one-texel border copied from the opposite edge, so linear filtering across a tile's edge reads the
 * neighbouring voxel and the volume tiles in all three directions. The atlas is 528 x 528, red is the Perlin-type
 * channel and green the Worley-type channel (blue is 0, alpha 255: this game has no two-channel format), linear
 * filtering, clamped at the atlas's edge. A shader reads it at the volume coordinate {@code p} as the
 * {@code noise3d} function of the reference's include does.
 *
 * <p>Nothing is made until a feature {@linkplain #request asks}. The volume is computed off the render thread
 * (about a fifth of a second), so {@link #view} is null for the first frames; a pass that finds it null skips
 * its frame. Freed at the next frame when nobody asks any more, and when the world is left. Render thread only.
 */
public final class NoiseAtlas {

    public static final int TILE = 66;
    public static final int COLUMNS = 8;
    public static final int SIZE = TILE * COLUMNS;

    /** A request for the atlas; {@link #close} gives it up (more than once is fine). */
    public static final class Lease implements AutoCloseable {
        private boolean open = true;

        @Override
        public void close() {
            if (open) {
                open = false;
                wanted--;
            }
        }
    }

    private static final long SEED = 0x6B75_7275_6D61L;
    private static int wanted;
    private static volatile byte[] packed;
    private static boolean generating;
    private static GpuTexture texture;
    private static GpuTextureView view;

    private NoiseAtlas() {
    }

    public static Lease request() {
        wanted++;
        return new Lease();
    }

    /** The atlas, or null while it is not asked for or still being computed. Do not close it. */
    public static GpuTextureView view() {
        if (wanted == 0) {
            return null;
        }
        if (view != null) {
            return view;
        }
        byte[] ready = packed;
        if (ready == null) {
            if (!generating) {
                generating = true;
                Thread worker = new Thread(() -> packed = pack(NoiseVolume.generate(SEED)), "kuruma noise volume");
                worker.setDaemon(true);
                worker.start();
            }
            return null;
        }
        upload(ready);
        return view;
    }

    /** The sampler to read the atlas with. */
    public static GpuSampler sampler() {
        return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
    }

    /** Once per world frame: frees the atlas when nobody asks for it. */
    public static void beginFrame() {
        if (wanted == 0 && (view != null || packed != null)) {
            releaseAll();
        }
    }

    /** Frees the texture and the bytes (the world is left); a request stays and the atlas comes back when it is read. */
    public static void releaseAll() {
        if (view != null) {
            view.close();
            texture.close();
            view = null;
            texture = null;
        }
        if (!generating || packed != null) {
            packed = null;
            generating = false;
        }
    }

    private static void upload(byte[] atlas) {
        var device = RenderSystem.getDevice();
        texture = device.createTexture(() -> "kuruma noise atlas", GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING,
            TextureFormat.RGBA8, SIZE, SIZE, 1, 1);
        view = device.createTextureView(texture);
        ByteBuffer data = MemoryUtil.memAlloc(atlas.length);
        try {
            data.put(atlas).flip();
            device.createCommandEncoder().writeToTexture(texture, data, NativeImage.Format.RGBA, 0, 0, 0, 0, SIZE, SIZE);
        } finally {
            MemoryUtil.memFree(data);
        }
    }

    /** The atlas as RGBA bytes, row after row, from the two channels of a volume. */
    static byte[] pack(NoiseVolume volume) {
        byte[] atlas = new byte[SIZE * SIZE * 4];
        int n = NoiseVolume.SIZE;
        for (int z = 0; z < n; z++) {
            int originX = z % COLUMNS * TILE;
            int originY = z / COLUMNS * TILE;
            for (int v = 0; v < TILE; v++) {
                int y = Math.floorMod(v - 1, n);
                for (int u = 0; u < TILE; u++) {
                    int x = Math.floorMod(u - 1, n);
                    int voxel = (z * n + y) * n + x;
                    int at = ((originY + v) * SIZE + originX + u) * 4;
                    atlas[at] = volume.perlin[voxel];
                    atlas[at + 1] = volume.worley[voxel];
                    atlas[at + 3] = (byte) 255;
                }
            }
        }
        return atlas;
    }
}
