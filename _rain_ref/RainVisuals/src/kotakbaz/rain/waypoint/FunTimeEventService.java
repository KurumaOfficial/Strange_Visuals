package kotakbaz.rain.waypoint;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.compat.KotlinDefaults;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class FunTimeEventService {
    private static final ExecutorService executor;
    @NotNull private static final Set<String> ignoredEventNames;
    @NotNull private static volatile Map<Integer, FunTimeEventServiceLiveOverride> liveOverrides;
    @NotNull private static final Comparator<EventCandidate> candidateComparator;
    @NotNull private static final AtomicBoolean loading;
    @NotNull private static volatile EventSnapshot current;
    private static final long REFRESH_INTERVAL_MS = 5000L;
    private static final HttpClient client;
    @NotNull public static final FunTimeEventService INSTANCE;
    private static final int MAX_CALIBRATION_OFFSET_SECONDS = 600;
    @Nullable private static volatile FunTimeEventServiceLiveCountdown liveCountdown;
    @NotNull private static volatile Map<Integer, Integer> systemCountdowns;

    @NotNull
    private static final String ENDPOINT = "https://api.sskyness.space/api/server/funtime/events";

    @NotNull private static final Set<String> ignoredEventIds;
    private static volatile long lastRequestAt;

    private static final boolean createEvent$lambda$6(FunTimeEventServiceRawEvent var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return Intrinsics.areEqual(var0.getType(), "system")
                && var0.getId() == null
                && var0.getSecondsLeft() > 0;
    }

    private static final int resolveSnapshotOrigin$offset(int var0, int var1) {
        return var1 - var0;
    }

    private static final Comparable candidateComparator$lambda$3(EventCandidate var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0.getSecondsLeft() > 0
                ? (Comparable) var0.getSecondsLeft()
                : (Comparable) Integer.MAX_VALUE;
    }

    private FunTimeEventService() {}

    private final FunTimeEventServiceRawEvent parseEvent(JsonObject var1) {
        if (var1 == null) {
            return null;
        }

        return new FunTimeEventServiceRawEvent(
                this.recoveredParseEventArgument1(var1),
                this.recoveredParseEventArgument2(var1),
                this.recoveredParseEventArgument3(var1),
                RangesKt.coerceAtLeast(this.intValue(var1, "time-seconds-left"), 0),
                this.recoveredParseEventArgument5(var1));
    }

    private final String recoveredParseEventArgument1(JsonObject var1) {
        String var10002 = this.string(var1, "event-type");
        if (var10002 != null) {
            String var2 = var10002;
            Locale var5 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(var5, "ROOT");
            var10002 = var2.toLowerCase(var5);
            Intrinsics.checkNotNullExpressionValue(var10002, "toLowerCase(...)");
        } else {
            var10002 = null;
        }

        if (var10002 == null) {
            var10002 = "";
        }
        return var10002;
    }

    private final String recoveredParseEventArgument2(JsonObject var1) {
        String var8;
        label32:
        {
            var8 = this.string(var1, "id");
            if (var8 != null) {
                var8 = this.normalizedValue(var8);
                if (var8 != null) {
                    String var3 = var8;
                    Locale var9 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(var9, "ROOT");
                    var8 = var3.toLowerCase(var9);
                    Intrinsics.checkNotNullExpressionValue(var8, "toLowerCase(...)");
                    break label32;
                }
            }

            var8 = null;
        }
        return var8;
    }

    private final String recoveredParseEventArgument3(JsonObject var1) {
        String var10004 = this.string(var1, "phase");
        if (var10004 != null) {
            String var4 = var10004;
            Locale var10 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(var10, "ROOT");
            var10004 = var4.toUpperCase(var10);
            Intrinsics.checkNotNullExpressionValue(var10004, "toUpperCase(...)");
        } else {
            var10004 = null;
        }
        return var10004;
    }

    private final String recoveredParseEventArgument5(JsonObject var1) {
        String var10006 = this.string(var1, "loot");
        return var10006 != null ? this.normalizedValue(var10006) : null;
    }

    private static final boolean parse$lambda$3$0(FunTimeEventServiceRawEvent var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return Intrinsics.areEqual(var0.getType(), "system")
                && var0.getId() == null
                && var0.getSecondsLeft() > 0;
    }

    private final String formatDuration(int var1) {
        String var10000;
        if (var1 >= 3600) {
            String var2 = "%d:%02d:%02d";
            Locale var3 = Locale.ROOT;
            Object[] var4 = new Object[] {var1 / 3600, var1 / 60 % 60, var1 % 60};
            var4 = var4;
            var10000 = String.format(var3, var2, Arrays.copyOf(var4, var4.length));
            Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
        } else {
            String var5 = "%d:%02d";
            Locale var6 = Locale.ROOT;
            Object[] var8 = new Object[] {var1 / 60, var1 % 60};
            var8 = var8;
            var10000 = String.format(var6, var5, Arrays.copyOf(var8, var8.length));
            Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
        }

        return var10000;
    }

    private final List<FunTimeEventServiceEvent> rebaseDeadlines(
            List<FunTimeEventServiceEvent> var1, long var2) {
        Iterable var4 = (Iterable) var1;
        boolean var5 = false;
        Iterable var6 = var4;
        Collection var7 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
        boolean var8 = false;

        for (Object var10 : var6) {
            FunTimeEventServiceEvent var11 = (FunTimeEventServiceEvent) var10;
            Collection var14 = var7;
            boolean var12 = false;
            FunTimeEventServiceEvent var10000;
            if (KotlinDefaults.startsWith$default(
                    var11.getTimerIdentity$rain_visuals(), "live:", false, 2, null)) {
                var10000 = var11;
            } else {
                Integer var15 = var11.getReportedSeconds();
                if (var15 != null) {
                    int var13 = var15;
                    var10000 =
                            FunTimeEventServiceEvent.copy$default(
                                    var11,
                                    0,
                                    null,
                                    null,
                                    null,
                                    var2 + var13 * 1000L,
                                    false,
                                    null,
                                    111,
                                    null);
                } else {
                    var10000 = var11;
                }
            }

            var14.add(var10000);
        }

        return (List<FunTimeEventServiceEvent>) var7;
    }

    private final String eventName(String var1) {
        switch (var1) {
            case "meteor_rain":
                return "Метеорит";
            case "beacon":
                return "Маяк";
            case "geyser":
                return "Гейзер";
            case "vulkan":
                return "Вулкан";
            case "myst_beacon":
                return "Мистик";
            case "deathchest":
            case "hellm":
                return "Сундук смерти";
        }

        String var3 = KotlinDefaults.replace$default(var1, '_', ' ', false, 4, null);
        String var10000;
        if (((CharSequence) var3).length() > 0) {
            StringBuilder var9 = new StringBuilder();
            char var4 = var3.charAt(0);
            StringBuilder var6 = var9;
            byte var5 = 0;
            Locale var10001 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(var10001, "ROOT");
            StringBuilder var10 = var6.append((Object) CharsKt.titlecase(var4, var10001));
            String var7 = var3;
            var5 = 1;
            String var11 = var7.substring(var5);
            Intrinsics.checkNotNullExpressionValue(var11, "substring(...)");
            var10000 = var10.append(var11).toString();
        } else {
            var10000 = var3;
        }

        return var10000;
    }

    private final Long resolveSnapshotOrigin(Map<Integer, Integer> var1, long var2) {
        FunTimeEventServiceLiveCountdown var4 = liveCountdown;
        if (var4 == null) {
            return null;
        }
        int var5 = (int) ((var4.getDeadlineAt() - var2 + 999L) / 1000L);
        if (var5 <= 0) {
            return null;
        }

        int var38;
        label92:
        {
            Integer var7 = var4.getAnarchy();
            if (var7 != null) {
                int var10 = ((Number) var7).intValue();
                int var11 = 0;
                Integer var8 = (Integer) var1.get(var10);
                if (var8 != null) {
                    Integer var21 = var8;
                    var11 = ((Number) var21).intValue();
                    boolean var12 = false;
                    int var13 = resolveSnapshotOrigin$offset(var5, var11);
                    Integer var9 = (0 <= var13 ? var13 < 601 : false) ? var21 : null;
                    if (var9 != null) {
                        var38 = var9;
                        break label92;
                    }
                }
            }

            Iterable var23 = (Iterable) var1.values();
            boolean var25 = false;
            Iterable var27 = var23;
            Collection var14 = (Collection) (new ArrayList());
            int var15 = 0;

            for (Object var17 : var27) {
                int var18 = ((Number) var17).intValue();
                boolean var19 = false;
                int var20 = resolveSnapshotOrigin$offset(var5, var18);
                if (0 <= var20 ? var20 < 601 : false) {
                    var14.add(var17);
                }
            }

            var23 = (Iterable & List) var14;
            var25 = false;
            Iterator var28 = var23.iterator();
            Object var10000;
            if (!var28.hasNext()) {
                var10000 = null;
            } else {
                Object var29 = var28.next();
                if (!var28.hasNext()) {
                    var10000 = (Integer) var29;
                } else {
                    var15 = ((Number) var29).intValue();
                    boolean var32 = false;
                    var15 = resolveSnapshotOrigin$offset(var5, var15);

                    do {
                        Object var33 = var28.next();
                        int var34 = ((Number) var33).intValue();
                        boolean var36 = false;
                        var34 = resolveSnapshotOrigin$offset(var5, var34);
                        if (var15 > var34) {
                            var29 = var33;
                            var15 = var34;
                        }
                    } while (var28.hasNext());

                    var10000 = (Integer) var29;
                }
            }

            Integer selectedCountdown = (Integer) var10000;
            if (selectedCountdown == null) {
                return null;
            }

            var38 = selectedCountdown.intValue();
        }

        int var6 = var38;
        return var2 - resolveSnapshotOrigin$offset(var5, var6) * 1000L;
    }

    static {
        INSTANCE = new FunTimeEventService();
        String[] var0 = new String[] {"airdrop", "altarundead"};
        ignoredEventIds = SetsKt.setOf(var0);
        Set var10000 = ignoredEventIds;
        var0 = new String[] {"аирдроп", "алтарь нежити"};
        ignoredEventNames = SetsKt.plus(var10000, (Iterable) SetsKt.setOf(var0));
        executor = Executors.newSingleThreadExecutor(FunTimeEventService::executor$lambda$0);
        client =
                HttpClient.newBuilder()
                        .connectTimeout(Duration.ofSeconds(5L))
                        .executor((Executor) executor)
                        .build();
        loading = new AtomicBoolean();
        current = new EventSnapshot(0L, null, false, false, 0L, 31, null);
        systemCountdowns = MapsKt.emptyMap();
        liveOverrides = MapsKt.emptyMap();
        Function1[] var2 =
                new Function1[] {
                    (Function1<EventCandidate, Comparable>)
                            FunTimeEventService::candidateComparator$lambda$0,
                    (Function1<EventCandidate, Comparable>)
                            FunTimeEventService::candidateComparator$lambda$1,
                    (Function1<EventCandidate, Comparable>)
                            FunTimeEventService::candidateComparator$lambda$2,
                    (Function1<EventCandidate, Comparable>)
                            FunTimeEventService::candidateComparator$lambda$3,
                    (Function1<EventCandidate, Comparable>)
                            FunTimeEventService::candidateComparator$lambda$4
                };
        candidateComparator = ComparisonsKt.compareBy(var2);
    }

    private static final void refreshIfNeeded$lambda$0$3(Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private static final Comparable candidateComparator$lambda$1(EventCandidate var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0.getStatus().getHasCountdown() && var0.getSecondsLeft() > 0
                ? (Comparable) 0
                : (Comparable) 1;
    }

    private final List<FunTimeEventServiceEvent> applyLiveOverrides(
            List<FunTimeEventServiceEvent> var1, long var2) {
        Map var5 = liveOverrides;
        boolean var6 = false;
        LinkedHashMap var7 = new LinkedHashMap();

        for (Object var9Object : var5.entrySet()) {
            Entry var9 = (Entry) var9Object;
            FunTimeEventServiceLiveOverride var10 =
                    (FunTimeEventServiceLiveOverride) var9.getValue();
            boolean var11 = false;
            if (var10.getExpiresAt() > var2) {
                var7.put(var9.getKey(), var9.getValue());
            }
        }

        Map var4 = (Map) var7;
        liveOverrides = var4;
        if (var4.isEmpty()) {
            return var1;
        }

        Iterable var19 = (Iterable) var1;
        var var22 = (HashSet & Collection) (new HashSet());
        boolean var25 = false;

        for (Object var30 : var19) {
            FunTimeEventServiceEvent var33 = (FunTimeEventServiceEvent) var30;
            Collection var17 = var22;
            boolean var12 = false;
            var17.add(var33.getAnarchy());
        }

        HashSet var18 = (HashSet) var22;
        List var20 = CollectionsKt.createListBuilder();
        List var23 = var20;
        var25 = false;
        Iterable var28 = (Iterable) var1;
        boolean var31 = false;

        for (Object var36 : var28) {
            FunTimeEventServiceEvent var40;
            label44:
            {
                FunTimeEventServiceEvent var13 = (FunTimeEventServiceEvent) var36;
                boolean var14 = false;
                FunTimeEventServiceLiveOverride var10001 =
                        (FunTimeEventServiceLiveOverride) var4.get(var13.getAnarchy());
                if (var10001 != null) {
                    var40 = var10001.getEvent();
                    if (var40 != null) {
                        break label44;
                    }
                }

                var40 = var13;
            }

            var23.add(var40);
        }

        Map var29 = var4;
        var31 = false;

        for (Object var37Object : var29.entrySet()) {
            Entry var37 = (Entry) var37Object;
            Entry var38 = var37;
            boolean var39 = false;
            int var15 = ((Number) var38.getKey()).intValue();
            FunTimeEventServiceLiveOverride var16 =
                    (FunTimeEventServiceLiveOverride) var38.getValue();
            if (!var18.contains(var15)) {
                var23.add(var16.getEvent());
            }
        }

        Iterable var21 = (Iterable) CollectionsKt.build(var20);
        boolean var24 = false;
        return CollectionsKt.sortedWith(
                var21, new FunTimeEventServiceApplyLiveOverridesComparator());
    }

    private static final Thread executor$lambda$0(Runnable var0) {
        Thread var1 = new Thread(var0, "Rain-FunTime-Events");
        Thread var2 = var1;
        boolean var3 = false;
        var2.setDaemon(true);
        return var1;
    }

    private static final Comparable candidateComparator$lambda$2(EventCandidate var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0.getSystem() ? (Comparable) 0 : (Comparable) 1;
    }

    // $VF: Extended synchronized range to monitorexit
    public final void syncWithLiveEvent(
            @Nullable Integer var1,
            @NotNull String var2,
            @NotNull FunTimeEventServiceStatus var3,
            @Nullable Integer var4) {
        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "status");
        if (var1 != null) {
            var1.intValue();
            String var5 =
                    StringsKt.removeSuffix(
                            ((Object) StringsKt.trim((CharSequence) var2)).toString(),
                            (CharSequence) ":");
            Set var10000 = ignoredEventNames;
            String var6 = var5;
            Locale var10001 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(var10001, "ROOT");
            String var37 = var6.toLowerCase(var10001);
            Intrinsics.checkNotNullExpressionValue(var37, "toLowerCase(...)");
            if (!var10000.contains(var37)) {
                synchronized (this) {
                    boolean var7 = false;
                    long var8 = System.currentTimeMillis();
                    Integer var34;
                    if (var4 != null) {
                        Integer var10 = var4;
                        int var11 = ((Number) var10).intValue();
                        boolean var12 = false;
                        var34 = var3.getHasCountdown() && var11 > 0 ? var10 : null;
                    } else {
                        var34 = null;
                    }

                    Integer var13 = var34;
                    Long var35;
                    if (var13 != null) {
                        int var30 = ((Number) var13).intValue();
                        boolean var14 = false;
                        var35 = var8 + var30 * 1000L;
                    } else {
                        var35 = null;
                    }

                    Long var28 = var35;
                    int var36 = var1;
                    CharSequence var31 = (CharSequence) var5;
                    Object var38;
                    if (var31.length() == 0) {
                        int var15 = var36;
                        boolean var33 = false;
                        String var16 = "Событие";
                        var36 = var15;
                        var38 = var16;
                    } else {
                        var38 = var31;
                    }

                    String eventDisplayName = (String) var38;
                    String var18 = "live:event";
                    boolean var19 = true;
                    Long var20 = var28;
                    Integer var21 = var13;
                    FunTimeEventServiceStatus var22 = var3;
                    String var23 = eventDisplayName;
                    int var24 = var36;
                    FunTimeEventServiceEvent var29 =
                            new FunTimeEventServiceEvent(
                                    var24, var23, var22, var21, var20, var19, var18);
                    INSTANCE.putLiveOverride(
                            var29, var28 != null ? var28 + 30000L : var8 + 600000L);
                    EventSnapshot var32 = current;
                    current =
                            EventSnapshot.copy$default(
                                    var32,
                                    var32.getGeneration() + 1L,
                                    INSTANCE.applyLiveOverrides(var32.getEvents(), var8),
                                    false,
                                    false,
                                    0L,
                                    28,
                                    null);
                    Unit var27 = Unit.INSTANCE;
                }
            }
        }
    }

    private final void refreshIfNeeded() {
        long var1 = System.currentTimeMillis();
        if (var1 - lastRequestAt < 5000L || !loading.compareAndSet(false, true)) {
            return;
        }
        lastRequestAt = var1;
        EventSnapshot var3 = current;
        current =
                EventSnapshot.copy$default(
                        var3, var3.getGeneration() + 1L, null, true, false, 0L, 18, null);
        HttpRequest var4 =
                HttpRequest.newBuilder(
                                URI.create("https://api.sskyness.space/api/server/funtime/events"))
                        .timeout(Duration.ofSeconds(8L))
                        .header("Accept", "application/json")
                        .GET()
                        .build();
        FunTimeEventService var5 = this;
        Object requestResult;
        try {
            kotlin.Result.Companion resultCompanion = Result.Companion;
            final FunTimeEventService var6 = var5;
            boolean var7 = false;
            CompletableFuture<HttpResponse<String>> response =
                    client.sendAsync(var4, BodyHandlers.ofString());
            Function1<HttpResponse, FunTimeEventServiceParsedResponse> parseCallback =
                    value -> FunTimeEventService.refreshIfNeeded$lambda$0$0(var6, value);
            java.util.function.Function<Object, FunTimeEventServiceParsedResponse> applyCallback =
                    value -> FunTimeEventService.refreshIfNeeded$lambda$0$1(parseCallback, value);
            CompletableFuture<FunTimeEventServiceParsedResponse> parsedResponse =
                    response.thenApply(applyCallback);
            Function2<FunTimeEventServiceParsedResponse, Throwable, Unit> completionCallback =
                    (value, error) ->
                            FunTimeEventService.refreshIfNeeded$lambda$0$2(var6, value, error);
            java.util.function.BiConsumer<Object, Object> consumer =
                    (value, error) ->
                            FunTimeEventService.refreshIfNeeded$lambda$0$3(
                                    completionCallback, value, error);
            requestResult = InlineResult.constructor_impl(parsedResponse.whenComplete(consumer));
        } catch (Throwable error) {
            kotlin.Result.Companion resultCompanion = Result.Companion;
            requestResult = InlineResult.constructor_impl(ResultKt.createFailure(error));
        }
        Object var10 = requestResult;
        if (InlineResult.exceptionOrNull_impl(var10) != null) {
            boolean var8 = false;
            INSTANCE.publishFailure();
            loading.set(false);
        }
    }

    private static final FunTimeEventServiceParsedResponse refreshIfNeeded$lambda$0$0(
            FunTimeEventService var0, HttpResponse var1) {
        int var2 = var1.statusCode();
        if (200 <= var2 ? var2 >= 300 : true) {
            boolean var3 = false;
            String var4 = "FunTime events API returned HTTP " + var1.statusCode();
            throw new IllegalArgumentException(((Object) var4).toString());
        } else {
            Object var10001 = var1.body();
            Intrinsics.checkNotNullExpressionValue(var10001, "body(...)");
            return var0.parse((String) var10001, System.currentTimeMillis());
        }
    }

    private final EventCandidate toCandidate(FunTimeEventServiceRawEvent var1) {
        kotakbaz.rain.waypoint.FunTimeEventServiceStatus var7;

        String var10000 = var1.getId();
        if (var10000 == null) {
            return null;
        }

        String var2 = var10000;
        var10000 = var1.getPhase();
        if (var10000 == null) {
            return null;
        }

        String var3;
        label44:
        {
            label43:
            {
                var3 = var10000;
                String var5 = var3;
                switch (var5.hashCode()) {
                    case -2026200673:
                        if (var5.equals("RUNNING")) {
                            var7 = FunTimeEventServiceStatus.RUNNING;
                            break label44;
                        }
                        break;
                    case -1957249943:
                        if (var5.equals("OPENED")) {
                            var7 = FunTimeEventServiceStatus.OPENED;
                            break label44;
                        }
                        break;
                    case -1768657680:
                        if (var5.equals("ACTIVATING")) {
                            break label43;
                        }
                        break;
                    case 1068039194:
                        if (var5.equals("LOOTING")) {
                            var7 = FunTimeEventServiceStatus.LOOTING;
                            break label44;
                        }
                        break;
                    case 1834295853:
                        if (var5.equals("WAITING")) {
                            var7 = FunTimeEventServiceStatus.WAITING;
                            break label44;
                        }
                        break;
                    case 2099433536:
                        if (var5.equals("STARTING")) {
                            break label43;
                        }
                }

                var7 = null;
                break label44;
            }

            var7 = FunTimeEventServiceStatus.ACTIVATING;
        }

        if (var7 == null) {
            return null;
        }

        FunTimeEventServiceStatus var4 = var7;
        return new EventCandidate(
                var2,
                var3,
                var4,
                var1.getSecondsLeft(),
                var1.getLoot(),
                Intrinsics.areEqual(var1.getType(), "system"));
    }

    private static final Comparable candidateComparator$lambda$4(EventCandidate var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return (Comparable) var0.getId();
    }

    private final String normalizedValue(String var1) {
        String var2 = ((Object) StringsKt.trim((CharSequence) var1)).toString();
        String var3 = var2;
        boolean var4 = false;
        return ((CharSequence) var3).length() > 0 && !StringsKt.equals(var3, "null", true)
                ? var2
                : null;
    }

    private static final FunTimeEventServiceParsedResponse refreshIfNeeded$lambda$0$1(
            Function1 var0, Object var1) {
        return (FunTimeEventServiceParsedResponse) var0.invoke(var1);
    }

    private final void putLiveOverride(FunTimeEventServiceEvent var1, long var2) {
        liveOverrides =
                MapsKt.plus(
                        liveOverrides,
                        TuplesKt.to(
                                var1.getAnarchy(),
                                new FunTimeEventServiceLiveOverride(var1, var2)));
    }

    private static final Comparable candidateComparator$lambda$0(EventCandidate var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return (Comparable) var0.getStatus().getPriority();
    }

    private final void publishFailure() {
        EventSnapshot var1 = current;
        current =
                EventSnapshot.copy$default(
                        var1, var1.getGeneration() + 1L, null, false, true, 0L, 18, null);
    }

    private static final boolean createEvent$lambda$0(FunTimeEventServiceRawEvent var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0.getId() != null && !ignoredEventIds.contains(var0.getId());
    }

    private final int intValue(JsonObject var1, String var2) {
        JsonObject var3 = var1;
        Object result;
        try {
            kotlin.Result.Companion resultCompanion = Result.Companion;
            JsonObject var4 = var3;
            boolean var5 = false;
            JsonElement value = var4.get(var2);
            result = InlineResult.constructor_impl(value != null ? value.getAsInt() : 0);
        } catch (Throwable error) {
            kotlin.Result.Companion resultCompanion = Result.Companion;
            result = InlineResult.constructor_impl(ResultKt.createFailure(error));
        }
        Object var7 = result;
        Integer var9 = 0;
        return ((Number) (InlineResult.isFailure_impl(var7) ? var9 : var7)).intValue();
    }

    private static final Unit refreshIfNeeded$lambda$0$2(
            FunTimeEventService var0, FunTimeEventServiceParsedResponse var1, Throwable var2) {
        if (var2 == null && var1 != null) {
            var0.publishSuccess(var1);
        } else {
            var0.publishFailure();
        }

        loading.set(false);
        return Unit.INSTANCE;
    }

    private final String string(JsonObject var1, String var2) {
        JsonElement var10000 = var1.get(var2);
        if (var10000 != null) {
            JsonElement var3 = var10000;
            JsonElement var4 = var3;
            boolean var5 = false;
            var10000 = var4.isJsonPrimitive() ? var3 : null;
            if (var10000 != null) {
                return var10000.getAsString();
            }
        }

        return null;
    }

    @NotNull
    public final EventSnapshot snapshot() {
        this.refreshIfNeeded();
        return current;
    }

    private final FunTimeEventServiceParsedResponse parse(String var1, long var2) {
        JsonElement var4 = JsonParser.parseString(var1);
        if (!var4.isJsonObject()) {
            boolean var37 = false;
            String var38 = "FunTime events response is not an object";
            throw new IllegalArgumentException(((Object) var38).toString());
        }

        JsonElement var5 = var4.getAsJsonObject().get("response");
        if (var5 == null || !var5.isJsonArray()) {
            boolean var40 = false;
            String var41 = "FunTime events response has no array";
            throw new IllegalArgumentException(((Object) var41).toString());
        }

        LinkedHashMap var6 = new LinkedHashMap();
        JsonArray var10000 = var5.getAsJsonArray();
        Intrinsics.checkNotNullExpressionValue(var10000, "getAsJsonArray(...)");
        Iterable var7 = (Iterable) var10000;
        boolean var8 = false;

        for (Object var10 : var7) {
            JsonElement var11 = (JsonElement) var10;
            boolean var12 = false;
            JsonElement var13 = var11;
            JsonElement var14 = var13;
            boolean var15 = false;
            JsonElement var83 = var14.isJsonObject() ? var13 : null;
            if (var83 != null) {
                JsonObject var84 = var83.getAsJsonObject();
                if (var84 != null) {
                    JsonObject var16 = var84;
                    String var49 = INSTANCE.string(var16, "server");
                    if (var49 != null) {
                        String var56 = var49;
                        Locale var85 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(var85, "ROOT");
                        String var86 = var56.toLowerCase(var85);
                        Intrinsics.checkNotNullExpressionValue(var86, "toLowerCase(...)");
                        String var52 = var86;
                        if (var52 != null) {
                            String var57 = StringsKt.removePrefix(var52, (CharSequence) "anarchy");
                            if (var57 != null) {
                                Integer var17 = StringsKt.toIntOrNull(var57);
                                if (var17 != null) {
                                    int var18 = var17;
                                    Map var53 = (Map) var6;
                                    Integer var58 = var18;
                                    boolean var62 = false;
                                    Object groupedEvents = var53.get(var58);
                                    Object var87;
                                    if (groupedEvents == null) {
                                        boolean var20 = false;
                                        ArrayList var70 = new ArrayList();
                                        var53.put(var58, var70);
                                        var87 = var70;
                                    } else {
                                        var87 = groupedEvents;
                                    }

                                    List var50 = (List) var87;
                                    var14 = var16.get("events");
                                    if (var14 != null) {
                                        JsonElement var63 = var14;
                                        JsonElement var19 = var63;
                                        boolean var71 = false;
                                        JsonElement var59 = var19.isJsonArray() ? var63 : null;
                                        if (var59 != null) {
                                            JsonArray var64 = var59.getAsJsonArray();
                                            if (var64 != null) {
                                                Iterable var68 = (Iterable) var64;
                                                Collection var72 = (Collection) var50;
                                                boolean var21 = false;
                                                Iterable var22 = var68;
                                                boolean var23 = false;

                                                for (Object var25 : var22) {
                                                    Object var26 = var25;
                                                    boolean var27 = false;
                                                    JsonElement var28 = (JsonElement) var26;
                                                    boolean var29 = false;
                                                    JsonElement var30 = var28;
                                                    JsonElement var31 = var30;
                                                    FunTimeEventService var32 = INSTANCE;
                                                    boolean var33 = false;
                                                    JsonElement var10001 =
                                                            Boolean.valueOf(var31.isJsonObject())
                                                                    ? var30
                                                                    : null;
                                                    FunTimeEventServiceRawEvent var88 =
                                                            var32.parseEvent(
                                                                    var10001 != null
                                                                            ? var10001
                                                                                    .getAsJsonObject()
                                                                            : null);
                                                    if (var88 != null) {
                                                        FunTimeEventServiceRawEvent var34 = var88;
                                                        boolean var35 = false;
                                                        var72.add(var34);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        HashMap var39 = new HashMap();
        Map var43 = (Map) var6;
        boolean var45 = false;
        Map var47 = var43;
        Collection var48 = (Collection) (new ArrayList(var43.size()));
        boolean var51 = false;

        for (Object var60Object : var47.entrySet()) {
            Entry var60 = (Entry) var60Object;
            Entry var61 = var60;
            Collection var36 = var48;
            boolean var65 = false;
            int var66 = ((Number) var61.getKey()).intValue();
            List var69 = (List) var61.getValue();
            Iterator var73 =
                    SequencesKt.filter(
                                    CollectionsKt.asSequence((Iterable) var69),
                                    FunTimeEventService::parse$lambda$3$0)
                            .iterator();
            Comparable var89;
            if (!var73.hasNext()) {
                var89 = null;
            } else {
                FunTimeEventServiceRawEvent var75 = (FunTimeEventServiceRawEvent) var73.next();
                boolean var78 = false;
                Comparable var76 = (Comparable) var75.getSecondsLeft();

                while (var73.hasNext()) {
                    FunTimeEventServiceRawEvent var79 = (FunTimeEventServiceRawEvent) var73.next();
                    boolean var81 = false;
                    Comparable var80 = (Comparable) var79.getSecondsLeft();
                    if (var76.compareTo(var80) < 0) {
                        var76 = var80;
                    }
                }

                var89 = var76;
            }

            Integer var82 = (Integer) var89;
            if (var82 != null) {
                int var74 = ((Number) var82).intValue();
                boolean var77 = false;
                ((Map) var39).put(var66, var74);
            }

            var36.add(INSTANCE.createEvent(var66, var69, var2));
        }

        var var44 = (Iterable & List) var48;
        var45 = false;
        List var42 = CollectionsKt.sortedWith(var44, new FunTimeEventServiceParseComparator());
        return new FunTimeEventServiceParsedResponse(var42, var2, (Map<Integer, Integer>) var39);
    }

    private final FunTimeEventServiceEvent createEvent(
            int var1, List<FunTimeEventServiceRawEvent> var2, long var3) {
        Sequence var6 =
                SequencesKt.mapNotNull(
                        SequencesKt.filter(
                                CollectionsKt.asSequence((Iterable) var2),
                                FunTimeEventService::createEvent$lambda$0),
                        new FunTimeEventServiceToCandidateAdapter(this));
        int var7 = 0;
        Sequence var8 = var6;
        Map var9 = (Map) (new LinkedHashMap());
        boolean var10 = false;

        Iterator candidateIterator = var8.iterator();
        while (candidateIterator.hasNext()) {
            Object var12 = candidateIterator.next();
            EventCandidate var13 = (EventCandidate) var12;
            boolean var14 = false;
            FunTimeEventServiceCandidateKey var15 =
                    new FunTimeEventServiceCandidateKey(var13.getId(), var13.getPhase());
            Map var16 = var9;
            FunTimeEventServiceCandidateKey var17 = var15;
            boolean var18 = false;
            Object var19 = var16.get(var17);
            Object var10000;
            if (var19 == null) {
                boolean var20 = false;
                List var80 = (List) (new ArrayList());
                var16.put(var17, var80);
                var10000 = var80;
            } else {
                var10000 = var19;
            }

            List var66 = (List) var10000;
            var66.add(var12);
        }

        Map var34 = var9;
        var7 = 0;
        Map var39 = var34;
        Collection var43 = (Collection) (new ArrayList(var34.size()));
        var10 = false;

        for (Object var59Object : var39.entrySet()) {
            Entry var59 = (Entry) var59Object;
            Entry var67 = var59;
            Collection var21 = var43;
            boolean var72 = false;
            List var77 = (List) var67.getValue();
            var21.add(INSTANCE.mergeDuplicates(var77));
        }

        List var5 = CollectionsKt.sortedWith((Iterable & List) var43, candidateComparator);
        EventCandidate var35 = (EventCandidate) CollectionsKt.firstOrNull(var5);
        if (var35 != null) {
            Iterable var41 = (Iterable) var5;
            boolean var45 = false;
            HashSet var50 = new HashSet();
            ArrayList var55 = new ArrayList();

            for (Object var70 : var41) {
                EventCandidate var75 = (EventCandidate) var70;
                boolean var79 = false;
                String var76 = var75.getId();
                if (var50.add(var76)) {
                    var55.add(var70);
                }
            }

            var7 = RangesKt.coerceAtLeast(((List) var55).size() - 1, 0);
            StringBuilder var46 = new StringBuilder();
            StringBuilder var51 = var46;
            boolean var56 = false;
            var51.append(INSTANCE.eventName(var35.getId()));
            String var82 = var35.getLoot();
            if (var82 != null) {
                String var63 = var82;
                boolean var71 = false;
                var51.append(" • ").append(var63);
            }

            if (var7 > 0) {
                var51.append(" + ещё ").append(var7);
            }

            String var42 = var46.toString();
            Integer var52 = var35.getSecondsLeft();
            int var57 = ((Number) var52).intValue();
            boolean var64 = false;
            Integer var47 = var35.getStatus().getHasCountdown() && var57 > 0 ? var52 : null;
            int var83 = var1;
            String var10001 = var42;
            FunTimeEventServiceStatus var10002 = var35.getStatus();
            Integer var10003 = var47;
            Long var10004;
            if (var47 != null) {
                int var58 = ((Number) var47).intValue();
                Integer var25 = var47;
                FunTimeEventServiceStatus var24 = var10002;
                String var23 = var42;
                int var22 = var1;
                var64 = false;
                Long var26 = var3 + var58 * 1000L;
                var83 = var22;
                var10001 = var23;
                var10002 = var24;
                var10003 = var25;
                var10004 = var26;
            } else {
                var10004 = null;
            }

            String var27 = var35.getId() + ":" + var35.getPhase();
            boolean var28 = true;
            Long var29 = var10004;
            Integer var30 = var10003;
            FunTimeEventServiceStatus var31 = var10002;
            String var32 = var10001;
            int var33 = var83;
            return new FunTimeEventServiceEvent(var33, var32, var31, var30, var29, var28, var27);
        } else {
            var8 =
                    SequencesKt.filter(
                            CollectionsKt.asSequence((Iterable) var2),
                            FunTimeEventService::createEvent$lambda$6);
            boolean var44 = false;
            Iterator var49 = var8.iterator();
            Object var81;
            if (!var49.hasNext()) {
                var81 = null;
            } else {
                Object var54 = var49.next();
                if (!var49.hasNext()) {
                    var81 = var54;
                } else {
                    FunTimeEventServiceRawEvent var60 = (FunTimeEventServiceRawEvent) var54;
                    boolean var68 = false;
                    int var61 = var60.getSecondsLeft();

                    do {
                        Object var69 = var49.next();
                        FunTimeEventServiceRawEvent var73 = (FunTimeEventServiceRawEvent) var69;
                        boolean var78 = false;
                        int var74 = var73.getSecondsLeft();
                        if (var61 < var74) {
                            var54 = var69;
                            var61 = var74;
                        }
                    } while (var49.hasNext());

                    var81 = var54;
                }
            }

            FunTimeEventServiceRawEvent var37 = (FunTimeEventServiceRawEvent) var81;
            return var37 != null
                    ? new FunTimeEventServiceEvent(
                            var1,
                            "Случайное событие",
                            FunTimeEventServiceStatus.UPCOMING,
                            var37.getSecondsLeft(),
                            var3 + var37.getSecondsLeft() * 1000L,
                            false,
                            "system:upcoming")
                    : new FunTimeEventServiceEvent(
                            var1,
                            "Нет активных событий",
                            FunTimeEventServiceStatus.IDLE,
                            null,
                            null,
                            false,
                            "system:idle");
        }
    }

    // $VF: Extended synchronized range to monitorexit
    public final void syncWithLiveCountdown(@Nullable Integer var1, int var2) {
        if (var2 > 0) {
            synchronized (this) {
                long var5;
                long var7;
                EventSnapshot var9;
                List var10000;
                label25:
                {
                    boolean var4 = false;
                    var5 = System.currentTimeMillis();
                    var7 = var5 + var2 * 1000L;
                    liveCountdown = new FunTimeEventServiceLiveCountdown(var1, var7);
                    var9 = current;
                    Long var10 = INSTANCE.resolveSnapshotOrigin(systemCountdowns, var5);
                    if (var10 != null) {
                        long var11 = ((Number) var10).longValue();
                        boolean var13 = false;
                        List var14 = INSTANCE.rebaseDeadlines(var9.getEvents(), var11);
                        if (var14 != null) {
                            var10000 = var14;
                            break label25;
                        }
                    }

                    var10000 = var9.getEvents();
                }

                List var15 = var10000;
                if (var1 != null) {
                    INSTANCE.putLiveOverride(
                            new FunTimeEventServiceEvent(
                                    var1,
                                    "Случайное событие",
                                    FunTimeEventServiceStatus.UPCOMING,
                                    var2,
                                    var7,
                                    false,
                                    "live:upcoming"),
                            var7 + 30000L);
                }

                current =
                        EventSnapshot.copy$default(
                                var9,
                                var9.getGeneration() + 1L,
                                INSTANCE.applyLiveOverrides(var15, var5),
                                false,
                                false,
                                0L,
                                28,
                                null);
                Unit var18 = Unit.INSTANCE;
            }
        }
    }

    // $VF: Extended synchronized range to monitorexit
    private final void publishSuccess(FunTimeEventServiceParsedResponse var1) {
        synchronized (this) {
            EventSnapshot var4;
            List var10000;
            label18:
            {
                boolean var3 = false;
                var4 = current;
                systemCountdowns = var1.getSystemCountdowns();
                Long var5 =
                        INSTANCE.resolveSnapshotOrigin(
                                var1.getSystemCountdowns(), var1.getFetchedAt());
                if (var5 != null) {
                    long var6 = ((Number) var5).longValue();
                    boolean var8 = false;
                    var10000 = INSTANCE.rebaseDeadlines(var1.getEvents(), var6);
                    if (var10000 != null) {
                        break label18;
                    }
                }

                var10000 = var1.getEvents();
            }

            List var9 = var10000;
            current =
                    new EventSnapshot(
                            var4.getGeneration() + 1L,
                            INSTANCE.applyLiveOverrides(var9, var1.getFetchedAt()),
                            false,
                            false,
                            var1.getFetchedAt());
            Unit var11 = Unit.INSTANCE;
        }
    }

    private final EventCandidate mergeDuplicates(List<EventCandidate> var1) {
        EventCandidate var2 = (EventCandidate) CollectionsKt.first(var1);
        Iterable var3 = (Iterable) var1;
        Object var12 = null;
        Object var11 = null;
        Object var10 = null;
        EventCandidate var9 = var2;
        Iterator var4 = var3.iterator();
        if (!var4.hasNext()) {
            throw new NoSuchElementException();
        }

        EventCandidate var5 = (EventCandidate) var4.next();
        int var6 = 0;
        int var20 = var5.getSecondsLeft();

        while (var4.hasNext()) {
            EventCandidate var24 = (EventCandidate) var4.next();
            boolean var7 = false;
            var6 = var24.getSecondsLeft();
            if (var20 < var6) {
                var20 = var6;
            }
        }

        int var13 = var20;
        var3 = (Iterable) var1;
        var13 = var13;
        var12 = var12;
        var11 = var11;
        var10 = var10;
        var9 = var9;
        var4 = var3.iterator();

        String var10000;
        while (true) {
            if (var4.hasNext()) {
                var5 = (EventCandidate) var4.next();
                boolean var26 = false;
                String var22 = var5.getLoot();
                if (var22 == null) {
                    continue;
                }

                var10000 = var22;
                break;
            }

            var10000 = null;
            break;
        }

        String var14 = var10000;
        var3 = (Iterable) var1;
        var14 = var14;
        var13 = var13;
        var12 = var12;
        var11 = var11;
        var10 = var10;
        var9 = var9;
        boolean var19 = false;
        boolean var40;
        if (var3 instanceof Collection && ((Collection) var3).isEmpty()) {
            var40 = false;
        } else {
            Iterator var23 = var3.iterator();

            while (true) {
                if (!var23.hasNext()) {
                    var40 = false;
                    break;
                }

                Object var27 = var23.next();
                EventCandidate var28 = (EventCandidate) var27;
                boolean var8 = false;
                if (var28.getSystem()) {
                    var40 = true;
                    break;
                }
            }
        }

        boolean var15 = var40;
        return EventCandidate.copy$default(
                var9,
                (String) var10,
                (String) var11,
                (FunTimeEventServiceStatus) var12,
                var13,
                var14,
                var15,
                7,
                null);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static final /* synthetic */ String access$formatDuration(
            FunTimeEventService funTimeEventService, int n) {
        return funTimeEventService.formatDuration(n);
    }

    public static final /* synthetic */ EventCandidate access$toCandidate(
            FunTimeEventService funTimeEventService,
            FunTimeEventServiceRawEvent funTimeEventServiceRawEvent) {
        return funTimeEventService.toCandidate(funTimeEventServiceRawEvent);
    }
}
