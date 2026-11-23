package kotakbaz.rain.social.emote;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.social.auth.SignedRequests;

import net.fabricmc.loader.api.FabricLoader;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

public final class EmoteCatalog {
    private static final int MAX_DURATION_TICKS = 24000;
    private static volatile CompletableFuture<Void> refreshFuture;
    private static final long RETRY_INTERVAL_MILLIS = 20000L;
    private static final int MAX_ANIMATION_BYTES = 2097152;
    private static volatile long nextRefreshAt;
    private static final Logger LOGGER;
    private static volatile boolean closed;
    private static final Pattern SHA256_PATTERN;
    private static final int MAX_MANIFEST_BYTES = 131072;
    private static final Object REFRESH_LOCK;
    private static final ExecutorService EXECUTOR;
    private static volatile Throwable lastError;
    private static final Pattern EMOTE_ID_PATTERN;
    private static final int MANIFEST_VERSION = 1;
    private static final URI MANIFEST_URI;
    private static final int MAX_EMOTES = 8;
    private static final long REFRESH_INTERVAL_MILLIS = 300000L;
    private static volatile EmoteCatalogSnapshot snapshot;
    private static volatile boolean initialized;
    private static volatile HttpClient httpClient;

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

    private EmoteCatalog() {}

    public static String emoteId(Path var0) {
        if (var0 == null) {
            return null;
        }

        EmoteCatalogRemoteEmote var1 =
                (EmoteCatalogRemoteEmote) snapshot.byFile().get(normalize(var0));
        return var1 == null ? null : var1.id();
    }

    public static Path emoteFile(String var0) {
        if (var0 != null && EMOTE_ID_PATTERN.matcher(var0).matches()) {
            EmoteCatalogRemoteEmote var1 = (EmoteCatalogRemoteEmote) snapshot.byId().get(var0);
            return var1 != null && isCachedValid(var1) ? var1.cachedFile() : null;
        } else {
            return null;
        }
    }

    private static boolean containsControlCharacters(String var0) {
        return var0.codePoints().anyMatch(var0x -> var0x < 32 || var0x == 127);
    }

    private static void applySnapshot(List<EmoteCatalogRemoteEmote> var0) {
        LinkedHashMap var1 = new LinkedHashMap();
        LinkedHashMap var2 = new LinkedHashMap();
        ArrayList var3 = new ArrayList(var0.size());

        for (EmoteCatalogRemoteEmote var5 : var0) {
            var1.put(var5.id(), var5);
            var2.put(normalize(var5.cachedFile()), var5);
            var3.add(var5.cachedFile());
        }

        snapshot =
                new EmoteCatalogSnapshot(
                        List.copyOf(var0),
                        Collections.unmodifiableMap(var1),
                        Collections.unmodifiableMap(var2),
                        List.copyOf(var3));
    }

    public static boolean isRefreshing() {
        CompletableFuture var0 = refreshFuture;
        return var0 != null && !var0.isDone();
    }

    private static String requiredString(JsonObject var0, String var1, int var2)
            throws IOException {
        JsonElement var3 = var0.get(var1);
        if (var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isString()) {
            String var4 = var3.getAsString();
            if (!var4.isBlank() && var4.length() <= var2 && !containsControlCharacters(var4)) {
                return var4;
            } else {
                throw new IOException(var1 + "");
            }
        } else {
            throw new IOException(var1 + "");
        }
    }

    private static Path animationsDirectory() {
        return cacheDirectory().resolve("animations").normalize();
    }

    private static void loadCachedManifest() {
        try {
            Path var0 = manifestCachePath();
            if (!Files.isRegularFile(var0, new LinkOption[0]) || Files.size(var0) > 131072L) {
                return;
            }

            List<EmoteCatalogRemoteEmote> var1 =
                    parseManifest(Files.readString(var0, StandardCharsets.UTF_8));
            if (var1.stream().allMatch(EmoteCatalog::isCachedValid)) {
                applySnapshot(var1);
                LOGGER.info("Loaded cached emote catalog: emotes={}", var1.size());
            }
        } catch (Throwable var2) {
            LOGGER.warn("Ignoring invalid cached emote catalog: {}", var2.getMessage());
        }
    }

    private static void refreshIfStale() {
        if (!closed && System.currentTimeMillis() >= nextRefreshAt) {
            startRefresh();
        }
    }

    private static boolean isCachedValid(EmoteCatalogRemoteEmote var0) {
        try {
            Path var1 = var0.cachedFile();
            return Files.isRegularFile(var1, new LinkOption[0]) && Files.size(var1) == var0.size()
                    ? matchesHash(Files.readAllBytes(var1), var0.sha256())
                    : false;
        } catch (Throwable var2) {
            return false;
        }
    }

