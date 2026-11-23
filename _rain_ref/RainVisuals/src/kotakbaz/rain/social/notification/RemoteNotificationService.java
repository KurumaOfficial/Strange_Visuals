package kotakbaz.rain.social.notification;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.module.modules.hud.NotifyModule;
import kotakbaz.rain.social.auth.SignedRequests;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class RemoteNotificationService {
    private static volatile boolean closed;
    private static final ExecutorService executor;
    @NotNull public static final RemoteNotificationService INSTANCE;
    @NotNull private static final ArrayDeque<RemoteNotificationServiceRemoteNotification> pending;
    @NotNull private static final AtomicBoolean requestInFlight;
    private static volatile boolean initialized;
    private static volatile long lastFailureLogAt;
    @NotNull private static final Path cursorFile;
    private static final HttpClient httpClient;
    private static volatile long cursor;
    private static final long FAILURE_LOG_INTERVAL_MS = 60000L;
    private static final long POLL_INTERVAL_MS = 10000L;
    private static volatile long lastRequestAt;
    private static final Logger logger;
    private static volatile boolean sessionSynchronized;

    private static final void initialize$lambda$0(MinecraftClient minecraftClient) {
        Intrinsics.checkNotNullParameter(minecraftClient, "client");
        INSTANCE.flushPending(minecraftClient);
        INSTANCE.requestIfNeeded(minecraftClient);
    }

    private final String string(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        if (!(jsonElement != null
                && jsonElement.isJsonPrimitive()
                && jsonElement.getAsJsonPrimitive().isString())) {
            String string2 = "Failed requirement.";
            throw new IllegalArgumentException(string2.toString());
        }
        String string3 = jsonElement.getAsString();
        Intrinsics.checkNotNullExpressionValue(string3, "getAsString(...)");
        return string3;
    }

    private final void logFailure(Throwable throwable) {
        long l = System.currentTimeMillis();
        if (l - lastFailureLogAt < 60000L) {
            return;
        }
        lastFailureLogAt = l;
        logger.warn("Failed to update remote notifications: {}", (Object) throwable.getMessage());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final void requestIfNeeded$lambda$0$0(
            RemoteNotificationService remoteNotificationService,
            long l,
            MinecraftClient minecraftClient) {
        try {
            long l2;
            RemoteNotificationServiceNotificationResponse
                    remoteNotificationServiceNotificationResponse =
                            remoteNotificationService.request(l);
            if (!sessionSynchronized) {
                long l3;
                cursor =
                        l3 =
                                Math.max(
                                        cursor,
                                        remoteNotificationServiceNotificationResponse
                                                .getLatestId());
                remoteNotificationService.persistCursor(l3);
                sessionSynchronized = true;
                return;
            }
            cursor =
                    l2 =
                            Math.max(
                                    cursor,
                                    remoteNotificationServiceNotificationResponse.getNextCursor());
            remoteNotificationService.persistCursor(l2);
            if (remoteNotificationServiceNotificationResponse.getHasMore()) {
                lastRequestAt = 0L;
            }
            minecraftClient.execute(
                    () ->
                            RemoteNotificationService.requestIfNeeded$lambda$0$0$0(
                                    remoteNotificationServiceNotificationResponse,
                                    remoteNotificationService,
                                    minecraftClient));
        } catch (Throwable throwable) {
            remoteNotificationService.logFailure(throwable);
        } finally {
            requestInFlight.set(false);
        }
    }

    private final RemoteNotificationServiceRemoteAction notificationAction(JsonObject jsonObject) {
        Object object;
        JsonElement jsonElement = jsonObject.get("action");
        if (jsonElement == null) {
            return null;
        }
        JsonElement jsonElement2 = jsonElement;
        if (!jsonElement2.isJsonObject()) {
            return null;
        }
        Object object2 = jsonObject;
        try {
            object = object2;
            boolean bl = false;
            JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
            Intrinsics.checkNotNull(jsonObject2);
            String string = INSTANCE.string(jsonObject2, "label");
            String string2 = INSTANCE.string(jsonObject2, "url");
            if (!(!StringsKt.isBlank(string) && string.length() <= 32)) {
                String string3 = "Failed requirement.";
                throw new IllegalArgumentException(string3.toString());
            }
            if (!(string2.length() <= 2048)) {
                String string4 = "Failed requirement.";
                throw new IllegalArgumentException(string4.toString());
            }
            URI uRI = URI.create(string2);
            if (!StringsKt.equals(uRI.getScheme(), "https", true)) {
                String string5 = "Failed requirement.";
                throw new IllegalArgumentException(string5.toString());
            }
            CharSequence charSequence = uRI.getHost();
            if (!(!(charSequence == null || StringsKt.isBlank(charSequence)))) {
                String string6 = "Failed requirement.";
                throw new IllegalArgumentException(string6.toString());
            }
            if (!(uRI.getUserInfo() == null)) {
                String string7 = "Failed requirement.";
                throw new IllegalArgumentException(string7.toString());
            }
            String string8 = uRI.toASCIIString();
            Intrinsics.checkNotNullExpressionValue(string8, "toASCIIString(...)");
            object =
                    InlineResult.constructor_impl(
                            new RemoteNotificationServiceRemoteAction(string, string8));
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        return (RemoteNotificationServiceRemoteAction)
                (InlineResult.isFailure_impl(object2) ? null : object2);
    }

    private final long longValue(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        if (!(jsonElement != null
                && jsonElement.isJsonPrimitive()
                && jsonElement.getAsJsonPrimitive().isNumber())) {
            String string2 = "Failed requirement.";
            throw new IllegalArgumentException(string2.toString());
        }
        String string3 = jsonElement.getAsString();
        Intrinsics.checkNotNullExpressionValue(string3, "getAsString(...)");
        return Long.parseLong(string3);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final RemoteNotificationServiceNotificationResponse parseResponse(
            String string, long l) {
        List list;
        Object object;
        long l2;
        long l3;
        JsonObject jsonObject;
        block7:
        {
            Iterator iterator2;
            Collection collection;
            block6:
            {
                block5:
                {
                    JsonElement jsonElement;
                    JsonElement jsonElement2 = JsonParser.parseString(string);
                    if (!jsonElement2.isJsonObject()) {
                        boolean bl = false;
                        String string2 = "Notification API response is not an object";
                        throw new IllegalArgumentException(string2.toString());
                    }
                    jsonObject = jsonElement2.getAsJsonObject();
                    Intrinsics.checkNotNull(jsonObject);
                    l3 = this.longValue(jsonObject, "nextCursor");
                    if (!(l3 >= l)) {
                        boolean bl = false;
                        String string3 = "Notification API returned an invalid cursor";
                        throw new IllegalArgumentException(string3.toString());
                    }
                    l2 = this.longValue(jsonObject, "latestId");
                    if (!(l2 >= l3)) {
                        boolean bl = false;
                        String string4 = "Notification API returned an invalid latest ID";
                        throw new IllegalArgumentException(string4.toString());
                    }
                    object = jsonObject.get("notifications");
                    if (object == null) break block5;
                    JsonElement jsonElement3 = (JsonElement) object;
                    Object object2 = jsonElement3;
                    boolean bl = false;
                    JsonElement jsonElement4 =
                            jsonElement =
                                    ((JsonElement) object2).isJsonArray() ? jsonElement3 : null;
                    if (jsonElement == null
                            || (jsonElement3 = jsonElement.getAsJsonArray()) == null) break block5;
                    object2 = (Iterable) ((Object) jsonElement3);
                    bl = false;
                    Object object3 = object2;
                    collection = new ArrayList();
                    boolean bl2 = false;
                    Object object4 = object3;
                    boolean bl3 = false;
                    iterator2 = ((Iterable) object4).iterator();
                    break block6;
                }
                list = null;
                break block7;
            }
            while (iterator2.hasNext()) {
                RemoteNotificationServiceRemoteNotification
                        remoteNotificationServiceRemoteNotification;
                JsonElement jsonElement;
                JsonElement jsonElement5;
                Object t;
                Object t2 = t = iterator2.next();
                boolean bl = false;
                JsonElement jsonElement6 = (JsonElement) t2;
                boolean bl4 = false;
                JsonElement jsonElement7 = jsonElement5 = jsonElement6;
                boolean bl5 = false;
                JsonElement jsonElement8 =
                        jsonElement = jsonElement7.isJsonObject() ? jsonElement5 : null;
                if ((remoteNotificationServiceRemoteNotification =
                                (jsonElement != null
                                                && (jsonElement5 = jsonElement.getAsJsonObject())
                                                        != null
                                        ? INSTANCE.toNotification((JsonObject) jsonElement5, l)
                                        : null))
                        == null) continue;
                remoteNotificationServiceRemoteNotification =
                        remoteNotificationServiceRemoteNotification;
                boolean bl6 = false;
                collection.add(remoteNotificationServiceRemoteNotification);
            }
            list = (List) collection;
        }
        List list2 = list;
        if (list == null) {
            list2 = CollectionsKt.emptyList();
        }
        object = list2;
        boolean bl = false;
        List<RemoteNotificationServiceRemoteNotification> list3 =
                CollectionsKt.sortedWith(
                        (Iterable) object, new RemoteNotificationServiceParseResponseComparator());
        return new RemoteNotificationServiceNotificationResponse(
                list3, l3, l2, this.booleanValue(jsonObject, "hasMore"));
    }

    public final void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;
        cursor = this.readCursor();
        EventBus.INSTANCE.register(NotificationListener.INSTANCE);
        ClientTickEvents.END_CLIENT_TICK.register(RemoteNotificationService::initialize$lambda$0);
    }

    private static final void requestIfNeeded$lambda$0$0$0(
            RemoteNotificationServiceNotificationResponse
                    remoteNotificationServiceNotificationResponse,
            RemoteNotificationService remoteNotificationService,
            MinecraftClient minecraftClient) {
        Iterable iterable = remoteNotificationServiceNotificationResponse.getNotifications();
        ArrayDeque<RemoteNotificationServiceRemoteNotification> arrayDeque = pending;
        boolean bl = false;
        for (Object t : iterable) {
            RemoteNotificationServiceRemoteNotification
                    remoteNotificationServiceRemoteNotification =
                            (RemoteNotificationServiceRemoteNotification) t;
            boolean bl2 = false;
            arrayDeque.addLast(remoteNotificationServiceRemoteNotification);
        }
        remoteNotificationService.flushPending(minecraftClient);
    }

    private final RemoteNotificationServiceRemoteNotification toNotification(
            JsonObject jsonObject, long l) {
        Object object;
        Object object2 = jsonObject;
        try {
            object = object2;
            boolean bl = false;
            long l2 = INSTANCE.longValue((JsonObject) object, "id");
            if (!(l2 > l)) {
                String string = "Failed requirement.";
                throw new IllegalArgumentException(string.toString());
            }
            long l3 = INSTANCE.longValue((JsonObject) object, "expiresAt");
            if (!(l3 > System.currentTimeMillis())) {
                String string = "Failed requirement.";
                throw new IllegalArgumentException(string.toString());
            }
            object =
                    InlineResult.constructor_impl(
                            new RemoteNotificationServiceRemoteNotification(
                                    l2,
                                    INSTANCE.string((JsonObject) object, "title"),
                                    INSTANCE.string((JsonObject) object, "message"),
                                    INSTANCE.string((JsonObject) object, "level"),
                                    INSTANCE.notificationAction((JsonObject) object)));
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        return (RemoteNotificationServiceRemoteNotification)
                (InlineResult.isFailure_impl(object2) ? null : object2);
    }

    static {
        INSTANCE = new RemoteNotificationService();
        logger = LoggerFactory.getLogger("Rain Notifications");
        String[] stringArray = new String[3];
        stringArray[0] = "Rain";
        stringArray[1] = "other";
        stringArray[2] = "notification-cursor.txt";
        Path path = Paths.get(System.getProperty("user.dir"), stringArray);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        cursorFile = path;
        executor = Executors.newSingleThreadExecutor(RemoteNotificationService::executor$lambda$0);
        httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
        requestInFlight = new AtomicBoolean();
        pending = new ArrayDeque();
    }

    private RemoteNotificationService() {
        super();
    }

    private final RemoteNotificationServiceNotificationResponse request(long l)
            throws java.io.IOException, java.lang.InterruptedException {
        URI uRI = URI.create("https://social.rainvisuals.pro/v1/notifications?after=" + l);
        Intrinsics.checkNotNull(uRI);
        HttpRequest httpRequest =
                SignedRequests.signedBuilder$default(
                                SignedRequests.INSTANCE, uRI, "GET", null, 4, null)
                        .timeout(Duration.ofSeconds(8L))
                        .header("Accept", "application/json")
                        .GET()
                        .build();
        HttpResponse<String> httpResponse =
                httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        Intrinsics.checkNotNull(httpRequest);
        Intrinsics.checkNotNull(httpResponse);
        SignedRequests.INSTANCE.requireValidResponse(httpRequest, httpResponse);
        int n = httpResponse.statusCode();
        if (!(200 <= n ? n < 300 : false)) {
            boolean bl = false;
            String string = "Notification API returned HTTP " + httpResponse.statusCode();
            throw new IllegalArgumentException(((Object) string).toString());
        }
        String string = httpResponse.body();
        Intrinsics.checkNotNullExpressionValue(string, "body(...)");
        return this.parseResponse(string, l);
    }

    private final boolean booleanValue(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        if (!(jsonElement != null
                && jsonElement.isJsonPrimitive()
                && jsonElement.getAsJsonPrimitive().isBoolean())) {
            String string2 = "Failed requirement.";
            throw new IllegalArgumentException(string2.toString());
        }
        return jsonElement.getAsBoolean();
    }

    private final long readCursor() {
        Object object;
        Object object2 = this;
        try {
            object = object2;
            boolean bl = false;
            String string = Files.readString(cursorFile);
            Intrinsics.checkNotNullExpressionValue(string, "readString(...)");
            object =
                    InlineResult.constructor_impl(
                            Long.parseLong(
                                    ((Object) StringsKt.trim((CharSequence) string)).toString()));
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        object = 0L;
        return RangesKt.coerceAtLeast(
                ((Number) (InlineResult.isFailure_impl(object2) ? object : object2)).longValue(),
                0L);
    }

    private final void requestIfNeeded(MinecraftClient minecraftClient) {
        block4:
        {
            Object object;
            if (closed) {
                return;
            }
            long l = System.currentTimeMillis();
            if (l - lastRequestAt < 10000L || !requestInFlight.compareAndSet(false, true)) {
                return;
            }
            lastRequestAt = l;
            long l2 = cursor;
            Object object2 = this;
            try {
                object = object2;
                boolean bl = false;
                final RemoteNotificationService requestOwner = (RemoteNotificationService) object;
                executor.execute(
                        () ->
                                RemoteNotificationService.requestIfNeeded$lambda$0$0(
                                        requestOwner, l2, minecraftClient));
                object = InlineResult.constructor_impl(Unit.INSTANCE);
            } catch (Throwable throwable) {
                object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            object2 = object;
            Throwable throwable = InlineResult.exceptionOrNull_impl(object2);
            if (throwable == null) break block4;
            Object object3 = object = throwable;
            boolean bl = false;
            requestInFlight.set(false);
            INSTANCE.logFailure((Throwable) object3);
        }
    }

    private final void flushPending(MinecraftClient minecraftClient) {
        if (minecraftClient.player == null) {
            return;
        }
        while (!((Collection) pending).isEmpty()) {
            RemoteNotificationServiceRemoteNotification
                    remoteNotificationServiceRemoteNotification = pending.removeFirst();
            RemoteNotificationServiceRemoteAction remoteNotificationServiceRemoteAction =
                    remoteNotificationServiceRemoteNotification.getAction();
            RemoteNotificationServiceRemoteAction remoteNotificationServiceRemoteAction2 =
                    remoteNotificationServiceRemoteNotification.getAction();
            NotifyModule.INSTANCE.showRemoteNotification(
                    remoteNotificationServiceRemoteNotification.getId(),
                    remoteNotificationServiceRemoteNotification.getTitle(),
                    remoteNotificationServiceRemoteNotification.getMessage(),
                    remoteNotificationServiceRemoteNotification.getLevel(),
                    remoteNotificationServiceRemoteAction != null
                            ? remoteNotificationServiceRemoteAction.getLabel()
                            : null,
                    remoteNotificationServiceRemoteAction2 != null
                            ? remoteNotificationServiceRemoteAction2.getUrl()
                            : null);
        }
    }

    private static final Thread executor$lambda$0(Runnable runnable) {
        Thread thread;
        Thread thread2 = thread = new Thread(runnable, "Rain-Remote-Notifications");
        boolean bl = false;
        thread2.setDaemon(true);
        return thread;
    }

    public final void shutdown() {
        closed = true;
        EventBus.INSTANCE.unregister(NotificationListener.INSTANCE);
        executor.shutdownNow();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void persistCursor(long l) {
        block8:
        {
            Object object;
            Object object2 = this;
            try {
                Object object3;
                object = object2;
                boolean bl = false;
                Files.createDirectories(cursorFile.getParent(), new FileAttribute[0]);
                Path path =
                        Files.createTempFile(
                                cursorFile.getParent(),
                                "notification-cursor.",
                                ".tmp",
                                new FileAttribute[0]);
                try {
                    object3 =
                            new OpenOption[] {
                                StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE
                            };
                    Files.writeString(
                            path, (CharSequence) String.valueOf(l), (OpenOption[]) object3);
                    try {
                        object3 =
                                new CopyOption[] {
                                    StandardCopyOption.ATOMIC_MOVE,
                                    StandardCopyOption.REPLACE_EXISTING
                                };
                        object3 = Files.move(path, cursorFile, (CopyOption[]) object3);
                    } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                        CopyOption[] copyOptionArray =
                                new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                        object3 = Files.move(path, cursorFile, copyOptionArray);
                    }
                } finally {
                    Files.deleteIfExists(path);
                }
                object = InlineResult.constructor_impl(object3);
            } catch (Throwable throwable) {
                object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            object2 = object;
            Throwable throwable = InlineResult.exceptionOrNull_impl(object2);
            if (throwable == null) break block8;
            Object object4 = object = throwable;
            boolean bl = false;
            INSTANCE.logFailure((Throwable) object4);
        }
    }
}
