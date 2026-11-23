package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.setting.impl.TextSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

public final class AutoInvestModule extends ClientModule {
    private static long pendingUntil;
    private static final long INVEST_RETRY_DELAY_MS = 500L;
    private static final long INVEST_CONFIRM_TIMEOUT_MS = 4000L;
    @NotNull public static final AutoInvestModule INSTANCE;
    @NotNull private static final TextSetting investAmount;
    private static final long INVEST_COMMAND_COOLDOWN_MS = 1250L;
    @Nullable private static Long pendingBalanceBeforeInvest;
    @NotNull private static final List<String> balanceKeywords;
    private static long nextInvestAt;
    @NotNull private static final Regex NUMBER_REGEX;
    private static long pendingInvestAmount;

    private final boolean hasOpenGui() {
        return RainClient.INSTANCE.getCustomScreen() != null
                || MinecraftAccess.getMc().currentScreen != null;
    }

    private final void resetState() {
        this.clearPendingInvestment();
        nextInvestAt = 0L;
    }

    private final boolean isInvestmentApplied(long var1) {
        if (pendingBalanceBeforeInvest != null) {
            long var3 = pendingBalanceBeforeInvest;
            long var5 = RangesKt.coerceAtLeast(var3 - pendingInvestAmount, 0L);
            return var1 <= var5;
        } else {
            return false;
        }
    }

    @Override
    public void onEnable() {
        this.resetState();
    }

    private final Long parseLargestPositiveNumber(String var1) {
        Sequence var2 =
                KotlinDefaults.findAll$default(NUMBER_REGEX, (CharSequence) var1, 0, 2, null);
        Long var3 = null;
        Sequence var4 = var2;
        boolean var5 = false;

        java.util.Iterator<?> matchIterator = var4.iterator();
        while (matchIterator.hasNext()) {
            Object var7 = matchIterator.next();
            MatchResult var8 = (MatchResult) var7;
            boolean var9 = false;
            String var10 = var8.getValue();
            boolean var11 = false;
            CharSequence var12 = (CharSequence) var10;
            var var13 = (StringBuilder & Appendable) (new StringBuilder());
            boolean var14 = false;
            int var15 = 0;

            for (int var16 = var12.length(); var15 < var16; var15++) {
                char var17 = var12.charAt(var15);
                char var18 = var17;
                boolean var19 = false;
                if (Character.isDigit(var18)) {
                    var13.append(var17);
                }
            }

            String var20 = ((StringBuilder) var13).toString();
            Long var10000 = StringsKt.toLongOrNull(var20);
            if (var10000 != null) {
                long var21 = var10000;
                if (var3 == null || var21 > ((Number) var3).longValue()) {
                    var3 = var21;
                }
            }
        }

        return var3;
    }

    private AutoInvestModule() {
        super(
                "AutoInvest",
                ModuleCategories.getPLAYER(),
                "Автоматически слаживает деньги в клан",
                "AutoInvestModule");
    }

    @Override
    public void onDisable() {
        this.resetState();
    }

    private static final void findSidebarBalance$addCandidate(
            LinkedHashSet<String> var0, String var1) {
        String var2 = INSTANCE.sanitizeScoreboardLine(var1);
        if (((CharSequence) var2).length() > 0) {
            ((Collection) var0).add(var2);
        }
    }

