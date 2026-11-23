package kotakbaz.rain.social.presence;

import com.google.gson.JsonObject;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.social.auth.SignedRequests;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class PresenceService {
    @Nullable private static volatile String lastSuccessfulServerAddress;
    @Nullable private static volatile String lastSuccessfulUuid;
    @Nullable private static volatile String lastHeartbeatUuid;
    private static final long FAILURE_LOG_INTERVAL_MS = 60000L;
    @Nullable private static volatile String lastRequestedUuid;
    private static volatile long lastFailureLogAt;
    private static volatile boolean closed;
    @NotNull private static final Lazy minecraftVersion$delegate;
    @NotNull private static final AtomicBoolean requestInFlight;
    @Nullable private static volatile CompletableFuture<Boolean> relayPresenceFuture;
    private static final HttpClient httpClient;
    private static volatile long lastRequestAt;
    private static final Logger logger;
    @NotNull private static final Lazy clientVersion$delegate;
    private static volatile boolean initialized;
    private static final ExecutorService executor;
    @NotNull private static final Regex validClientVersion;
    @NotNull private static final Object relayPresenceLock;
    private static volatile long lastSuccessfulHeartbeatAt;
    private static final long HEARTBEAT_INTERVAL_MS = 20000L;
    @NotNull public static final PresenceService INSTANCE;
    private static final long RELAY_PRESENCE_FRESHNESS_MS = 18000L;
    @Nullable private static volatile String lastRequestedServerAddress;

    static {
        INSTANCE = new PresenceService();
        validClientVersion = new Regex("[A-Za-z0-9._+\\-]{1,32}");
        logger = LoggerFactory.getLogger("Rain Presence");
        executor = Executors.newSingleThreadExecutor(PresenceService::executor$lambda$0);
        httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
        requestInFlight = new AtomicBoolean();
        clientVersion$delegate = LazyKt.lazy(PresenceService::clientVersion_delegate$lambda$0);
        minecraftVersion$delegate =
                LazyKt.lazy(PresenceService::minecraftVersion_delegate$lambda$0);
        relayPresenceLock = new Object();
    }

    private PresenceService() {}

    private final void sendHeartbeat(String var1, String var2, String var3)
            throws java.io.IOException, InterruptedException {
        JsonObject var5 = new JsonObject();
        JsonObject var6 = var5;
        boolean var7 = false;
        var6.addProperty("uuid", var1);
        var6.addProperty("username", var2);
        var6.addProperty("clientVersion", INSTANCE.getClientVersion());
        var6.addProperty("minecraftVersion", INSTANCE.getMinecraftVersion());
        if (var3 != null) {
            var6.addProperty("serverAddress", var3);
        }

        JsonObject var4 = var5;
        String var10000 = var4.toString();
        Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
        String var11 = var10000;
        URI var12 = URI.create("https://social.rainvisuals.pro/v1/presence/heartbeat");
        SignedRequests var15 = SignedRequests.INSTANCE;
        Intrinsics.checkNotNull(var12);
        HttpRequest var13 =
                var15.cloudSignedBuilder(var12, "POST", var11)
                        .timeout(Duration.ofSeconds(8L))
                        .header("Accept", "application/json")
                        .header("Content-Type", "application/json")
                        .POST(BodyPublishers.ofString(var11))
                        .build();
        HttpResponse var8 = httpClient.send(var13, BodyHandlers.ofString());
        SignedRequests var16 = SignedRequests.INSTANCE;
        Intrinsics.checkNotNull(var13);
        Intrinsics.checkNotNull(var8);
        var16.requireValidPresenceResponse(var13, var8);
        int var9 = var8.statusCode();
        if (200 <= var9 ? var9 >= 300 : true) {
            boolean var10 = false;
            String var14 = var8.statusCode() + "";
            throw new IllegalArgumentException(((Object) var14).toString());
        }
    }

    private static final Boolean publishRelayPresence$lambda$0$2(
            PresenceServicePresenceSnapshot var0) {
        boolean var1;
        try {
            INSTANCE.sendHeartbeat(var0.getUuid(), var0.getUsername(), var0.getServerAddress());
            INSTANCE.markHeartbeatSuccessful(var0.getUuid(), var0.getServerAddress());
            var1 = true;
        } catch (Throwable var3) {
            INSTANCE.logFailure(var3);
            var1 = false;
        }

        return var1;
    }

    private final PresenceServicePresenceSnapshot currentServerSnapshot() {
        if (closed) {
            return null;
        }

        MinecraftClient presenceClient = MinecraftClient.getInstance();
        Intrinsics.checkNotNullExpressionValue(presenceClient, "getInstance(...)");
        MinecraftClient var1 = presenceClient;
        PresenceService var4 = this;

        Object var5;
        try {
            Object presenceCompanion = Result.Companion;
            UUID var10000;
            label68:
            {
                var5 = var4;
                boolean var6 = false;
                net.minecraft.client.network.ClientPlayerEntity presencePlayer = var1.player;
                if (presencePlayer != null) {
                    var10000 = presencePlayer.getUuid();
                    if (var10000 != null) {
                        break label68;
                    }
                }

                var10000 = var1.getSession().getUuidOrNull();
            }

            var5 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            var10000.toString());
        } catch (Throwable var14) {
            Object presenceCompanion = Result.Companion;
            var5 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var14));
        }

        Object presenceUuidResult = var5;
        String var26 =
                (String)
                        (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(
                                        presenceUuidResult)
                                ? null
                                : presenceUuidResult);
        if (var26 == null) {
            return null;
        }

        String var2 = var26;
        var5 = this;

        Object var21;
        try {
            Object presenceCompanion = Result.Companion;
            var21 = var5;
            boolean var7 = false;
            var21 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            var1.getSession().getUsername());
        } catch (Throwable var13) {
            Object presenceCompanion = Result.Companion;
            var21 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var13));
        }

        Object var19 = var21;
        String var27 =
                (String)
                        (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var19)
                                ? null
                                : var19);
        if (var27 == null) {
            return null;
        }

        String var3 = var27;
        ServerInfo var20 = var1.getCurrentServerEntry();
        if (var20 != null) {
            var21 = var20.address;
            if (var21 != null) {
                String var24 = ((Object) StringsKt.trim((CharSequence) var21)).toString();
                if (var24 != null) {
                    String var28 = var24.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(var28, "toLowerCase(...)");
                    String var8 = var28;
                    if (var8 != null) {
                        String var10 = var8;
                        String var11 = var10;
                        boolean var12 = false;
                        String var9 = ((CharSequence) var11).length() > 0 ? var10 : null;
                        if (var9 != null) {
                            String var15 = var9;
                            return new PresenceServicePresenceSnapshot(var2, var3, var15);
                        }
                    }
                }
            }
        }

        return null;
    }

    @JvmStatic
    @NotNull
    public static final CompletableFuture<Boolean> ensureCurrentServerPresence() {
        PresenceServicePresenceSnapshot var10000 = INSTANCE.currentServerSnapshot();
        if (var10000 == null) {
            CompletableFuture var3 = CompletableFuture.completedFuture(false);
            Intrinsics.checkNotNullExpressionValue(var3, "completedFuture(...)");
            return var3;
        }

        PresenceServicePresenceSnapshot var0 = var10000;
        boolean var1 =
                Intrinsics.areEqual(var0.getUuid(), lastSuccessfulUuid)
                        && Intrinsics.areEqual(var0.getServerAddress(), lastSuccessfulServerAddress)
                        && System.currentTimeMillis() - lastSuccessfulHeartbeatAt < 18000L;
        CompletableFuture var2;
        if (var1) {
            var2 = CompletableFuture.completedFuture(true);
            Intrinsics.checkNotNullExpressionValue(var2, "completedFuture(...)");
        } else {
            var2 = INSTANCE.publishRelayPresence(var0);
        }

        return var2;
    }

    private static final String minecraftVersion_delegate$lambda$0() {
        return (String)
                FabricLoader.getInstance()
                        .getModContainer("minecraft")
                        .map(
                                rain$presence$minecraftVersionMap(
                                        (Function1<ModContainer, String>)
                                                PresenceService
                                                        ::minecraftVersion_delegate$lambda$0$0))
                        .filter(
                                rain$presence$minecraftVersionFilter(
                                        (Function1)
                                                new PresenceServiceMatchesAdapter(
                                                        validClientVersion)))
                        .orElse("unknown");
    }

    private final void heartbeatIfNeeded(MinecraftClient var1) {
        if (!closed) {
            PresenceService var3 = this;

            Object var4;
            try {
                Object presenceCompanion = Result.Companion;
                UUID var10000;
                label96:
                {
                    var4 = var3;
                    boolean var5 = false;
                    net.minecraft.client.network.ClientPlayerEntity presencePlayer = var1.player;
                    if (presencePlayer != null) {
                        var10000 = presencePlayer.getUuid();
                        if (var10000 != null) {
                            break label96;
                        }
                    }

                    var10000 = var1.getSession().getUuidOrNull();
                }

                var4 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                var10000.toString());
            } catch (Throwable var14) {
                Object presenceCompanion = Result.Companion;
                var4 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var14));
            }

            Object presenceUuidResult = var4;
            String var2 =
                    (String)
                            (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(
                                            presenceUuidResult)
                                    ? null
                                    : presenceUuidResult);
            var4 = this;

            Object var21;
            try {
                Object presenceCompanion = Result.Companion;
                var21 = var4;
                boolean var6 = false;
                var21 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                var1.getSession().getUsername());
            } catch (Throwable var13) {
                Object presenceCompanion = Result.Companion;
                var21 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var13));
            }

            String var15;
            String var36;
            label90:
            {
                Object var19 = var21;
                var15 =
                        (String)
                                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var19)
                                        ? null
                                        : var19);
                ServerInfo presenceServer = var1.getCurrentServerEntry();
                if (presenceServer != null) {
                    String var25 = presenceServer.address;
                    if (var25 != null) {
                        String var7 = ((Object) StringsKt.trim((CharSequence) var25)).toString();
                        if (var7 != null) {
                            var36 = var7.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(var36, "toLowerCase(...)");
                            String var8 = var36;
                            if (var8 != null) {
                                String var9 = var8;
                                String var10 = var9;
                                boolean var11 = false;
                                var36 = ((CharSequence) var10).length() > 0 ? var9 : null;
                                break label90;
                            }
                        }
                    }
                }

                var36 = null;
            }

            String var20 = var36;
            if (var2 != null && var15 != null) {
                long var24 = System.currentTimeMillis();
                boolean var26 =
                        !Intrinsics.areEqual(var2, lastRequestedUuid)
                                || !Intrinsics.areEqual(var20, lastRequestedServerAddress);
                if (var26 || var24 - lastRequestAt >= 20000L) {
                    if (requestInFlight.compareAndSet(false, true)) {
                        lastRequestAt = var24;
                        lastRequestedUuid = var2;
                        lastRequestedServerAddress = var20;
                        PresenceService var27 = this;

                        Object var29;
                        try {
                            Object presenceCompanion = Result.Companion;
                            var29 = var27;
                            boolean var32 = false;
                            executor.execute(rain$presence$heartbeat(var2, var27, var15, var20));
                            var29 =
                                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                            Unit.INSTANCE);
                        } catch (Throwable var12) {
                            Object presenceCompanion = Result.Companion;
                            var29 =
                                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                            ResultKt.createFailure(var12));
                        }

                        Object var28 = var29;
                        Throwable var37 =
                                InlineResult
                                        .exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                                var28);
                        if (var37 != null) {
                            Throwable var31 = var37;
                            Throwable var33 = var31;
                            boolean var34 = false;
                            requestInFlight.set(false);
                            INSTANCE.logFailure(var33);
                        }
                    }
                }
            }
        }
    }

    private static final String clientVersion_delegate$lambda$0() {
        return (String)
                FabricLoader.getInstance()
                        .getModContainer("rain-visuals")
                        .map(
                                rain$presence$clientVersionMap(
                                        (Function1<ModContainer, String>)
                                                PresenceService::clientVersion_delegate$lambda$0$0))
                        .filter(
                                rain$presence$clientVersionFilter(
                                        (Function1)
                                                new PresenceServiceMatchesAdapter(
                                                        validClientVersion)))
                        .orElse("unknown");
    }

    private static final String minecraftVersion_delegate$lambda$0$0(ModContainer var0) {
        return var0.getMetadata().getVersion().getFriendlyString();
    }

    private static final String clientVersion_delegate$lambda$0$0(ModContainer var0) {
        return var0.getMetadata().getVersion().getFriendlyString();
    }

    public final void initialize() {
        if (!initialized) {
            initialized = true;
            ClientTickEvents.END_CLIENT_TICK.register(this::heartbeatIfNeeded);
        }
    }

    private final void sendOffline(String var1) throws java.io.IOException, InterruptedException {
        JsonObject var3 = new JsonObject();
        JsonObject var4 = var3;
        boolean var5 = false;
        var4.addProperty("uuid", var1);
        JsonObject var2 = var3;
        String var10000 = var2.toString();
        Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
        String var9 = var10000;
        URI var10 = URI.create("https://social.rainvisuals.pro/v1/presence/offline");
        SignedRequests var13 = SignedRequests.INSTANCE;
        Intrinsics.checkNotNull(var10);
        HttpRequest var11 =
                var13.cloudSignedBuilder(var10, "POST", var9)
                        .timeout(Duration.ofSeconds(5L))
                        .header("Accept", "application/json")
                        .header("Content-Type", "application/json")
                        .POST(BodyPublishers.ofString(var9))
                        .build();
        HttpResponse var6 = httpClient.send(var11, BodyHandlers.ofString());
        SignedRequests var14 = SignedRequests.INSTANCE;
        Intrinsics.checkNotNull(var11);
        Intrinsics.checkNotNull(var6);
        var14.requireValidPresenceResponse(var11, var6);
        int var7 = var6.statusCode();
        if (200 <= var7 ? var7 >= 300 : true) {
            boolean var8 = false;
            String var12 = var6.statusCode() + "";
            throw new IllegalArgumentException(((Object) var12).toString());
        }
    }

    private static final void heartbeatIfNeeded$lambda$2$0(
            String var0, PresenceService var1, String var2, String var3) {
        try {
            String var4 = lastHeartbeatUuid;
            if (var4 != null && !Intrinsics.areEqual(var4, var0)) {
                PresenceService var5 = var1;

                try {
                    Object presenceCompanion = Result.Companion;
                    PresenceService var14 = var5;
                    boolean var7 = false;
                    var14.sendOffline(var4);
                    Object var15 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    Unit.INSTANCE);
                } catch (Throwable var11) {
                    Object presenceCompanion = Result.Companion;
                    Object var6 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var11));
                }
            }

            var1.sendHeartbeat(var0, var2, var3);
            var1.markHeartbeatSuccessful(var0, var3);
        } catch (Throwable var12) {
            var1.logFailure(var12);
        } finally {
            requestInFlight.set(false);
        }
    }

    @JvmStatic
    @NotNull
    public static final CompletableFuture<Boolean> refreshCurrentServerPresence() {
        PresenceServicePresenceSnapshot var10000 = INSTANCE.currentServerSnapshot();
        if (var10000 == null) {
            CompletableFuture var1 = CompletableFuture.completedFuture(false);
            Intrinsics.checkNotNullExpressionValue(var1, "completedFuture(...)");
            return var1;
        } else {
            PresenceServicePresenceSnapshot var0 = var10000;
            return INSTANCE.publishRelayPresence(var0);
        }
    }

    private final void markHeartbeatSuccessful(String var1, String var2) {
        lastHeartbeatUuid = var1;
        lastSuccessfulUuid = var1;
        lastSuccessfulServerAddress = var2;
        lastSuccessfulHeartbeatAt = System.currentTimeMillis();
    }

    // $VF: Extended synchronized range to monitorexit
    private final CompletableFuture<Boolean> publishRelayPresence(
            PresenceServicePresenceSnapshot var1) {
        synchronized (relayPresenceLock) {
            boolean var3 = false;
            CompletableFuture<Boolean> presenceExisting = relayPresenceFuture;
            if (presenceExisting != null) {
                CompletableFuture var4 = presenceExisting;
                CompletableFuture var5 = var4;
                boolean var6 = false;
                CompletableFuture var10000 = !var5.isDone() ? var4 : null;
                if (var10000 != null) {
                    var5 = var10000;
                    var6 = false;
                    return var5;
                }
            }

            CompletableFuture var7 =
                    CompletableFuture.supplyAsync(rain$presence$supply(var1), (Executor) executor);
            relayPresenceFuture = var7;
            Intrinsics.checkNotNull(var7);
            return var7;
        }
    }

    private static final boolean clientVersion_delegate$lambda$0$2(Function1 var0, Object var1) {
        return (Boolean) var0.invoke(var1);
    }

    private final String getClientVersion() {
        Lazy var1 = clientVersion$delegate;
        return (String) var1.getValue();
    }

    private static final String clientVersion_delegate$lambda$0$1(Function1 var0, Object var1) {
        return (String) var0.invoke(var1);
    }

    private static final Thread executor$lambda$0(Runnable var0) {
        Thread var1 = new Thread(var0, "Rain-Client-Presence");
        Thread var2 = var1;
        boolean var3 = false;
        var2.setDaemon(true);
        return var1;
    }

    private final void logFailure(Throwable var1) {
        long var2 = System.currentTimeMillis();
        if (var2 - lastFailureLogAt >= 60000L) {
            lastFailureLogAt = var2;
            logger.warn("Failed to update client presence: {}", var1.getMessage());
        }
    }

    private static final String minecraftVersion_delegate$lambda$0$1(Function1 var0, Object var1) {
        return (String) var0.invoke(var1);
    }

    private final String getMinecraftVersion() {
        Lazy var1 = minecraftVersion$delegate;
        return (String) var1.getValue();
    }

    public final void shutdown() {
        closed = true;
        executor.shutdownNow();
    }

    private static final boolean minecraftVersion_delegate$lambda$0$2(Function1 var0, Object var1) {
        return (Boolean) var0.invoke(var1);
    }

    private static final java.util.function.Function<Object, String>
            rain$presence$minecraftVersionMap(Function1 fn) {
        return (value) -> PresenceService.minecraftVersion_delegate$lambda$0$1(fn, value);
    }

    private static final java.util.function.Predicate<Object> rain$presence$minecraftVersionFilter(
            Function1 fn) {
        return (value) -> PresenceService.minecraftVersion_delegate$lambda$0$2(fn, value);
    }

    private static final java.util.function.Function<Object, String> rain$presence$clientVersionMap(
            Function1 fn) {
        return (value) -> PresenceService.clientVersion_delegate$lambda$0$1(fn, value);
    }

    private static final java.util.function.Predicate<Object> rain$presence$clientVersionFilter(
            Function1 fn) {
        return (value) -> PresenceService.clientVersion_delegate$lambda$0$2(fn, value);
    }

    private static final Runnable rain$presence$heartbeat(
            String uuid, PresenceService receiver, String username, String address) {
        return () ->
                PresenceService.heartbeatIfNeeded$lambda$2$0(uuid, receiver, username, address);
    }

    private static final java.util.function.Supplier<Boolean> rain$presence$supply(
            PresenceServicePresenceSnapshot snapshot) {
        return () -> PresenceService.publishRelayPresence$lambda$0$2(snapshot);
    }
}
