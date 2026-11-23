package kotakbaz.rain.social.avatar;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.avatar.AvatarManager;
import kotakbaz.rain.avatar.AvatarPreviewRenderer;
import kotakbaz.rain.social.auth.SignedRequests;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

public final class AvatarCatalog {
    private static final long RETRY_INTERVAL_MILLIS = 30000L;
    private static final AtomicBoolean INITIALIZED;
    private static volatile CompletableFuture<Void> refreshFuture;
    private static volatile Throwable lastError;
    private static final int MAX_MANIFEST_BYTES = 524288;
    private static final int MAX_AVATARS = 128;
    private static final int MAX_ARCHIVE_BYTES = 33554432;
    private static final long REFRESH_INTERVAL_MILLIS = 300000L;
    private static final int MAX_UNPACKED_BYTES = 100663296;
    private static volatile Map<String, AvatarCatalogRemoteAvatar> avatarsById;
    private static final URI MANIFEST_URI;
    private static final Pattern SHA256_PATTERN;
    private static final AtomicInteger REVISION;
    private static volatile long nextRefreshAt;
    private static final Logger LOGGER;
    private static volatile List<AvatarCatalogRemoteAvatar> avatars;
    private static final int MANIFEST_VERSION = 1;
    private static final Object REFRESH_LOCK;
    private static volatile HttpClient httpClient;
    private static final int MAX_PREVIEW_BYTES = 8388608;
    private static final ExecutorService EXECUTOR;

    private static void refreshNow() throws Exception {
        HttpRequest var0 =
                SignedRequests.INSTANCE
                        .signedBuilder(MANIFEST_URI, "GET", "")
                        .timeout(Duration.ofSeconds(12L))
                        .header("Accept", "application/json")
                        .GET()
                        .build();
        HttpResponse var1 = httpClient.send(var0, BodyHandlers.ofString(StandardCharsets.UTF_8));
        SignedRequests.INSTANCE.requireValidResponse(var0, var1);
        if (var1.statusCode() != 200) {
            throw new IOException(var1.statusCode() + "");
        }

        String var2 = (String) var1.body();
        if (var2.getBytes(StandardCharsets.UTF_8).length > 524288) {
            throw new IOException("Figura manifest is too large");
        }

        AvatarCatalogCatalogSnapshot var3 = parseManifest(var2);
        writeAtomically(manifestCachePath(), var2.getBytes(StandardCharsets.UTF_8));
        applySnapshot(var3);
        lastError = null;
        nextRefreshAt = System.currentTimeMillis() + 300000L;
        LOGGER.info("Remote Figura catalog refreshed: avatars={}", var3.avatars().size());
    }

    private static Throwable unwrap(Throwable var0) {
        Throwable var1 = var0;

        while ((var1 instanceof CompletionException || var1 instanceof ExecutionException)
                && var1.getCause() != null) {
            var1 = var1.getCause();
        }

        return var1;
    }

    private static byte[] downloadAsset(String var0, long var1, int var3) throws Exception {
        if (var1 >= 1L && var1 <= var3) {
            URI var4 = URI.create(var0 + "");
            HttpRequest var5 =
                    SignedRequests.INSTANCE
                            .signedBuilder(var4, "GET", "")
                            .timeout(Duration.ofSeconds(35L))
                            .header("Accept", "application/octet-stream")
                            .GET()
                            .build();
            HttpResponse var6 = httpClient.send(var5, BodyHandlers.ofByteArray());
            SignedRequests.INSTANCE.requireValidBinaryResponse(var5, var6);
            if (var6.statusCode() != 200) {
                throw new IOException(var6.statusCode() + "");
            } else {
                byte[] var7 = (byte[]) var6.body();
                if (var7.length == var1 && var7.length <= var3) {
                    return var7;
                } else {
                    throw new IOException("Figura asset size does not match the catalog");
                }
            }
        } else {
            throw new IOException("Remote Figura asset has an invalid declared size");
        }
    }

    public static boolean isRefreshing() {
        CompletableFuture var0 = refreshFuture;
        return var0 != null && !var0.isDone();
    }

