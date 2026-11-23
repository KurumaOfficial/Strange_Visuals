package kotakbaz.rain.avatar;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;

import kotakbaz.rain.mixin.GameRendererAccessor;
import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.ChromaRendererFramebufferState;
import kotakbaz.rain.render.texture.TextureDiskCache;
import kotakbaz.rain.render.ui.EmotePreviewRenderer;
import kotakbaz.rain.render.ui.GuiRenderTargets;
import kotakbaz.rain.social.avatar.AvatarCatalog;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.fog.FogRenderer.FogType;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class AvatarPreviewRenderer {
    private static final long SNAPSHOT_RETRY_DELAY_MILLIS = 250L;
    static int surfaceSequence;
    private static final int SUPERSAMPLE_SCALE = 6;
    private static final ThreadLocal<Boolean> RENDERING_PREVIEW;
    private static final Map<String, AvatarPreviewRendererPreviewSurface> CACHE;
    private static final Map<String, AvatarPreviewRendererRequest> PENDING;
    private static final int MAX_CACHED_PREVIEWS = 18;
    private static final int LOGICAL_WIDTH = 60;
    private static final int MAX_PARALLEL_PREPARATIONS = 4;
    private static final ExecutorService CACHE_IO;
    private static final int PREVIEW_WIDTH = 360;
    private static final Set<String> DISK_LOADS;
    private static final int LOGICAL_HEIGHT = 87;
    static final Logger LOGGER;
    private static final Set<String> PRELOAD;
    private static final int PREVIEW_HEIGHT = 522;
    private static int cacheGeneration;

    static {
        LOGGER = LoggerFactory.getLogger("Rain Figura Preview");
        PENDING = new LinkedHashMap();
        PRELOAD = new LinkedHashSet();
        CACHE = new LinkedHashMap(16, 0.75F, true);
        DISK_LOADS = ConcurrentHashMap.newKeySet();
        CACHE_IO =
                Executors.newFixedThreadPool(
                        2,
                        var0 -> {
                            Thread var1 = new Thread(var0, "Rain-Figura-Rendered-Preview-Cache");
                            var1.setDaemon(true);
                            return var1;
                        });
        RENDERING_PREVIEW = ThreadLocal.withInitial(() -> false);
    }

    public static void enqueue(
            String var0, float var1, float var2, float var3, float var4, float var5) {
        if (var0 != null
                && !var0.isBlank()
                && !(var3 <= 1.0F)
                && !(var4 <= 1.0F)
                && !(var5 <= 0.01F)) {
            float var6 = Math.min(var5, 1.0F);
            AvatarPreviewRendererPreviewSurface var7 =
                    (AvatarPreviewRendererPreviewSurface) CACHE.get(var0);
            if (var7 != null && var7.ready) {
                EmotePreviewRenderer.draw(var7.textureId, var1, var2, var3, var4, var6);
            } else {
                PENDING.putIfAbsent(var0, new AvatarPreviewRendererRequest(var0));
            }
        }
    }

    public static void clearCache() {
        LOGGER.info(
                "Clearing rendered Figura preview cache: cached={}, pending={}, preload={}",
                new Object[] {CACHE.size(), PENDING.size(), PRELOAD.size()});
        PENDING.clear();
        PRELOAD.clear();
        cacheGeneration++;

        for (AvatarPreviewRendererPreviewSurface var1 : CACHE.values()) {
            var1.close();
        }

        CACHE.clear();
    }

    private static void cacheRenderedPreview(String var0, byte[] var1) {
        String var2 = AvatarCatalog.archiveSha256(var0);
        if (var2 != null && var1 != null) {
            CACHE_IO.execute(
                    () -> {
                        try {
                            TextureDiskCache.save(var2, 360, 522, var1);
                        } catch (Throwable var4) {
                            LOGGER.debug(
                                    "Failed to persist rendered Figura preview: id={}, reason={}",
                                    var0,
                                    var4.getMessage());
                        }
                    });
        }
    }

    private static void evictOldSurfaces() {
        Iterator var0 = CACHE.entrySet().iterator();

        while (CACHE.size() > 18 && var0.hasNext()) {
            Entry var1 = (Entry) var0.next();
            AvatarPreviewRendererPreviewSurface var2 =
                    (AvatarPreviewRendererPreviewSurface) var1.getValue();
            LOGGER.debug(
                    "Evicting Figura preview surface: id={}, texture={}, cached={}",
                    new Object[] {var1.getKey(), var2.textureId, CACHE.size()});
            var2.close();
            var0.remove();
        }
    }

    private static boolean renderSnapshot(
            String var0,
            AvatarPreviewRendererPreviewSurface var1,
            GuiRenderer var2,
            GpuBufferSlice var3,
            ClientPlayerEntity var4,
            MinecraftClient var5) {
        DrawContext var6 =
                new DrawContext(
                        var5,
                        ((GameRendererAccessor) var5.gameRenderer).rain$getGuiState(),
                        60,
                        87);
        int var7 = Math.round(Math.min(60, 87) * 0.6F);
        float var8 = 30.0F;
        float var9 = 43.5F;
        float var10 = var8 - 19.199999F;
        float var11 = var9 - 5.22F;
        GpuBufferSlice var12 = RenderSystem.getProjectionMatrixBuffer();
        ProjectionType var13 = RenderSystem.getProjectionType();
        ChromaRendererFramebufferState var14 = ChromaRenderer.captureFramebufferState();
        boolean[] var15 = new boolean[] {false};

        try {
            RENDERING_PREVIEW.set(true);
            var1.target.clearAllTextures();
            GuiRenderTargets.renderInto(
                    var1.target,
                    360,
                    522,
                    6,
                    () ->
                            var15[0] =
                                    AvatarManager.renderPreviewStatic(
                                            var0, var6, var2, var3, 0, 0, 60, 87, var7, var10,
                                            var11, var4));
            if (var15[0]) {
                byte[] var16 = readSnapshotPixels(var1);
                var15[0] = TextureDiskCache.hasVisiblePixels(var16);
                if (var15[0]) {
                    cacheRenderedPreview(var0, var16);
                }
            }
        } catch (Throwable var20) {
            var15[0] = false;
            var1.lastRenderFailureWasException = true;
            if (var1.shouldLogRenderFailure()) {
                LOGGER.error(
                        "Figura preview snapshot render failed: id={}, attempt={}",
                        new Object[] {var0, var1.renderAttempts, var20});
            }
        } finally {
            RENDERING_PREVIEW.set(false);
            RenderSystem.setProjectionMatrix(var12, var13);
            ChromaRenderer.restoreFramebufferState(var14);
        }

        return var15[0];
    }

    public static void renderQueued() {
        MinecraftClient var0 = MinecraftClient.getInstance();
        ClientPlayerEntity var1 = var0.player;
        if (var1 == null
                || !hasPendingWork()
                || !(var0.gameRenderer instanceof GameRendererAccessor var2)) {
            clear();
            return;
        }
        {
            Map<String, AvatarPreviewRendererRequest> var13 = new LinkedHashMap<>(PENDING);

            for (String var5 : PRELOAD) {
                var13.putIfAbsent(var5, new AvatarPreviewRendererRequest(var5));
            }

            PENDING.clear();
            GuiRenderer var14 = var2.rain$getGuiRenderer();
            GpuBufferSlice var15 = var2.rain$getFogRenderer().getFogBuffer(FogType.NONE);
            int var6 = 0;

            for (AvatarPreviewRendererRequest var8 : var13.values()) {
                AvatarManagerPreviewStatus var9 =
                        AvatarManager.preparePreview(var8.avatarId(), var1);
                if (var9 == AvatarManagerPreviewStatus.LOADING) {
                    if (++var6 >= 4) {
                        break;
                    }
                } else if (var9 != AvatarManagerPreviewStatus.READY) {
                    if (var9 != AvatarManagerPreviewStatus.FAILED
                            || !AvatarManager.canRetryPreview(var8.avatarId())) {
                        PRELOAD.remove(var8.avatarId());
                    }
                } else {
                    AvatarPreviewRendererPreviewSurface var10 =
                            (AvatarPreviewRendererPreviewSurface)
                                    CACHE.computeIfAbsent(
                                            var8.avatarId(),
                                            AvatarPreviewRendererPreviewSurface::new);
                    if (var10.ready) {
                        PRELOAD.remove(var8.avatarId());
                    } else {
                        long var11 = System.currentTimeMillis();
                        if (var11 - var10.lastRenderAttemptMillis >= 250L) {
                            var10.lastRenderAttemptMillis = var11;
                            var10.renderAttempts++;
                            var10.lastRenderFailureWasException = false;
                            if (renderSnapshot(var8.avatarId(), var10, var14, var15, var1, var0)) {
                                var10.ready = true;
                                PRELOAD.remove(var8.avatarId());
                                LOGGER.info(
                                        "Figura preview snapshot rendered: id={}, texture={}, resolution={}x{}, attempts={}, duration={}ms",
                                        new Object[] {
                                            var8.avatarId(),
                                            var10.textureId,
                                            360,
                                            522,
                                            var10.renderAttempts,
                                            System.currentTimeMillis() - var11
                                        });
                            } else if (var10.shouldLogRenderFailure()
                                    && !var10.lastRenderFailureWasException) {
                                LOGGER.warn(
                                        "Figura preview snapshot was not rendered: id={}, attempt={}, duration={}ms",
                                        new Object[] {
                                            var8.avatarId(),
                                            var10.renderAttempts,
                                            System.currentTimeMillis() - var11
                                        });
                            }
                            break;
                        }
                    }
                }
            }

            evictOldSurfaces();
        }
    }

    public static boolean isRenderingPreview() {
        return (Boolean) RENDERING_PREVIEW.get();
    }

    public static void clear() {
        PENDING.clear();
    }

    public static float getPreviewAspectRatio() {
        return 0.6896552F;
    }

    public static void configureLinearFiltering(int var0) {
        int var1 = GL11.glGetInteger(34016);
        GlStateManager._activeTexture(33984);
        int var2 = GL11.glGetInteger(32873);
        GlStateManager._bindTexture(var0);
        GlStateManager._texParameter(3553, 10241, 9729);
        GlStateManager._texParameter(3553, 10240, 9729);
        GlStateManager._texParameter(3553, 10242, 33071);
        GlStateManager._texParameter(3553, 10243, 33071);
        GlStateManager._bindTexture(var2);
        GlStateManager._activeTexture(var1);
    }

    private static void requestDiskPreview(String var0) {
        String var1 = AvatarCatalog.archiveSha256(var0);
        if (var1 != null) {
            int var2 = cacheGeneration;
            String var3 = var2 + var0;
            if (DISK_LOADS.add(var3)) {
                CACHE_IO.execute(
                        () -> {
                            byte[] var4 = null;

                            try {
                                var4 = TextureDiskCache.load(var1, 360, 522);
                            } catch (Throwable var7) {
                                LOGGER.debug(
                                        "Rendered Figura preview cache miss: id={}, reason={}",
                                        var0,
                                        var7.getMessage());
                            }

                            byte[] var5 = var4;
                            MinecraftClient var6 = MinecraftClient.getInstance();
                            var6.execute(
                                    () -> {
                                        try {
                                            if (var5 != null
                                                    && var2 == cacheGeneration
                                                    && !CACHE.containsKey(var0)
                                                    && Objects.equals(
                                                            var1,
                                                            AvatarCatalog.archiveSha256(var0))) {
                                                AvatarPreviewRendererPreviewSurface var5x =
                                                        new AvatarPreviewRendererPreviewSurface(
                                                                var0, false);

                                                try {
                                                    var5x.uploadPixels(var5);
                                                    var5x.ready = true;
                                                    CACHE.put(var0, var5x);
                                                } catch (Throwable var11) {
                                                    var5x.close();
                                                    throw var11;
                                                }

                                                PRELOAD.remove(var0);
                                                PENDING.remove(var0);
                                                evictOldSurfaces();
                                                LOGGER.info(
                                                        "Loaded rendered Figura preview from disk: id={}, texture={}, resolution={}x{}",
                                                        new Object[] {
                                                            var0, var5x.textureId, 360, 522
                                                        });
                                                return;
                                            }
                                        } catch (Throwable var12) {
                                            LOGGER.warn(
                                                    "Failed to upload rendered Figura preview {}: {}",
                                                    var0,
                                                    var12.getMessage());
                                            return;
                                        } finally {
                                            DISK_LOADS.remove(var3);
                                        }
                                    });
                        });
            }
        }
    }

    private AvatarPreviewRenderer() {}

    public static void preload(Collection<String> var0) {
        if (var0 != null) {
            ArrayList var1 = new ArrayList();

            for (String var3 : var0) {
                if (var3 != null
                        && !var3.isBlank()
                        && !CACHE.containsKey(var3)
                        && PRELOAD.add(var3)) {
                    var1.add(var3);
                }
            }

            if (!var1.isEmpty()) {
                LOGGER.info(
                        "Queued Figura model previews for preload: count={}, ids={}",
                        var1.size(),
                        var1);
            }
        }
    }

    private static byte[] readSnapshotPixels(AvatarPreviewRendererPreviewSurface var0) {
        int var1 = 751680;
        ByteBuffer var2 = MemoryUtil.memAlloc(var1);
        int var3 = GL11.glGetInteger(3333);
        int var4 = GL11.glGetInteger(35053);

        try {
            var0.target.bind(false);
            GL11.glReadBuffer(36064);
            GL11.glPixelStorei(3333, 1);
            GL15.glBindBuffer(35051, 0);
            GL11.glReadPixels(0, 0, 360, 522, 6408, 5121, var2);
            byte[] var5 = new byte[var1];
            var2.get(var5);
            return var5;
        } finally {
            GL15.glBindBuffer(35051, var4);
            GL11.glPixelStorei(3333, var3);
            MemoryUtil.memFree(var2);
        }
    }

    public static boolean isPreviewReady(String var0) {
        AvatarPreviewRendererPreviewSurface var1 =
                var0 == null ? null : (AvatarPreviewRendererPreviewSurface) CACHE.get(var0);
        return var1 != null && var1.ready;
    }

    public static boolean hasPendingWork() {
        return !PENDING.isEmpty() || !PRELOAD.isEmpty();
    }
}
