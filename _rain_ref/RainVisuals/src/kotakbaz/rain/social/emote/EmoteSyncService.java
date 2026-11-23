package kotakbaz.rain.social.emote;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.emote.EmotePlayer;
import kotakbaz.rain.social.auth.SignedRequests;
import kotakbaz.rain.social.presence.PresenceService;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.player.PlayerEntity;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

public final class EmoteSyncService {
    private static final long START_RETRY_INTERVAL_MILLIS = 2000L;
    private static final Pattern UUID_PATTERN;
    private static final long POLL_INTERVAL_MILLIS = 1000L;
    private static volatile boolean initialized;
    private static final HttpClient HTTP_CLIENT;
    private static final int MAX_PLAYERS = 100;
    private static final Map<UUID, EmoteSyncServiceRemotePlayback> REMOTE;
    private static final ExecutorService EXECUTOR;
    private static final Pattern EMOTE_ID_PATTERN;
    private static volatile long lastPollAt;
    private static final Logger LOGGER;
    private static final AtomicBoolean mutationInFlight;
    private static final long RENEW_INTERVAL_MILLIS = 9000L;
    private static volatile boolean closed;
    private static volatile EmoteSyncServiceLocalPlayback localPlayback;
    private static final long FAILURE_LOG_INTERVAL_MILLIS = 60000L;
    private static volatile long lastFailureLogAt;
    private static final AtomicBoolean pollInFlight;

    public static void onLocalEmoteStopped() {
        EmoteSyncServiceLocalPlayback var0 = localPlayback;
        localPlayback = null;
        if (var0 != null) {
            sendStop(var0);
        }
    }

    private static EmoteSyncServiceActiveSnapshot fetchActive(
            UUID var0, String var1, List<UUID> var2) throws Exception {
        JsonArray var3 = new JsonArray();
        var2.forEach(var1x -> var3.add(var1x.toString()));
        JsonObject var4 = new JsonObject();
        var4.addProperty("viewerUuid", var0.toString());
        var4.addProperty("serverAddress", var1);
        var4.add("uuids", var3);
        String var5 = var4.toString();
        URI var6 = URI.create("https://social.rainvisuals.pro/v1/emotes/active");
        HttpRequest var7 =
                SignedRequests.INSTANCE
                        .signedBuilder(var6, "POST", var5)
                        .timeout(Duration.ofSeconds(8L))
                        .header("Accept", "application/json")
                        .header("Content-Type", "application/json")
                        .POST(BodyPublishers.ofString(var5))
                        .build();
        HttpResponse var8 = HTTP_CLIENT.send(var7, BodyHandlers.ofString());
        SignedRequests.INSTANCE.requireValidResponse(var7, var8);
        if (var8.statusCode() != 200) {
            throw new IllegalStateException(
                    var8.statusCode() + responseError((String) var8.body()));
        } else {
            return parseActive((String) var8.body());
        }
    }

    private static void sendLocalMutation(boolean var0) {
        EmoteSyncServiceLocalPlayback var1 = localPlayback;
        if (var1 != null && mutationInFlight.compareAndSet(false, true)) {
            localPlayback = var1.withMutationAt(System.currentTimeMillis());
            EXECUTOR.execute(
                    () -> {
                        try {
                            if (var0) {
                                postCloudMutation("/v1/emotes/renew", var1, false);
                            } else {
                                postCloudMutation("/v1/emotes/start", var1, true);
                            }

                            EmoteSyncServiceLocalPlayback var2 = localPlayback;
                            if (var2 != null && var2.eventId().equals(var1.eventId())) {
                                localPlayback = var2.withPublished(true);
                            }
                        } catch (Throwable var6) {
                            logFailure(var6);
                        } finally {
                            mutationInFlight.set(false);
                        }
                    });
        }
    }

