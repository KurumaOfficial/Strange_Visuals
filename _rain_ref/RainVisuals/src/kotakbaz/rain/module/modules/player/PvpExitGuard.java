package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.ChatMessageEvent;
import kotakbaz.rain.mixin.BossBarHudAccessor;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class PvpExitGuard extends ClientModule {
    @NotNull private static final BooleanSetting blockCommands;
    @NotNull private static final List<String> combatKeywords;
    @NotNull private static final Regex blockedCommandRegex;
    @NotNull private static final BooleanSetting blockButton;
    @NotNull public static final PvpExitGuard INSTANCE;

    private PvpExitGuard() {
        super(
                "PvpSafe",
                ModuleCategories.getPLAYER(),
                "Блокирует случайный выход при пвп",
                "PvpSafeModule");
    }

    public final boolean shouldBlockDisconnectButton() {
        return this.isEnabled() && (Boolean) blockButton.getValue() && this.isCombatTagged();
    }

    public final boolean isCombatTagged() {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            return false;
        }

        ClientPlayerEntity var1 = var10000;
        ClientWorld var21 = MinecraftAccess.getMc().world;
        if (var21 == null) {
            return false;
        }

        ClientWorld var2 = var21;
        if (!var1.isRemoved()
                && var1.isAlive()
                && Intrinsics.areEqual(var2, var1.getEntityWorld())) {
            BossBarHud var22 = MinecraftAccess.getMc().inGameHud.getBossBarHud();
            Intrinsics.checkNotNull(
                    var22,
                    "null cannot be cast to non-null type kotakbaz.rain.mixin.BossBarHudAccessor");
            Collection var3 = ((BossBarHudAccessor) var22).rain$getBossBars().values();
            if (var3.isEmpty()) {
                return false;
            }

            var var4 = (Iterable & Collection) var3;
            boolean var5 = false;
            boolean var27;
            if (var4 instanceof Collection && ((Collection) var4).isEmpty()) {
                var27 = false;
            } else {
                Iterator var6 = var4.iterator();

                while (true) {
                    if (!var6.hasNext()) {
                        var27 = false;
                        break;
                    }

                    Object var7 = var6.next();
                    ClientBossBar var8 = (ClientBossBar) var7;
                    boolean var9 = false;
                    String var23 = var8.getName().getString();
                    Intrinsics.checkNotNullExpressionValue(var23, "getString(...)");
                    String var10 = var23;
                    Locale var24 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
                    String var25 = var10.toLowerCase(var24);
                    Intrinsics.checkNotNullExpressionValue(var25, "toLowerCase(...)");
                    CharSequence var17 =
                            (CharSequence)
                                    KotlinDefaults.replace$default(var25, 'ё', 'е', false, 4, null);
                    Regex var11 = new Regex("\\s+");
                    String var12 = " ";
                    String var13 = var11.replace(var17, var12);
                    Iterable var18 = (Iterable) combatKeywords;
                    boolean var19 = false;
                    boolean var26;
                    if (var18 instanceof Collection && ((Collection) var18).isEmpty()) {
                        var26 = false;
                    } else {
                        Iterator var20 = var18.iterator();

                        while (true) {
                            if (!var20.hasNext()) {
                                var26 = false;
                                break;
                            }

                            Object var14 = var20.next();
                            CharSequence var15 = (CharSequence) var14;
                            boolean var16 = false;
                            if (KotlinDefaults.contains$default(
                                    (CharSequence) var13, var15, false, 2, null)) {
                                var26 = true;
                                break;
                            }
                        }
                    }

                    if (var26) {
                        var27 = true;
                        break;
                    }
                }
            }

            return var27;
        } else {
            return false;
        }
    }

    @Subscribe
    public final void onMessage(@NotNull ChatMessageEvent var1) {
        if (var1.getSend()
                && Boolean.TRUE.equals(blockCommands.getValue())
                && blockedCommandRegex.containsMatchIn(var1.getText().trim())
                && this.isCombatTagged()) {
            var1.setCancel(true);
            CommandManager.INSTANCE.sendClientMessage("Выход во время PvP заблокирован");
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ String lamda$onMessage$1_4ba61340() {
        return "event";
    }

    public static /* synthetic */ String lamda$onMessage$2_3a95898c() {
        return "PvpSafe: /hub заблокирован во время режима пвп";
    }

    static {
        String[] var0 =
                new String[] {
                    "pvp",
                    "пвп",
                    "combat",
                    "combat mode",
                    "in combat",
                    "combat tag",
                    "combatlog",
                    "combat cooldown",
                    "duel",
                    "дуэл",
                    "режим боя",
                    "в бою"
                };
        INSTANCE = new PvpExitGuard();
        blockButton =
                PvpExitGuard.INSTANCE.booleanSetting("Блокировать кнопку", true, "blockButton");
        blockCommands =
                PvpExitGuard.INSTANCE.booleanSetting("Блокировать /hub", true, "blockCommands");
        blockedCommandRegex = new Regex("^/hub(?:\\s|$)", RegexOption.IGNORE_CASE);
        combatKeywords = CollectionsKt.listOf(var0);
    }
}
