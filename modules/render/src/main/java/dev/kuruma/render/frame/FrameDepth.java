package dev.kuruma.render.frame;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.Minecraft;

/**
 * Copies of the main target's depth at chosen moments of the frame (ADR-0359), for passes that sample the depth
 * of the world while drawing into the target itself (a pass that has the depth attached cannot sample it) or
 * after vanilla has cleared it for the hand.
 *
 * <p>Nothing is made until a feature {@linkplain #request asks} for a {@link Point}: with no request a capture
 * hook is one read of a counter. One texture per requested point, sized to the main target and made again only when
 * the target changes size; the texture of a point nobody asks for any more is freed at the next frame.
 * A snapshot is valid for the frame it was taken in: {@link #view} gives null otherwise. Render thread only.
 */
public final class FrameDepth {

    /** The moments, in frame order. */
    public enum Point {
        /** The opaque terrain alone: before block entities, entities, translucent terrain and the mod's own geometry. */
        TERRAIN,
        /**
         * The whole scene vanilla's main pass draws, the mod's world geometry included, before particles, clouds and
         * precipitation: what soft particles and volumes that sit in front of the scene sample.
         */
        SCENE,
        /** The late stage (before the hand clears the depth): the scene with particles; for passes after the hand. */
        FRAME
    }

    /** A request for a point's snapshot; {@link #close} gives it up (more than once is fine). */
    public static final class Lease implements AutoCloseable {
        private final Point point;
        private boolean open = true;

        private Lease(Point point) {
            this.point = point;
        }

        @Override
        public void close() {
            if (open) {
                open = false;
                WANTED[point.ordinal()]--;
            }
        }
    }

    private static final Point[] POINTS = Point.values();
    private static final int[] WANTED = new int[POINTS.length];
    private static final Snapshot[] SNAPSHOTS = new Snapshot[POINTS.length];
    private static long frame = 1;
    private static int held;

    private FrameDepth() {
    }

    private static final class Snapshot {
        final GpuTexture texture;
        final GpuTextureView view;
        final int width;
        final int height;
        long capturedIn;

        Snapshot(GpuDevice device, Point point, int width, int height) {
            this.width = width;
            this.height = height;
            texture = device.createTexture(() -> "kuruma frame depth " + point, GpuTexture.USAGE_COPY_DST
                | GpuTexture.USAGE_COPY_SRC | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.DEPTH32, width, height, 1, 1);
            view = device.createTextureView(texture);
        }

        void close() {
            view.close();
            texture.close();
        }
    }

    /** Asks for the snapshot of {@code point} every frame until the lease is closed. */
    public static Lease request(Point point) {
        WANTED[point.ordinal()]++;
        return new Lease(point);
    }

    public static boolean wanted(Point point) {
        return WANTED[point.ordinal()] > 0;
    }

    /** Once per world frame, before anything is drawn: last frame's snapshots are stale; frees those nobody asks for. */
    public static void beginFrame() {
        frame++;
        if (held == 0) {
            return;
        }
        for (Point point : POINTS) {
            if (WANTED[point.ordinal()] == 0 && SNAPSHOTS[point.ordinal()] != null) {
                drop(point);
            }
        }
    }

    /** Takes the snapshot of {@code point} from the main target now, if some feature asked for it. */
    public static void capture(Point point) {
        if (WANTED[point.ordinal()] == 0) {
            return;
        }
        RenderTarget main = Minecraft.getInstance().getMainRenderTarget();
        GpuTexture source = main.getDepthTexture();
        if (source == null || main.width <= 0 || main.height <= 0) {
            return;
        }
        Snapshot snapshot = SNAPSHOTS[point.ordinal()];
        if (snapshot != null && (snapshot.width != main.width || snapshot.height != main.height)) {
            drop(point);
            snapshot = null;
        }
        if (snapshot == null) {
            snapshot = new Snapshot(RenderSystem.getDevice(), point, main.width, main.height);
            SNAPSHOTS[point.ordinal()] = snapshot;
            held++;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.copyTextureToTexture(source, snapshot.texture, 0, 0, 0, 0, 0, main.width, main.height);
        snapshot.capturedIn = frame;
    }

    /** The depth of the main target at {@code point} in this frame, or null while it was not taken. Do not close it. */
    public static GpuTextureView view(Point point) {
        Snapshot snapshot = SNAPSHOTS[point.ordinal()];
        return snapshot != null && snapshot.capturedIn == frame ? snapshot.view : null;
    }

    private static void drop(Point point) {
        SNAPSHOTS[point.ordinal()].close();
        SNAPSHOTS[point.ordinal()] = null;
        held--;
    }

    /** Frees every snapshot (the world is left); requests stay and the snapshots come back with the next frame. */
    public static void releaseAll() {
        if (held == 0) {
            return;
        }
        for (Point point : POINTS) {
            if (SNAPSHOTS[point.ordinal()] != null) {
                drop(point);
            }
        }
    }
}