    private static void applyRemote(MinecraftClient var0, EmoteSyncServiceActiveSnapshot var1) {
        if (!EmotePlayer.isRendererAvailable()) {
            clearRemote(var0);
        } else {
            Map<UUID, EmoteSyncServiceRemoteState> var2 = var1.states();
            REMOTE.entrySet()
                    .removeIf(
                            var2x -> {
                                if (var2.containsKey(var2x.getKey())) {
                                    return false;
                                }

                                PlayerEntity var3 =
                                        var0.world == null
                                                ? null
                                                : var0.world.getPlayerByUuid((UUID) var2x.getKey());
                                EmotePlayer.stopRemote(var3);
                                return true;
                            });

            for (Entry var4 : var2.entrySet()) {
                UUID var5 = (UUID) var4.getKey();
                EmoteSyncServiceRemoteState var6 = (EmoteSyncServiceRemoteState) var4.getValue();
                EmoteSyncServiceRemotePlayback var7 =
                        (EmoteSyncServiceRemotePlayback) REMOTE.get(var5);
                if (var7 == null || !var7.eventId().equals(var6.eventId())) {
                    PlayerEntity var8 =
                            var0.world == null ? null : var0.world.getPlayerByUuid(var5);
                    if (var8 != null && var0.player != var8) {
                        Path var9 = EmoteCatalog.emoteFile(var6.emoteId());
                        if (var9 == null) {
                            EmotePlayer.stopRemote(var8);
                            REMOTE.remove(var5);
                        } else {
                            float var10 =
                                    (float) Math.max(0L, var1.serverTime() - var6.startedAt())
                                            / 50.0F;
                            if (EmotePlayer.playRemote(var8, var9, var10)) {
                                REMOTE.put(
                                        var5, new EmoteSyncServiceRemotePlayback(var6.eventId()));
                            }
                        }
                    }
                }
            }
        }
    }

    public static void onLocalEmoteStarted(String var0) {
        if (!closed && var0 != null && EMOTE_ID_PATTERN.matcher(var0).matches()) {
            MinecraftClient var1 = MinecraftClient.getInstance();
            if (var1.player != null
                    && var1.getNetworkHandler() != null
                    && var1.getCurrentServerEntry() != null) {
                String var2 = normalizeServerAddress(var1.getCurrentServerEntry().address);
                if (var2 != null) {
                    String var3 = UUID.randomUUID().toString();
                    localPlayback =
                            new EmoteSyncServiceLocalPlayback(
                                    var1.player.getUuid(), var2, var3, var0, false, 0L);
                    PresenceService.refreshCurrentServerPresence()
                            .whenComplete(
                                    (var1x, var2x) -> {
                                        EmoteSyncServiceLocalPlayback var3x = localPlayback;
                                        if (var2x == null
                                                && Boolean.TRUE.equals(var1x)
                                                && var3x != null
                                                && var3x.eventId().equals(var3)) {
                                            sendLocalMutation(false);
                                        } else {
                                            LOGGER.warn(
                                                    "Emote was not published because this Rain client is not confirmed on the Minecraft server");
                                        }
                                    });
                }
            }
        }
    }

    private static void clearRemote(MinecraftClient var0) {
        if (!REMOTE.isEmpty()) {
            for (UUID var2 : REMOTE.keySet()) {
                PlayerEntity var3 = var0.world == null ? null : var0.world.getPlayerByUuid(var2);
                EmotePlayer.stopRemote(var3);
            }

            REMOTE.clear();
        }
    }

    private static String responseError(String var0) {
        if (var0 != null && !var0.isBlank()) {
            try {
                JsonElement var1 = JsonParser.parseString(var0);
                if (var1.isJsonObject()) {
                    JsonElement var2 = var1.getAsJsonObject().get("error");
                    if (var2 != null
                            && var2.isJsonPrimitive()
                            && var2.getAsJsonPrimitive().isString()) {
                        return var2.getAsString()
                                .replaceAll("[^a-z0-9_-]", "_")
                                .substring(0, Math.min(80, var2.getAsString().length()));
                    }
                }
            } catch (Throwable var3) {
            }

            return "invalid_error_response";
        } else {
            return "empty_response";
        }
    }

