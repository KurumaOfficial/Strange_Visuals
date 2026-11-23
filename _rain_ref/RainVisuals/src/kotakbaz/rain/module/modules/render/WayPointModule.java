package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.KeyEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerContext;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;
import kotakbaz.rain.waypoint.FunTimeEventDelayParserLine;
import kotakbaz.rain.waypoint.FunTimeEventDelayParserLineCoordinates;
import kotakbaz.rain.waypoint.FunTimeEventDelayParserLineEventName;
import kotakbaz.rain.waypoint.FunTimeEventDelayParserLineHeader;
import kotakbaz.rain.waypoint.FunTimeEventDelayParserLineNoActiveEvent;
import kotakbaz.rain.waypoint.FunTimeEventDelayParserLineStatus;
import kotakbaz.rain.waypoint.FunTimeEventParser;
import kotakbaz.rain.waypoint.FunTimeEventService;
import kotakbaz.rain.waypoint.FunTimeEventServiceStatus;
import kotakbaz.rain.waypoint.WaypointManager;
import kotakbaz.rain.waypoint.WaypointManagerWayPoint;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class WayPointModule extends ClientModule {
    @NotNull private static final BindSetting removeLastWaypointKey;
    @NotNull public static final WayPointModule INSTANCE;
    @NotNull private static final Regex eventCountdownHoursRegex;
    @Nullable private static String lastFunTimeSessionKey;
    @Nullable private static String pendingEventsApiName;
    @NotNull private static final SliderSetting fadeWaypointHideDistance;
    @NotNull private static final Regex eventCoordinatesRegex;
    @NotNull private static final BindSetting quickWaypointKey;
    @NotNull private static final Regex eventCountdownSecondsRegex;
    private static boolean deathHandled;
    @NotNull private static final String DEATH_WAYPOINT_NAME = "Death Point";
    private static final long AUTO_EVENT_INITIAL_REQUEST_DELAY_MS = 1500L;
    private static boolean autoEventDelayRequestPending;
    @NotNull private static final Regex eventDelayNameRegex;
    @NotNull private static final BooleanSetting deathPoint;
    @NotNull private static final BooleanSetting showWaypoints;
    private static long pendingEventsApiNameAt;
    @Nullable private static String pendingEventNameFromDelay;
    private static long pendingEventNameFromDelayAt;
    @NotNull private static final Regex eventNameLineRegex;
    private static final long AUTO_EVENT_REFRESH_INTERVAL_MS = 15000L;
    @NotNull private static final Regex eventCountdownMinutesRegex;
    @NotNull private static final String EVENT_WAYPOINT_NAME = "Event";
    private static long ignoreEventDelayResponsesUntil;
    @NotNull private static final LinkedHashMap<Integer, String> autoEventNames;
    private static long nextAutoEventDelayRequestAt;
    @Nullable private static BlockPos lastAlivePos;
    private static long autoEventDelayResponseDeadlineAt;
    @NotNull private static final SliderSetting waypointScale;

    @NotNull
    private static final LinkedHashMap<Integer, WayPointModuleDetectedEvent> autoEventPoints;

    @NotNull private static final BooleanSetting fadeWaypointOnCloseDistance;
    private static final float DEFAULT_WAYPOINT_HIDE_DISTANCE = 3.0F;
    private static final long AUTO_EVENT_RESPONSE_SETTLE_MS = 500L;
    @Nullable private static Integer currentAutoEventIndex;
    private static final double WAYPOINT_FADE_DISTANCE = 4.0;
    private static boolean autoEventDelayResponseStarted;
    @NotNull private static final BooleanSetting autoEventPoint;
    private static final long AUTO_EVENT_STALE_RESPONSE_GUARD_MS = 1000L;
    private static long autoEventDelayResponseSettleAt;
    @NotNull private static final List<Pair<String, String>> knownEventNames;
    private static final long EVENT_DELAY_CONTEXT_TIMEOUT_MS = 6000L;
    @Nullable private static Integer lastKnownAnarchyNumber;
    @NotNull private static final String EVENT_DELAY_COMMAND = "event delay";
    @NotNull private static final Regex anarchyRegex;

    private final void replaceEventWaypoints(Collection<WayPointModuleDetectedEvent> var1) {
        List var2 = WaypointManager.INSTANCE.getWayPoints();
        Sequence var4 =
                SequencesKt.filterNot(
                        CollectionsKt.asSequence((Iterable) var2),
                        WayPointModule::replaceEventWaypoints$lambda$0);
        var var5 = (HashSet & Collection) (new HashSet());
        boolean var6 = false;

        for (Iterator waypointIterator = var4.iterator(); waypointIterator.hasNext(); ) {
            Object var8 = waypointIterator.next();
            WaypointManagerWayPoint var9 = (WaypointManagerWayPoint) var8;
            Collection var19 = var5;
            boolean var10 = false;
            String var11 = var9.getName();
            Locale var10000 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            String var70 = var11.toLowerCase(var10000);
            Intrinsics.checkNotNullExpressionValue(var70, "toLowerCase(...)");
            var19.add(var70);
        }

        HashSet var3 = (HashSet) var5;
        HashSet var20 = new HashSet();
        Iterable var22 = (Iterable) var1;
        boolean var24 = false;
        Iterable var27 = var22;
        Collection var31 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var22, 10)));
        int var37 = 0;

        for (Object var12 : var27) {
            WayPointModuleDetectedEvent var13 = (WayPointModuleDetectedEvent) var12;
            Collection var68 = var31;
            boolean var14 = false;
            String var15 =
                    INSTANCE.resolveEventWaypointName(
                            var13.getName(), (Set<String>) var3, (Set<String>) var20);
            var68.add(new WayPointModuleDesiredEventWaypoint(var15, var13.getPos()));
        }

        List var21 = (List) var31;
        Iterable var25 = (Iterable) var2;
        boolean var28 = false;
        Iterable var32 = var25;
        Collection var38 = (Collection) (new ArrayList());
        boolean var44 = false;

        for (Object var54 : var32) {
            WaypointManagerWayPoint var59 = (WaypointManagerWayPoint) var54;
            boolean var64 = false;
            if (var59.getEvent()) {
                var38.add(var54);
            }
        }

        List var23 = (List) var38;
        var27 = (Iterable) var23;
        boolean var33 = false;
        var37 =
                RangesKt.coerceAtLeast(
                        MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var27, 10)), 16);
        Iterable var45 = var27;
        Map var50 = (Map) (new LinkedHashMap(var37));
        boolean var55 = false;

        for (Object var65 : var45) {
            WaypointManagerWayPoint var16 = (WaypointManagerWayPoint) var65;
            Map var69 = var50;
            boolean var17 = false;
            String var18 = var16.getName();
            Locale var71 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            String var72 = var18.toLowerCase(var71);
            Intrinsics.checkNotNullExpressionValue(var72, "toLowerCase(...)");
            var69.put(var72, var65);
        }

        boolean var76;
        label81:
        {
            Map var26 = var50;
            if (var23.size() == var21.size()) {
                Iterable var34 = (Iterable) var21;
                boolean var40 = false;
                if (var34 instanceof Collection && ((Collection) var34).isEmpty()) {
                    var76 = true;
                } else {
                    Iterator var46 = var34.iterator();

                    while (true) {
                        if (!var46.hasNext()) {
                            var76 = true;
                            break;
                        }

                        Object var51 = var46.next();
                        WayPointModuleDesiredEventWaypoint var56 =
                                (WayPointModuleDesiredEventWaypoint) var51;
                        boolean var61 = false;
                        String var66 = var56.getName();
                        Locale var10001 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
                        String var77 = var66.toLowerCase(var10001);
                        Intrinsics.checkNotNullExpressionValue(var77, "toLowerCase(...)");
                        WaypointManagerWayPoint var73 = (WaypointManagerWayPoint) var26.get(var77);
                        if (var73 == null) {
                            var76 = false;
                        } else {
                            WaypointManagerWayPoint var67 = var73;
                            var76 =
                                    var67.getX() == var56.getPos().getX()
                                            && var67.getY() == var56.getPos().getY()
                                            && var67.getZ() == var56.getPos().getZ();
                        }

                        if (!var76) {
                            var76 = false;
                            break;
                        }
                    }
                }

                if (var76) {
                    var76 = true;
                    break label81;
                }
            }

            var76 = false;
        }

        boolean var30 = var76;
        if (!var30) {
            Iterable var35 = (Iterable) var23;
            boolean var41 = false;

            for (Object var52 : var35) {
                WaypointManagerWayPoint var57 = (WaypointManagerWayPoint) var52;
                boolean var62 = false;
                WaypointManager.INSTANCE.remove(var57.getName());
            }

            Iterable var36 = (Iterable) var21;
            var41 = false;

            for (Object var53 : var36) {
                WayPointModuleDesiredEventWaypoint var58 =
                        (WayPointModuleDesiredEventWaypoint) var53;
                boolean var63 = false;
                WaypointManager.INSTANCE.add(var58.getName(), true, var58.getPos());
            }
        }
    }

    private final void clearEventDelayContext() {
        pendingEventNameFromDelay = null;
        pendingEventNameFromDelayAt = 0L;
    }

    private final Integer extractAnarchyNumber(String var1) {
        MatchResult var2 =
                KotlinDefaults.find$default(anarchyRegex, (CharSequence) var1, 0, 2, null);
        if (var2 != null) {
            List var3 = var2.getGroupValues();
            if (var3 != null) {
                String var4 = (String) CollectionsKt.getOrNull(var3, 1);
                if (var4 != null) {
                    return StringsKt.toIntOrNull(var4);
                }
            }
        }

        return null;
    }

    @NotNull
    public final BooleanSetting getShowWaypoints() {
        return showWaypoints;
    }

    @NotNull
    public final BooleanSetting getDeathPoint() {
        return deathPoint;
    }

    private static final boolean replaceEventWaypoints$lambda$0(WaypointManagerWayPoint var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0.getEvent();
    }

    private static final boolean fadeWaypointHideDistance$lambda$0() {
        return (Boolean) fadeWaypointOnCloseDistance.getValue();
    }

    @Override
    public boolean canToggle() {
        return false;
    }

    private final boolean handleEventDelayLine(FunTimeEventDelayParserLine var1) {
        long var2 = System.currentTimeMillis();
        this.clearExpiredEventDelayState(var2);
        if (!autoEventDelayRequestPending && var2 < ignoreEventDelayResponsesUntil) {
            return true;
        }

        boolean var4 = autoEventDelayRequestPending;
        FunTimeEventDelayParserLine var5 = var1;
        if (Intrinsics.areEqual(var5, FunTimeEventDelayParserLineHeader.INSTANCE)) {
            if (var4) {
                autoEventDelayResponseStarted = true;
                autoEventNames.clear();
                autoEventPoints.clear();
                currentAutoEventIndex = null;
                autoEventDelayResponseSettleAt = 0L;
                this.touchAutoEventDelayResponse(var2);
            } else {
                this.clearEventDelayContext();
            }
        } else if (var5 instanceof FunTimeEventDelayParserLineNoActiveEvent) {
            if (var4) {
                this.replaceEventWaypoints(CollectionsKt.<WayPointModuleDetectedEvent>emptyList());
                this.clearAutoEventDelayResponse();
            } else {
                this.removeEventWaypoints();
            }

            this.clearEventDelayContext();
        } else if (var5 instanceof FunTimeEventDelayParserLineEventName) {
            if (var4) {
                autoEventDelayResponseStarted = true;
                ((Map) autoEventNames)
                        .put(
                                ((FunTimeEventDelayParserLineEventName) var1).getIndex(),
                                ((FunTimeEventDelayParserLineEventName) var1).getName());
                currentAutoEventIndex = ((FunTimeEventDelayParserLineEventName) var1).getIndex();
                autoEventDelayResponseSettleAt = 0L;
                this.touchAutoEventDelayResponse(var2);
            } else {
                pendingEventNameFromDelay = ((FunTimeEventDelayParserLineEventName) var1).getName();
                pendingEventNameFromDelayAt = var2;
            }
        } else if (var5 instanceof FunTimeEventDelayParserLineStatus) {
            if (var4 && autoEventDelayResponseStarted) {
                this.touchAutoEventDelayResponse(var2);
            }
        } else {
            if (!(var5 instanceof FunTimeEventDelayParserLineCoordinates)) {
                throw new NoWhenBranchMatchedException();
            }

            BlockPos var6 =
                    new BlockPos(
                            ((FunTimeEventDelayParserLineCoordinates) var1).getX(),
                            ((FunTimeEventDelayParserLineCoordinates) var1).getY(),
                            ((FunTimeEventDelayParserLineCoordinates) var1).getZ());
            if (var4) {
                autoEventDelayResponseStarted = true;
                int var10000;
                if (currentAutoEventIndex != null) {
                    var10000 = currentAutoEventIndex;
                } else {
                    Set var9 = autoEventNames.keySet();
                    Intrinsics.checkNotNullExpressionValue(var9, "<get-keys>(...)");
                    Integer var10 = (Integer) CollectionsKt.lastOrNull((Iterable) var9);
                    var10000 = var10 != null ? var10 : 1;
                }

                int var7 = var10000;
                String var11 = (String) autoEventNames.get(var7);
                if (var11 == null) {
                    var11 = pendingEventNameFromDelay;
                    if (pendingEventNameFromDelay == null) {
                        var11 = "Event";
                    }
                }

                String var8 = var11;
                ((Map) autoEventPoints).put(var7, new WayPointModuleDetectedEvent(var8, var6));
                autoEventDelayResponseSettleAt = var2 + 500L;
                this.touchAutoEventDelayResponse(var2);
            } else {
                String var10001 = pendingEventNameFromDelay;
                if (pendingEventNameFromDelay == null) {
                    var10001 = "Event";
                }

                this.putEventWaypoint(var10001, var6);
                this.clearEventDelayContext();
            }
        }

        return var4;
    }

    private WayPointModule() {
        super("WayPoint", ModuleCategories.getRENDER(), "Waypoint Settings", "WayPointModule");
    }

    private final void finishSettledOrExpiredAutoResponse(long var1) {
        this.clearExpiredEventDelayState(var1);
        if (autoEventDelayRequestPending) {
            if (autoEventDelayResponseSettleAt > 0L && var1 >= autoEventDelayResponseSettleAt) {
                Collection var3 = autoEventPoints.values();
                Intrinsics.checkNotNullExpressionValue(var3, "<get-values>(...)");
                this.replaceEventWaypoints(var3);
                this.clearAutoEventDelayResponse();
            } else if (var1 >= autoEventDelayResponseDeadlineAt) {
                if (!((Map) autoEventPoints).isEmpty()) {
                    Collection var10001 = autoEventPoints.values();
                    Intrinsics.checkNotNullExpressionValue(var10001, "<get-values>(...)");
                    this.replaceEventWaypoints(var10001);
                } else {
                    ignoreEventDelayResponsesUntil = var1 + 1000L;
                }

                this.clearAutoEventDelayResponse();
            }
        }
    }

    private final void clearExpiredEventDelayState(long var1) {
        if (pendingEventNameFromDelay != null && var1 - pendingEventNameFromDelayAt > 6000L) {
            this.clearEventDelayContext();
        }
    }

    private final void putEventWaypoint(String var1, BlockPos var2) {
        this.replaceEventWaypoints(
                (Collection<WayPointModuleDetectedEvent>)
                        CollectionsKt.listOf(new WayPointModuleDetectedEvent(var1, var2)));
    }

    @Subscribe
    public final void onKey(@NotNull KeyEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        Integer var10000 = (Integer) var1.get(KeyEvent.Companion.getBUTTON());
        if (var10000 != null) {
            int var2 = var10000;
            if (!Intrinsics.areEqual(var1.get(KeyEvent.Companion.getMOUSE()), true)) {
                if (!Intrinsics.areEqual(var1.get(KeyEvent.Companion.getRELEASE()), true)) {
                    if (MinecraftAccess.getMc().player != null
                            && MinecraftAccess.getMc().world != null
                            && MinecraftAccess.getMc().currentScreen == null) {
                        if (((Number) quickWaypointKey.getValue()).intValue() != -1
                                && ((Number) quickWaypointKey.getValue()).intValue() == var2) {
                            WaypointManager.INSTANCE.createQuickWaypoint();
                        } else {
                            if (((Number) removeLastWaypointKey.getValue()).intValue() != -1
                                    && ((Number) removeLastWaypointKey.getValue()).intValue()
                                            == var2) {
                                WaypointManager.INSTANCE.removeLastWaypoint();
                            }
                        }
                    }
                }
            }
        }
    }

    @NotNull
    public final SliderSetting getWaypointScale() {
        return waypointScale;
    }

    private final void touchAutoEventDelayResponse(long var1) {
        autoEventDelayResponseDeadlineAt = var1 + 6000L;
    }

    @Override
    public void toggle() {}

    private final Integer parseEventCountdownSeconds(String var1) {
        int var11;
        label52:
        {
            MatchResult var10000 =
                    KotlinDefaults.find$default(
                            eventCountdownHoursRegex, (CharSequence) var1, 0, 2, null);
            if (var10000 != null) {
                List var8 = var10000.getGroupValues();
                if (var8 != null) {
                    String var9 = (String) CollectionsKt.getOrNull(var8, 1);
                    if (var9 != null) {
                        Integer var10 = StringsKt.toIntOrNull(var9);
                        if (var10 != null) {
                            var11 = var10;
                            break label52;
                        }
                    }
                }
            }

            var11 = 0;
        }

        int var2;
        label45:
        {
            var2 = var11;
            MatchResult var12 =
                    KotlinDefaults.find$default(
                            eventCountdownMinutesRegex, (CharSequence) var1, 0, 2, null);
            if (var12 != null) {
                List var13 = var12.getGroupValues();
                if (var13 != null) {
                    String var14 = (String) CollectionsKt.getOrNull(var13, 1);
                    if (var14 != null) {
                        Integer var15 = StringsKt.toIntOrNull(var14);
                        if (var15 != null) {
                            var11 = var15;
                            break label45;
                        }
                    }
                }
            }

            var11 = 0;
        }

        int var3;
        label38:
        {
            var3 = var11;
            MatchResult var17 =
                    KotlinDefaults.find$default(
                            eventCountdownSecondsRegex, (CharSequence) var1, 0, 2, null);
            if (var17 != null) {
                List var18 = var17.getGroupValues();
                if (var18 != null) {
                    String var19 = (String) CollectionsKt.getOrNull(var18, 1);
                    if (var19 != null) {
                        Integer var20 = StringsKt.toIntOrNull(var19);
                        if (var20 != null) {
                            var11 = var20;
                            break label38;
                        }
                    }
                }
            }

            var11 = 0;
        }

        int var4 = var11;
        Integer var5 = var2 * 3600 + var3 * 60 + var4;
        int var6 = ((Number) var5).intValue();
        boolean var7 = false;
        return var6 > 0 ? var5 : null;
    }

    private static final boolean _init_$lambda$0() {
        return false;
    }

    private final void syncEventsApiMessage(String var1, String var2) {
        java.lang.String var18;

        Integer var10000 = lastKnownAnarchyNumber;
        if (lastKnownAnarchyNumber == null) {
            var10000 = this.findCurrentAnarchyNumber();
        }

        Integer var3 = var10000;
        boolean var4 =
                KotlinDefaults.contains$default(
                                (CharSequence) var2,
                                (CharSequence) "до следующего ивента",
                                false,
                                2,
                                null)
                        || KotlinDefaults.contains$default(
                                (CharSequence) var2,
                                (CharSequence) "until next event",
                                false,
                                2,
                                null);
        if (var4) {
            var10000 = this.parseEventCountdownSeconds(var2);
            if (var10000 != null) {
                int var15 = ((Number) var10000).intValue();
                boolean var17 = false;
                FunTimeEventService.INSTANCE.syncWithLiveCountdown(var3, var15);
            }

            pendingEventsApiName = null;
            pendingEventsApiNameAt = 0L;
        } else {
            label68:
            {
                MatchResult var6 =
                        eventDelayNameRegex.matchEntire(
                                (CharSequence) StringsKt.trim((CharSequence) var1).toString());
                if (var6 != null) {
                    List var7 = var6.getGroupValues();
                    if (var7 != null) {
                        String var8 = (String) CollectionsKt.getOrNull(var7, 2);
                        if (var8 != null) {
                            String var9 = StringsKt.trim((CharSequence) var8).toString();
                            if (var9 != null) {
                                String var10 = var9;
                                String var11 = var10;
                                boolean var12 = false;
                                var18 = ((CharSequence) var11).length() > 0 ? var10 : null;
                                break label68;
                            }
                        }
                    }
                }

                var18 = null;
            }

            String var5 = var18;
            if (var5 != null) {
                pendingEventsApiName = var5;
                pendingEventsApiNameAt = System.currentTimeMillis();
            } else {
                boolean var13 =
                        KotlinDefaults.contains$default(
                                        (CharSequence) var2,
                                        (CharSequence) "статус",
                                        false,
                                        2,
                                        null)
                                || KotlinDefaults.contains$default(
                                        (CharSequence) var2,
                                        (CharSequence) "status",
                                        false,
                                        2,
                                        null);
                if (var13) {
                    if (pendingEventsApiName != null) {
                        String var14 = pendingEventsApiName;
                        if (System.currentTimeMillis() - pendingEventsApiNameAt > 6000L) {
                            pendingEventsApiName = null;
                            pendingEventsApiNameAt = 0L;
                        } else {
                            FunTimeEventServiceStatus var19 = this.liveEventStatus(var2);
                            if (var19 != null) {
                                FunTimeEventServiceStatus var16 = var19;
                                FunTimeEventService.INSTANCE.syncWithLiveEvent(
                                        var3, var14, var16, this.parseEventCountdownSeconds(var2));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void applyLegacyBindIfNeeded(int var1) {
        if (var1 != -1 && ((Number) quickWaypointKey.getValue()).intValue() == -1) {
            quickWaypointKey.setKey(var1);
        }
    }

    private final void prepareForServerContextSwitch(long var1, boolean var3) {
        this.clearAutoEventDelayResponse();
        this.clearEventDelayContext();
        pendingEventsApiName = null;
        pendingEventsApiNameAt = 0L;
        this.removeEventWaypoints();
        ignoreEventDelayResponsesUntil = var3 ? var1 + 1000L : 0L;
        nextAutoEventDelayRequestAt = Math.max(var1 + 1500L, ignoreEventDelayResponsesUntil);
    }

    private final void clearAutoEventDelayResponse() {
        autoEventDelayRequestPending = false;
        autoEventDelayResponseStarted = false;
        autoEventDelayResponseDeadlineAt = 0L;
        autoEventDelayResponseSettleAt = 0L;
        currentAutoEventIndex = null;
        autoEventNames.clear();
        autoEventPoints.clear();
    }

    private final void removeEventWaypoints() {
        Iterable var1 = (Iterable) WaypointManager.INSTANCE.getWayPoints();
        boolean var2 = false;
        Iterable var3 = var1;
        Collection var4 = (Collection) (new ArrayList());
        boolean var5 = false;

        for (Object var7 : var3) {
            WaypointManagerWayPoint var8 = (WaypointManagerWayPoint) var7;
            boolean var9 = false;
            if (var8.getEvent()) {
                var4.add(var7);
            }
        }

        var1 = (Iterable & List) var4;
        var2 = false;

        for (Object var13 : var1) {
            WaypointManagerWayPoint var14 = (WaypointManagerWayPoint) var13;
            boolean var15 = false;
            WaypointManager.INSTANCE.remove(var14.getName());
        }
    }

    private final boolean isCoordinateMessage(String var1) {
        boolean var2 =
                KotlinDefaults.contains$default(
                                (CharSequence) var1, (CharSequence) "координат", false, 2, null)
                        || KotlinDefaults.contains$default(
                                (CharSequence) var1, (CharSequence) "coordinates", false, 2, null);
        return var2
                && KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "||", false, 2, null);
    }

    public final float waypointAlphaByDistance(double var1) {
        if (!(Boolean) fadeWaypointOnCloseDistance.getValue()) {
            return 1.0F;
        }

        double var3 = ((Number) fadeWaypointHideDistance.getValue()).floatValue();
        double var5 = var3 + 4.0;
        if (var1 <= var3) {
            return 0.0F;
        }

        if (var1 >= var5) {
            return 1.0F;
        }

        double var7 = var5 - var3;
        return var7 <= 0.0 ? 1.0F : RangesKt.coerceIn((float) ((var1 - var3) / var7), 0.0F, 1.0F);
    }

    private static final void findCurrentAnarchyNumber$addCandidate(
            LinkedHashSet<String> var0, String var1) {
        if (var1 != null) {
            String var3 = StringsKt.trim((CharSequence) var1).toString();
            if (var3 != null) {
                String var5 = var3;
                String var6 = var5;
                boolean var7 = false;
                String var4 = ((CharSequence) var6).length() > 0 ? var5 : null;
                if (var4 != null) {
                    String var2 = var4;
                    ((Collection) var0).add(var2);
                    return;
                }
            }
        }
    }

    private final void resetDeathTracking() {
        deathHandled = false;
        lastAlivePos = null;
    }

    private final String resolveEventWaypointName(String var1, Set<String> var2, Set<String> var3) {
        String var6 =
                StringsKt.trim(
                                (CharSequence)
                                        KotlinDefaults.replace$default(
                                                var1, ',', ' ', false, 4, null))
                        .toString();
        String var7 = var6;
        boolean var8 = false;
        String var10000 = ((CharSequence) var7).length() > 0 ? var6 : null;
        if (var10000 == null) {
            var10000 = "Event";
        }

        String var4 = var10000;
        if (resolveEventWaypointName$available(var2, var3, var4)) {
            return var4;
        }

        String var5 = var4 + "";
        if (resolveEventWaypointName$available(var2, var3, var5)) {
            return var5;
        }

        int var9 = 2;

        while (true) {
            var7 = var5 + var9;
            if (resolveEventWaypointName$available(var2, var3, var7)) {
                return var7;
            }

            var9++;
        }
    }

    private final String buildFunTimeSessionKey(Object var1) {
        ServerInfo var10000 = MinecraftAccess.getMc().getCurrentServerEntry();
        String var4 =
                var10000 != null && var10000.address != null
                        ? StringsKt.trim((CharSequence) var10000.address).toString()
                        : null;
        if (var4 == null) {
            var4 = "";
        }

        String var2 = var4;
        return var2 + System.identityHashCode(var1);
    }

    private final boolean isPlayerAlive(ClientPlayerEntity var1) {
        return var1.isAlive() && var1.getHealth() > 0.0F && var1.deathTime <= 0;
    }

    @Override
    public void setEnabled(boolean var1) {
        if (!super.isEnabled()) {
            super.setEnabled(true);
        }
    }

    @Override
    public boolean canBind() {
        return false;
    }

    private final BlockPos extractEventCoordinates(String var1) {
        MatchResult var10000 =
                KotlinDefaults.find$default(eventCoordinatesRegex, (CharSequence) var1, 0, 2, null);
        if (var10000 == null) {
            return null;
        }

        MatchResult var2 = var10000;
        Integer var6 = StringsKt.toIntOrNull((String) var2.getGroupValues().get(1));
        if (var6 != null) {
            int var3 = var6;
            Integer var7 = StringsKt.toIntOrNull((String) var2.getGroupValues().get(2));
            if (var7 != null) {
                int var4 = var7;
                Integer var8 = StringsKt.toIntOrNull((String) var2.getGroupValues().get(3));
                if (var8 != null) {
                    int var5 = var8;
                    return new BlockPos(var3, var4, var5);
                } else {
                    return null;
                }
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        this.updateEventDelayAutomation();
        var client = MinecraftAccess.getMc();
        if (client.player == null || client.world == null) {
            this.resetDeathTracking();
            return;
        }
        if (!Boolean.TRUE.equals(deathPoint.getValue())) {
            this.resetDeathTracking();
            return;
        }
        if (this.isPlayerAlive(client.player)) {
            lastAlivePos = client.player.getBlockPos().toImmutable();
            deathHandled = false;
        } else if (!deathHandled && lastAlivePos != null) {
            WaypointManager.INSTANCE.put(DEATH_WAYPOINT_NAME, true, lastAlivePos);
            deathHandled = true;
        }
    }

    @NotNull
    public final BooleanSetting getAutoEventPoint() {
        return autoEventPoint;
    }

    private final Integer findCurrentAnarchyNumber() {
        ClientWorld var10000 = MinecraftAccess.getMc().world;
        if (var10000 != null) {
            Scoreboard var31 = var10000.getScoreboard();
            if (var31 != null) {
                Scoreboard var1 = var31;
                Scoreboard var4 = var1;
                ScoreboardDisplaySlot var5 = ScoreboardDisplaySlot.SIDEBAR;
                boolean var6 = false;
                ScoreboardObjective var32 = var4.getObjectiveForSlot(var5);
                if (var32 == null) {
                    return null;
                }

                ScoreboardObjective var2 = var32;
                LinkedHashSet var3 = new LinkedHashSet();
                findCurrentAnarchyNumber$addCandidate(var3, var2.getDisplayName().getString());
                var4 = var1;
                ScoreboardObjective var19 = var2;
                var6 = false;
                Collection var33 = var4.getScoreboardEntries(var19);
                Intrinsics.checkNotNullExpressionValue(var33, "listPlayerScores(...)");
                Iterable var18 = (Iterable) var33;
                boolean var20 = false;

                for (Object var7 : var18) {
                    ScoreboardEntry var8 = (ScoreboardEntry) var7;
                    boolean var9 = false;
                    findCurrentAnarchyNumber$addCandidate(var3, var8.owner());
                    ScoreboardEntry var10 = var8;
                    boolean var11 = false;
                    Text var10001 = var10.name();
                    Intrinsics.checkNotNullExpressionValue(var10001, "ownerName(...)");
                    findCurrentAnarchyNumber$addCandidate(var3, var10001.getString());
                    var10001 = var8.display();
                    findCurrentAnarchyNumber$addCandidate(
                            var3, var10001 != null ? var10001.getString() : null);
                    Scoreboard var23 = var1;
                    String var34 = var8.owner();
                    Intrinsics.checkNotNullExpressionValue(var34, "owner(...)");
                    String var12 = var34;
                    boolean var13 = false;
                    Team var35 = var23.getScoreHolderTeam(var12);
                    if (var35 != null) {
                        Team var24 = var35;
                        var13 = false;
                        findCurrentAnarchyNumber$addCandidate(
                                var3, EntityUtils.getPrefix(var24).getString());
                        findCurrentAnarchyNumber$addCandidate(
                                var3, EntityUtils.getSuffix(var24).getString());
                        Team var14 = var24;
                        MutableText var37 = Text.literal(var8.owner());
                        Intrinsics.checkNotNullExpressionValue(var37, "literal(...)");
                        Text var15 = (Text) var37;
                        boolean var16 = false;
                        MutableText var38 = var14.decorateName(var15);
                        Intrinsics.checkNotNullExpressionValue(var38, "getFormattedName(...)");
                        findCurrentAnarchyNumber$addCandidate(var3, ((Text) var38).getString());
                        var14 = var24;
                        ScoreboardEntry var27 = var8;
                        var16 = false;
                        var10001 = var27.name();
                        Intrinsics.checkNotNullExpressionValue(var10001, "ownerName(...)");
                        var15 = var10001;
                        var16 = false;
                        MutableText var40 = var14.decorateName(var15);
                        Intrinsics.checkNotNullExpressionValue(var40, "getFormattedName(...)");
                        findCurrentAnarchyNumber$addCandidate(var3, ((Text) var40).getString());
                    }
                }

                return (Integer)
                        SequencesKt.firstOrNull(
                                SequencesKt.mapNotNull(
                                        CollectionsKt.asSequence((Iterable) var3),
                                        (Function1)
                                                (new kotakbaz.rain.module.modules.render
                                                        .WayPointModuleExtractAnarchyNumberAdapter(
                                                        this))));
            }
        }

        return null;
    }

    private final void updateEventDelayAutomation() {
        if ((Boolean) autoEventPoint.getValue() && ServerContext.INSTANCE.isFunTime()) {
            long var1 = System.currentTimeMillis();
            ClientWorld var10000 = MinecraftAccess.getMc().world;
            if (var10000 != null) {
                ClientWorld var3 = var10000;
                String var4 = this.buildFunTimeSessionKey(var3);
                if (!Intrinsics.areEqual(var4, lastFunTimeSessionKey)) {
                    boolean var5 = lastFunTimeSessionKey != null;
                    lastFunTimeSessionKey = var4;
                    lastKnownAnarchyNumber = null;
                    this.prepareForServerContextSwitch(var1, var5);
                }

                Integer var7 = this.findCurrentAnarchyNumber();
                if (var7 != null
                        && (lastKnownAnarchyNumber == null || var7 != lastKnownAnarchyNumber)) {
                    boolean var6 = lastKnownAnarchyNumber != null;
                    lastKnownAnarchyNumber = var7;
                    this.prepareForServerContextSwitch(var1, var6);
                }

                this.finishSettledOrExpiredAutoResponse(var1);
                if (!autoEventDelayRequestPending) {
                    if (var1 >= nextAutoEventDelayRequestAt
                            && var1 >= ignoreEventDelayResponsesUntil) {
                        this.sendAutomaticEventDelayRequest(var1);
                    }
                }
            }
        } else {
            this.resetEventDelayTracking(true, true);
        }
    }

    private final String extractEventName(String var1, String var2) {
        java.lang.Object var27;

        String var10000;
        label71:
        {
            MatchResult var4 =
                    KotlinDefaults.find$default(
                            eventNameLineRegex, (CharSequence) var1, 0, 2, null);
            if (var4 != null) {
                List var5 = var4.getGroupValues();
                if (var5 != null) {
                    String var6 = (String) CollectionsKt.getOrNull(var5, 1);
                    if (var6 != null) {
                        String var7 = StringsKt.trim((CharSequence) var6).toString();
                        if (var7 != null) {
                            String var8 = var7;
                            String var9 = var8;
                            boolean var10 = false;
                            var10000 = ((CharSequence) var9).length() > 0 ? var8 : null;
                            break label71;
                        }
                    }
                }
            }

            var10000 = null;
        }

        String var3 = var10000;
        if (var3 != null) {
            return var3;
        }

        label63:
        {
            MatchResult var14 =
                    eventDelayNameRegex.matchEntire(
                            (CharSequence) StringsKt.trim((CharSequence) var1).toString());
            if (var14 != null) {
                List var15 = var14.getGroupValues();
                if (var15 != null) {
                    String var17 = (String) CollectionsKt.getOrNull(var15, 2);
                    if (var17 != null) {
                        String var19 = StringsKt.trim((CharSequence) var17).toString();
                        if (var19 != null) {
                            String var21 = var19;
                            String var23 = var21;
                            boolean var11 = false;
                            var10000 = ((CharSequence) var23).length() > 0 ? var21 : null;
                            break label63;
                        }
                    }
                }
            }

            var10000 = null;
        }

        String var13 = var10000;
        if (var13 != null) {
            return var13;
        }

        Iterable var16 = (Iterable) knownEventNames;
        boolean var18 = false;
        Iterator var20 = var16.iterator();

        while (true) {
            if (var20.hasNext()) {
                Object var22 = var20.next();
                Pair var24 = (Pair) var22;
                boolean var25 = false;
                String var12 = (String) var24.component1();
                if (!KotlinDefaults.contains$default(
                        (CharSequence) var2, (CharSequence) var12, false, 2, null)) {
                    continue;
                }

                var27 = var22;
                break;
            }

            var27 = null;
            break;
        }

        return (Pair) var27 != null ? (String) ((Pair) var27).getSecond() : null;
    }

    private final void sendAutomaticEventDelayRequest(long var1) {
        ClientPlayNetworkHandler var10000 = MinecraftAccess.getMc().getNetworkHandler();
        if (var10000 == null) {
            WayPointModule var4 = this;
            boolean var5 = false;
            nextAutoEventDelayRequestAt = var1 + 1500L;
        } else {
            ClientPlayNetworkHandler var3 = var10000;
            this.clearAutoEventDelayResponse();
            this.clearEventDelayContext();
            autoEventDelayRequestPending = true;
            autoEventDelayResponseDeadlineAt = var1 + 6000L;
            nextAutoEventDelayRequestAt = var1 + 15000L;
            var3.sendChatCommand("event delay");
        }
    }

    public final boolean handleIncomingMessage(@NotNull Text var1) {
        Intrinsics.checkNotNullParameter(var1, "message");
        String var10000 = var1.getString();
        Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
        String var2 = var10000;
        String var4 = var2;
        Locale var9 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        var10000 = var4.toLowerCase(var9);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        String var3 = var10000;
        boolean var8 = ServerContext.INSTANCE.isFunTime();
        if (var8) {
            this.syncEventsApiMessage(var2, var3);
        }

        if ((Boolean) autoEventPoint.getValue() && var8) {
            FunTimeEventDelayParserLine var5 = FunTimeEventParser.INSTANCE.parse(var2);
            if (var5 != null) {
                return this.handleEventDelayLine(var5);
            }

            if (!this.isCoordinateMessage(var3)) {
                return false;
            }

            BlockPos var11 = this.extractEventCoordinates(var2);
            if (var11 == null) {
                return false;
            }

            BlockPos var6 = var11;
            var10000 = this.extractEventName(var2, var3);
            if (var10000 == null) {
                var10000 = pendingEventNameFromDelay;
                if (pendingEventNameFromDelay == null) {
                    var10000 = "Event";
                }
            }

            String var7 = var10000;
            this.putEventWaypoint(var7, var6);
            this.clearEventDelayContext();
            return false;
        } else {
            return false;
        }
    }

    private final void resetEventDelayTracking(boolean var1, boolean var2) {
        this.clearAutoEventDelayResponse();
        this.clearEventDelayContext();
        nextAutoEventDelayRequestAt = 0L;
        ignoreEventDelayResponsesUntil = 0L;
        pendingEventsApiName = null;
        pendingEventsApiNameAt = 0L;
        if (var2) {
            this.removeEventWaypoints();
        }

        if (var1) {
            lastFunTimeSessionKey = null;
            lastKnownAnarchyNumber = null;
        }
    }

    private final FunTimeEventServiceStatus liveEventStatus(String var1) {
        return KotlinDefaults.contains$default(
                                (CharSequence) var1, (CharSequence) "начн", false, 2, null)
                        && KotlinDefaults.contains$default(
                                (CharSequence) var1, (CharSequence) "через", false, 2, null)
                ? FunTimeEventServiceStatus.ACTIVATING
                : (KotlinDefaults.contains$default(
                                        (CharSequence) var1, (CharSequence) "откро", false, 2, null)
                                && KotlinDefaults.contains$default(
                                        (CharSequence) var1, (CharSequence) "через", false, 2, null)
                        ? FunTimeEventServiceStatus.ACTIVATING
                        : (KotlinDefaults.contains$default(
                                                (CharSequence) var1,
                                                (CharSequence) "activat",
                                                false,
                                                2,
                                                null)
                                        || KotlinDefaults.contains$default(
                                                (CharSequence) var1,
                                                (CharSequence) "starting",
                                                false,
                                                2,
                                                null)
                                ? FunTimeEventServiceStatus.ACTIVATING
                                : (KotlinDefaults.contains$default(
                                                        (CharSequence) var1,
                                                        (CharSequence) "лут",
                                                        false,
                                                        2,
                                                        null)
                                                || KotlinDefaults.contains$default(
                                                        (CharSequence) var1,
                                                        (CharSequence) "loot",
                                                        false,
                                                        2,
                                                        null)
                                        ? FunTimeEventServiceStatus.LOOTING
                                        : (KotlinDefaults.contains$default(
                                                                (CharSequence) var1,
                                                                (CharSequence) "ожида",
                                                                false,
                                                                2,
                                                                null)
                                                        || KotlinDefaults.contains$default(
                                                                (CharSequence) var1,
                                                                (CharSequence) "waiting",
                                                                false,
                                                                2,
                                                                null)
                                                ? FunTimeEventServiceStatus.WAITING
                                                : (!KotlinDefaults.contains$default(
                                                                        (CharSequence) var1,
                                                                        (CharSequence) "открыт",
                                                                        false,
                                                                        2,
                                                                        null)
                                                                && !KotlinDefaults.contains$default(
                                                                        (CharSequence) var1,
                                                                        (CharSequence) "opened",
                                                                        false,
                                                                        2,
                                                                        null)
                                                        ? (!KotlinDefaults.contains$default(
                                                                                (CharSequence) var1,
                                                                                (CharSequence)
                                                                                        "актив",
                                                                                false,
                                                                                2,
                                                                                null)
                                                                        && !KotlinDefaults
                                                                                .contains$default(
                                                                                        (CharSequence)
                                                                                                var1,
                                                                                        (CharSequence)
                                                                                                "идёт",
                                                                                        false,
                                                                                        2,
                                                                                        null)
                                                                        && !KotlinDefaults
                                                                                .contains$default(
                                                                                        (CharSequence)
                                                                                                var1,
                                                                                        (CharSequence)
                                                                                                "running",
                                                                                        false,
                                                                                        2,
                                                                                        null)
                                                                        && !KotlinDefaults
                                                                                .contains$default(
                                                                                        (CharSequence)
                                                                                                var1,
                                                                                        (CharSequence)
                                                                                                "заверш",
                                                                                        false,
                                                                                        2,
                                                                                        null)
                                                                        && !KotlinDefaults
                                                                                .contains$default(
                                                                                        (CharSequence)
                                                                                                var1,
                                                                                        (CharSequence)
                                                                                                "закро",
                                                                                        false,
                                                                                        2,
                                                                                        null)
                                                                ? null
                                                                : FunTimeEventServiceStatus.RUNNING)
                                                        : FunTimeEventServiceStatus.OPENED)))));
    }

    private static final boolean resolveEventWaypointName$available(
            Set<String> var0, Set<String> var1, String var2) {
        String var4 = var2;
        Locale var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var5 = var4.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var5, "toLowerCase(...)");
        String var3 = var5;
        return !var0.contains(var3) && var1.add(var3);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static final /* synthetic */ Integer access$extractAnarchyNumber(
            WayPointModule wayPointModule, String string) {
        return wayPointModule.extractAnarchyNumber(string);
    }

    public static /* synthetic */ void clearExpiredEventDelayState$default(
            WayPointModule wayPointModule, long l, int n, Object object) {
        if ((n & 1) != 0) {
            l = System.currentTimeMillis();
        }
        wayPointModule.clearExpiredEventDelayState(l);
    }

    public static /* synthetic */ String lamda$onUpdate$1_46fdb4d() {
        return "event";
    }

    public static /* synthetic */ String lamda$onUpdate$2_68b2ce71() {
        return "blockPosition(...)";
    }

    public static /* synthetic */ String lamda$onUpdate$3_57a94530() {
        return DEATH_WAYPOINT_NAME;
    }

    static {
        Pair[] var0 =
                new Pair[] {
                    TuplesKt.to("meteor shower", "Meteor Shower"),
                    TuplesKt.to("death chest", "Death Chest"),
                    TuplesKt.to("meteorite", "Meteorite"),
                    TuplesKt.to("volcano", "Volcano"),
                    TuplesKt.to("beacon", "Beacon"),
                    TuplesKt.to("mystic", "Mystic")
                };
        INSTANCE = new WayPointModule();
        eventCoordinatesRegex = new Regex("\\[?(-?\\d+)\\s+(-?\\d+)\\s+(-?\\d+)\\]?");
        eventNameLineRegex = new Regex("\\|{3}\\s*\\[([^\\[\\]\\r\\n]+)]\\s*\\|{3}");
        eventDelayNameRegex = new Regex("^\\s*\\[(\\d+)]\\s+([^:\\r\\n]+):\\s*$");
        anarchyRegex =
                new Regex("(?:anarchy|анархия)\\s*[-#:]?\\s*(\\d{2,4})", RegexOption.IGNORE_CASE);
        eventCountdownHoursRegex =
                new Regex("(\\d+)\\s*(?:ч(?:ас(?:а|ов)?)?|h(?:ours?)?)", RegexOption.IGNORE_CASE);
        eventCountdownMinutesRegex =
                new Regex(
                        "(\\d+)\\s*(?:мин(?:ут(?:а|ы)?)?|m(?:in(?:ute)?s?)?)",
                        RegexOption.IGNORE_CASE);
        eventCountdownSecondsRegex =
                new Regex(
                        "(\\d+)\\s*(?:сек(?:унд(?:а|ы)?)?|s(?:ec(?:ond)?s?)?)",
                        RegexOption.IGNORE_CASE);
        knownEventNames = CollectionsKt.listOf(var0);
        INSTANCE.setVisibleInGui(WayPointModule::_init_$lambda$0);
        INSTANCE.setEnabled(true);
        showWaypoints = INSTANCE.booleanSetting("Отображать метки", true, "showWaypoints");
        waypointScale = INSTANCE.slider("Размер метки", 0.7F, 0.5F, 1.0F, 0.05F, "waypointScale");
        autoEventPoint =
                INSTANCE.booleanSetting("Авто-метки на ивенты FunTime", true, "autoEventPoint");
        deathPoint =
                INSTANCE.booleanSetting("Авто-метка на месте вашей смерти", false, "deathPoint");
        quickWaypointKey = INSTANCE.bind("Создать метку на месте", -1, "quickWaypointKey");
        removeLastWaypointKey =
                WayPointModule.INSTANCE.bind("Кнопка удаления метки", -1, "removeLastWaypointKey");
        fadeWaypointOnCloseDistance =
                INSTANCE.booleanSetting(
                        "Затухание метки при приближении к ней",
                        true,
                        "fadeWaypointOnCloseDistance");
        fadeWaypointHideDistance =
                INSTANCE.slider(
                                "Затухание в радиусах блоков",
                                3.0F,
                                0.0F,
                                10.0F,
                                1.0F,
                                "fadeWaypointHideDistance")
                        .setVisible(WayPointModule::fadeWaypointHideDistance$lambda$0);
        autoEventNames = new LinkedHashMap();
        autoEventPoints = new LinkedHashMap();
    }
}