    private static JsonArray requiredArray(JsonObject var0, String var1) throws IOException {
        JsonElement var2 = var0.get(var1);
        if (var2 != null && var2.isJsonArray()) {
            return var2.getAsJsonArray();
        } else {
            throw new IOException(var1 + "");
        }
    }

    private static void applySnapshot(AvatarCatalogCatalogSnapshot var0) {
        if (!var0.avatars().equals(avatars)) {
            avatars = var0.avatars();
            avatarsById = var0.byId();
            REVISION.incrementAndGet();
            Runnable var1 =
                    () -> {
                        AvatarManager.clearPreviewCache();
                        AvatarPreviewRenderer.preload(
                                var0.avatars().stream()
                                        .map(AvatarCatalogRemoteAvatar::id)
                                        .toList());
                    };
            MinecraftClient var2 = MinecraftClient.getInstance();
            if (var2 != null && !var2.isOnThread()) {
                var2.execute(var1);
            } else {
                var1.run();
            }
        }
    }

    private static CompletableFuture<Void> startRefresh() {
        synchronized (REFRESH_LOCK) {
            CompletableFuture var1 = refreshFuture;
            if (var1 != null && !var1.isDone()) {
                return var1;
            }

            nextRefreshAt = System.currentTimeMillis() + 30000L;
            lastError = null;
            refreshFuture =
                    CompletableFuture.runAsync(
                            () -> {
                                try {
                                    refreshNow();
                                } catch (Throwable var1x) {
                                    lastError = var1x;
                                    nextRefreshAt = System.currentTimeMillis() + 30000L;
                                    LOGGER.warn(
                                            "Failed to refresh remote Figura catalog: {}",
                                            var1x.getMessage());
                                    throw new CompletionException(var1x);
                                }
                            },
                            EXECUTOR);
            return refreshFuture;
        }
    }

    private static boolean containsControlCharacters(String var0) {
        return var0.codePoints().anyMatch(var0x -> var0x < 32 || var0x == 127);
    }

    private static boolean matchesHash(byte[] var0, String var1) throws Exception {
        byte[] var2 = MessageDigest.getInstance("SHA-256").digest(var0);
        byte[] var3 = HexFormat.of().parseHex(var1);
        return var2.length == var3.length && MessageDigest.isEqual(var2, var3);
    }

    private static void refreshIfStale() {
        if (System.currentTimeMillis() >= nextRefreshAt) {
            startRefresh();
        }
    }

    private static boolean safeAvatarId(String var0) {
        return var0 != null
                && !var0.isBlank()
                && !var0.contains("/")
                && !var0.contains("\\")
                && !".".equals(var0)
                && !"..".equals(var0)
                && !containsControlCharacters(var0);
    }

    public static void initialize() {
        if (INITIALIZED.compareAndSet(false, true)) {
            loadCachedManifest();
            refreshAsync();
        }
    }

    public static Throwable lastError() {
        return lastError;
    }

    public static byte[] downloadArchive(AvatarCatalogRemoteAvatar var0) throws Exception {
        byte[] var1 = downloadAsset(var0.archivePath(), var0.archiveSize(), 33554432);
        requireHash(var1, var0.archiveSha256(), "Figura archive");
        return var1;
    }