    private final Long findSidebarBalance() {
        java.lang.Object var71;
        java.lang.Object var75;

        ClientWorld var10000 = MinecraftAccess.getMc().world;
        if (var10000 != null) {
            Scoreboard var63 = var10000.getScoreboard();
            if (var63 != null) {
                Scoreboard var1 = var63;
                Scoreboard var4 = var1;
                ScoreboardDisplaySlot var5 = ScoreboardDisplaySlot.SIDEBAR;
                boolean var6 = false;
                ScoreboardObjective var64 = var4.getObjectiveForSlot(var5);
                if (var64 == null) {
                    return null;
                }

                ScoreboardObjective var2 = var64;
                LinkedHashSet var3 = new LinkedHashSet();
                findSidebarBalance$addCandidate(var3, var2.getDisplayName().getString());
                var4 = var1;
                ScoreboardObjective var22 = var2;
                var6 = false;
                Collection var65 = var4.getScoreboardEntries(var22);
                Intrinsics.checkNotNullExpressionValue(var65, "listPlayerScores(...)");
                Iterable var20 = (Iterable) var65;
                boolean var23 = false;

                for (Object var7 : var20) {
                    ScoreboardEntry var8 = (ScoreboardEntry) var7;
                    boolean var9 = false;
                    findSidebarBalance$addCandidate(var3, var8.owner());
                    ScoreboardEntry var10 = var8;
                    boolean var11 = false;
                    Text var10001 = var10.name();
                    Intrinsics.checkNotNullExpressionValue(var10001, "ownerName(...)");
                    findSidebarBalance$addCandidate(var3, var10001.getString());
                    var10001 = var8.display();
                    findSidebarBalance$addCandidate(
                            var3, var10001 != null ? var10001.getString() : null);
                    Scoreboard var40 = var1;
                    String var66 = var8.owner();
                    Intrinsics.checkNotNullExpressionValue(var66, "owner(...)");
                    String var12 = var66;
                    boolean var13 = false;
                    Team var67 = var40.getScoreHolderTeam(var12);
                    if (var67 != null) {
                        Team var44 = var67;
                        var13 = false;
                        findSidebarBalance$addCandidate(
                                var3, EntityUtils.getPrefix(var44).getString());
                        findSidebarBalance$addCandidate(
                                var3, EntityUtils.getSuffix(var44).getString());
                        Team var14 = var44;
                        MutableText var78 = Text.literal(var8.owner());
                        Intrinsics.checkNotNullExpressionValue(var78, "literal(...)");
                        Text var15 = (Text) var78;
                        boolean var16 = false;
                        MutableText var79 = var14.decorateName(var15);
                        Intrinsics.checkNotNullExpressionValue(var79, "getFormattedName(...)");
                        findSidebarBalance$addCandidate(var3, ((Text) var79).getString());
                        var14 = var44;
                        ScoreboardEntry var54 = var8;
                        var16 = false;
                        var10001 = var54.name();
                        Intrinsics.checkNotNullExpressionValue(var10001, "ownerName(...)");
                        var15 = var10001;
                        var16 = false;
                        MutableText var81 = var14.decorateName(var15);
                        Intrinsics.checkNotNullExpressionValue(var81, "getFormattedName(...)");
                        findSidebarBalance$addCandidate(var3, ((Text) var81).getString());
                    }
                }

                Iterable var24 = (Iterable) var3;
                var6 = false;
                Iterator var30 = var24.iterator();

                while (true) {
                    if (!var30.hasNext()) {
                        var71 = null;
                        break;
                    }

                    Object var33 = var30.next();
                    String var36 = (String) var33;
                    boolean var38 = false;
                    String var41 = var36;
                    Locale var68 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
                    String var69 = var41.toLowerCase(var68);
                    Intrinsics.checkNotNullExpressionValue(var69, "toLowerCase(...)");
                    String var45 = var69;
                    Iterable var42 = (Iterable) balanceKeywords;
                    boolean var49 = false;
                    boolean var70;
                    if (var42 instanceof Collection && ((Collection) var42).isEmpty()) {
                        var70 = false;
                    } else {
                        Iterator var52 = var42.iterator();

                        while (true) {
                            if (!var52.hasNext()) {
                                var70 = false;
                                break;
                            }

                            Object var56 = var52.next();
                            CharSequence var60 = (CharSequence) var56;
                            boolean var17 = false;
                            if (KotlinDefaults.contains$default(
                                    (CharSequence) var45, var60, false, 2, null)) {
                                var70 = true;
                                break;
                            }
                        }
                    }

                    if (var70 && INSTANCE.parseLargestPositiveNumber(var36) != null) {
                        var71 = var33;
                        break;
                    }
                }

                String var21 = (String) var71;
                if (var21 != null) {
                    return this.parseLargestPositiveNumber(var21);
                }

                Iterable var29 = (Iterable) var3;
                boolean var31 = false;
                Iterator var34 = var29.iterator();

                while (true) {
                    if (!var34.hasNext()) {
                        var75 = null;
                        break;
                    }

                    Object var37 = var34.next();
                    String var39 = (String) var37;
                    boolean var43 = false;
                    String var46 = var39;
                    Locale var72 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
                    String var73 = var46.toLowerCase(var72);
                    Intrinsics.checkNotNullExpressionValue(var73, "toLowerCase(...)");
                    String var50 = var73;
                    Iterable var47 = (Iterable) balanceKeywords;
                    boolean var53 = false;
                    boolean var74;
                    if (var47 instanceof Collection && ((Collection) var47).isEmpty()) {
                        var74 = false;
                    } else {
                        Iterator var57 = var47.iterator();

                        while (true) {
                            if (!var57.hasNext()) {
                                var74 = false;
                                break;
                            }

                            Object var61 = var57.next();
                            CharSequence var62 = (CharSequence) var61;
                            boolean var18 = false;
                            if (KotlinDefaults.contains$default(
                                    (CharSequence) var50, var62, false, 2, null)) {
                                var74 = true;
                                break;
                            }
                        }
                    }

                    if (var74 && INSTANCE.parseLargestPositiveNumber(var39) != null) {
                        var75 = var37;
                        break;
                    }
                }

                String var25 = (String) var75;
                Long var76;
                if (var25 != null) {
                    String var32 = var25;
                    boolean var35 = false;
                    var76 = this.parseLargestPositiveNumber(var32);
                } else {
                    var76 = null;
                }

                return var76;
            }
        }

        return null;
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        var client = MinecraftAccess.getMc();
        if (client.player == null || client.getNetworkHandler() == null || this.hasOpenGui())
            return;
        long now = System.currentTimeMillis();
        Long balance = this.findSidebarBalance();
        if (pendingBalanceBeforeInvest != null) {
            if (balance != null && this.isInvestmentApplied(balance)) {
                this.clearPendingInvestment();
                nextInvestAt = now + INVEST_COMMAND_COOLDOWN_MS;
            } else if (now >= pendingUntil) {
                this.clearPendingInvestment();
                nextInvestAt = now + INVEST_RETRY_DELAY_MS;
            }
            return;
        }
        if (now < nextInvestAt) return;
        Long amount = this.configuredInvestAmount();
        if (amount == null || balance == null || balance < amount) return;
        pendingBalanceBeforeInvest = balance;
        pendingInvestAmount = amount;
        pendingUntil = now + INVEST_CONFIRM_TIMEOUT_MS;
        nextInvestAt = now + INVEST_COMMAND_COOLDOWN_MS;
        client.getNetworkHandler().sendChatCommand("clan invest " + amount);
    }

