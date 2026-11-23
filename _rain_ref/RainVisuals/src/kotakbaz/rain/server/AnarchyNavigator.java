package kotakbaz.rain.server;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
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
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

public final class AnarchyNavigator {
    private static final long ACTION_DELAY_MS = 450L;
    @NotNull private static final LinkedHashSet<String> visitedCategories;
    @Nullable private static Integer targetAnarchy;
    private static final long TOTAL_TIMEOUT_MS = 20000L;
    private static long nextActionAt;
    @NotNull private static final Regex serverNumberPattern;
    private static boolean clicking;
    private static boolean initialized;
    private static long startedAt;
    private static int navigationClicks;
    private static final long MENU_OPEN_DELAY_MS = 150L;
    private static final int MAX_NAVIGATION_CLICKS = 5;
    private static boolean menuCommandSent;
    private static final long MENU_CHANGE_TIMEOUT_MS = 3500L;
    @NotNull public static final AnarchyNavigator INSTANCE;
    private static final int MAX_ANARCHY = 74;
    @Nullable private static String awaitingMenuFingerprint;
    private static long awaitingMenuSince;
    private static final int LIGHT_MODE_SLOT = 10;
    private static final int MIN_ANARCHY = 1;

    private static final void initialize$lambda$0(MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        INSTANCE.tick();
    }

    private final boolean isLightServer(AnarchyNavigatorMenuEntry var1) {
        return this.serverNumber(var1.getName()) != null
                && KotlinDefaults.contains$default(
                        (CharSequence) var1.getName(), (CharSequence) "лайт", false, 2, null)
                && this.categoryKey(var1.getName()) != null;
    }

    public final void initialize() {
        if (!initialized) {
            initialized = true;
            ClientTickEvents.END_CLIENT_TICK.register(AnarchyNavigator::initialize$lambda$0);
            ClientPlayConnectionEvents.JOIN.register(AnarchyNavigator::initialize$lambda$1);
            ClientPlayConnectionEvents.DISCONNECT.register(AnarchyNavigator::initialize$lambda$2);
        }
    }

    public final boolean shouldBlockInventoryClick() {
        return targetAnarchy != null && !clicking;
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

    private static final void initialize$lambda$1(
            ClientPlayNetworkHandler var0, PacketSender var1, MinecraftClient var2) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        Intrinsics.checkNotNullParameter(var2, "<unused var>");
        INSTANCE.cancel();
    }

    private final void fail(String var1) {
        this.showStatus(var1);
        this.cancel();
    }

    private final List<AnarchyNavigatorMenuEntry> menuEntries(GenericContainerScreenHandler var1) {
        Iterable var2 = (Iterable) RangesKt.until(0, var1.getRows() * 9);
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
            AnarchyNavigatorMenuEntry var20;
            if (var15.isEmpty()) {
                var20 = null;
            } else {
                AnarchyNavigator var21 = INSTANCE;
                String var10001 = var15.getName().getString();
                Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
                String var16 = var21.normalize(var10001);
                LoreComponent var22 = (LoreComponent) var15.get(DataComponentTypes.LORE);
                List var23 = var22 != null ? var22.lines() : null;
                if (var23 == null) {
                    var23 = CollectionsKt.emptyList();
                }

                String var17 =
                        KotlinDefaults.joinToString$default(
                                (Iterable<Text>) var23,
                                (CharSequence) " ",
                                null,
                                null,
                                0,
                                null,
                                (kotlin.jvm.functions.Function1<Text, CharSequence>)
                                        AnarchyNavigator::menuEntries$lambda$0$0,
                                30,
                                null);
                var20 =
                        new AnarchyNavigatorMenuEntry(
                                var13,
                                var16,
                                StringsKt.trim((CharSequence) (var16 + var17)).toString());
            }

            if (var20 != null) {
                AnarchyNavigatorMenuEntry var18 = var20;
                boolean var19 = false;
                var5.add(var18);
            }
        }

