package kotakbaz.rain.social.presence;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.social.auth.SignedRequests;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ServerInfo;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class RainUserPresence {
    private static volatile long lastSuccessfulRequestAt;
    private static final long CHECK_INTERVAL_MS = 10000L;
    @NotNull private static volatile Set<UUID> onlineUsers;
    private static final long ROSTER_RECHECK_DELAY_MS = 2000L;
    @NotNull private static volatile Set<UUID> lastRequestedUuids;
    @Nullable private static volatile String lastServerAddress;
    private static final long FAILURE_LOG_INTERVAL_MS = 60000L;
    private static volatile long rosterRecheckAt;
    @NotNull public static final RainUserPresence INSTANCE;
    private static final long STALE_AFTER_MS = 60000L;
    private static final Logger logger;
    private static volatile boolean closed;
    private static final int MAX_UUIDS_PER_CHECK = 100;
    private static final ExecutorService executor;
    private static volatile long lastFailureLogAt;
    private static volatile boolean initialized;
    private static final HttpClient httpClient;
    @NotNull private static final AtomicBoolean requestInFlight;
    private static volatile long lastRequestAt;

    public final void shutdown() {
        closed = true;
        onlineUsers = SetsKt.emptySet();
        executor.shutdownNow();
    }

    private final Set<UUID> parseOnlineUsers(String string) {
        JsonElement jsonElement = JsonParser.parseString(string);
        if (!jsonElement.isJsonObject()) {
            boolean bl = false;
            String string2 = "Social API response is not an object";
            throw new IllegalArgumentException(string2.toString());
        }
        JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("online");
        if (!(jsonElement2 != null && jsonElement2.isJsonArray())) {
            boolean bl = false;
            String string3 = "Social API response does not contain online users";
            throw new IllegalArgumentException(string3.toString());
        }
        JsonArray jsonArray = jsonElement2.getAsJsonArray();
        Intrinsics.checkNotNullExpressionValue(jsonArray, "getAsJsonArray(...)");
        Iterable iterable = jsonArray;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl2 = false;
        Iterable iterable3 = iterable2;
        boolean bl3 = false;
        Iterator iterator2 = iterable3.iterator();
        while (iterator2.hasNext()) {
            UUID uUID;
            Object object;
            Object t;
            Object t2 = t = iterator2.next();
            boolean bl4 = false;
            JsonElement jsonElement3 = (JsonElement) t2;
            boolean bl5 = false;
            Object object2 = INSTANCE;
            try {
                object = object2;
                boolean bl6 = false;
                object = InlineResult.constructor_impl(UUID.fromString(jsonElement3.getAsString()));
            } catch (Throwable throwable) {
                object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            object2 = object;
            if ((uUID = (UUID) (InlineResult.isFailure_impl(object2) ? null : object2)) == null)
                continue;
            boolean bl7 = false;
            collection.add(uUID);
        }
        return CollectionsKt.toSet((List) collection);
    }

    private final void checkIfNeeded(MinecraftClient var1) {
        if (!initialized || closed) return;
        ClientPlayNetworkHandler handler = var1.getNetworkHandler();
        if (handler == null || var1.world == null) {
            onlineUsers = java.util.Set.of();
            lastRequestedUuids = java.util.Set.of();
            lastServerAddress = null;
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastSuccessfulRequestAt > STALE_AFTER_MS) onlineUsers = java.util.Set.of();
        String server =
                var1.getCurrentServerEntry() == null
                        ? "local"
                        : var1.getCurrentServerEntry().address;
        Set<UUID> roster = new java.util.LinkedHashSet<>();
        for (var entry : handler.getPlayerList()) roster.add(entry.getProfile().id());
        boolean changed =
                !java.util.Objects.equals(server, lastServerAddress)
                        || !roster.equals(lastRequestedUuids);
        if (changed) {
            lastRequestedUuids = java.util.Set.copyOf(roster);
            lastServerAddress = server;
            rosterRecheckAt = now + ROSTER_RECHECK_DELAY_MS;
        }
        if (now < rosterRecheckAt || (!changed && now - lastRequestAt < CHECK_INTERVAL_MS)) return;
        if (!requestInFlight.compareAndSet(false, true)) return;
        lastRequestAt = now;
        Set<UUID> requested = java.util.Set.copyOf(roster);
        try {
            executor.execute(
                    () -> checkIfNeeded$lambda$0$0(this, requested, var1, handler, server));
        } catch (java.util.concurrent.RejectedExecutionException error) {
            requestInFlight.set(false);
            this.logFailure(error);
        }
    }

    private final Set<UUID> checkBatch(List<UUID> var1) {
        try {
            JsonArray ids = new JsonArray();
            for (UUID id : var1) ids.add(id.toString());
            JsonObject root = new JsonObject();
            root.add("uuids", ids);
            String body = root.toString();
            URI endpoint =
                    URI.create(
                            System.getProperty(
                                    "rain.social.endpoint",
                                    "https://social.rainvisuals.pro/v1/presence/check"));
            HttpRequest request =
                    SignedRequests.INSTANCE
                            .signedBuilder(endpoint, "POST", body)
                            .header("Accept", "application/json")
                            .header("Content-Type", "application/json")
                            .POST(
                                    HttpRequest.BodyPublishers.ofString(
                                            body, java.nio.charset.StandardCharsets.UTF_8))
                            .build();
            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300)
                throw new java.io.IOException("Social API returned HTTP " + response.statusCode());
            SignedRequests.INSTANCE.requireValidPresenceResponse(request, response);
            return this.parseOnlineUsers(response.body());
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Presence request interrupted", error);
        } catch (java.io.IOException error) {
            throw new IllegalStateException("Presence request failed", error);
        }
    }

    private final Set<UUID> check(List<UUID> list) {
        Iterable iterable = CollectionsKt.chunked((Iterable) list, 100);
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl2 = false;
        for (Object t : iterable2) {
            Iterable iterable3 = (List) t;
            boolean bl3 = false;
            iterable3 = this.checkBatch((List<UUID>) iterable3);
            CollectionsKt.addAll(collection, iterable3);
        }
        return CollectionsKt.toSet((List) collection);
    }

    private RainUserPresence() {
        super();
    }

    private final void logFailure(Throwable throwable) {
        long l = System.currentTimeMillis();
        if (l - lastFailureLogAt < 60000L) {
            return;
        }
        lastFailureLogAt = l;
        logger.warn("Failed to update Rain users: {}", (Object) throwable.getMessage());
    }

    private static final Thread executor$lambda$0(Runnable runnable) {
        Thread thread;
        Thread thread2 = thread = new Thread(runnable, "Rain-Socials");
        boolean bl = false;
        thread2.setDaemon(true);
        return thread;
    }

    private static final void checkIfNeeded$lambda$0$0$0(
            MinecraftClient minecraftClient,
            ClientPlayNetworkHandler clientPlayNetworkHandler,
            String string,
            RainUserPresence rainUserPresence,
            Set set) {
        if (minecraftClient.getNetworkHandler() == clientPlayNetworkHandler) {
            ServerInfo serverInfo = minecraftClient.getCurrentServerEntry();
            if (Intrinsics.areEqual(serverInfo != null ? serverInfo.address : null, string)
                    && Intrinsics.areEqual(lastServerAddress, string)) {
                onlineUsers = set;
                lastSuccessfulRequestAt = System.currentTimeMillis();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final void checkIfNeeded$lambda$0$0(
            RainUserPresence rainUserPresence,
            Set set,
            MinecraftClient minecraftClient,
            ClientPlayNetworkHandler clientPlayNetworkHandler,
            String string) {
        try {
            Set<UUID> set2 = rainUserPresence.check(CollectionsKt.toList(set));
            minecraftClient.execute(
                    () ->
                            RainUserPresence.checkIfNeeded$lambda$0$0$0(
                                    minecraftClient,
                                    clientPlayNetworkHandler,
                                    string,
                                    rainUserPresence,
                                    set2));
        } catch (Throwable throwable) {
            rainUserPresence.logFailure(throwable);
        } finally {
            requestInFlight.set(false);
        }
    }

    public final void initialize() {
        if (initialized || closed) return;
        initialized = true;
        ClientTickEvents.END_CLIENT_TICK.register(this::checkIfNeeded);
    }

    public final boolean isRainUser(@NotNull UUID var1) {
        MinecraftClient client = MinecraftAccess.getMc();
        if (client.player != null && client.player.getUuid().equals(var1)) return true;
        return !closed
                && System.currentTimeMillis() - lastSuccessfulRequestAt <= STALE_AFTER_MS
                && onlineUsers.contains(var1);
    }

    static {
        INSTANCE = new RainUserPresence();
        logger = LoggerFactory.getLogger("Rain Socials");
        executor = Executors.newSingleThreadExecutor(RainUserPresence::executor$lambda$0);
        httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
        requestInFlight = new AtomicBoolean();
        onlineUsers = SetsKt.emptySet();
        lastRequestedUuids = SetsKt.emptySet();
    }

    public static /* synthetic */ String lamda$checkIfNeeded$1_7ff61924() {
        return "getOnlinePlayerIds(...)";
    }

    public static /* synthetic */ Runnable lamda$checkIfNeeded$2_2164f202(
            RainUserPresence rainUserPresence,
            Set set,
            MinecraftClient minecraftClient,
            ClientPlayNetworkHandler clientPlayNetworkHandler,
            String string) {
        return () ->
                RainUserPresence.checkIfNeeded$lambda$0$0(
                        rainUserPresence, set, minecraftClient, clientPlayNetworkHandler, string);
    }

    public static /* synthetic */ String lamda$checkBatch$1_6309e4fb() {
        return "uuids";
    }

    public static /* synthetic */ String lamda$checkBatch$2_1afd9827() {
        return "toString(...)";
    }

    public static /* synthetic */ String lamda$checkBatch$3_68a1d32f() {
        return "https://social.rainvisuals.pro/v1/presence/check";
    }

    public static /* synthetic */ String lamda$checkBatch$4_6bd2dd5d() {
        return "POST";
    }

    public static /* synthetic */ String lamda$checkBatch$5_47d0c2e0() {
        return "Accept";
    }

    public static /* synthetic */ String lamda$checkBatch$6_311a569d() {
        return "application/json";
    }

    public static /* synthetic */ String lamda$checkBatch$7_57c4d33a() {
        return "Content-Type";
    }

    public static /* synthetic */ String lamda$checkBatch$8_2a01d4aa() {
        return "application/json";
    }

    public static /* synthetic */ String lamda$checkBatch$9_6b07c4c8(int n) {
        return "Social API returned HTTP " + n;
    }

    public static /* synthetic */ String lamda$checkBatch$10_8cad98b() {
        return "body(...)";
    }

    public static /* synthetic */ ClientTickEvents.EndTick lamda$initialize$1_876c4f0(
            RainUserPresence rainUserPresence) {
        return rainUserPresence::checkIfNeeded;
    }

    public static /* synthetic */ String lamda$isRainUser$1_3c6c7782() {
        return "uuid";
    }
}