    private final String sanitizeScoreboardLine(String var1) {
        String var10000;
        label16:
        {
            if (var1 != null) {
                String var2 = KotlinDefaults.replace$default(var1, ' ', ' ', false, 4, null);
                if (var2 != null) {
                    var10000 = StringsKt.trim((CharSequence) var2).toString();
                    break label16;
                }
            }

            var10000 = null;
        }

        if (var10000 == null) {
            var10000 = "";
        }

        return var10000;
    }

    private final Long configuredInvestAmount() {
        String var2 = (String) investAmount.getValue();
        boolean var3 = false;
        CharSequence var4 = (CharSequence) var2;
        var var5 = (StringBuilder & Appendable) (new StringBuilder());
        boolean var6 = false;
        int var7 = 0;

        for (int var8 = var4.length(); var7 < var8; var7++) {
            char var9 = var4.charAt(var7);
            char var10 = var9;
            boolean var11 = false;
            if (Character.isDigit(var10)) {
                var5.append(var9);
            }
        }

        String var1 = ((StringBuilder) var5).toString();
        Long var10000 = StringsKt.toLongOrNull(var1);
        if (var10000 != null) {
            long var12 = var10000;
            Long var13 = var12;
            long var14 = ((Number) var13).longValue();
            boolean var15 = false;
            return var14 > 0L ? var13 : null;
        } else {
            return null;
        }
    }

    private final void clearPendingInvestment() {
        pendingBalanceBeforeInvest = null;
        pendingInvestAmount = 0L;
        pendingUntil = 0L;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ String lamda$onUpdate$1_5e1fc897() {
        return "event";
    }

    public static /* synthetic */ String lamda$onUpdate$2_4f3f8115(long l) {
        return "clan invest " + l;
    }

    static {
        String[] var0 = new String[] {"монет", "баланс", "coins", "balance"};
        INSTANCE = new AutoInvestModule();
        balanceKeywords = CollectionsKt.listOf(var0);
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
        investAmount = INSTANCE.text("Сумма", "100000", 16, "investAmount");
        NUMBER_REGEX = new Regex("\\d[\\d\\s.,_]*");
    }
}
