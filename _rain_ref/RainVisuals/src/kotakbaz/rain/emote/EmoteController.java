package kotakbaz.rain.emote;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;

import kotakbaz.rain.mixin.GameRendererAccessor;
import kotakbaz.rain.render.ui.EmotePreviewRenderer;
import kotakbaz.rain.render.ui.GuiRenderTargets;
import kotakbaz.rain.social.emote.EmoteCatalog;
import kotakbaz.rain.social.emote.EmoteSyncService;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.fog.FogRenderer.FogType;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class EmoteController {
    private static long nextRescanAtMillis;
    private static final long RESCAN_INTERVAL_MILLIS = 700L;
    private static final int PREVIEW_SIZE = 768;
    private static final int MAX_SLOTS = 8;
    private static NativeImageBackedTexture mannequinTexture;
    private static List<EmoteControllerSlot> slots;
    private static final float MANNEQUIN_SCALE = 38.0F;
    static final Logger LOGGER;
    private static final int SUPERSAMPLE_SCALE = 8;
    private static final Map<String, EmoteControllerPreviewSurface> SURFACES;
    static final Map<String, Integer> PREVIEW_FRAME_OVERRIDES;
    private static final Identifier MANNEQUIN_TEXTURE;
    private static PlayerEntityModel mannequinModel;
    private static EmoteControllerCatalogSignature catalogSignature;
    private static final Map<String, EmoteControllerSlot> PENDING;
    private static final float MANNEQUIN_TILT_Y = 24.0F;
    private static final int LOGICAL_SIZE = 96;
    private static final float MANNEQUIN_PIVOT_Y = -1.0625F;
    static int surfaceSequence;
    static final Map<String, String> RUSSIAN_TITLES;
    private static final float MANNEQUIN_TILT_X = -6.0F;

    public static void warmUp() {
        refreshCatalogIfNeeded();

        for (EmoteControllerSlot var1 : slots) {
            EmoteControllerPreviewSurface var2 =
                    (EmoteControllerPreviewSurface) SURFACES.get(var1.id());
            if (var2 == null || !var2.ready) {
                PENDING.putIfAbsent(var1.id(), var1);
            }
        }
    }

    private EmoteController() {}

    private static void refreshCatalogIfNeeded() {
        long var0 = System.currentTimeMillis();
        if (var0 >= nextRescanAtMillis) {
            nextRescanAtMillis = var0 + 700L;

            try {
                List var2 = EmoteCatalog.availableFiles();
                EmoteControllerCatalogSignature var3 =
                        EmoteCatalog.hasRemoteCatalog()
                                ? EmoteControllerCatalogSignature.readFiles(var2)
                                : EmoteControllerCatalogSignature.read(emotesDirectory());
                if (var3.equals(catalogSignature)) {
                    return;
                }

                List<EmoteControllerSlot> var4 = new ArrayList<>();

                for (Path var6 : var3.files()) {
                    if (var4.size() >= 8) {
                        break;
                    }

                    try {
                        EmoteControllerPreviewPose var7 = EmoteControllerPreviewPose.read(var6);
                        String var8 = EmoteCatalog.emoteId(var6);
                        String var9 =
                                (var8 == null ? var6.toAbsolutePath().normalize().toString() : var8)
                                        + "@"
                                        + var3.fileStamp(var6);
                        String var10 = EmoteCatalog.displayName(var6);
                        var4.add(
                                new EmoteControllerSlot(
                                        var9,
                                        (String) var8,
                                        var6,
                                        var7,
                                        var10 == null ? var7.displayName() : var10));
                    } catch (Throwable var11) {
                        LOGGER.warn(
                                "Skipping invalid emote JSON preview {}: {}",
                                var6,
                                var11.getMessage());
                    }
                }

                clearSurfaces();
                slots = List.copyOf(var4);
                catalogSignature = var3;
                LOGGER.info(
                        "Loaded emote preview poses: count={}, files={}, remote={}",
                        new Object[] {slots.size(), var3.files(), EmoteCatalog.hasRemoteCatalog()});
            } catch (IOException var12) {
                LOGGER.warn("Could not scan local emotes for previews", var12);
            }
        }
    }

    private static void renderSnapshot(
            EmoteControllerSlot var0,
            EmoteControllerPreviewSurface var1,
            MinecraftClient var2,
            GameRendererAccessor var3,
            GuiRenderer var4,
            GpuBufferSlice var5) {
        DrawContext var6 = new DrawContext(var2, var3.rain$getGuiState(), 96, 96);
        GpuBufferSlice var7 = RenderSystem.getProjectionMatrixBuffer();
        ProjectionType var8 = RenderSystem.getProjectionType();
        EmoteControllerPreviewGlState var9 = EmoteControllerPreviewGlState.capture();

        try {
            PlayerEntityModel var10 = mannequin(var2);
            Identifier var11 = mannequinTexture(var2);
            if (var10 != null && var11 != null) {
                var10.resetTransforms();
                var10.setVisible(true);
                hideOuterLayers(var10);
                var0.pose().applyTo(var10);
                var1.target.clearAllTextures();
                GuiRenderTargets.renderInto(
                        var1.target,
                        768,
                        768,
                        8,
                        () -> {
                            var6.addPlayerSkin(
                                    var10, var11, 38.0F, -6.0F, 24.0F, -1.0625F, 0, 0, 96, 96);
                            var4.render(var5);
                        });
                generateMipmaps(var1.textureId);
                var1.ready = true;
                LOGGER.info(
                        "Rendered emote mannequin preview: id={}, frame={}, texture={}",
                        new Object[] {var0.id(), var0.pose().frame(), var1.textureId});
                return;
            }
        } catch (Throwable var15) {
            LOGGER.warn("Could not render emote preview {}", var0.id(), var15);
            return;
        } finally {
            RenderSystem.setProjectionMatrix(var7, var8);
            var9.restore();
        }
    }

    private static Path emotesDirectory() {
        return MinecraftClient.getInstance()
                .runDirectory
                .toPath()
                .resolve("rain")
                .resolve("emotes");
    }

    public static String slotName(int var0) {
        return var0 >= 0 && var0 < slots.size()
                ? ((EmoteControllerSlot) slots.get(var0)).displayName()
                : "";
    }

    public static boolean playSlot(int var0) {
        if (var0 >= 0 && var0 < slots.size()) {
            EmoteControllerSlot var1 = (EmoteControllerSlot) slots.get(var0);
            boolean var2 = EmotePlayer.play(var1.jsonFile());
            if (var2 && var1.remoteEmoteId() != null) {
                EmoteSyncService.onLocalEmoteStarted(var1.remoteEmoteId());
            }

            return var2;
        } else {
            return false;
        }
    }

    public static void stopActiveEmote() {
        EmotePlayer.stop();
        EmoteSyncService.onLocalEmoteStopped();
    }

    private static void clearSurfaces() {
        PENDING.clear();

        for (EmoteControllerPreviewSurface var1 : SURFACES.values()) {
            var1.close();
        }

        SURFACES.clear();
    }

    private static void generateMipmaps(int var0) {
        int var1 = GL11.glGetInteger(34016);
        GlStateManager._activeTexture(33984);
        int var2 = GL11.glGetInteger(32873);

        try {
            GlStateManager._bindTexture(var0);
            GL30.glGenerateMipmap(3553);
        } finally {
            GlStateManager._bindTexture(var2);
            GlStateManager._activeTexture(var1);
        }
    }

    public static void drawSlot(
            int var0,
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11,
            float var12,
            float var13) {
        if (var0 >= 0
                && var0 < slots.size()
                && !(var3 <= 1.0F)
                && !(var4 <= 1.0F)
                && !(var13 <= 0.01F)) {
            EmoteControllerSlot var14 = (EmoteControllerSlot) slots.get(var0);
            EmoteControllerPreviewSurface var15 =
                    (EmoteControllerPreviewSurface) SURFACES.get(var14.id());
            if (var15 != null && var15.ready) {
                EmotePreviewRenderer.drawClippedToSector(
                        var15.textureId,
                        var1 - var3 * 0.5F,
                        var2 - var4 * 0.5F,
                        var3,
                        var4,
                        var5,
                        var6,
                        var7,
                        var8,
                        var9,
                        var10,
                        var11,
                        var12,
                        var13);
            } else {
                PENDING.putIfAbsent(var14.id(), var14);
            }
        }
    }

    public static void configureLinearFiltering(int var0) {
        int var1 = GL11.glGetInteger(34016);
        GlStateManager._activeTexture(33984);
        int var2 = GL11.glGetInteger(32873);

        try {
            GlStateManager._bindTexture(var0);
            GlStateManager._texParameter(3553, 10241, 9987);
            GlStateManager._texParameter(3553, 10240, 9729);
            GlStateManager._texParameter(3553, 10242, 33071);
            GlStateManager._texParameter(3553, 10243, 33071);
        } finally {
            GlStateManager._bindTexture(var2);
            GlStateManager._activeTexture(var1);
        }
    }

    public static boolean hasPendingWork() {
        return !PENDING.isEmpty();
    }

    public static void beginFrame() {
        refreshCatalogIfNeeded();
    }

    private static void hideOuterLayers(PlayerEntityModel var0) {
        var0.hat.visible = false;
        var0.jacket.visible = false;
        var0.leftSleeve.visible = false;
        var0.rightSleeve.visible = false;
        var0.leftPants.visible = false;
        var0.rightPants.visible = false;
    }

    private static Identifier mannequinTexture(MinecraftClient var0) {
        if (mannequinTexture != null) {
            return MANNEQUIN_TEXTURE;
        }

        NativeImage var1 = new NativeImage(64, 64, false);
        int var2 = -4407612;

        for (int var3 = 0; var3 < 64; var3++) {
            for (int var4 = 0; var4 < 64; var4++) {
                var1.setColor(var3, var4, var2);
            }
        }

        mannequinTexture = new NativeImageBackedTexture(() -> "rain_emote_preview_mannequin", var1);
        var0.getTextureManager().registerTexture(MANNEQUIN_TEXTURE, mannequinTexture);
        return MANNEQUIN_TEXTURE;
    }

    public static int slotCount() {
        return slots.size();
    }

    public static void renderQueued() {
        refreshCatalogIfNeeded();
        if (!PENDING.isEmpty()) {
            MinecraftClient var0 = MinecraftClient.getInstance();
            if (var0.gameRenderer != null
                    && var0.gameRenderer instanceof GameRendererAccessor var1) {
                EmoteControllerSlot var6 = (EmoteControllerSlot) PENDING.values().iterator().next();
                PENDING.remove(var6.id());
                EmoteControllerPreviewSurface var3 =
                        (EmoteControllerPreviewSurface)
                                SURFACES.computeIfAbsent(
                                        var6.id(),
                                        (java.util.function.Function<
                                                        String, EmoteControllerPreviewSurface>)
                                                EmoteControllerPreviewSurface::new);
                if (!var3.ready) {
                    GuiRenderer var4 = var1.rain$getGuiRenderer();
                    GpuBufferSlice var5 = var1.rain$getFogRenderer().getFogBuffer(FogType.NONE);
                    renderSnapshot(var6, var3, var0, var1, var4, var5);
                }
            }
        }
    }

    private static PlayerEntityModel mannequin(MinecraftClient var0) {
        if (mannequinModel == null) {
            mannequinModel =
                    new PlayerEntityModel(
                            var0.getLoadedEntityModels().getModelPart(EntityModelLayers.PLAYER),
                            false);
        }

        return mannequinModel;
    }

    static {
        LOGGER = LoggerFactory.getLogger("Rain Emote Preview");
        MANNEQUIN_TEXTURE = Identifier.of("rain", "dynamic/emote_preview_mannequin");
        RUSSIAN_TITLES =
                Map.of(
                        "boogie down",
                        "Буги-даун",
                        "get griddy",
                        "Гридди",
                        "slick back",
                        "Слик-бэк");
        PREVIEW_FRAME_OVERRIDES = Map.of("fortnite-dance.json", 96);
        SURFACES = new LinkedHashMap();
        PENDING = new LinkedHashMap();
        slots = List.of();
        catalogSignature = EmoteControllerCatalogSignature.empty();
    }
}