    private static void postCloudMutation(
            String var0, EmoteSyncServiceLocalPlayback var1, boolean var2) throws Exception {
        JsonObject var3 = new JsonObject();
        var3.addProperty("playerUuid", var1.playerUuid().toString());
        var3.addProperty("serverAddress", var1.serverAddress());
        var3.addProperty("eventId", var1.eventId());
        if (var2) {
            var3.addProperty("emoteId", var1.emoteId());
        }

        String var4 = var3.toString();
        URI var5 = URI.create(var0 + "");
        HttpRequest var6 =
                SignedRequests.INSTANCE
                        .cloudSignedBuilder(var5, "POST", var4)
                        .timeout(Duration.ofSeconds(8L))
                        .header("Accept", "application/json")
                        .header("Content-Type", "application/json")
                        .POST(BodyPublishers.ofString(var4))
                        .build();
        HttpResponse var7 = HTTP_CLIENT.send(var6, BodyHandlers.ofString());
        SignedRequests.INSTANCE.requireValidResponse(var6, var7);
        if (var7.statusCode() < 200 || var7.statusCode() >= 300) {
            throw new IllegalStateException(
                    var7.statusCode() + responseError((String) var7.body()));
        }
    }

    private static void tick(MinecraftClient var0) {
        EmotePlayer.tick(var0);
        if (!closed) {
            if (var0.player != null
                    && var0.getNetworkHandler() != null
                    && var0.world != null
                    && var0.getCurrentServerEntry() != null) {
                String var1 = normalizeServerAddress(var0.getCurrentServerEntry().address);
                if (var1 != null) {
                    PresenceService.ensureCurrentServerPresence();
                    EmoteSyncServiceLocalPlayback var2 = localPlayback;
                    if (var2 == null
                            || var2.serverAddress().equals(var1)
                                    && var2.playerUuid().equals(var0.player.getUuid())) {
                        if (var2 != null
                                && System.currentTimeMillis() - var2.lastMutationAt()
                                        >= (var2.published() ? 9000L : 2000L)) {
                            sendLocalMutation(var2.published());
                        }
                    } else {
                        onLocalEmoteStopped();
                    }

                    long var3 = System.currentTimeMillis();
                    if (var3 - lastPollAt >= 1000L && pollInFlight.compareAndSet(false, true)) {
                        List var5 =
                                var0.world.getPlayers().stream()
                                        .map(var0x -> var0x.getUuid())
                                        .filter(var1x -> !var1x.equals(var0.player.getUuid()))
                                        .limit(100L)
                                        .toList();
                        if (var5.isEmpty()) {
                            clearRemote(var0);
                            lastPollAt = var3;
                            pollInFlight.set(false);
                        } else {
                            lastPollAt = var3;
                            ClientPlayNetworkHandler var6 = var0.getNetworkHandler();
                            UUID var7 = var0.player.getUuid();
                            EXECUTOR.execute(
                                    () -> {
                                        try {
                                            EmoteSyncServiceActiveSnapshot var5x =
                                                    fetchActive(var7, var1, var5);
                                            var0.execute(
                                                    () -> {
                                                        if (var0.getNetworkHandler() == var6
                                                                && var0.player != null
                                                                && var0.player
                                                                        .getUuid()
                                                                        .equals(var7)
                                                                && var0.getCurrentServerEntry()
                                                                        != null
                                                                && var1.equals(
                                                                        normalizeServerAddress(
                                                                                var0
                                                                                        .getCurrentServerEntry()
                                                                                        .address))) {
                                                            applyRemote(var0, var5x);
                                                        }
                                                    });
                                        } catch (Throwable var9) {
                                            logFailure(var9);
                                        } finally {
                                            pollInFlight.set(false);
                                        }
                                    });
                        }
                    }
                }
            } else {
                if (localPlayback != null) {
                    onLocalEmoteStopped();
                }

                clearRemote(var0);
            }
        }
    }