    public static void initialize() {
        if (!initialized && !closed) {
            synchronized (REFRESH_LOCK) {
                if (!initialized && !closed) {
                    initialized = true;
                    loadCachedManifest();
                    refreshAsync();
                }
            }
        }
    }

    private static CompletableFuture<Void> startRefresh() {
        synchronized (REFRESH_LOCK) {
            if (closed) {
                return CompletableFuture.completedFuture(null);
            }

            CompletableFuture var1 = refreshFuture;
            if (var1 != null && !var1.isDone()) {
                return var1;
            }

            nextRefreshAt = System.currentTimeMillis() + 20000L;
            lastError = null;
            refreshFuture =
                    CompletableFuture.runAsync(
                            () -> {
                                try {
                                    refreshNow();
                                } catch (Throwable var1x) {
                                    lastError = var1x;
                                    nextRefreshAt = System.currentTimeMillis() + 20000L;
                                    LOGGER.warn(
                                            "Failed to refresh remote emote catalog: {}",
                                            var1x.getMessage());
                                    throw new CompletionException(var1x);
                                }
                            },
                            EXECUTOR);
            return refreshFuture;
        }
    }

    private static int requiredInt(JsonObject var0, String var1) throws IOException {
        JsonElement var2 = var0.get(var1);
        if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber()) {
            try {
                double var3 = var2.getAsDouble();
                if (Double.isFinite(var3)
                        && var3 == Math.rint(var3)
                        && !(var3 < -2.1474836E9F)
                        && !(var3 > 2.147483647E9)) {
                    return (int) var3;
                } else {
                    throw new IOException(var1 + "");
                }
            } catch (Throwable var5) {
                throw new IOException(var1 + "", var5);
            }
        } else {
            throw new IOException(var1 + "");
        }
    }

    private static List<EmoteCatalogRemoteEmote> parseManifest(String var0) throws IOException {
        JsonObject var1;
        try {
            var1 = JsonParser.parseString(var0).getAsJsonObject();
        } catch (Throwable var16) {
            throw new IOException("Emote manifest is not valid JSON", var16);
        }

        if (requiredInt(var1, "version") != 1) {
            throw new IOException("Unsupported emote manifest version");
        }

        JsonArray var2 = requiredArray(var1, "emotes");
        if (!var2.isEmpty() && var2.size() <= 8) {
            ArrayList var3 = new ArrayList(var2.size());
            LinkedHashMap var4 = new LinkedHashMap();
            LinkedHashMap var5 = new LinkedHashMap();

            for (JsonElement var7 : var2) {
                if (!var7.isJsonObject()) {
                    throw new IOException("Emote manifest contains a non-object entry");
                }

                JsonObject var8 = var7.getAsJsonObject();
                String var9 = requiredString(var8, "id", 64);
                String var10 = requiredString(var8, "name", 96);
                String var11 = requiredString(var8, "animation", 96);
                String var12 = requiredHash(var8, "sha256");
                int var13 = requiredInt(var8, "size");
                int var14 = requiredInt(var8, "durationTicks");
                if (EMOTE_ID_PATTERN.matcher(var9).matches()
                        && var11.equals(var12 + "")
                        && var13 >= 1
                        && var13 <= 2097152
                        && var14 >= 0
                        && var14 <= 24000) {
                    EmoteCatalogRemoteEmote var15 =
                            new EmoteCatalogRemoteEmote(
                                    var9,
                                    var10,
                                    var11,
                                    var12,
                                    var13,
                                    var14,
                                    animationsDirectory().resolve(var12 + "").normalize());
                    if (var4.putIfAbsent(var9, var15) == null
                            && var5.putIfAbsent(var12, var15) == null) {
                        var3.add(var15);
                        continue;
                    }

                    throw new IOException("Emote manifest contains duplicate entries");
                }

                throw new IOException("Emote manifest contains an invalid entry");
            }

            return List.copyOf(var3);
        } else {
            throw new IOException("Emote manifest has an invalid emote count");
        }
    }

    private static void requireHash(byte[] var0, String var1, String var2) throws Exception {
        if (!matchesHash(var0, var1)) {
            throw new SecurityException(var2 + "");
        }
    }

    public static List<Path> availableFiles() {
        initialize();
        refreshIfStale();
        return snapshot.files();
    }

    private static String requiredHash(JsonObject var0, String var1) throws IOException {
        String var2 = requiredString(var0, var1, 64);
        if (!SHA256_PATTERN.matcher(var2).matches()) {
            throw new IOException(var1 + "");
        } else {
            return var2;
        }
    }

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
        if (var2.getBytes(StandardCharsets.UTF_8).length > 131072) {
            throw new IOException("Emote manifest is too large");
        }

        List<EmoteCatalogRemoteEmote> var3 = parseManifest(var2);

        for (EmoteCatalogRemoteEmote var5 : var3) {
            if (!isCachedValid(var5)) {
                byte[] var6 = downloadAsset(var5);
                requireHash(var6, var5.sha256(), "Emote animation");
                writeAtomically(var5.cachedFile(), var6);
            }
        }

        writeAtomically(manifestCachePath(), var2.getBytes(StandardCharsets.UTF_8));
        applySnapshot(var3);
        nextRefreshAt = System.currentTimeMillis() + 300000L;
        LOGGER.info("Remote emote catalog refreshed: emotes={}", var3.size());
    }

    public static void shutdown() {
        closed = true;
        EXECUTOR.shutdownNow();
    }

    private static Path cacheDirectory() {
        return FabricLoader.getInstance()
                .getGameDir()
                .toAbsolutePath()
                .normalize()
                .resolve("Rain")
                .resolve("cache")
                .resolve("emotes")
                .normalize();
    }

    private static Path manifestCachePath() {
        return cacheDirectory().resolve("manifest.json").normalize();
    }

    public static void retry() {
        synchronized (REFRESH_LOCK) {
            if (!closed && !isRefreshing()) {
                HttpClient var1 = httpClient;
                httpClient = newHttpClient();
                var1.shutdown();
                startRefresh();
            }
        }
    }

    private static byte[] downloadAsset(EmoteCatalogRemoteEmote var0) throws Exception {
        URI var1 = URI.create(var0.animationPath() + "");
        HttpRequest var2 =
                SignedRequests.INSTANCE
                        .signedBuilder(var1, "GET", "")
                        .timeout(Duration.ofSeconds(20L))
                        .header("Accept", "application/json")
                        .GET()
                        .build();
        HttpResponse var3 = httpClient.send(var2, BodyHandlers.ofByteArray());
        SignedRequests.INSTANCE.requireValidBinaryResponse(var2, var3);
        if (var3.statusCode() != 200) {
            throw new IOException(var3.statusCode() + "");
        } else {
            byte[] var4 = (byte[]) var3.body();
            if (var4.length == var0.size() && var4.length <= 2097152) {
                return var4;
            } else {
                throw new IOException("Emote animation size does not match the catalog");
            }
        }
    }

    public static boolean hasRemoteCatalog() {
        initialize();
        return !snapshot.entries().isEmpty();
    }

    private static boolean matchesHash(byte[] var0, String var1) throws Exception {
        byte[] var2 = MessageDigest.getInstance("SHA-256").digest(var0);
        byte[] var3 = HexFormat.of().parseHex(var1);
        return var2.length == var3.length && MessageDigest.isEqual(var2, var3);
    }

    private static Path normalize(Path var0) {
        return var0.toAbsolutePath().normalize();
    }

    private static void refreshAsync() {
        startRefresh();
    }

    private static HttpClient newHttpClient() {
        return HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
    }

    private static JsonArray requiredArray(JsonObject var0, String var1) throws IOException {
        JsonElement var2 = var0.get(var1);
        if (var2 != null && var2.isJsonArray()) {
            return var2.getAsJsonArray();
        } else {
            throw new IOException(var1 + "");
        }
    }

    public static Throwable lastError() {
        return lastError;
    }

    public static String displayName(Path var0) {
        if (var0 == null) {
            return null;
        }

        EmoteCatalogRemoteEmote var1 =
                (EmoteCatalogRemoteEmote) snapshot.byFile().get(normalize(var0));
        return var1 == null ? null : var1.name();
    }

    static {
        LOGGER = LoggerFactory.getLogger("Rain Emote Catalog");
        MANIFEST_URI = URI.create("https://social.rainvisuals.pro/v1/emotes/manifest");
        SHA256_PATTERN = Pattern.compile("^[a-f0-9]{64}$");
        EMOTE_ID_PATTERN = Pattern.compile("^[a-z][a-z0-9_-]{0,63}$");
        httpClient = newHttpClient();
        EXECUTOR =
                Executors.newSingleThreadExecutor(
                        var0 -> {
                            Thread var1 = new Thread(var0, "Rain-Emote-Catalog");
                            var1.setDaemon(true);
                            return var1;
                        });
        REFRESH_LOCK = new Object();
        snapshot = EmoteCatalogSnapshot.empty();
    }
}
