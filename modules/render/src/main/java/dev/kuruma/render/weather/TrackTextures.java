package dev.kuruma.render.weather;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryUtil;

/**
 * The two footprint maps of {@link SnowTracks} on the graphics card (ADR-0407): the fine map, 1024 x 1024 texels of {@code RGBA8}
 * holding a float's four bytes (4 MiB), and the coarse map, 64 x 64 (16 KiB). Made on the first {@link #upload}, which sends
 * everything once; later only the tiles that changed are sent (a tile is 64 x 64 texels, 16 KiB), through one buffer that is
 * made once. Closed when the snow has gone. Render thread only.
 */
final class TrackTextures {

    private GpuTexture fine;
    private GpuTexture coarse;
    private GpuTextureView fineView;
    private GpuTextureView coarseView;
    private ByteBuffer tile;
    private ByteBuffer whole;

    /** The fine map's view, or null before the first upload. */
    GpuTextureView fine() {
        return fineView;
    }

    GpuTextureView coarse() {
        return coarseView;
    }

    /** Sends what changed in {@code tracks} since the last upload. */
    void upload(SnowTracks tracks) {
        var device = RenderSystem.getDevice();
        if (fine == null) {
            fine = device.createTexture(() -> "kuruma weather tracks", GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING,
                TextureFormat.RGBA8, SnowTracks.SIZE, SnowTracks.SIZE, 1, 1);
            coarse = device.createTexture(() -> "kuruma weather tracks coarse",
                GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8, SnowTracks.BLOCKS,
                SnowTracks.BLOCKS, 1, 1);
            fineView = device.createTextureView(fine);
            coarseView = device.createTextureView(coarse);
            tile = MemoryUtil.memAlloc(SnowTracks.TILE * SnowTracks.TILE * 4);
            whole = MemoryUtil.memAlloc(SnowTracks.BLOCKS * SnowTracks.BLOCKS * 4);
            tracks.markAllDirty();
        }
        if (tracks.dirtyTiles() == 0 && !tracks.coarseDirty()) {
            return;
        }
        CommandEncoder encoder = device.createCommandEncoder();
        int from = 0;
        while (true) {
            int t = tracks.nextDirty(from, tile);
            if (t < 0) {
                break;
            }
            from = t + 1;
            encoder.writeToTexture(fine, tile, NativeImage.Format.RGBA, 0, 0, (t % SnowTracks.TILES) * SnowTracks.TILE,
                (t / SnowTracks.TILES) * SnowTracks.TILE, SnowTracks.TILE, SnowTracks.TILE);
        }
        if (tracks.coarseDirty()) {
            tracks.copyCoarse(whole);
            encoder.writeToTexture(coarse, whole, NativeImage.Format.RGBA, 0, 0, 0, 0, SnowTracks.BLOCKS, SnowTracks.BLOCKS);
        }
    }

    /** Whether the textures exist. */
    boolean made() {
        return fine != null;
    }

    void close() {
        if (fine == null) {
            return;
        }
        fineView.close();
        coarseView.close();
        fine.close();
        coarse.close();
        MemoryUtil.memFree(tile);
        MemoryUtil.memFree(whole);
        fine = null;
        coarse = null;
        fineView = null;
        coarseView = null;
        tile = null;
        whole = null;
    }
}
