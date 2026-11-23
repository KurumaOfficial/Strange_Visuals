package kotakbaz.rain.compat;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class ReflectionNames {
    private static final Map<String, Map<String, String>> names;
    private static final Map<String, Map<String, String>> originals;

    private ReflectionNames() {}

    private static void initialize() {
        init0();
        init1();
        init2();
    }

    private static void register(String var0, String var1, String var2) {
        ((Map) names.computeIfAbsent(var0, var0x -> new HashMap())).put(var1, var2);
        ((Map) originals.computeIfAbsent(var0, var0x -> new HashMap())).put(var2, var1);
    }

    private static boolean owned(Class<?> var0) {
        try {
            return Class.forName(var0.getName(), false, ReflectionNames.class.getClassLoader())
                    == var0;
        } catch (ClassNotFoundException var2) {
            return false;
        }
    }

    private static String translate(Class<?> var0, String var1, boolean var2) {
        if (var1 == null) {
            return null;
        } else if (var2) {
            String var4 = resolve(var0, var1, new HashSet());
            return var4 == null ? var1 : var4;
        } else {
            Map var3 = (Map) names.get(var0.getName());
            return var3 != null && owned(var0) ? (String) var3.getOrDefault(var1, var1) : var1;
        }
    }

    private static String resolve(Class<?> var0, String var1, Set<Class<?>> var2) {
        if (var0 != null && var2.add(var0)) {
            Map var3 = (Map) names.get(var0.getName());
            if (var3 != null && owned(var0) && var3.containsKey(var1)) {
                return (String) var3.get(var1);
            }

            try {
                var0.getDeclaredField(var1);
                return var1;
            } catch (NoSuchFieldException var9) {
                for (Class var7 : var0.getInterfaces()) {
                    String var8 = resolve(var7, var1, var2);
                    if (var8 != null) {
                        return var8;
                    }
                }

                return resolve(var0.getSuperclass(), var1, var2);
            }
        } else {
            return null;
        }
    }

    public static Field getDeclaredField(Class<?> var0, String var1) throws NoSuchFieldException {
        return var0.getDeclaredField(translate(var0, var1, false));
    }

    public static String getName(Field var0) {
        Class var1 = var0.getDeclaringClass();
        Map var2 = (Map) originals.get(var1.getName());
        return var2 != null && owned(var1)
                ? (String) var2.getOrDefault(var0.getName(), var0.getName())
                : var0.getName();
    }

    public static MethodHandle findGetter(Lookup var0, Class<?> var1, String var2, Class<?> var3)
            throws NoSuchFieldException, IllegalAccessException {
        return var0.findGetter(var1, translate(var1, var2, true), var3);
    }

    public static MethodHandle findSetter(Lookup var0, Class<?> var1, String var2, Class<?> var3)
            throws NoSuchFieldException, IllegalAccessException {
        return var0.findSetter(var1, translate(var1, var2, true), var3);
    }

    public static MethodHandle findStaticGetter(
            Lookup var0, Class<?> var1, String var2, Class<?> var3)
            throws NoSuchFieldException, IllegalAccessException {
        return var0.findStaticGetter(var1, translate(var1, var2, true), var3);
    }

    public static MethodHandle findStaticSetter(
            Lookup var0, Class<?> var1, String var2, Class<?> var3)
            throws NoSuchFieldException, IllegalAccessException {
        return var0.findStaticSetter(var1, translate(var1, var2, true), var3);
    }

    public static VarHandle findVarHandle(Lookup var0, Class<?> var1, String var2, Class<?> var3)
            throws NoSuchFieldException, IllegalAccessException {
        return var0.findVarHandle(var1, translate(var1, var2, true), var3);
    }

    public static VarHandle findStaticVarHandle(
            Lookup var0, Class<?> var1, String var2, Class<?> var3)
            throws NoSuchFieldException, IllegalAccessException {
        return var0.findStaticVarHandle(var1, translate(var1, var2, true), var3);
    }

    private static void init0() {
        register(
                "kotakbaz.rain.render.state.TextureBindingState",
                "previousBindings",
                "previousBindings");
        register("kotakbaz.rain.render.state.TextureBindingState", "touchedUnits", "touchedUnits");
        register(
                "kotakbaz.rain.render.exception.RenderErrorPrinter",
                "separateLine",
                "separateLine");
        register("kotakbaz.rain.emote.EmoteControllerPreviewSurface", "ready", "ready");
        register("kotakbaz.rain.render.texture.TextureDiskCache", "HEADER_BYTES", "HEADER_BYTES");
        register(
                "kotakbaz.rain.render.texture.TextureDiskCache",
                "FORMAT_VERSION",
                "FORMAT_VERSION");
        register(
                "kotakbaz.rain.render.texture.TextureDiskCache",
                "RENDERER_VERSION",
                "RENDERER_VERSION");
        register(
                "kotakbaz.rain.render.mesh.VertexFormatBuilder",
                "vertexElements",
                "vertexElements");
        register(
                "kotakbaz.rain.render.shader.ShaderSourceLoader",
                "glslContentGetter",
                "glslContentGetter");
        register(
                "kotakbaz.rain.render.shader.ShaderSourceLoader",
                "shaderLibraryContentGetter",
                "shaderLibraryContentGetter");
        register(
                "kotakbaz.rain.social.emote.EmoteSyncService",
                "START_RETRY_INTERVAL_MILLIS",
                "START_RETRY_INTERVAL_MILLIS");
        register("kotakbaz.rain.social.emote.EmoteSyncService", "UUID_PATTERN", "UUID_PATTERN");
        register(
                "kotakbaz.rain.social.emote.EmoteSyncService",
                "POLL_INTERVAL_MILLIS",
                "POLL_INTERVAL_MILLIS");
        register("kotakbaz.rain.social.emote.EmoteSyncService", "MAX_PLAYERS", "MAX_PLAYERS");
        register("kotakbaz.rain.social.emote.EmoteSyncService", "REMOTE", "REMOTE");
        register("kotakbaz.rain.social.emote.EmoteSyncService", "EXECUTOR", "EXECUTOR");
        register(
                "kotakbaz.rain.social.emote.EmoteSyncService",
                "EMOTE_ID_PATTERN",
                "EMOTE_ID_PATTERN");
        register("kotakbaz.rain.social.emote.EmoteSyncService", "lastPollAt", "lastPollAt");
        register("kotakbaz.rain.social.emote.EmoteSyncService", "LOGGER", "LOGGER");
        register(
                "kotakbaz.rain.social.emote.EmoteSyncService",
                "mutationInFlight",
                "mutationInFlight");
        register(
                "kotakbaz.rain.social.emote.EmoteSyncService",
                "RENEW_INTERVAL_MILLIS",
                "RENEW_INTERVAL_MILLIS");
        register("kotakbaz.rain.social.emote.EmoteSyncService", "localPlayback", "localPlayback");
        register(
                "kotakbaz.rain.social.emote.EmoteSyncService",
                "FAILURE_LOG_INTERVAL_MILLIS",
                "FAILURE_LOG_INTERVAL_MILLIS");
        register("kotakbaz.rain.social.emote.EmoteSyncService", "pollInFlight", "pollInFlight");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "figuraUserDataGetAvatarMethod",
                "figuraUserDataGetAvatarMethod");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "PREVIEW_RETRY_DELAY_MILLIS",
                "PREVIEW_RETRY_DELAY_MILLIS");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "figuraAvatarTickMethod",
                "figuraAvatarTickMethod");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "figuraLoadedUsersField",
                "figuraLoadedUsersField");
        register("kotakbaz.rain.avatar.AvatarManager", "applyingAvatarId", "applyingAvatarId");
        register("kotakbaz.rain.avatar.AvatarManager", "PREVIEW_GENERATION", "PREVIEW_GENERATION");
        register("kotakbaz.rain.avatar.AvatarManager", "appliedAvatarId", "appliedAvatarId");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "PREVIEW_FADE_IN_MILLIS",
                "PREVIEW_FADE_IN_MILLIS");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "figuraUserDataConstructor",
                "figuraUserDataConstructor");
        register("kotakbaz.rain.avatar.AvatarManager", "LOGGER", "LOGGER");
        register("kotakbaz.rain.avatar.AvatarManager", "APPLY_GENERATION", "APPLY_GENERATION");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "figuraUserDataClearMethod",
                "figuraUserDataClearMethod");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "PREVIEW_LOAD_TIMEOUT_MILLIS",
                "PREVIEW_LOAD_TIMEOUT_MILLIS");
        register("kotakbaz.rain.avatar.AvatarManager", "APPLYING", "APPLYING");
        register("kotakbaz.rain.avatar.AvatarManager", "PREVIEWS", "PREVIEWS");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "figuraLoadAvatarMethod",
                "figuraLoadAvatarMethod");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "MAX_PREVIEW_ATTEMPTS",
                "MAX_PREVIEW_ATTEMPTS");
        register(
                "kotakbaz.rain.avatar.AvatarManager",
                "figuraFetchedUsersField",
                "figuraFetchedUsersField");
        register(
                "kotakbaz.rain.social.emote.EmoteCatalog",
                "MAX_DURATION_TICKS",
                "MAX_DURATION_TICKS");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "refreshFuture", "refreshFuture");
        register(
                "kotakbaz.rain.social.emote.EmoteCatalog",
                "RETRY_INTERVAL_MILLIS",
                "RETRY_INTERVAL_MILLIS");
        register(
                "kotakbaz.rain.social.emote.EmoteCatalog",
                "MAX_ANIMATION_BYTES",
                "MAX_ANIMATION_BYTES");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "nextRefreshAt", "nextRefreshAt");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "LOGGER", "LOGGER");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "SHA256_PATTERN", "SHA256_PATTERN");
        register(
                "kotakbaz.rain.social.emote.EmoteCatalog",
                "MAX_MANIFEST_BYTES",
                "MAX_MANIFEST_BYTES");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "REFRESH_LOCK", "REFRESH_LOCK");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "EXECUTOR", "EXECUTOR");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "lastError", "lastError");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "EMOTE_ID_PATTERN", "EMOTE_ID_PATTERN");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "MANIFEST_VERSION", "MANIFEST_VERSION");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "MANIFEST_URI", "MANIFEST_URI");
        register("kotakbaz.rain.social.emote.EmoteCatalog", "MAX_EMOTES", "MAX_EMOTES");
        register(
                "kotakbaz.rain.social.emote.EmoteCatalog",
                "REFRESH_INTERVAL_MILLIS",
                "REFRESH_INTERVAL_MILLIS");
        register(
                "kotakbaz.rain.social.translation.ChatTranslationService",
                "TRANSLATION_CACHE",
                "TRANSLATION_CACHE");
        register(
                "kotakbaz.rain.social.translation.ChatTranslationService",
                "PENDING_TRANSLATIONS",
                "PENDING_TRANSLATIONS");
        register(
                "kotakbaz.rain.social.translation.ChatTranslationService",
                "MAX_CACHE_SIZE",
                "MAX_CACHE_SIZE");
        register(
                "kotakbaz.rain.social.translation.ChatTranslationService",
                "MAX_TEXT_LENGTH",
                "MAX_TEXT_LENGTH");
        register(
                "kotakbaz.rain.social.translation.ChatTranslationService",
                "TRANSLATION_EXECUTOR",
                "TRANSLATION_EXECUTOR");
        register(
                "kotakbaz.rain.social.translation.ChatTranslationService",
                "FAILED_TRANSLATION",
                "FAILED_TRANSLATION");
        register(
                "kotakbaz.rain.social.translation.ChatTranslationService",
                "REQUEST_TIMEOUT",
                "REQUEST_TIMEOUT");
        register("kotakbaz.rain.avatar.AvatarManagerPreview", "userData", "userData");
        register("kotakbaz.rain.avatar.AvatarManagerPreview", "attempts", "attempts");
        register("kotakbaz.rain.avatar.AvatarManagerPreview", "readyAtMillis", "readyAtMillis");
        register("kotakbaz.rain.avatar.AvatarManagerPreview", "failedAtMillis", "failedAtMillis");
        register(
                "kotakbaz.rain.avatar.AvatarManagerPreview",
                "requestedAtMillis",
                "requestedAtMillis");
        register(
                "kotakbaz.rain.avatar.AvatarManagerPreview",
                "animationsFrozen",
                "animationsFrozen");
        register("kotakbaz.rain.avatar.AvatarManagerPreview", "lastTick", "lastTick");
        register("kotakbaz.rain.avatar.AvatarManagerPreview", "ready", "ready");
        register("kotakbaz.rain.ui.chat.ChatLineOffset", "LINE_OFFSET", "LINE_OFFSET");
        register(
                "kotakbaz.rain.render.shader.ShaderCompiler",
                "includeLibOperator",
                "includeLibOperator");
        register("kotakbaz.rain.render.shader.ShaderCompiler", "libraries", "libraries");
        register("kotakbaz.rain.render.mesh.MeshVertexFormat", "vertexElements", "vertexElements");
        register("kotakbaz.rain.render.mesh.MeshVertexFormat", "elementsMask", "elementsMask");
        register("kotakbaz.rain.render.mesh.MeshVertexFormat", "vertexSize", "vertexSize");
        register("kotakbaz.rain.render.mesh.MeshVertexFormat", "vertexMap", "vertexMap");
        register("kotakbaz.rain.render.mesh.MeshVertexFormat", "elementOffsets", "elementOffsets");
        register("kotakbaz.rain.render.mesh.MeshVertexFormat", "namesMap", "namesMap");
        register(
                "kotakbaz.rain.render.mesh.MeshVertexFormat",
                "vertexFormatBuffer",
                "vertexFormatBuffer");
        register("kotakbaz.rain.render.buffer.AutoIndexBuffer", "indexBuffer", "indexBuffer");
        register(
                "kotakbaz.rain.render.buffer.AutoIndexBuffer",
                "vertexCountInTriangulated",
                "vertexCountInTriangulated");
        register("kotakbaz.rain.render.buffer.AutoIndexBuffer", "indexType", "indexType");
        register("kotakbaz.rain.render.buffer.AutoIndexBuffer", "triangulator", "triangulator");
        register(
                "kotakbaz.rain.render.buffer.AutoIndexBuffer",
                "vertexCountInShape",
                "vertexCountInShape");
        register("kotakbaz.rain.render.texture.AnimatedTextureFrames", "textures", "textures");
        register("kotakbaz.rain.render.shader.GlProgramBuilder", "uniforms", "uniforms");
        register("kotakbaz.rain.render.shader.GlProgramBuilder", "shaders", "shaders");
        register("kotakbaz.rain.render.shader.GlProgramBuilder", "loader", "loader");
        register("kotakbaz.rain.render.shader.GlProgramBuilder", "snippets", "snippets");
        register("kotakbaz.rain.render.ChromaRenderer", "bufferPoolMisses", "bufferPoolMisses");
        register("kotakbaz.rain.render.ChromaRenderer", "bufferIdGetter", "bufferIdGetter");
        register("kotakbaz.rain.render.ChromaRenderer", "projectionUniform", "projectionUniform");
        register(
                "kotakbaz.rain.render.ChromaRenderer",
                "MATRIX_PROGRAMS_IN_SCOPE",
                "MATRIX_PROGRAMS_IN_SCOPE");
        register("kotakbaz.rain.render.ChromaRenderer", "bufferPoolHits", "bufferPoolHits");
        register("kotakbaz.rain.render.ChromaRenderer", "SMALL_BUFFER_SIZE", "SMALL_BUFFER_SIZE");
        register("kotakbaz.rain.render.ChromaRenderer", "MESH_BUILDER_POOL", "MESH_BUILDER_POOL");
        register("kotakbaz.rain.render.ChromaRenderer", "drawScopeDepth", "drawScopeDepth");
        register("kotakbaz.rain.render.ChromaRenderer", "modelViewUniform", "modelViewUniform");
        register("kotakbaz.rain.render.ChromaRenderer", "scaleGetter", "scaleGetter");
        register("kotakbaz.rain.render.ChromaRenderer", "BUFFER_POOL", "BUFFER_POOL");
        register(
                "kotakbaz.rain.render.ChromaRenderer",
                "BUFFER_ALLOCATOR_SIZE_FIELD",
                "BUFFER_ALLOCATOR_SIZE_FIELD");
        register("kotakbaz.rain.emote.EmoteControllerPreviewPose", "PARTS", "PARTS");
        register("kotakbaz.rain.emote.EmoteControllerPreviewPose", "tracks", "tracks");
        register("kotakbaz.rain.render.state.AlphaOverride", "ACTIVE", "ACTIVE");
        register("kotakbaz.rain.render.state.AlphaOverride", "ALPHA", "ALPHA");
        register("kotakbaz.rain.account.ProfileBridge", "DEBUG_USERNAME_PROPERTY", "بم");
        register("kotakbaz.rain.account.ProfileBridge", "DEBUG_UID_PROPERTY", "بن");
        register("kotakbaz.rain.render.mesh.MeshBuilder", "vertexSize", "vertexSize");
        register("kotakbaz.rain.render.mesh.MeshBuilder", "bufferAllocator", "bufferAllocator");
        register("kotakbaz.rain.render.mesh.MeshBuilder", "elementOffsets", "elementOffsets");
        register("kotakbaz.rain.render.mesh.MeshBuilder", "tempVector", "tempVector");
        register(
                "kotakbaz.rain.render.mesh.MeshBuilder",
                "allocatorFinalizer",
                "allocatorFinalizer");
        register("kotakbaz.rain.render.mesh.MeshBuilder", "vertexCount", "vertexCount");
        register(
                "kotakbaz.rain.render.mesh.MeshBuilder",
                "closeAllocatorAfterBuild",
                "closeAllocatorAfterBuild");
        register("kotakbaz.rain.render.mesh.MeshBuilder", "requiredMask", "requiredMask");
        register("kotakbaz.rain.render.mesh.MeshBuilder", "vertexPointer", "vertexPointer");
        register("kotakbaz.rain.render.mesh.MeshBuilder", "currentMask", "currentMask");
        register("kotakbaz.rain.emote.EmoteControllerPartTrack", "channels", "channels");
        register("kotakbaz.rain.render.state.ArmorOverlayState", "ARMOR_OVERLAY", "ARMOR_OVERLAY");
        register(
                "kotakbaz.rain.render.state.ArmorOverlayState",
                "ARMOR_OVERLAY_ACTIVE",
                "ARMOR_OVERLAY_ACTIVE");
        register("kotakbaz.rain.render.texture.TextureBuilder", "loader", "loader");
        register("kotakbaz.rain.render.texture.TextureBuilder", "colorMode", "colorMode");
        register("kotakbaz.rain.render.texture.TextureBuilder", "wrapping", "wrapping");
        register("kotakbaz.rain.emote.EmotePlayer", "activeAvatar", "activeAvatar");
    }

    private static void init1() {
        register("kotakbaz.rain.emote.EmotePlayer", "CACHE", "CACHE");
        register("kotakbaz.rain.emote.EmotePlayer", "LOGGER", "LOGGER");
        register("kotakbaz.rain.emote.EmotePlayer", "RENDERER_CLASS", "RENDERER_CLASS");
        register("kotakbaz.rain.emote.EmotePlayer", "emoteActive", "emoteActive");
        register("kotakbaz.rain.emote.EmotePlayer", "MAX_PLAYBACK_NANOS", "MAX_PLAYBACK_NANOS");
        register("kotakbaz.rain.render.texture.GifBuilder", "loader", "loader");
        register("kotakbaz.rain.render.texture.GifBuilder", "decompileMode", "decompileMode");
        register("kotakbaz.rain.render.ui.GuiRenderTargets", "ACTIVE_CONTEXT", "ACTIVE_CONTEXT");
        register(
                "kotakbaz.rain.social.avatar.AvatarCatalog",
                "RETRY_INTERVAL_MILLIS",
                "RETRY_INTERVAL_MILLIS");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "INITIALIZED", "INITIALIZED");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "refreshFuture", "refreshFuture");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "lastError", "lastError");
        register(
                "kotakbaz.rain.social.avatar.AvatarCatalog",
                "MAX_MANIFEST_BYTES",
                "MAX_MANIFEST_BYTES");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "MAX_AVATARS", "MAX_AVATARS");
        register(
                "kotakbaz.rain.social.avatar.AvatarCatalog",
                "MAX_ARCHIVE_BYTES",
                "MAX_ARCHIVE_BYTES");
        register(
                "kotakbaz.rain.social.avatar.AvatarCatalog",
                "REFRESH_INTERVAL_MILLIS",
                "REFRESH_INTERVAL_MILLIS");
        register(
                "kotakbaz.rain.social.avatar.AvatarCatalog",
                "MAX_UNPACKED_BYTES",
                "MAX_UNPACKED_BYTES");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "avatarsById", "avatarsById");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "MANIFEST_URI", "MANIFEST_URI");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "SHA256_PATTERN", "SHA256_PATTERN");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "REVISION", "REVISION");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "nextRefreshAt", "nextRefreshAt");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "LOGGER", "LOGGER");
        register(
                "kotakbaz.rain.social.avatar.AvatarCatalog",
                "MANIFEST_VERSION",
                "MANIFEST_VERSION");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "REFRESH_LOCK", "REFRESH_LOCK");
        register(
                "kotakbaz.rain.social.avatar.AvatarCatalog",
                "MAX_PREVIEW_BYTES",
                "MAX_PREVIEW_BYTES");
        register("kotakbaz.rain.social.avatar.AvatarCatalog", "EXECUTOR", "EXECUTOR");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRendererPreviewSurface",
                "renderAttempts",
                "renderAttempts");
        register("kotakbaz.rain.avatar.AvatarPreviewRendererPreviewSurface", "ready", "ready");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRendererPreviewSurface",
                "lastRenderAttemptMillis",
                "lastRenderAttemptMillis");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRendererPreviewSurface",
                "lastRenderFailureWasException",
                "lastRenderFailureWasException");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRenderer",
                "SNAPSHOT_RETRY_DELAY_MILLIS",
                "SNAPSHOT_RETRY_DELAY_MILLIS");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRenderer", "surfaceSequence", "surfaceSequence");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRenderer",
                "SUPERSAMPLE_SCALE",
                "SUPERSAMPLE_SCALE");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRenderer",
                "RENDERING_PREVIEW",
                "RENDERING_PREVIEW");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "CACHE", "CACHE");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "PENDING", "PENDING");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRenderer",
                "MAX_CACHED_PREVIEWS",
                "MAX_CACHED_PREVIEWS");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "LOGICAL_WIDTH", "LOGICAL_WIDTH");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRenderer",
                "MAX_PARALLEL_PREPARATIONS",
                "MAX_PARALLEL_PREPARATIONS");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "CACHE_IO", "CACHE_IO");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "PREVIEW_WIDTH", "PREVIEW_WIDTH");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "DISK_LOADS", "DISK_LOADS");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "LOGICAL_HEIGHT", "LOGICAL_HEIGHT");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "LOGGER", "LOGGER");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "PRELOAD", "PRELOAD");
        register("kotakbaz.rain.avatar.AvatarPreviewRenderer", "PREVIEW_HEIGHT", "PREVIEW_HEIGHT");
        register(
                "kotakbaz.rain.avatar.AvatarPreviewRenderer", "cacheGeneration", "cacheGeneration");
        register(
                "kotakbaz.rain.render.texture.AnimatedGlTexture",
                "currentTexture",
                "currentTexture");
        register(
                "kotakbaz.rain.render.texture.AnimatedGlTexture",
                "updateDelayMillis",
                "updateDelayMillis");
        register("kotakbaz.rain.render.texture.AnimatedGlTexture", "lastTime", "lastTime");
        register("kotakbaz.rain.render.texture.AnimatedGlTexture", "textures", "textures");
        register("kotakbaz.rain.avatar.AvatarInstaller", "RESOURCE_ROOT", "RESOURCE_ROOT");
        register("kotakbaz.rain.avatar.AvatarInstaller", "MOD_ID", "MOD_ID");
        register(
                "kotakbaz.rain.avatar.AvatarInstaller",
                "MAX_REMOTE_ARCHIVE_ENTRIES",
                "MAX_REMOTE_ARCHIVE_ENTRIES");
        register("kotakbaz.rain.avatar.AvatarInstaller", "INSTALLED_FILES", "INSTALLED_FILES");
        register("kotakbaz.rain.avatar.AvatarInstaller", "lastError", "lastError");
        register(
                "kotakbaz.rain.avatar.AvatarInstaller",
                "COSMETIC_SOURCE_CATEGORIES",
                "COSMETIC_SOURCE_CATEGORIES");
        register("kotakbaz.rain.avatar.AvatarInstaller", "SKIPPED_FILES", "SKIPPED_FILES");
        register(
                "kotakbaz.rain.avatar.AvatarInstaller", "REMOTE_MARKER_FILE", "REMOTE_MARKER_FILE");
        register("kotakbaz.rain.avatar.AvatarInstaller", "LOGGER", "LOGGER");
        register("kotakbaz.rain.avatar.AvatarInstaller", "REPLACED_FILES", "REPLACED_FILES");
        register(
                "kotakbaz.rain.render.mesh.VertexFormatUploaders",
                "formatUploader",
                "formatUploader");
        register(
                "kotakbaz.rain.integration.MediaPlayerTracker", "MEDIA_EXECUTOR", "MEDIA_EXECUTOR");
        register(
                "kotakbaz.rain.integration.MediaPlayerTracker",
                "MEDIA_INFO_ENABLED",
                "MEDIA_INFO_ENABLED");
        register("kotakbaz.rain.integration.MediaPlayerTracker", "durationTime", "durationTime");
        register("kotakbaz.rain.integration.MediaPlayerTracker", "trackTitle", "trackTitle");
        register(
                "kotakbaz.rain.integration.MediaPlayerTracker",
                "REFRESH_IN_FLIGHT",
                "REFRESH_IN_FLIGHT");
        register(
                "kotakbaz.rain.integration.MediaPlayerTracker",
                "MEDIA_INFO_ENABLED_PROPERTY",
                "MEDIA_INFO_ENABLED_PROPERTY");
        register(
                "kotakbaz.rain.integration.MediaPlayerTracker",
                "TRACK_TEXTURE_ID",
                "TRACK_TEXTURE_ID");
        register(
                "kotakbaz.rain.integration.MediaPlayerTracker", "lastTrackTitle", "lastTrackTitle");
        register("kotakbaz.rain.integration.MediaPlayerTracker", "plaing", "plaing");
        register("kotakbaz.rain.integration.MediaPlayerTracker", "textureHeight", "textureHeight");
        register("kotakbaz.rain.integration.MediaPlayerTracker", "trackTime", "trackTime");
        register("kotakbaz.rain.integration.MediaPlayerTracker", "textureWidth", "textureWidth");
        register("kotakbaz.rain.integration.FiguraIntegration", "configApplied", "configApplied");
        register("kotakbaz.rain.integration.FiguraIntegration", "FIGURA_PACKAGE", "FIGURA_PACKAGE");
        register(
                "kotakbaz.rain.render.shader.SkyShaderRenderer",
                "releaseRequested",
                "releaseRequested");
        register("kotakbaz.rain.render.shader.SkyShaderRenderer", "LOGGER", "LOGGER");
        register("kotakbaz.rain.render.shader.SkyShaderRenderer", "VERTEX_SHADER", "VERTEX_SHADER");
        register("kotakbaz.rain.render.shader.SkyShaderRenderer", "PROGRAMS", "PROGRAMS");
        register(
                "kotakbaz.rain.render.shader.SkyShaderRenderer",
                "SHADER_DIRECTORY",
                "SHADER_DIRECTORY");
        register("kotakbaz.rain.render.shader.SkyShaderRenderer", "vertexArray", "vertexArray");
        register("kotakbaz.rain.render.shader.SkyShaderRenderer", "START_NANOS", "START_NANOS");
        register(
                "kotakbaz.rain.render.shader.SkyShaderRenderer",
                "FAILED_PROGRAMS",
                "FAILED_PROGRAMS");
        register("kotakbaz.rain.render.texture.TextureRegistry", "TEXTURES", "TEXTURES");
        register("kotakbaz.rain.render.shader.GlslFile", "pathMode", "pathMode");
        register("kotakbaz.rain.emote.EmoteController", "nextRescanAtMillis", "nextRescanAtMillis");
        register(
                "kotakbaz.rain.emote.EmoteController",
                "RESCAN_INTERVAL_MILLIS",
                "RESCAN_INTERVAL_MILLIS");
        register("kotakbaz.rain.emote.EmoteController", "PREVIEW_SIZE", "PREVIEW_SIZE");
        register("kotakbaz.rain.emote.EmoteController", "MAX_SLOTS", "MAX_SLOTS");
        register("kotakbaz.rain.emote.EmoteController", "mannequinTexture", "mannequinTexture");
        register("kotakbaz.rain.emote.EmoteController", "slots", "slots");
        register("kotakbaz.rain.emote.EmoteController", "MANNEQUIN_SCALE", "MANNEQUIN_SCALE");
        register("kotakbaz.rain.emote.EmoteController", "LOGGER", "LOGGER");
        register("kotakbaz.rain.emote.EmoteController", "SUPERSAMPLE_SCALE", "SUPERSAMPLE_SCALE");
        register("kotakbaz.rain.emote.EmoteController", "SURFACES", "SURFACES");
        register(
                "kotakbaz.rain.emote.EmoteController",
                "PREVIEW_FRAME_OVERRIDES",
                "PREVIEW_FRAME_OVERRIDES");
        register("kotakbaz.rain.emote.EmoteController", "MANNEQUIN_TEXTURE", "MANNEQUIN_TEXTURE");
        register("kotakbaz.rain.emote.EmoteController", "mannequinModel", "mannequinModel");
        register("kotakbaz.rain.emote.EmoteController", "catalogSignature", "catalogSignature");
        register("kotakbaz.rain.emote.EmoteController", "PENDING", "PENDING");
        register("kotakbaz.rain.emote.EmoteController", "MANNEQUIN_TILT_Y", "MANNEQUIN_TILT_Y");
        register("kotakbaz.rain.emote.EmoteController", "LOGICAL_SIZE", "LOGICAL_SIZE");
        register("kotakbaz.rain.emote.EmoteController", "MANNEQUIN_PIVOT_Y", "MANNEQUIN_PIVOT_Y");
        register("kotakbaz.rain.emote.EmoteController", "surfaceSequence", "surfaceSequence");
        register("kotakbaz.rain.emote.EmoteController", "RUSSIAN_TITLES", "RUSSIAN_TITLES");
        register("kotakbaz.rain.emote.EmoteController", "MANNEQUIN_TILT_X", "MANNEQUIN_TILT_X");
        register("kotakbaz.rain.render.state.RenderAlpha", "ALPHA", "ALPHA");
        register("kotakbaz.rain.render.state.GlStateCache", "viewportWidth", "viewportWidth");
        register("kotakbaz.rain.render.state.GlStateCache", "vertexArray", "vertexArray");
        register("kotakbaz.rain.render.state.GlStateCache", "colorMask", "colorMask");
        register("kotakbaz.rain.render.state.GlStateCache", "depthMask", "depthMask");
        register("kotakbaz.rain.render.state.GlStateCache", "depthTest", "depthTest");
        register("kotakbaz.rain.render.state.GlStateCache", "viewportHeight", "viewportHeight");
        register("kotakbaz.rain.render.state.GlStateCache", "scissor", "scissor");
        register("kotakbaz.rain.render.state.GlStateCache", "viewportY", "viewportY");
        register("kotakbaz.rain.render.state.GlStateCache", "cull", "cull");
        register("kotakbaz.rain.render.state.GlStateCache", "blend", "blend");
        register("kotakbaz.rain.render.state.GlStateCache", "viewportX", "viewportX");
        register("kotakbaz.rain.integration.DiscordPresence", "IMAGE", "IMAGE");
        register("kotakbaz.rain.integration.DiscordPresence", "connected", "connected");
        register("kotakbaz.rain.integration.DiscordPresence", "APP_ID", "APP_ID");
        register("kotakbaz.rain.integration.DiscordPresence", "lastPresence", "lastPresence");
        register("kotakbaz.rain.integration.DiscordPresence", "START_TIME", "START_TIME");
        register("kotakbaz.rain.integration.DiscordPresence", "nextUpdate", "nextUpdate");
        register(
                "kotakbaz.rain.render.mesh.LegacyVertexFormatUploader",
                "applyMesaWorkaround",
                "applyMesaWorkaround");
        register("kotakbaz.rain.render.texture.TexturePixels", "colorMode", "colorMode");
    }

    private static void init2() {
        register("kotakbaz.rain.render.texture.TexturePixels", "wrapping", "wrapping");
        register("kotakbaz.rain.render.texture.TexturePixels", "pixels", "pixels");
        register("kotakbaz.rain.render.texture.TexturePixels", "usingStb", "usingStb");
        register(
                "kotakbaz.rain.render.shader.ShaderLibraryBuilder",
                "contentGetter",
                "contentGetter");
        register("kotakbaz.rain.render.shader.ShaderLibraryBuilder", "uniforms", "uniforms");
        register("kotakbaz.rain.render.shader.ShaderLibraryBuilder", "libraryPath", "libraryPath");
    }

    static {
        names = new HashMap();
        originals = new HashMap();
        initialize();
    }
}