    private static EmoteSyncServiceActiveSnapshot parseActive(String var0) {
        JsonElement var1 = JsonParser.parseString(var0);
        if (!var1.isJsonObject()) {
            throw new IllegalArgumentException("Emote relay response is not an object");
        }

        JsonObject var2 = var1.getAsJsonObject();
        long var3 = requiredLong(var2, "serverTime");
        JsonElement var5 = var2.get("states");
        if (var5 != null && var5.isJsonArray() && var5.getAsJsonArray().size() <= 100) {
            LinkedHashMap var6 = new LinkedHashMap();

            for (JsonElement var8 : var5.getAsJsonArray()) {
                if (!var8.isJsonObject()) {
                    throw new IllegalArgumentException("Emote relay state is not an object");
                }

                JsonObject var9 = var8.getAsJsonObject();
                String var10 = requiredText(var9, "playerUuid", 36);
                String var11 = requiredText(var9, "eventId", 36);
                String var12 = requiredText(var9, "emoteId", 64);
                if (UUID_PATTERN.matcher(var10).matches()
                        && UUID_PATTERN.matcher(var11).matches()
                        && EMOTE_ID_PATTERN.matcher(var12).matches()) {
                    long var13 = requiredLong(var9, "startedAt");
                    long var15 = requiredLong(var9, "expiresAt");
                    if (var13 >= 0L
                            && var13 <= var3 + 5000L
                            && var15 >= var3 - 5000L
                            && var15 <= var3 + 60000L) {
                        UUID var17 = UUID.fromString(var10);
                        if (var6.putIfAbsent(
                                        var17, new EmoteSyncServiceRemoteState(var11, var12, var13))
                                != null) {
                            throw new IllegalArgumentException(
                                    "Emote relay response has duplicate players");
                        }
                        continue;
                    }

                    throw new IllegalArgumentException("Emote relay state has invalid timestamps");
                }

                throw new IllegalArgumentException("Emote relay state has invalid identifiers");
            }

            return new EmoteSyncServiceActiveSnapshot(var3, Map.copyOf(var6));
        } else {
            throw new IllegalArgumentException("Emote relay response has invalid states");
        }
    }

    private static long requiredLong(JsonObject var0, String var1) {
        JsonElement var2 = var0.get(var1);
        if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber()) {
            try {
                return var2.getAsLong();
            } catch (Throwable var4) {
                throw new IllegalArgumentException(var1 + "", var4);
            }
        } else {
            throw new IllegalArgumentException(var1 + "");
        }
    }

    public static void initialize() {
        if (!initialized && !closed) {
            initialized = true;
            ClientTickEvents.END_CLIENT_TICK.register(EmoteSyncService::tick);
        }
    }

    private static void sendStop(EmoteSyncServiceLocalPlayback var0) {
        EXECUTOR.execute(
                () -> {
                    try {
                        postCloudMutation("/v1/emotes/stop", var0, false);
                    } catch (Throwable var2) {
                        logFailure(var2);
                    }
                });
    }

    private static void logFailure(Throwable var0) {
        long var1 = System.currentTimeMillis();
        if (var1 - lastFailureLogAt >= 60000L) {
            lastFailureLogAt = var1;
            LOGGER.warn("Emote synchronization failed: {}", var0.getMessage());
        }
    }

    public static void shutdown() {
        closed = true;
        localPlayback = null;
        EXECUTOR.shutdownNow();
        MinecraftClient var0 = MinecraftClient.getInstance();
        if (var0 != null && var0.isOnThread()) {
            clearRemote(var0);
        }
    }

    private static String normalizeServerAddress(String var0) {
        if (var0 == null) {
            return null;
        }

        String var1 = var0.trim().toLowerCase();
        return var1.matches("[a-z0-9._:\\[\\]-]{1,255}") ? var1 : null;
    }

    private EmoteSyncService() {}

    private static String requiredText(JsonObject var0, String var1, int var2) {
        JsonElement var3 = var0.get(var1);
        if (var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isString()) {
            String var4 = var3.getAsString();
            if (!var4.isBlank() && var4.length() <= var2) {
                return var4;
            } else {
                throw new IllegalArgumentException(var1 + "");
            }
        } else {
            throw new IllegalArgumentException(var1 + "");
        }
    }

    static {
        LOGGER = LoggerFactory.getLogger("Rain Emote Sync");
        UUID_PATTERN =
                Pattern.compile(
                        "^[0-9a-f]{8}-[0-9a-f]{4}-[1-5][0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$",
                        2);
        EMOTE_ID_PATTERN = Pattern.compile("^[a-z][a-z0-9_-]{0,63}$");
        HTTP_CLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
        EXECUTOR =
                Executors.newSingleThreadExecutor(
                        var0 -> {
                            Thread var1 = new Thread(var0, "Rain-Emote-Sync");
                            var1.setDaemon(true);
                            return var1;
                        });
        pollInFlight = new AtomicBoolean();
        mutationInFlight = new AtomicBoolean();
        REMOTE = new HashMap();
    }
}