    private static void writeAtomically(Path var0, byte[] var1) throws IOException {
        Path var2 = var0.getParent();
        Files.createDirectories(var2);
        Path var3 = Files.createTempFile(var2, var0.getFileName().toString(), ".tmp");

        try {
            Files.write(var3, var1, new OpenOption[0]);

            try {
                Files.move(
                        var3,
                        var0,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var8) {
                Files.move(var3, var0, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(var3);
        }
    }

    private static String requiredString(JsonObject var0, String var1, int var2)
            throws IOException {
        JsonElement var3 = var0.get(var1);
        if (var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isString()) {
            String var4 = var3.getAsString();
            if (var4.length() <= var2 && !containsControlCharacters(var4)) {
                return var4;
            } else {
                throw new IOException(var1 + "");
            }
        } else {
            throw new IOException(var1 + "");
        }
    }

    private static int requiredInt(JsonObject var0, String var1) throws IOException {
        long var2 = requiredLong(var0, var1, -2147483648L, 2147483647L);
        return (int) var2;
    }

    public static void refreshBlocking() throws Exception {
        try {
            startRefresh().get(20L, TimeUnit.SECONDS);
        } catch (Throwable var3) {
            Throwable var1 = unwrap(var3);
            if (var1 instanceof Exception var2) {
                throw var2;
            } else {
                throw new IOException("Failed to refresh Figura catalog", var1);
            }
        }
    }

    private static String requiredHash(JsonObject var0, String var1) throws IOException {
        String var2 = requiredString(var0, var1, 64);
        if (!SHA256_PATTERN.matcher(var2).matches()) {
            throw new IOException(var1 + "");
        } else {
            return var2;
        }
    }

    private static void loadCachedManifest() {
        Path var0 = manifestCachePath();

        try {
            if (!Files.isRegularFile(var0, new LinkOption[0]) || Files.size(var0) > 524288L) {
                return;
            }

            String var1 = Files.readString(var0, StandardCharsets.UTF_8);
            AvatarCatalogCatalogSnapshot var2 = parseManifest(var1);
            applySnapshot(var2);
            LOGGER.info("Loaded cached Figura catalog: avatars={}", var2.avatars().size());
        } catch (Throwable var3) {
            LOGGER.warn("Ignoring invalid cached Figura catalog: {}", var3.getMessage());
        }
    }

    private static void requireHash(byte[] var0, String var1, String var2) throws Exception {
        if (!matchesHash(var0, var1)) {
            throw new SecurityException(var2 + "");
        }
    }

    public static Path cacheDirectory() {
        return FabricLoader.getInstance()
                .getGameDir()
                .toAbsolutePath()
                .normalize()
                .resolve("Rain")
                .resolve("cache")
                .resolve("figura")
                .normalize();
    }

    private static Path manifestCachePath() {
        return cacheDirectory().resolve("manifest.json");
    }

    private AvatarCatalog() {}

    public static void retryAsync() {
        synchronized (REFRESH_LOCK) {
            if (!isRefreshing()) {
                HttpClient var1 = httpClient;
                httpClient = newHttpClient();
                var1.shutdown();
                startRefresh();
            }
        }
    }

    public static void refreshAsync() {
        startRefresh();
    }

    public static String archiveSha256(String var0) {
        AvatarCatalogRemoteAvatar var1 =
                var0 == null ? null : (AvatarCatalogRemoteAvatar) avatarsById.get(var0);
        return var1 == null ? null : var1.archiveSha256();
    }

    private static HttpClient newHttpClient() {
        return HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(7L))
                .followRedirects(Redirect.NEVER)
                .build();
    }

    public static byte[] loadPreview(String var0) throws Exception {
        AvatarCatalogRemoteAvatar var1 = requireAvatar(var0);
        Path var2 = cacheDirectory().resolve("previews");
        Path var3 = var2.resolve(var1.previewSha256() + "").normalize();
        if (!var3.startsWith(var2)) {
            throw new IOException("Invalid Figura preview cache path");
        }

        if (Files.isRegularFile(var3, new LinkOption[0])
                && Files.size(var3) == var1.previewSize()) {
            byte[] var4 = Files.readAllBytes(var3);
            if (matchesHash(var4, var1.previewSha256())) {
                return var4;
            }

            Files.deleteIfExists(var3);
        }

        byte[] var5 = downloadAsset(var1.previewPath(), var1.previewSize(), 8388608);
        requireHash(var5, var1.previewSha256(), "Figura preview");
        writeAtomically(var3, var5);
        return var5;
    }

    private static AvatarCatalogCatalogSnapshot parseManifest(String var0) throws IOException {
        JsonObject var1;
        try {
            var1 = JsonParser.parseString(var0).getAsJsonObject();
        } catch (Throwable var25) {
            throw new IOException("Figura manifest is not valid JSON", var25);
        }

        int var2 = requiredInt(var1, "version");
        if (var2 != 1) {
            throw new IOException(var2 + "");
        }

        JsonArray var3 = requiredArray(var1, "avatars");
        if (!var3.isEmpty() && var3.size() <= 128) {
            ArrayList var4 = new ArrayList(var3.size());
            LinkedHashMap var5 = new LinkedHashMap();

            for (JsonElement var7 : var3) {
                if (!var7.isJsonObject()) {
                    throw new IOException("Figura manifest contains a non-object avatar");
                }

                JsonObject var8 = var7.getAsJsonObject();
                String var9 = requiredString(var8, "id", 128);
                String var10 = requiredString(var8, "name", 128);
                String var11 = requiredString(var8, "description", 512);
                String var12 = requiredString(var8, "archive", 160);
                String var13 = requiredHash(var8, "archiveSha256");
                long var14 = requiredLong(var8, "archiveSize", 1L, 33554432L);
                long var16 = requiredLong(var8, "unpackedSize", 1L, 100663296L);
                String var18 = requiredString(var8, "preview", 160);
                String var19 = requiredHash(var8, "previewSha256");
                long var20 = requiredLong(var8, "previewSize", 1L, 8388608L);
                int var22 = requiredInt(var8, "previewWidth");
                int var23 = requiredInt(var8, "previewHeight");
                if (!safeAvatarId(var9)) {
                    throw new IOException("Figura manifest contains an unsafe avatar id");
                }

                if (!var12.equals(var13 + "")) {
                    throw new IOException("Figura archive path does not match its hash");
                }

                if (!var18.equals(var19 + "")) {
                    throw new IOException("Figura preview path does not match its hash");
                }

                if (var22 < 1 || var22 > 4096 || var23 < 1 || var23 > 4096) {
                    throw new IOException("Figura preview dimensions are invalid");
                }

                AvatarCatalogRemoteAvatar var24 =
                        new AvatarCatalogRemoteAvatar(
                                var9, var10, var11, var12, var13, var14, var16, var18, var19, var20,
                                var22, var23);
                if (var5.putIfAbsent(var9, var24) != null) {
                    throw new IOException("Figura manifest contains duplicate avatar ids");
                }

                var4.add(var24);
            }

            return new AvatarCatalogCatalogSnapshot(List.copyOf(var4), Map.copyOf(var5));
        } else {
            throw new IOException("Figura manifest has an invalid avatar count");
        }
    }

    private static long requiredLong(JsonObject var0, String var1, long var2, long var4)
            throws IOException {
        JsonElement var6 = var0.get(var1);
        if (var6 != null && var6.isJsonPrimitive() && var6.getAsJsonPrimitive().isNumber()) {
            long var7;
            try {
                var7 = var6.getAsLong();
            } catch (Throwable var10) {
                throw new IOException(var1 + "", var10);
            }

            if (var7 >= var2 && var7 <= var4) {
                return var7;
            } else {
                throw new IOException(var1 + "");
            }
        } else {
            throw new IOException(var1 + "");
        }
    }

    public static List<AvatarCatalogRemoteAvatar> avatars() {
        initialize();
        refreshIfStale();
        return avatars;
    }

    public static int revision() {
        initialize();
        refreshIfStale();
        return REVISION.get();
    }

    public static AvatarCatalogRemoteAvatar requireAvatar(String var0) throws Exception {
        initialize();
        AvatarCatalogRemoteAvatar var1 = (AvatarCatalogRemoteAvatar) avatarsById.get(var0);
        if (var1 != null) {
            return var1;
        } else {
            refreshBlocking();
            var1 = (AvatarCatalogRemoteAvatar) avatarsById.get(var0);
            if (var1 == null) {
                throw new IOException(var0 + "");
            } else {
                return var1;
            }
        }
    }

    static {
        LOGGER = LoggerFactory.getLogger("Rain Figura Catalog");
        MANIFEST_URI = URI.create("https://social.rainvisuals.pro/v1/figura/manifest");
        SHA256_PATTERN = Pattern.compile("^[a-f0-9]{64}$");
        httpClient = newHttpClient();
        EXECUTOR =
                Executors.newSingleThreadExecutor(
                        var0 -> {
                            Thread var1 = new Thread(var0, "Rain-Figura-Catalog");
                            var1.setDaemon(true);
                            return var1;
                        });
        INITIALIZED = new AtomicBoolean();
        REVISION = new AtomicInteger();
        REFRESH_LOCK = new Object();
        avatars = Collections.emptyList();
        avatarsById = Collections.emptyMap();
    }
}