        return (List<AnarchyNavigatorMenuEntry>) var5;
    }

    private static final CharSequence menuEntries$lambda$0$0(Text var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        AnarchyNavigator var10000 = INSTANCE;
        String var10001 = var0.getString();
        Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
        return (CharSequence) var10000.normalize(var10001);
    }

    private final void tick() {
        if (targetAnarchy != null) {
            int var1 = targetAnarchy;
            long var2 = System.currentTimeMillis();
            if (!ServerContext.INSTANCE.isHolyWorld()) {
                this.cancel();
            } else if (var2 - startedAt >= 20000L) {
                this.fail(var1 + "");
            } else if (var2 >= nextActionAt) {
                Screen var5 = MinecraftAccess.getMc().currentScreen;
                HandledScreen var4 = var5 instanceof HandledScreen ? (HandledScreen) var5 : null;
                ScreenHandler var6 = var4 != null ? var4.getScreenHandler() : null;
                GenericContainerScreenHandler var15 =
                        var6 instanceof GenericContainerScreenHandler
                                ? (GenericContainerScreenHandler) var6
                                : null;
                ClientPlayerEntity var16 = MinecraftAccess.getMc().player;
                if (var4 != null
                        && var15 != null
                        && var16 != null
                        && MinecraftAccess.getMc().interactionManager != null) {
                    if (var16.currentScreenHandler == var15 && var15.getCursorStack().isEmpty()) {
                        String var7 = this.menuFingerprint(var4, var15);
                        String var8 = awaitingMenuFingerprint;
                        if (var8 != null) {
                            if (Intrinsics.areEqual(var7, var8)) {
                                if (var2 - awaitingMenuSince >= 3500L) {
                                    this.fail(
                                            "HwAnarchyHelper: меню HolyWorld не изменилось после клика");
                                }

                                return;
                            }

                            awaitingMenuFingerprint = null;
                            awaitingMenuSince = 0L;
                        }

                        List var9 = this.menuEntries(var15);
                        String var23 = this.detectCurrentCategory(var9);
                        if (var23 != null) {
                            String var11 = var23;
                            LinkedHashSet var12 = visitedCategories;
                            String var13 = var11;
                            boolean var14 = false;
                            var12.add(var13);
                        }

                        Integer var10 = this.findTargetSlot(var9, var1);
                        if (var10 != null) {
                            int var19 = ((Number) var10).intValue();
                            boolean var21 = false;
                            INSTANCE.click(var15, (PlayerEntity) var16, var19);
                            INSTANCE.showStatus(var1 + "");
                            INSTANCE.cancel();
                        } else if (navigationClicks >= 5) {
                            this.fail(var1 + "");
                        } else {
                            Integer var24 = this.findNavigationSlot(var4, var9);
                            if (var24 != null) {
                                int var17 = var24;
                                this.click(var15, (PlayerEntity) var16, var17);
                                int var18 = navigationClicks++;
                                awaitingMenuFingerprint = var7;
                                awaitingMenuSince = var2;
                                nextActionAt = var2 + 450L;
                            } else {
                                AnarchyNavigator var20 = this;
                                boolean var22 = false;
                                var20.fail(var1 + "");
                            }
                        }
                    }
                } else if (!menuCommandSent) {
                    menuCommandSent = true;
                    nextActionAt = var2 + 450L;
                    ClientPlayNetworkHandler var10000 = MinecraftAccess.getMc().getNetworkHandler();
                    if (var10000 != null) {
                        var10000.sendChatCommand("menu");
                    }
                } else {
                    if (awaitingMenuFingerprint != null && var2 - awaitingMenuSince >= 3500L) {
                        this.fail("HwAnarchyHelper: меню HolyWorld не открылось");
                    }
                }
            }
        }
    }

    private final String categoryKey(String var1) {
        if (!KotlinDefaults.contains$default(
                (CharSequence) var1, (CharSequence) "лайт", false, 2, null)) {
            return null;
        } else {
            return KotlinDefaults.contains$default(
                            (CharSequence) var1, (CharSequence) "соло", false, 2, null)
                    ? "solo"
                    : (KotlinDefaults.contains$default(
                                    (CharSequence) var1, (CharSequence) "дуо", false, 2, null)
                            ? "duo"
                            : (KotlinDefaults.contains$default(
                                            (CharSequence) var1,
                                            (CharSequence) "трио",
                                            false,
                                            2,
                                            null)
                                    ? "trio"
                                    : (KotlinDefaults.contains$default(
                                                    (CharSequence) var1,
                                                    (CharSequence) "клан",
                                                    false,
                                                    2,
                                                    null)
                                            ? "clan"
                                            : null)));
        }
    }

    private final Integer findLightModeSlot(List<AnarchyNavigatorMenuEntry> var1) {
        Iterable var3 = (Iterable) var1;
        boolean var4 = false;
        Iterator var5 = var3.iterator();

        Object var10000;
        while (true) {
            if (!var5.hasNext()) {
                var10000 = null;
                break;
            }

            Object var6 = var5.next();
            AnarchyNavigatorMenuEntry var7 = (AnarchyNavigatorMenuEntry) var6;
            boolean var8 = false;
            if (INSTANCE.serverNumber(var7.getName()) == null
                    && INSTANCE.categoryKey(var7.getName()) == null
                    && KotlinDefaults.contains$default(
                            (CharSequence) var7.getText(), (CharSequence) "лайт", false, 2, null)
                    && KotlinDefaults.contains$default(
                            (CharSequence) var7.getText(),
                            (CharSequence) "анарх",
                            false,
                            2,
                            null)) {
                var10000 = var6;
                break;
            }
        }

        AnarchyNavigatorMenuEntry var2 = (AnarchyNavigatorMenuEntry) var10000;
        return var2 != null ? var2.getSlot() : null;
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

    private final Integer findTargetSlot(List<AnarchyNavigatorMenuEntry> var1, int var2) {
        Iterable var4 = (Iterable) var1;
        boolean var5 = false;
        Iterator var6 = var4.iterator();

        Object var12;
        while (true) {
            if (!var6.hasNext()) {
                var12 = null;
                break;
            }

            Object var7 = var6.next();
            AnarchyNavigatorMenuEntry var8 = (AnarchyNavigatorMenuEntry) var7;
            boolean var9 = false;
            Integer var10000 = INSTANCE.serverNumber(var8.getName());
            int var10 = var2;
            if (var10000 != null && var10000 == var10 && INSTANCE.isLightServer(var8)) {
                var12 = var7;
                break;
            }
        }

        AnarchyNavigatorMenuEntry var3 = (AnarchyNavigatorMenuEntry) var12;
        return var3 != null ? var3.getSlot() : null;
    }

    public final void request(int var1) {
        if (1 <= var1 ? var1 >= 75 : true) {
            this.showStatus("HwAnarchyHelper: доступны анархии 1\u201374");
        } else if (ServerContext.INSTANCE.isSingleplayer()) {
            this.showStatus(var1 + "");
        } else if (ServerContext.INSTANCE.isHolyWorld()) {
            targetAnarchy = var1;
            startedAt = System.currentTimeMillis();
            nextActionAt = startedAt + 150L;
            menuCommandSent = false;
            navigationClicks = 0;
            visitedCategories.clear();
            awaitingMenuFingerprint = null;
            awaitingMenuSince = 0L;
            this.showStatus(var1 + "");
        }
    }

    private static final String detectCurrentCategory$lambda$0(AnarchyNavigatorMenuEntry var0) {
        Intrinsics.checkNotNullParameter(var0, "entry");
        return INSTANCE.categoryKey(var0.getName());
    }

    private final Integer findLightModeSlotByMenuLayout(
            HandledScreen<?> var1, List<AnarchyNavigatorMenuEntry> var2) {
        String var10001 = var1.getTitle().getString();
        Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
        String var3 = this.normalize(var10001);
        if (!KotlinDefaults.contains$default(
                (CharSequence) var3, (CharSequence) "выберите режим", false, 2, null)) {
            return null;
        }

        Iterable var4 = (Iterable) var2;
        boolean var5 = false;
        Iterator var6 = var4.iterator();

        Object var10000;
        while (true) {
            if (var6.hasNext()) {
                Object var7 = var6.next();
                AnarchyNavigatorMenuEntry var8 = (AnarchyNavigatorMenuEntry) var7;
                boolean var9 = false;
                if (var8.getSlot() != 10) {
                    continue;
                }

                var10000 = var7;
                break;
            }

            var10000 = null;
            break;
        }

        return (AnarchyNavigatorMenuEntry) var10000 != null
                ? ((AnarchyNavigatorMenuEntry) var10000).getSlot()
                : null;
    }

    public final void cancel() {
        targetAnarchy = null;
        startedAt = 0L;
        nextActionAt = 0L;
        menuCommandSent = false;
        navigationClicks = 0;
        visitedCategories.clear();
        awaitingMenuFingerprint = null;
        awaitingMenuSince = 0L;
        clicking = false;
    }

    private final String menuFingerprint(
            HandledScreen<?> var1, GenericContainerScreenHandler var2) {
        StringBuilder var3 = new StringBuilder();
        StringBuilder var4 = var3;
        boolean var5 = false;
        AnarchyNavigator var10001 = INSTANCE;
        String var10002 = var1.getTitle().getString();
        Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
        var4.append(var10001.normalize(var10002));
        var4.append('|');
        var4.append(var2.syncId);
        Iterable var6 = (Iterable) INSTANCE.menuEntries(var2);
        boolean var7 = false;

        for (Object var9 : var6) {
            AnarchyNavigatorMenuEntry var10 = (AnarchyNavigatorMenuEntry) var9;
            boolean var11 = false;
            var4.append('|');
            var4.append(var10.getSlot());
            var4.append(':');
            var4.append(var10.getText());
        }

        return var3.toString();
    }

    private AnarchyNavigator() {}

    private final Integer findNavigationSlot(
            HandledScreen<?> var1, List<AnarchyNavigatorMenuEntry> var2) {
        Integer var3 = this.findLightModeSlot(var2);
        if (var3 != null) {
            int var16 = ((Number) var3).intValue();
            boolean var19 = false;
            return var16;
        }

        var3 = this.findLightModeSlotByMenuLayout(var1, var2);
        if (var3 != null) {
            int var15 = ((Number) var3).intValue();
            boolean var18 = false;
            return var15;
        }

        Iterable var4 = (Iterable) this.categoryEntries(var2);
        boolean var5 = false;
        Iterator var6 = var4.iterator();

        Object var10000;
        while (true) {
            if (var6.hasNext()) {
                Object var7 = var6.next();
                AnarchyNavigatorMenuEntry var8 = (AnarchyNavigatorMenuEntry) var7;
                boolean var9 = false;
                if (CollectionsKt.contains(
                        (Iterable) visitedCategories, INSTANCE.categoryKey(var8.getName()))) {
                    continue;
                }

                var10000 = var7;
                break;
            }

            var10000 = null;
            break;
        }

        AnarchyNavigatorMenuEntry var13 = (AnarchyNavigatorMenuEntry) var10000;
        Integer var24;
        if (var13 != null) {
            AnarchyNavigatorMenuEntry var14 = var13;
            AnarchyNavigatorMenuEntry var17 = var14;
            boolean var20 = false;
            String var23 = INSTANCE.categoryKey(var17.getName());
            if (var23 != null) {
                String var21 = var23;
                LinkedHashSet var22 = visitedCategories;
                String var10 = var21;
                boolean var11 = false;
                var22.add(var10);
            }

            var24 = var14.getSlot();
        } else {
            var24 = null;
        }

        return var24;
    }

    private final Integer serverNumber(String var1) {
        MatchResult var10000 =
                KotlinDefaults.find$default(serverNumberPattern, (CharSequence) var1, 0, 2, null);
        if (var10000 != null) {
            List var2 = var10000.getGroupValues();
            if (var2 != null) {
                String var3 = (String) var2.get(1);
                if (var3 != null) {
                    return StringsKt.toIntOrNull(var3);
                }
            }
        }

        return null;
    }

    private final String detectCurrentCategory(List<AnarchyNavigatorMenuEntry> var1) {
        return (String)
                SequencesKt.firstOrNull(
                        SequencesKt.mapNotNull(
                                SequencesKt.filter(
                                        CollectionsKt.asSequence((Iterable) var1),
                                        (Function1)
                                                (new kotakbaz.rain.server
                                                        .AnarchyNavigatorIsLightServerAdapter(
                                                        this))),
                                AnarchyNavigator::detectCurrentCategory$lambda$0));
    }

    private static final void initialize$lambda$2(
            ClientPlayNetworkHandler var0, MinecraftClient var1) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        INSTANCE.cancel();
    }

    private final List<AnarchyNavigatorMenuEntry> categoryEntries(
            List<AnarchyNavigatorMenuEntry> var1) {
        Iterable var2 = (Iterable) var1;
        boolean var3 = false;
        Iterable var4 = var2;
        Collection var5 = (Collection) (new ArrayList());
        boolean var6 = false;

        for (Object var8 : var4) {
            AnarchyNavigatorMenuEntry var9 = (AnarchyNavigatorMenuEntry) var8;
            boolean var10 = false;
            if (INSTANCE.serverNumber(var9.getName()) == null
                    && INSTANCE.categoryKey(var9.getName()) != null
                    && KotlinDefaults.contains$default(
                            (CharSequence) var9.getName(),
                            (CharSequence) "анарх",
                            false,
                            2,
                            null)) {
                var5.add(var8);
            }
        }

        return (List<AnarchyNavigatorMenuEntry>) var5;
    }

    private final void showStatus(String var1) {
        MinecraftAccess.getMc().inGameHud.setOverlayMessage((Text) Text.literal(var1), false);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static final /* synthetic */ boolean access$isLightServer(
            AnarchyNavigator anarchyNavigator,
            AnarchyNavigatorMenuEntry anarchyNavigatorMenuEntry) {
        return anarchyNavigator.isLightServer(anarchyNavigatorMenuEntry);
    }

    static {
        INSTANCE = new AnarchyNavigator();
        serverNumberPattern = new Regex("#\\s*(\\d{1,3})(?!\\d)");
        visitedCategories = new LinkedHashSet();
    }
}
