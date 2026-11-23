package kotakbaz.rain.avatar;

import com.mojang.blaze3d.buffers.GpuBufferSlice;

import kotakbaz.rain.compat.ReflectionNames;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class AvatarManager {
    private static Method figuraUserDataGetAvatarMethod;
    private static final long PREVIEW_RETRY_DELAY_MILLIS = 5000L;
    private static Method figuraAvatarTickMethod;
    private static Field figuraLoadedUsersField;
    private static volatile String applyingAvatarId;
    private static final AtomicInteger PREVIEW_GENERATION;
    private static volatile String appliedAvatarId;
    private static final long PREVIEW_FADE_IN_MILLIS = 180L;
    private static Constructor<?> figuraUserDataConstructor;
    private static volatile String status;
    private static final Logger LOGGER;
    private static final AtomicInteger APPLY_GENERATION;
    private static Method figuraUserDataClearMethod;
    private static final long PREVIEW_LOAD_TIMEOUT_MILLIS = 30000L;
    private static final AtomicBoolean APPLYING = new AtomicBoolean(false);
    private static final Map<String, AvatarManagerPreview> PREVIEWS = new ConcurrentHashMap();
    private static Method figuraLoadAvatarMethod;
    private static final int MAX_PREVIEW_ATTEMPTS = 3;
    private static Field figuraFetchedUsersField;

    private static boolean renderPreviewInternal(
            String var0,
            DrawContext var1,
            GuiRenderer var2,
            GpuBufferSlice var3,
            int var4,
            int var5,
            int var6,
            int var7,
            int var8,
            float var9,
            float var10,
            ClientPlayerEntity var11,
            boolean var12) {
        String var13 = normalizeAvatarId(var0);
        if (var1 != null
                && var2 != null
                && var3 != null
                && preparePreview(var13, var11) == AvatarManagerPreviewStatus.READY) {
            AvatarManagerPreview var14 = (AvatarManagerPreview) PREVIEWS.get(var13);
            return var14 != null && var14.userData != null
                    ? renderWithTemporaryUserData(
                            var11.getUuid(),
                            var14.userData,
                            () -> {
                                tickPreviewAvatar(var14, false);
                                freezePreviewAnimations(var14);
                                setPreviewOpacity(
                                        var14.avatar, var12 ? previewFadeProgress(var14) : 1.0F);
                                InventoryScreen.drawEntity(
                                        var1, var4, var5, var6, var7, var8, 0.0625F, var9, var10,
                                        var11);
                                var2.render(var3);
                            })
                    : false;
        } else {
            return false;
        }
    }

    private static void updatePreviewState(AvatarManagerPreview var0) {
        if (var0.loading
                && var0.requestedAtMillis > 0L
                && System.currentTimeMillis() - var0.requestedAtMillis > 30000L) {
            failPreview(var0, "Figura avatar loading timed out", null);
        } else {
            Object var1 = var0.userData;
            if (var0.loading && var1 != null && figuraUserDataGetAvatarMethod != null) {
                try {
                    Object var2 = figuraUserDataGetAvatarMethod.invoke(var1);
                    if (var2 == null) {
                        return;
                    }

                    boolean var3 = true;

                    try {
                        Field var4 = var2.getClass().getField("loaded");
                        var3 = var4.getBoolean(var2);
                    } catch (Throwable var5) {
                    }

                    if (var3) {
                        var0.avatar = var2;
                        var0.loading = false;
                        var0.ready = true;
                        var0.failed = false;
                        var0.lastTick = 0L;
                        var0.readyAtMillis = System.currentTimeMillis();
                        LOGGER.info(
                                "Figura preview is ready: id={}, avatarClass={}, generation={}, duration={}ms",
                                new Object[] {
                                    var0.avatarId,
                                    var2.getClass().getName(),
                                    var0.generation,
                                    var0.readyAtMillis - var0.requestedAtMillis
                                });
                    }
                } catch (Throwable var6) {
                    failPreview(var0, "reading Figura avatar state failed", var6);
                }
            }
        }
    }

    public static boolean canRetryPreview(String var0) {
        String var1 = normalizeAvatarId(var0);
        AvatarManagerPreview var2 = var1 == null ? null : (AvatarManagerPreview) PREVIEWS.get(var1);
        return var2 != null && var2.failed && var2.attempts < 3;
    }

    private static boolean renderWithTemporaryUserData(
            UUID var0, Object var1, AvatarManagerThrowingRunnable var2) {
        if (var0 != null
                && var1 != null
                && figuraLoadedUsersField != null
                && figuraFetchedUsersField != null) {
            try {
                Map var3 = (Map) figuraLoadedUsersField.get(null);
                Set var4 = (Set) figuraFetchedUsersField.get(null);
                Object var5 = var3.put(var0, var1);
                boolean var6 = var4.contains(var0);
                var4.add(var0);

                try {
                    var2.run();
                } finally {
                    if (var5 == null) {
                        var3.remove(var0);
                    } else {
                        var3.put(var0, var5);
                    }

                    if (!var6) {
                        var4.remove(var0);
                    }
                }

                return true;
            } catch (Throwable var11) {
                return false;
            }
        } else {
            return false;
        }
    }

    private static boolean isSafeAvatarId(String var0) {
        return var0 != null
                && !var0.isBlank()
                && !var0.contains("/")
                && !var0.contains("\\")
                && !".".equals(var0)
                && !"..".equals(var0);
    }

    public static void clearPreviewCache() {
        int var0 = PREVIEW_GENERATION.incrementAndGet();
        LOGGER.info(
                "Clearing Figura preview cache: previews={}, generation={}", PREVIEWS.size(), var0);

        for (AvatarManagerPreview var2 : PREVIEWS.values()) {
            clearUserData(var2.userData);
        }

        PREVIEWS.clear();
        AvatarPreviewRenderer.clearCache();
    }

    private static void freezePreviewAnimations(AvatarManagerPreview var0) {
        Object var1 = var0.avatar;
        if (var1 != null && !var0.animationsFrozen) {
            try {
                var1.getClass().getMethod("clearAnimations").invoke(var1);
                if (var1.getClass().getField("animations").get(var1) instanceof Map var3) {
                    for (Object var5 : var3.values()) {
                        if (var5 != null) {
                            var5.getClass().getMethod("stop").invoke(var5);
                        }
                    }
                }
            } catch (Throwable var9) {
            } finally {
                var0.animationsFrozen = true;
            }
        }
    }

    public static boolean isFiguraLoaded() {
        try {
            FabricLoader var0 = FabricLoader.getInstance();
            return var0.isModLoaded("figura_model_runtime") || var0.isModLoaded("figura");
        } catch (Throwable var1) {
            return false;
        }
    }

    private static void detachLocalUserData(Class<?> var0, UUID var1) {
        if (var1 != null) {
            try {
                Field var2 = ReflectionNames.getDeclaredField(var0, "LOADED_USERS");
                Field var3 = ReflectionNames.getDeclaredField(var0, "FETCHED_USERS");
                var2.setAccessible(true);
                var3.setAccessible(true);
                ((Map) var2.get(null)).remove(var1);
                ((Set) var3.get(null)).add(var1);
            } catch (Throwable var4) {
            }
        }
    }

    private AvatarManager() {}

    private static float previewFadeProgress(AvatarManagerPreview var0) {
        return var0.readyAtMillis <= 0L
                ? 1.0F
                : Math.min(
                        1.0F, (float) (System.currentTimeMillis() - var0.readyAtMillis) / 180.0F);
    }

    public static boolean hasPreviewFailed(String var0) {
        String var1 = normalizeAvatarId(var0);
        AvatarManagerPreview var2 = var1 == null ? null : (AvatarManagerPreview) PREVIEWS.get(var1);
        return var2 != null && var2.failed;
    }

    public static void installAndApplyAsync(String var0) {
        String var1 = normalizeAvatarId(var0);
        if (!isSafeAvatarId(var1)) {
            LOGGER.warn("Rejected model apply request with invalid id: {}", var0);
        } else if (!APPLYING.compareAndSet(false, true)) {
            LOGGER.info(
                    "Ignored model apply request while another model is applying: requested={}, active={}",
                    var1,
                    applyingAvatarId);
        } else {
            int var2 = APPLY_GENERATION.incrementAndGet();
            long var3 = System.currentTimeMillis();
            applyingAvatarId = var1;
            status = var1 + "";
            LOGGER.info("Starting model installation and apply: id={}, generation={}", var1, var2);
            Thread var5 =
                    new Thread(
                            () -> {
                                try {
                                    AvatarInstaller.installBlocking(var1);
                                    Path var4 = installedAvatarPath(var1);
                                    if (var4 == null) {
                                        status = var1 + "";
                                        LOGGER.warn(
                                                "Installed model path is unavailable: id={}", var1);
                                        finishApply(var2);
                                        return;
                                    }

                                    LOGGER.debug(
                                            "Model files are ready for apply: id={}, path={}",
                                            var1,
                                            var4);
                                    MinecraftClient var5x = MinecraftClient.getInstance();
                                    if (var5x == null) {
                                        status = "Minecraft is not ready";
                                        LOGGER.warn(
                                                "Minecraft is unavailable while applying model: id={}",
                                                var1);
                                        finishApply(var2);
                                        return;
                                    }

                                    var5x.execute(
                                            () -> {
                                                try {
                                                    if (var2 != APPLY_GENERATION.get()) {
                                                        LOGGER.debug(
                                                                "Discarded stale model apply task: id={}, generation={}",
                                                                var1,
                                                                var2);
                                                        return;
                                                    }

                                                    if (!isFiguraLoaded()) {
                                                        status = "Model runtime is not loaded";
                                                        LOGGER.warn(
                                                                "Figura runtime is not loaded while applying model: id={}",
                                                                var1);
                                                        return;
                                                    }

                                                    boolean var5xx = applyLocalAvatar(var4);
                                                    if (var5xx) {
                                                        appliedAvatarId = var1;
                                                        status = var1 + "";
                                                        LOGGER.info(
                                                                "Model applied successfully: id={}, generation={}, duration={}ms",
                                                                new Object[] {
                                                                    var1,
                                                                    var2,
                                                                    System.currentTimeMillis()
                                                                            - var3
                                                                });
                                                    } else {
                                                        status = var1 + "";
                                                        LOGGER.error(
                                                                "Figura rejected model apply: id={}, path={}, generation={}, duration={}ms",
                                                                new Object[] {
                                                                    var1,
                                                                    var4,
                                                                    var2,
                                                                    System.currentTimeMillis()
                                                                            - var3
                                                                });
                                                    }
                                                } finally {
                                                    finishApply(var2);
                                                }
                                            });
                                } catch (Throwable var6) {
                                    if (var2 == APPLY_GENERATION.get()) {
                                        status = var6.getClass().getSimpleName() + "";
                                    }

                                    LOGGER.error(
                                            "Model installation or apply failed: id={}, generation={}, duration={}ms",
                                            new Object[] {
                                                var1, var2, System.currentTimeMillis() - var3, var6
                                            });
                                    finishApply(var2);
                                }
                            },
                            "Rain-Figura-Avatar-Apply");
            var5.setDaemon(true);
            var5.start();
        }
    }

    private static void resetPanic(Class<?> var0) {
        try {
            Field var1 = ReflectionNames.getDeclaredField(var0, "panic");
            var1.setAccessible(true);
            if (!Modifier.isStatic(var1.getModifiers())) {
                return;
            }

            Class var2 = var1.getType();
            if (var2 == boolean.class || var2 == Boolean.class) {
                var1.setBoolean(null, false);
                return;
            }

            if (var1.get(null) instanceof AtomicBoolean var4) {
                var4.set(false);
            }
        } catch (Throwable var5) {
        }
    }

    private static void failPreview(AvatarManagerPreview var0, String var1, Throwable var2) {
        var0.loading = false;
        var0.ready = false;
        var0.failed = true;
        var0.failedAtMillis = System.currentTimeMillis();
        clearUserData(var0.userData);
        var0.userData = null;
        var0.avatar = null;
        long var3 =
                var0.requestedAtMillis <= 0L
                        ? 0L
                        : System.currentTimeMillis() - var0.requestedAtMillis;
        if (var2 == null) {
            LOGGER.warn(
                    "Figura preview preparation failed: id={}, phase={}, generation={}, duration={}ms",
                    new Object[] {var0.avatarId, var1, var0.generation, var3});
        } else {
            LOGGER.error(
                    "Figura preview preparation failed: id={}, phase={}, generation={}, duration={}ms",
                    new Object[] {var0.avatarId, var1, var0.generation, var3, var2});
        }
    }

    private static void tickPreviewAvatar(AvatarManagerPreview var0, boolean var1) {
        Object var2 = var0.avatar;
        if (var2 != null && figuraAvatarTickMethod != null) {
            long var3 = System.currentTimeMillis();
            if (var1 || var3 - var0.lastTick >= 50L) {
                try {
                    figuraAvatarTickMethod.invoke(var2);
                    var0.lastTick = var3;
                } catch (Throwable var6) {
                }
            }
        }
    }

    private static String normalizeAvatarId(String var0) {
        if (var0 == null) {
            return null;
        }

        String var1 = var0.trim();
        return var1.isEmpty() ? null : var1;
    }

    public static boolean renderPreview(
            String var0,
            DrawContext var1,
            GuiRenderer var2,
            GpuBufferSlice var3,
            int var4,
            int var5,
            int var6,
            int var7,
            int var8,
            float var9,
            float var10,
            ClientPlayerEntity var11) {
        return renderPreviewInternal(
                var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, true);
    }

    private static synchronized void ensurePreviewReflection() throws Exception {
        if (figuraUserDataConstructor == null) {
            Class var0 = Class.forName("other.figura.avatar.UserData");
            Class var1 = Class.forName("other.figura.avatar.local.LocalAvatarLoader");
            Class var2 = Class.forName("other.figura.avatar.AvatarManager");
            figuraUserDataConstructor = var0.getConstructor(UUID.class);
            figuraLoadAvatarMethod = var1.getDeclaredMethod("loadAvatar", Path.class, var0);
            figuraUserDataGetAvatarMethod = var0.getMethod("getMainAvatar");
            figuraUserDataClearMethod = var0.getMethod("clear");
            figuraLoadedUsersField = ReflectionNames.getDeclaredField(var2, "LOADED_USERS");
            figuraFetchedUsersField = ReflectionNames.getDeclaredField(var2, "FETCHED_USERS");

            try {
                figuraAvatarTickMethod =
                        Class.forName("other.figura.avatar.Avatar").getMethod("tick");
            } catch (Throwable var4) {
                figuraAvatarTickMethod = null;
            }

            figuraLoadAvatarMethod.setAccessible(true);
            figuraLoadedUsersField.setAccessible(true);
            figuraFetchedUsersField.setAccessible(true);
            LOGGER.info(
                    "Figura preview reflection initialized: userData={}, loader={}, manager={}, tickMethod={}",
                    new Object[] {
                        var0.getName(),
                        var1.getName(),
                        var2.getName(),
                        figuraAvatarTickMethod == null
                                ? "unavailable"
                                : figuraAvatarTickMethod.toGenericString()
                    });
        }
    }

    public static boolean renderPreviewStatic(
            String var0,
            DrawContext var1,
            GuiRenderer var2,
            GpuBufferSlice var3,
            int var4,
            int var5,
            int var6,
            int var7,
            int var8,
            float var9,
            float var10,
            ClientPlayerEntity var11) {
        return renderPreviewInternal(
                var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, false);
    }

    private static Path installedAvatarPath(String var0) {
        String var1 = normalizeAvatarId(var0);
        if (!isSafeAvatarId(var1)) {
            return null;
        }

        Path var2 = AvatarInstaller.avatarsDirectory();
        if (var2 == null) {
            return null;
        }

        Path var3 = var2.resolve(var1).normalize();
        return var3.startsWith(var2)
                        && Files.isRegularFile(var3.resolve("avatar.json"), new LinkOption[0])
                ? var3
                : null;
    }

    public static AvatarManagerPreviewStatus preparePreview(String var0, ClientPlayerEntity var1) {
        String var2 = normalizeAvatarId(var0);
        if (isSafeAvatarId(var2) && var1 != null && isFiguraLoaded()) {
            AvatarManagerPreview var3 =
                    (AvatarManagerPreview)
                            PREVIEWS.computeIfAbsent(var2, var0x -> new AvatarManagerPreview());
            requestPreview(var2, var3, var1.getUuid());
            updatePreviewState(var3);
            if (var3.ready && var3.userData != null) {
                return AvatarManagerPreviewStatus.READY;
            } else {
                return var3.failed
                        ? AvatarManagerPreviewStatus.FAILED
                        : AvatarManagerPreviewStatus.LOADING;
            }
        } else {
            return AvatarManagerPreviewStatus.UNAVAILABLE;
        }
    }

    private static boolean invokeAvatarLoad(Method var0, Object... var1) {
        try {
            var0.setAccessible(true);
            LOGGER.debug(
                    "Invoking Figura model loader: method={}, args={}",
                    var0.toGenericString(),
                    Arrays.toString(var1));
            boolean var3 = !(var0.invoke(null, var1) instanceof Boolean var4 && !var4);
            if (var3) {
                LOGGER.info(
                        "Figura model loader invocation succeeded: method={}",
                        var0.toGenericString());
            } else {
                LOGGER.warn(
                        "Figura model loader returned false: method={}", var0.toGenericString());
            }

            return var3;
        } catch (Throwable var5) {
            LOGGER.error(
                    "Figura model loader invocation failed: method={}",
                    var0.toGenericString(),
                    var5);
            return false;
        }
    }

    private static void finishApply(int var0) {
        if (var0 == APPLY_GENERATION.get()) {
            applyingAvatarId = "";
            APPLYING.set(false);
        }
    }

    private static void clearUserData(Object var0) {
        if (var0 != null && figuraUserDataClearMethod != null) {
            try {
                figuraUserDataClearMethod.invoke(var0);
            } catch (Throwable var2) {
            }
        }
    }

    private static void loadPreviewOnClientThread(AvatarManagerPreview var0, Path var1, UUID var2) {
        try {
            LOGGER.debug(
                    "Initializing Figura preview loader: id={}, path={}, player={}",
                    new Object[] {var0.avatarId, var1, var2});
            ensurePreviewReflection();
            Object var3 = figuraUserDataConstructor.newInstance(var2);
            figuraLoadAvatarMethod.invoke(null, var1, var3);
            LOGGER.debug(
                    "Figura accepted preview load request: id={}, userDataClass={}",
                    var0.avatarId,
                    var3.getClass().getName());
            if (var0.generation != PREVIEW_GENERATION.get()) {
                clearUserData(var3);
                failPreview(var0, "preview generation changed", null);
                return;
            }

            var0.userData = var3;
        } catch (Throwable var4) {
            failPreview(var0, "Figura loader invocation failed", var4);
        }
    }

    private static void requestPreview(String var0, AvatarManagerPreview var1, UUID var2) {
        long var3 = System.currentTimeMillis();
        if (!var1.ready
                && !var1.loading
                && (!var1.failed || var1.attempts < 3 && var3 - var1.failedAtMillis >= 5000L)) {
            synchronized (var1) {
                var3 = System.currentTimeMillis();
                if (var1.ready
                        || var1.loading
                        || var1.failed
                                && (var1.attempts >= 3 || var3 - var1.failedAtMillis < 5000L)) {
                    return;
                }

                var1.loading = true;
                var1.failed = false;
                var1.attempts++;
                var1.generation = PREVIEW_GENERATION.get();
                var1.avatarId = var0;
                var1.requestedAtMillis = var3;
            }

            LOGGER.info(
                    "Starting Figura preview preparation: id={}, generation={}, attempt={}, player={}",
                    new Object[] {var0, var1.generation, var1.attempts, var2});
            Thread var5 =
                    new Thread(
                            () -> {
                                try {
                                    AvatarInstaller.installBlocking(var0);
                                    Path var3x = installedAvatarPath(var0);
                                    if (var3x == null) {
                                        failPreview(
                                                var1, "installed model path was not found", null);
                                        return;
                                    }

                                    LOGGER.debug(
                                            "Preview model files are ready: id={}, path={}",
                                            var0,
                                            var3x);
                                    MinecraftClient var4 = MinecraftClient.getInstance();
                                    if (var4 == null) {
                                        failPreview(var1, "Minecraft is unavailable", null);
                                        return;
                                    }

                                    LOGGER.debug(
                                            "Scheduling preview load on the client thread: id={}",
                                            var0);
                                    var4.execute(
                                            () -> loadPreviewOnClientThread(var1, var3x, var2));
                                } catch (Throwable var5x) {
                                    failPreview(var1, "installation failed", var5x);
                                }
                            },
                            var0 + "");
            var5.setDaemon(true);
            var5.start();
        }
    }

    public static boolean isApplyingAnyAvatar() {
        return APPLYING.get();
    }

    private static boolean clearLocalAvatar() {
        try {
            Class var0 = Class.forName("other.figura.avatar.AvatarManager");
            MinecraftClient var1 = MinecraftClient.getInstance();
            UUID var2 = var1.player == null ? null : var1.player.getUuid();
            Method var3 = findExactMethod(var0, "loadLocalAvatar", Path.class);
            if (var3 != null && invokeAvatarLoad(var3, (Object) null)) {
                detachLocalUserData(var0, var2);
                return true;
            }

            if (var2 == null) {
                return false;
            }

            Method var4 = findExactMethod(var0, "clearAvatars", UUID.class);
            if (var4 != null && invokeAvatarLoad(var4, var2)) {
                detachLocalUserData(var0, var2);
                return true;
            }
        } catch (Throwable var5) {
        }

        return false;
    }

    public static boolean isApplied(String var0) {
        String var1 = normalizeAvatarId(var0);
        return var1 != null && var1.equals(appliedAvatarId);
    }

    private static void setPreviewOpacity(Object var0, float var1) {
        if (var0 != null) {
            try {
                Object var2 = var0.getClass().getField("renderer").get(var0);
                if (var2 == null) {
                    return;
                }

                Object var3 = var2.getClass().getField("root").get(var2);
                if (var3 != null) {
                    var3.getClass().getMethod("setOpacity", Float.class).invoke(var3, var1);
                }
            } catch (Throwable var4) {
            }
        }
    }

    public static boolean isApplying(String var0) {
        String var1 = normalizeAvatarId(var0);
        return var1 != null && var1.equals(applyingAvatarId) && APPLYING.get();
    }

    public static void installAndApplyCosmeticsAsync(Collection<String> var0) {
        ArrayList var1 = new ArrayList();

        for (String var3 : var0) {
            String var4 = normalizeAvatarId(var3);
            if (isSafeAvatarId(var4)) {
                var1.add(var4);
            }
        }

        if (!var1.isEmpty() && APPLYING.compareAndSet(false, true)) {
            int var6 = APPLY_GENERATION.incrementAndGet();
            long var7 = System.currentTimeMillis();
            applyingAvatarId = "rain-cosmetics";
            status = "Installing cosmetics";
            LOGGER.info(
                    "Starting cosmetics installation and apply: ids={}, generation={}", var1, var6);
            Thread var5 =
                    new Thread(
                            () -> {
                                try {
                                    String var4x = AvatarInstaller.installCombinedCosmetics(var1);
                                    Path var5x = installedAvatarPath(var4x);
                                    if (var5x == null) {
                                        status = "Cosmetic files not found";
                                        LOGGER.warn(
                                                "Combined cosmetics path is unavailable: id={}, selected={}",
                                                var4x,
                                                var1);
                                        finishApply(var6);
                                        return;
                                    }

                                    LOGGER.debug(
                                            "Combined cosmetics files are ready: id={}, path={}",
                                            var4x,
                                            var5x);
                                    MinecraftClient var6x = MinecraftClient.getInstance();
                                    if (var6x == null) {
                                        status = "Minecraft is not ready";
                                        LOGGER.warn(
                                                "Minecraft is unavailable while applying cosmetics: id={}",
                                                var4x);
                                        finishApply(var6);
                                        return;
                                    }

                                    var6x.execute(
                                            () -> {
                                                try {
                                                    if (var6 != APPLY_GENERATION.get()) {
                                                        LOGGER.debug(
                                                                "Discarded stale cosmetics apply task: id={}, generation={}",
                                                                var4x,
                                                                var6);
                                                        return;
                                                    }

                                                    if (!isFiguraLoaded()) {
                                                        status = "Model runtime is not loaded";
                                                        LOGGER.warn(
                                                                "Figura runtime is not loaded while applying cosmetics: id={}",
                                                                var4x);
                                                        return;
                                                    }

                                                    boolean var5xx = applyLocalAvatar(var5x);
                                                    if (var5xx) {
                                                        appliedAvatarId = var4x;
                                                        status = "Cosmetics applied";
                                                        LOGGER.info(
                                                                "Cosmetics applied successfully: id={}, generation={}, duration={}ms",
                                                                new Object[] {
                                                                    var4x,
                                                                    var6,
                                                                    System.currentTimeMillis()
                                                                            - var7
                                                                });
                                                    } else {
                                                        status = "Failed to apply cosmetics";
                                                        LOGGER.error(
                                                                "Figura rejected cosmetics apply: id={}, path={}, generation={}, duration={}ms",
                                                                new Object[] {
                                                                    var4x,
                                                                    var5x,
                                                                    var6,
                                                                    System.currentTimeMillis()
                                                                            - var7
                                                                });
                                                    }
                                                } finally {
                                                    finishApply(var6);
                                                }
                                            });
                                } catch (Throwable var7x) {
                                    if (var6 == APPLY_GENERATION.get()) {
                                        status = var7x.getClass().getSimpleName() + "";
                                    }

                                    LOGGER.error(
                                            "Cosmetics installation or apply failed: ids={}, generation={}, duration={}ms",
                                            new Object[] {
                                                var1, var6, System.currentTimeMillis() - var7, var7x
                                            });
                                    finishApply(var6);
                                }
                            },
                            "Rain-Figura-Cosmetics-Apply");
            var5.setDaemon(true);
            var5.start();
        } else {
            LOGGER.info(
                    "Ignored cosmetics apply request: selected={}, active={}",
                    var1,
                    APPLYING.get() ? applyingAvatarId : "none");
        }
    }

    public static String status() {
        return status;
    }

    public static void removeAppliedAvatar() {
        APPLY_GENERATION.incrementAndGet();
        applyingAvatarId = "";
        appliedAvatarId = "";
        APPLYING.set(false);
        MinecraftClient var0 = MinecraftClient.getInstance();
        if (var0 == null) {
            status = "Minecraft is not ready";
        } else {
            Runnable var1 =
                    () -> {
                        if (!isFiguraLoaded()) {
                            status = "Model removed";
                        } else {
                            if (clearLocalAvatar()) {
                                status = "Model removed";
                            } else {
                                status = "Failed to remove model";
                            }
                        }
                    };
            if (var0.isOnThread()) {
                var1.run();
            } else {
                var0.execute(var1);
            }
        }
    }

    private static Method findExactMethod(Class<?> var0, String var1, Class<?>... var2) {
        try {
            Method var3 = var0.getDeclaredMethod(var1, var2);
            return Modifier.isStatic(var3.getModifiers()) ? var3 : null;
        } catch (Throwable var4) {
            return null;
        }
    }

    private static boolean applyLocalAvatar(Path var0) {
        try {
            Class var1 = Class.forName("other.figura.avatar.AvatarManager");
            LOGGER.debug(
                    "Resolving Figura local model loader: manager={}, path={}",
                    var1.getName(),
                    var0);
            resetPanic(var1);
            Method var2 = findExactMethod(var1, "loadLocalAvatar", Path.class);
            if (var2 != null && invokeAvatarLoad(var2, var0)) {
                return true;
            }

            Method var3 = findExactMethod(var1, "loadLocalAvatar", String.class, Path.class);
            if (var3 != null && invokeAvatarLoad(var3, var0.getFileName().toString(), var0)) {
                return true;
            }

            Method var4 = findExactMethod(var1, "loadLocalAvatar", Path.class, boolean.class);
            if (var4 != null && invokeAvatarLoad(var4, var0, true)) {
                return true;
            }

            for (Method var8 : var1.getDeclaredMethods()) {
                String var9 = var8.getName().toLowerCase(Locale.ROOT);
                if ((var8.getName().equals("loadLocalAvatar") || var9.contains("loadlocalavatar"))
                        && Modifier.isStatic(var8.getModifiers())) {
                    Class[] var10 = var8.getParameterTypes();
                    if (var10.length == 1
                            && Path.class.isAssignableFrom(var10[0])
                            && invokeAvatarLoad(var8, var0)) {
                        return true;
                    }

                    if (var10.length == 2
                            && var10[0] == String.class
                            && Path.class.isAssignableFrom(var10[1])
                            && invokeAvatarLoad(var8, var0.getFileName().toString(), var0)) {
                        return true;
                    }

                    if (var10.length == 2
                            && Path.class.isAssignableFrom(var10[0])
                            && (var10[1] == boolean.class || var10[1] == Boolean.class)
                            && invokeAvatarLoad(var8, var0, true)) {
                        return true;
                    }
                }
            }

            LOGGER.error("No compatible Figura local model loader accepted path: {}", var0);
        } catch (Throwable var11) {
            LOGGER.error(
                    "Failed to resolve or invoke Figura local model loader: path={}", var0, var11);
        }

        return false;
    }

    static {
        LOGGER = LoggerFactory.getLogger("Rain Figura Runtime");
        APPLY_GENERATION = new AtomicInteger();
        PREVIEW_GENERATION = new AtomicInteger();
        applyingAvatarId = "";
        appliedAvatarId = "";
        status = "";
    }
}
