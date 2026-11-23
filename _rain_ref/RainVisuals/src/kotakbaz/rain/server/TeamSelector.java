package kotakbaz.rain.server;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class TeamSelector {
    @NotNull private static final Regex teamNameRegex;
    private static long nextActionAt;
    @NotNull private static TeamSelectorState state;
    private static int expectedTeam;
    private static long startedAt;
    @NotNull private static final int[] teamSizes;
    private static final long TOTAL_TIMEOUT_MS = 25000L;
    private static int teamIndex;
    private static final long ACTION_DELAY_MS = 300L;
    @NotNull private static final Regex onlineRegex;
    private static boolean clicking;
    @NotNull private static final Regex anarchyRegex;
    @Nullable private static TeamSelectorServerCandidate bestServer;
    private static final long EMPTY_TEAM_WAIT_MS = 900L;
    private static boolean initialized;
    @NotNull public static final TeamSelector INSTANCE;
    @NotNull private static final Regex teamLoreRegex;
    private static long stateStartedAt;
    private static final long STEP_TIMEOUT_MS = 6000L;

    private TeamSelector() {}

    public final boolean isSelectorMenu(@NotNull Text var1) {
        Intrinsics.checkNotNullParameter(var1, "title");
        return ServerContext.INSTANCE.isFunTime() && this.menuKind(var1) != null;
    }

    private final int containerSize(GenericContainerScreenHandler var1) {
        return var1.getRows() * 9;
    }

    // $VF: Unable to simplify switch on enum

    private final void tick() {
        if (this.isRunning()) {
            long var1 = System.currentTimeMillis();
            if (var1 - startedAt >= 25000L) {
                this.fail("Online Helper: превышено время ожидания");
            } else if (var1 >= nextActionAt) {
                Screen var5 = MinecraftAccess.getMc().currentScreen;
                HandledScreen var10000 =
                        var5 instanceof HandledScreen ? (HandledScreen) var5 : null;
                if ((var5 instanceof HandledScreen ? (HandledScreen) var5 : null) == null) {
                    TeamSelector var12 = this;
                    boolean var13 = false;
                    var12.fail("Online Helper: меню было закрыто");
                } else {
                    HandledScreen var3 = var10000;
                    ScreenHandler var6 = var3.getScreenHandler();
                    GenericContainerScreenHandler var15 =
                            var6 instanceof GenericContainerScreenHandler
                                    ? (GenericContainerScreenHandler) var6
                                    : null;
                    if ((var6 instanceof GenericContainerScreenHandler
                                    ? (GenericContainerScreenHandler) var6
                                    : null)
                            == null) {
                        TeamSelector var7 = this;
                        boolean var14 = false;
                        var7.fail("Online Helper: неподдерживаемое меню");
                    } else {
                        GenericContainerScreenHandler var4 = var15;
                        ClientPlayerEntity var16 = MinecraftAccess.getMc().player;
                        if (var16 == null) {
                            TeamSelector var8 = this;
                            boolean var9 = false;
                            var8.stop();
                        } else {
                            ClientPlayerEntity var10 = var16;
                            if (ServerContext.INSTANCE.isFunTime()
                                    && var10.currentScreenHandler == var4
                                    && MinecraftAccess.getMc().interactionManager != null) {
                                Text var10001 = var3.getTitle();
                                Intrinsics.checkNotNullExpressionValue(var10001, "getTitle(...)");
                                TeamSelectorMenuKind var11 = this.menuKind(var10001);
                                if (var11 == null) {
                                    if (var1 - stateStartedAt >= 6000L) {
                                        this.fail("Online Helper: меню FunTime не распознано");
                                    }
                                } else {
                                    switch (state) {
                                        case IDLE:
                                            break;
                                        case SELECT_ANARCHY:
                                            this.selectAnarchyMode(
                                                    var4, (PlayerEntity) var10, var11, var1);
                                            break;
                                        case SELECT_TEAM:
                                            this.selectTeam(
                                                    var4, (PlayerEntity) var10, var11, var1);
                                            break;
                                        case WAIT_SERVERS:
                                            this.scanTeam(var4, (PlayerEntity) var10, var11, var1);
                                            break;
                                        case SELECT_BEST_TEAM:
                                            this.selectBestTeam(
                                                    var4, (PlayerEntity) var10, var11, var1);
                                            break;
                                        case WAIT_BEST_SERVER:
                                            this.waitForBestServer(
                                                    var4, (PlayerEntity) var10, var11, var1);
                                            break;
                                        case JOIN_BEST:
                                            this.joinBest(var4, (PlayerEntity) var10, var11, var1);
                                            break;
                                        default:
                                            throw new NoWhenBranchMatchedException();
                                    }
                                }
                            } else {
                                this.stop();
                            }
                        }
                    }
                }
            }
        }
    }

    private static final void initialize$lambda$1(
            ClientPlayNetworkHandler var0, PacketSender var1, MinecraftClient var2) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        Intrinsics.checkNotNullParameter(var2, "<unused var>");
        INSTANCE.stop();
    }

    // $VF: Unable to simplify switch on enum

    @NotNull
    public final String getStatusText() {
        return switch (state) {
            case IDLE -> "Найти анархию с минимальным онлайном";
            case SELECT_ANARCHY -> "Открываю список анархий...";
            case SELECT_TEAM, WAIT_SERVERS -> expectedTeam + "";
            case SELECT_BEST_TEAM, WAIT_BEST_SERVER -> {
                TeamSelectorServerCandidate var1 = bestServer;
                yield var1 == null
                        ? "Выбираю лучший сервер..."
                        : "" + var1.getAnarchy() + var1.getOnline() + var1.getCapacity();
            }
            case JOIN_BEST -> "Вхожу на найденную анархию...";
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    private final void selectTeam(
            GenericContainerScreenHandler var1,
            PlayerEntity var2,
            TeamSelectorMenuKind var3,
            long var4) {
        if (var3 == TeamSelectorMenuKind.ROOT) {
            this.waitOrFail(var4, "Online Helper: список команд не открылся");
        } else {
            Integer var10000 = this.findTeamSlot(var1, expectedTeam);
            if (var10000 != null) {
                int var6 = var10000;
                this.click(var1, var2, var6);
                transition$default(this, TeamSelectorState.WAIT_SERVERS, 0L, 2, null);
            } else {
                this.waitOrFail(var4, expectedTeam + "");
            }
        }
    }

    private final Integer findTeamSlot(GenericContainerScreenHandler var1, int var2) {
        return this.findSlot(
                var1,
                (ItemStack rain$teamStack) ->
                        TeamSelector.findTeamSlot$lambda$0(var2, rain$teamStack));
    }

    public final void toggle(@NotNull GenericContainerScreenHandler var1, @NotNull Text var2) {
        Intrinsics.checkNotNullParameter(var1, "menu");
        Intrinsics.checkNotNullParameter(var2, "title");
        if (this.isRunning()) {
            this.stop();
            this.showStatus("Online Helper остановлен");
        } else if (ServerContext.INSTANCE.isFunTime()
                && this.menuKind(var2) == TeamSelectorMenuKind.ROOT) {
            ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
            if (var10000 != null) {
                ClientPlayerEntity var3 = var10000;
                if (MinecraftAccess.getMc().interactionManager != null
                        && var3.currentScreenHandler == var1
                        && var1.getCursorStack().isEmpty()) {
                    teamIndex = 0;
                    expectedTeam = ArraysKt.first(teamSizes);
                    bestServer = null;
                    startedAt = System.currentTimeMillis();
                    this.transition(TeamSelectorState.SELECT_ANARCHY, 0L);
                }
            }
        }
    }

    private final void selectAnarchyMode(
            GenericContainerScreenHandler var1,
            PlayerEntity var2,
            TeamSelectorMenuKind var3,
            long var4) {
        if (var3 == TeamSelectorMenuKind.TEAM || var3 == TeamSelectorMenuKind.SERVERS) {
            transition$default(this, TeamSelectorState.SELECT_TEAM, 0L, 2, null);
        } else if (var3 != TeamSelectorMenuKind.ROOT) {
            this.waitOrFail(var4, "Online Helper: режим анархии не найден");
        } else {
            Integer var10000 = this.findSlot(var1, TeamSelector::selectAnarchyMode$lambda$0);
            if (var10000 != null) {
                int var6 = var10000;
                this.click(var1, var2, var6);
                transition$default(this, TeamSelectorState.SELECT_TEAM, 0L, 2, null);
            } else {
                this.waitOrFail(var4, "Online Helper: режим анархии 1.21.11 не найден");
            }
        }
    }

    private static final void initialize$lambda$2(
            ClientPlayNetworkHandler var0, MinecraftClient var1) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        INSTANCE.stop();
    }

    public final boolean isRunning() {
        return state != TeamSelectorState.IDLE;
    }

    private static final boolean findTeamSlot$lambda$0(int var0, ItemStack var1) {
        Intrinsics.checkNotNullParameter(var1, "stack");
        Regex var10000 = teamNameRegex;
        TeamSelector var10001 = INSTANCE;
        String var10002 = var1.getName().getString();
        Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
        MatchResult var2 =
                KotlinDefaults.find$default(
                        var10000, (CharSequence) var10001.normalize(var10002), 0, 2, null);
        if (var2 != null) {
            List var3 = var2.getGroupValues();
            if (var3 != null) {
                String var4 = (String) CollectionsKt.getOrNull(var3, 1);
                if (var4 != null) {
                    Integer var7 = StringsKt.toIntOrNull(var4);
                    int var5 = var0;
                    if (var7 != null && var7 == var5) {
                        return true;
                    }

                    return false;
                }
            }
        }

        return false;
    }

    private final void selectBestTeam(
            GenericContainerScreenHandler var1,
            PlayerEntity var2,
            TeamSelectorMenuKind var3,
            long var4) {
        if (var3 != TeamSelectorMenuKind.SERVERS && var3 != TeamSelectorMenuKind.TEAM) {
            this.waitOrFail(var4, "Online Helper: не удалось вернуться к лучшей группе");
        } else {
            Integer var10000 = this.findTeamSlot(var1, expectedTeam);
            if (var10000 != null) {
                int var6 = var10000;
                this.click(var1, var2, var6);
                transition$default(this, TeamSelectorState.WAIT_BEST_SERVER, 0L, 2, null);
            } else {
                this.waitOrFail(var4, expectedTeam + "");
            }
        }
    }

    private final List<TeamSelectorServerCandidate> serverCandidates(
            GenericContainerScreenHandler var1) {
        Iterable var2 = (Iterable) RangesKt.until(0, this.containerSize(var1));
        boolean var3 = false;
        Iterable var4 = var2;
        Collection var5 = (Collection) (new ArrayList());
        boolean var6 = false;
        Iterable var7 = var4;
        boolean var8 = false;
        Iterator var9 = var7.iterator();

        while (var9.hasNext()) {
            int var10 = ((IntIterator) var9).nextInt();
            int var11 = var10;
            boolean var12 = false;
            int var13 = var11;
            boolean var14 = false;
            ItemStack var10000 = var1.getSlot(var13).getStack();
            Intrinsics.checkNotNullExpressionValue(var10000, "getItem(...)");
            ItemStack var15 = var10000;
            TeamSelectorServerCandidate var29;
            if (var15.isEmpty()) {
                var29 = null;
            } else {
                label68:
                {
                    Regex var30 = anarchyRegex;
                    TeamSelector var10001 = INSTANCE;
                    String var10002 = var15.getName().getString();
                    Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
                    MatchResult var16 =
                            KotlinDefaults.find$default(
                                    var30, (CharSequence) var10001.normalize(var10002), 0, 2, null);
                    if (var16 != null) {
                        List var17 = var16.getGroupValues();
                        if (var17 != null) {
                            String var18 = (String) CollectionsKt.getOrNull(var17, 1);
                            if (var18 != null) {
                                Integer var19 = StringsKt.toIntOrNull(var18);
                                if (var19 != null) {
                                    int var20 = var19;
                                    LoreComponent var31 =
                                            (LoreComponent) var15.get(DataComponentTypes.LORE);
                                    List var32 = var31 != null ? var31.lines() : null;
                                    if (var32 == null) {
                                        var32 = CollectionsKt.emptyList();
                                    }

                                    String var25 =
                                            KotlinDefaults.joinToString$default(
                                                    (Iterable) var32,
                                                    (CharSequence) "\n",
                                                    null,
                                                    null,
                                                    0,
                                                    null,
                                                    (Function1<Text, CharSequence>)
                                                            TeamSelector
                                                                    ::serverCandidates$lambda$0$0,
                                                    30,
                                                    null);
                                    MatchResult var33 =
                                            KotlinDefaults.find$default(
                                                    onlineRegex, (CharSequence) var25, 0, 2, null);
                                    if (var33 == null) {
                                        var29 = null;
                                    } else {
                                        MatchResult var26 = var33;
                                        MatchResult var34 =
                                                KotlinDefaults.find$default(
                                                        teamLoreRegex,
                                                        (CharSequence) var25,
                                                        0,
                                                        2,
                                                        null);
                                        if (var34 == null) {
                                            var29 = null;
                                        } else {
                                            MatchResult var27 = var34;
                                            String var35 =
                                                    (String)
                                                            CollectionsKt.getOrNull(
                                                                    var26.getGroupValues(), 1);
                                            if (var35 != null) {
                                                Integer var36 = StringsKt.toIntOrNull(var35);
                                                if (var36 != null) {
                                                    int var28 = var36;
                                                    String var37 =
                                                            (String)
                                                                    CollectionsKt.getOrNull(
                                                                            var26.getGroupValues(),
                                                                            2);
                                                    if (var37 != null) {
                                                        Integer var38 =
                                                                StringsKt.toIntOrNull(var37);
                                                        if (var38 != null) {
                                                            int var21 = var38;
                                                            String var39 =
                                                                    (String)
                                                                            CollectionsKt.getOrNull(
                                                                                    var27
                                                                                            .getGroupValues(),
                                                                                    1);
                                                            if (var39 != null) {
                                                                Integer var40 =
                                                                        StringsKt.toIntOrNull(
                                                                                var39);
                                                                if (var40 != null) {
                                                                    int var22 = var40;
                                                                    var29 =
                                                                            new TeamSelectorServerCandidate(
                                                                                    var20, var28,
                                                                                    var21, var22,
                                                                                    var13);
                                                                    break label68;
                                                                }
                                                            }

                                                            var29 = null;
                                                            break label68;
                                                        }
                                                    }

                                                    var29 = null;
                                                    break label68;
                                                }
                                            }

                                            var29 = null;
                                        }
                                    }
                                    break label68;
                                }
                            }
                        }
                    }

                    var29 = null;
                }
            }

            if (var29 != null) {
                TeamSelectorServerCandidate var23 = var29;
                boolean var24 = false;
                var5.add(var23);
            }
        }

        return (List<TeamSelectorServerCandidate>) var5;
    }

    private final void scanTeam(
            GenericContainerScreenHandler var1,
            PlayerEntity var2,
            TeamSelectorMenuKind var3,
            long var4) {
        if (var3 != TeamSelectorMenuKind.SERVERS) {
            this.waitOrFail(var4, expectedTeam + "");
        } else {
            List var6 = this.serverCandidates(var1);
            Iterable var8 = (Iterable) var6;
            boolean var9 = false;
            Iterable var10 = var8;
            Collection var11 = (Collection) (new ArrayList());
            boolean var12 = false;

            for (Object var14 : var10) {
                TeamSelectorServerCandidate var15 = (TeamSelectorServerCandidate) var14;
                boolean var16 = false;
                if (var15.getTeamSize() == expectedTeam) {
                    var11.add(var14);
                }
            }

            List var7 = (List) var11;
            if (var7.isEmpty()) {
                Iterable var21 = (Iterable) var6;
                boolean var23 = false;
                boolean var10000;
                if (var21 instanceof Collection && ((Collection) var21).isEmpty()) {
                    var10000 = false;
                } else {
                    label114:
                    {
                        for (Object var28 : var21) {
                            TeamSelectorServerCandidate var31 = (TeamSelectorServerCandidate) var28;
                            boolean var33 = false;
                            if (var31.getTeamSize() != expectedTeam) {
                                var10000 = true;
                                break label114;
                            }
                        }

                        var10000 = false;
                    }
                }

                boolean var17 = var10000;
                if (var17 || var4 - stateStartedAt < 900L) {
                    this.waitOrFail(var4, expectedTeam + "");
                    return;
                }
            }

            Sequence var18 =
                    SequencesKt.filter(
                            CollectionsKt.asSequence((Iterable) var7),
                            (Function1<TeamSelectorServerCandidate, Boolean>)
                                    TeamSelector::scanTeam$lambda$2);
            var9 = false;

            for (Iterator rain$teamIterator = var18.iterator(); rain$teamIterator.hasNext(); ) {
                Object var26 = rain$teamIterator.next();
                TeamSelectorServerCandidate var29 = (TeamSelectorServerCandidate) var26;
                boolean var32 = false;
                TeamSelectorServerCandidate var34 = bestServer;
                if (var34 == null
                        || var29.getOnline() < var34.getOnline()
                        || var29.getOnline() == var34.getOnline()
                                && var29.getAnarchy() < var34.getAnarchy()) {
                    bestServer = var29;
                }
            }

            if (teamIndex < ArraysKt.getLastIndex(teamSizes)) {
                int var20 = teamIndex++;
                expectedTeam = teamSizes[teamIndex];
                transition$default(this, TeamSelectorState.SELECT_TEAM, 0L, 2, null);
            } else if (bestServer == null) {
                TeamSelector var27 = this;
                var12 = false;
                var27.fail("Online Helper: серверов с онлайном от 1 не найдено");
            } else {
                TeamSelectorServerCandidate var19 = bestServer;
                if (expectedTeam == var19.getTeamSize()) {
                    transition$default(this, TeamSelectorState.JOIN_BEST, 0L, 2, null);
                } else {
                    expectedTeam = var19.getTeamSize();
                    transition$default(this, TeamSelectorState.SELECT_BEST_TEAM, 0L, 2, null);
                }
            }
        }
    }

    private final void transition(TeamSelectorState var1, long var2) {
        state = var1;
        stateStartedAt = System.currentTimeMillis();
        nextActionAt = stateStartedAt + var2;
    }

    private final void waitForBestServer(
            GenericContainerScreenHandler var1,
            PlayerEntity var2,
            TeamSelectorMenuKind var3,
            long var4) {
        if (var3 != TeamSelectorMenuKind.SERVERS) {
            this.waitOrFail(var4, "Online Helper: лучший список серверов не открылся");
        } else if (bestServer == null) {
            TeamSelector var14 = this;
            boolean var15 = false;
            var14.fail("Online Helper: результат поиска потерян");
        } else {
            TeamSelectorServerCandidate var6 = bestServer;
            Iterable var8 = (Iterable) this.serverCandidates(var1);
            boolean var9 = false;
            Iterator var10 = var8.iterator();

            Object var10000;
            while (true) {
                if (!var10.hasNext()) {
                    var10000 = null;
                    break;
                }

                Object var11 = var10.next();
                TeamSelectorServerCandidate var12 = (TeamSelectorServerCandidate) var11;
                boolean var13 = false;
                if (var12.getTeamSize() == var6.getTeamSize()
                        && var12.getAnarchy() == var6.getAnarchy()
                        && var12.getOnline() > 0) {
                    var10000 = var11;
                    break;
                }
            }

            TeamSelectorServerCandidate rain$foundServer = (TeamSelectorServerCandidate) var10000;
            if (rain$foundServer == null) {
                this.waitOrFail(var4, var6.getAnarchy() + "");
            } else {
                TeamSelectorServerCandidate var7 = rain$foundServer;
                bestServer = var7;
                this.transition(TeamSelectorState.JOIN_BEST, 0L);
                this.joinBest(var1, var2, var3, var4);
            }
        }
    }

    private final void waitOrFail(long var1, String var3) {
        if (var1 - stateStartedAt >= 6000L) {
            this.fail(var3);
        }
    }

    private final void joinBest(
            GenericContainerScreenHandler var1,
            PlayerEntity var2,
            TeamSelectorMenuKind var3,
            long var4) {
        if (var3 != TeamSelectorMenuKind.SERVERS) {
            this.waitOrFail(var4, "Online Helper: список серверов закрыт");
        } else if (bestServer == null) {
            TeamSelector var14 = this;
            boolean var15 = false;
            var14.fail("Online Helper: результат поиска потерян");
        } else {
            TeamSelectorServerCandidate var6 = bestServer;
            Iterable var8 = (Iterable) this.serverCandidates(var1);
            boolean var9 = false;
            Iterator var10 = var8.iterator();

            Object var10000;
            while (true) {
                if (!var10.hasNext()) {
                    var10000 = null;
                    break;
                }

                Object var11 = var10.next();
                TeamSelectorServerCandidate var12 = (TeamSelectorServerCandidate) var11;
                boolean var13 = false;
                if (var12.getTeamSize() == var6.getTeamSize()
                        && var12.getAnarchy() == var6.getAnarchy()
                        && var12.getOnline() > 0) {
                    var10000 = var11;
                    break;
                }
            }

            TeamSelectorServerCandidate rain$foundServer = (TeamSelectorServerCandidate) var10000;
            if (rain$foundServer == null) {
                this.waitOrFail(var4, var6.getAnarchy() + "");
            } else {
                TeamSelectorServerCandidate var7 = rain$foundServer;
                this.click(var1, var2, var7.getSlot());
                this.showStatus("" + var7.getAnarchy() + var7.getOnline() + var7.getCapacity());
                this.stop();
            }
        }
    }

    private final void stop() {
        state = TeamSelectorState.IDLE;
        teamIndex = 0;
        expectedTeam = ArraysKt.first(teamSizes);
        bestServer = null;
        startedAt = 0L;
        stateStartedAt = 0L;
        nextActionAt = 0L;
        clicking = false;
    }

    private final Integer findSlot(
            GenericContainerScreenHandler var1, Function1<? super ItemStack, Boolean> var2) {
        Iterable var3 = (Iterable) RangesKt.until(0, this.containerSize(var1));
        boolean var4 = false;
        Iterator var5 = var3.iterator();

        Object var10;
        while (true) {
            if (!var5.hasNext()) {
                var10 = null;
                break;
            }

            Object var6 = var5.next();
            int var7 = ((Number) var6).intValue();
            boolean var8 = false;
            ItemStack var10000 = var1.getSlot(var7).getStack();
            Intrinsics.checkNotNullExpressionValue(var10000, "getItem(...)");
            ItemStack var9 = var10000;
            if (!var9.isEmpty() && (Boolean) var2.invoke(var9)) {
                var10 = var6;
                break;
            }
        }

        return (Integer) var10;
    }

    private final void showStatus(String var1) {
        MinecraftAccess.getMc().inGameHud.setOverlayMessage((Text) Text.literal(var1), false);
    }

    public final void initialize() {
        if (!initialized) {
            initialized = true;
            ClientTickEvents.END_CLIENT_TICK.register(TeamSelector::initialize$lambda$0);
            ClientPlayConnectionEvents.JOIN.register(TeamSelector::initialize$lambda$1);
            ClientPlayConnectionEvents.DISCONNECT.register(TeamSelector::initialize$lambda$2);
        }
    }

    private static final void initialize$lambda$0(MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        INSTANCE.tick();
    }

    private final String normalize(String var1) {
        String var2 = var1;
        Locale var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var6 = var2.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var6, "toLowerCase(...)");
        CharSequence var5 = (CharSequence) var6;
        Regex var3 = new Regex("\\s+");
        String var4 = " ";
        return StringsKt.trim((CharSequence) var3.replace(var5, var4)).toString();
    }

    private final void fail(String var1) {
        this.showStatus(var1);
        this.stop();
    }

    private static final boolean scanTeam$lambda$2(TeamSelectorServerCandidate var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0.getOnline() > 0;
    }

    private final void click(GenericContainerScreenHandler var1, PlayerEntity var2, int var3) {
        clicking = true;

        try {
            ClientPlayerInteractionManager var10000 = MinecraftAccess.getMc().interactionManager;
            if (var10000 != null) {
                var10000.clickSlot(var1.syncId, var3, 0, SlotActionType.PICKUP, var2);
            }

            var1.sendContentUpdates();
        } finally {
            clicking = false;
        }
    }

    public final boolean shouldShowButton(@NotNull Text var1) {
        Intrinsics.checkNotNullParameter(var1, "title");
        TeamSelectorMenuKind var10000 = this.menuKind(var1);
        if (var10000 == null) {
            return false;
        }

        TeamSelectorMenuKind var2 = var10000;
        return ServerContext.INSTANCE.isFunTime()
                && (var2 == TeamSelectorMenuKind.ROOT || this.isRunning());
    }

    private static final CharSequence serverCandidates$lambda$0$0(Text var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        TeamSelector var10000 = INSTANCE;
        String var10001 = var0.getString();
        Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
        return (CharSequence) var10000.normalize(var10001);
    }

    private final TeamSelectorMenuKind menuKind(Text var1) {
        String var10001 = var1.getString();
        Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
        String var2 = this.normalize(var10001);
        return KotlinDefaults.contains$default(
                        (CharSequence) var2, (CharSequence) "выберите тип режима", false, 2, null)
                ? TeamSelectorMenuKind.TEAM
                : (KotlinDefaults.contains$default(
                                (CharSequence) var2,
                                (CharSequence) "выберите сервер",
                                false,
                                2,
                                null)
                        ? TeamSelectorMenuKind.SERVERS
                        : (KotlinDefaults.contains$default(
                                        (CharSequence) var2,
                                        (CharSequence) "выберите режим",
                                        false,
                                        2,
                                        null)
                                ? TeamSelectorMenuKind.ROOT
                                : null));
    }

    private static final boolean selectAnarchyMode$lambda$0(ItemStack var0) {
        Intrinsics.checkNotNullParameter(var0, "stack");
        TeamSelector var10000 = INSTANCE;
        String var10001 = var0.getName().getString();
        Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
        return KotlinDefaults.contains$default(
                (CharSequence) var10000.normalize(var10001),
                (CharSequence) "анархия 1.21.11",
                false,
                2,
                null);
    }

    public final boolean shouldBlockInventoryClick() {
        return this.isRunning() && !clicking;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void transition$default(
            TeamSelector teamSelector,
            TeamSelectorState teamSelectorState,
            long l,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            l = 300L;
        }
        teamSelector.transition(teamSelectorState, l);
    }

    static {
        int[] var0 = new int[] {1, 2, 3, 5, 10};
        INSTANCE = new TeamSelector();
        teamSizes = var0;
        anarchyRegex = new Regex("анархия\\s*[-#:]?\\s*(\\d+)", RegexOption.IGNORE_CASE);
        teamNameRegex = new Regex("команд[аы]?\\s*[xх\u00d7]\\s*(\\d+)", RegexOption.IGNORE_CASE);
        onlineRegex =
                new Regex(
                        "онлайн\\s+режима\\s*:\\s*(\\d+)\\s*/\\s*(\\d+)", RegexOption.IGNORE_CASE);
        teamLoreRegex =
                new Regex("игроков\\s+в\\s+команде\\s*:\\s*(\\d+)", RegexOption.IGNORE_CASE);
        state = TeamSelectorState.IDLE;
        expectedTeam = 1;
    }
}
