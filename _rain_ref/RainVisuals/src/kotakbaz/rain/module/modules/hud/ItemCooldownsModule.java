package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.mixin.ItemCooldownEntryAccessor;
import kotakbaz.rain.mixin.ItemCooldownManagerAccessor;
import kotakbaz.rain.module.HudModule;
import kotakbaz.rain.ui.hud.DataLeading;
import kotakbaz.rain.ui.hud.DataLeadingItem;
import kotakbaz.rain.ui.hud.HudEntryFirst;
import kotakbaz.rain.ui.hud.HudEntrySecond;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class ItemCooldownsModule extends HudModule {
    @NotNull public static final ItemCooldownsModule INSTANCE;
    @NotNull private static final ArrayList<ItemCooldownsModuleCooldownEntry> cooldownBuffer;
    @NotNull private static final LinkedHashMap<HudEntryFirst, HudEntrySecond> map;
    private static int cooldownCount;
    private static int cachedTick;
    @Nullable private static ClientPlayerEntity cachedPlayer;
    private static long cachedSignature;

    private final String formatDuration(int var1) {
        float var2 = var1 / 20.0F;
        if (var2 < 10.0F) {
            String var8 = "%.1fs";
            Object[] var9 = new Object[] {var2};
            var9 = var9;
            String var12 = String.format(var8, Arrays.copyOf(var9, var9.length));
            Intrinsics.checkNotNullExpressionValue(var12, "format(...)");
            return var12;
        }

        int var3 = (int) Math.ceil(var2);
        int var4 = var3 / 60;
        int var5 = var3 % 60;
        String var10000;
        if (var4 > 0) {
            String var6 = "%d:%02d";
            Object[] var7 = new Object[] {var4, var5};
            var7 = var7;
            var10000 = String.format(var6, Arrays.copyOf(var7, var7.length));
            Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
        } else {
            var10000 = var3 + "";
        }

        return var10000;
    }

    @NotNull
    protected Map<HudEntryFirst, HudEntrySecond> getCurrentData() {
        kotakbaz.rain.ui.hud.DataLeadingItem var39;

        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            ItemCooldownsModule var21 = this;
            boolean var22 = false;
            if (cachedPlayer != null || !((Map) map).isEmpty()) {
                cachedPlayer = null;
                cachedTick = Integer.MIN_VALUE;
                cachedSignature = Long.MIN_VALUE;
                cooldownCount = 0;
                map.clear();
            }

            return (Map<HudEntryFirst, HudEntrySecond>) map;
        } else {
            ClientPlayerEntity var1 = var10000;
            ItemCooldownManager var35 = var1.getItemCooldownManager();
            Intrinsics.checkNotNullExpressionValue(var35, "getCooldowns(...)");
            ItemCooldownManager var2 = var35;
            ItemCooldownManagerAccessor var3 = (ItemCooldownManagerAccessor) var2;
            int var4 = var3.rain$getTick();
            Map<Identifier, ?> var5 = var3.rain$getEntries();
            Intrinsics.checkNotNull(var5);
            long var6 = this.cooldownSignature(var5);
            if (cachedPlayer == var1 && cachedTick == var4 && cachedSignature == var6) {
                return (Map<HudEntryFirst, HudEntrySecond>) map;
            }

            cachedPlayer = var1;
            cachedTick = var4;
            cachedSignature = var6;
            map.clear();
            cooldownCount = 0;

            for (Entry var9 : var5.entrySet()) {
                Identifier var10 = (Identifier) var9.getKey();
                Object var11 = var9.getValue();
                ItemCooldownEntryAccessor var36 =
                        var11 instanceof ItemCooldownEntryAccessor
                                ? (ItemCooldownEntryAccessor) var11
                                : null;
                if ((var11 instanceof ItemCooldownEntryAccessor
                                ? (ItemCooldownEntryAccessor) var11
                                : null)
                        != null) {
                    ItemCooldownEntryAccessor var12 = var36;
                    int var13 = var12.rain$getEndTick() - var4;
                    if (var13 > 0) {
                        Intrinsics.checkNotNull(var10);
                        ItemStack var14 = this.resolveCooldownStack(var1, var2, var10);
                        ItemCooldownsModuleCooldownEntry var37;
                        if (cooldownCount < cooldownBuffer.size()) {
                            var37 =
                                    (ItemCooldownsModuleCooldownEntry)
                                            cooldownBuffer.get(cooldownCount);
                        } else {
                            ItemCooldownsModuleCooldownEntry var17 =
                                    new ItemCooldownsModuleCooldownEntry(null, null, 0, 7, null);
                            ArrayList var18 = cooldownBuffer;
                            ItemCooldownsModuleCooldownEntry var19 = var17;
                            boolean var20 = false;
                            var18.add(var19);
                            var37 = var17;
                        }

                        ItemCooldownsModuleCooldownEntry var16 = var37;
                        Intrinsics.checkNotNull(var16);
                        ItemCooldownsModuleCooldownEntry var15 = var16;
                        var15.setStack(var14 != null ? var14.copy() : null);
                        var15.setName(this.cooldownName(var14, var10));
                        var15.setRemainingTicks(var13);
                        int var32 = cooldownCount++;
                    }
                }
            }

            this.sortCooldownBuffer();
            int var23 = 0;

            for (int var24 = cooldownCount; var23 < var24; var23++) {
                ItemCooldownsModuleCooldownEntry var25;
                label70:
                {
                    Object var38 = cooldownBuffer.get(var23);
                    Intrinsics.checkNotNullExpressionValue(var38, "get(...)");
                    var25 = (ItemCooldownsModuleCooldownEntry) var38;
                    ItemStack var27 = var25.getStack();
                    if (var27 != null) {
                        ItemStack var29 = var27;
                        ItemStack var30 = var29;
                        boolean var33 = false;
                        ItemStack var28 = !var30.isEmpty() ? var29 : null;
                        if (var28 != null) {
                            var30 = var28;
                            var33 = false;
                            var39 = new DataLeadingItem(var30);
                            break label70;
                        }
                    }

                    var39 = null;
                }

                DataLeadingItem var26 = var39;
                ((Map) map)
                        .put(
                                new HudEntryFirst(var25.getName(), (DataLeading) var26),
                                new HudEntrySecond(
                                        this.formatDuration(var25.getRemainingTicks()),
                                        HudStyle.INSTANCE.getVALUE_COLOR()));
            }

            return (Map<HudEntryFirst, HudEntrySecond>) map;
        }
    }

    private final void sortCooldownBuffer() {
        int var1 = 1;

        for (int var2 = cooldownCount; var1 < var2; var1++) {
            for (int var3 = var1;
                    var3 > 0
                            && ((ItemCooldownsModuleCooldownEntry) cooldownBuffer.get(var3 + -1))
                                            .getRemainingTicks()
                                    < ((ItemCooldownsModuleCooldownEntry) cooldownBuffer.get(var3))
                                            .getRemainingTicks();
                    var3--) {
                Object var10000 = cooldownBuffer.get(var3 + -1);
                Intrinsics.checkNotNullExpressionValue(var10000, "get(...)");
                ItemCooldownsModuleCooldownEntry var4 = (ItemCooldownsModuleCooldownEntry) var10000;
                cooldownBuffer.set(var3 + -1, cooldownBuffer.get(var3));
                cooldownBuffer.set(var3, var4);
            }
        }
    }

    private final String cooldownName(ItemStack var1, Identifier var2) {
        String var7;
        label37:
        {
            if (var1 != null) {
                Text var10000 = EntityUtils.getName(var1);
                if (var10000 != null) {
                    var7 = var10000.getString();
                    if (var7 != null) {
                        var7 = StringsKt.trim((CharSequence) var7).toString();
                        break label37;
                    }
                }
            }

            var7 = null;
        }

        if (var7 == null) {
            var7 = "";
        }

        String var3 = var7;
        if (((CharSequence) var3).length() > 0) {
            return var3;
        }

        var7 = var2.getPath();
        Intrinsics.checkNotNullExpressionValue(var7, "getPath(...)");
        String var4 =
                StringsKt.trim(
                                (CharSequence)
                                        KotlinDefaults.replace$default(
                                                KotlinDefaults.replace$default(
                                                        var7, '_', ' ', false, 4, null),
                                                '/',
                                                ' ',
                                                false,
                                                4,
                                                null))
                        .toString();
        if (var4.length() == 0) {
            boolean var5 = false;
            var7 = var2.toString();
            Intrinsics.checkNotNullExpressionValue(var7, "toString(...)");
        } else {
            var7 = var4;
        }

        return var7;
    }

    private final ItemStack resolveCooldownStack(
            ClientPlayerEntity var1, ItemCooldownManager var2, Identifier var3) {
        PlayerInventory var10000 = var1.getInventory();
        Intrinsics.checkNotNullExpressionValue(var10000, "getInventory(...)");
        PlayerInventory var4 = var10000;
        int var5 = 0;

        for (int var6 = var4.size(); var5 < var6; var5++) {
            ItemStack var11 = var4.getStack(var5);
            Intrinsics.checkNotNullExpressionValue(var11, "getItem(...)");
            ItemStack var7 = var11;
            if (!var7.isEmpty() && Intrinsics.areEqual(var2.getGroup(var7), var3)) {
                return var7;
            }
        }

        ItemStack var12 = var1.getMainHandStack();
        Intrinsics.checkNotNullExpressionValue(var12, "getMainHandItem(...)");
        ItemStack var8 = var12;
        if (!var8.isEmpty() && Intrinsics.areEqual(var2.getGroup(var8), var3)) {
            return var8;
        }

        ItemStack var13 = var1.getOffHandStack();
        Intrinsics.checkNotNullExpressionValue(var13, "getOffhandItem(...)");
        ItemStack var9 = var13;
        if (!var9.isEmpty() && Intrinsics.areEqual(var2.getGroup(var9), var3)) {
            return var9;
        }

        Reference var14 = (Reference) Registries.ITEM.getEntry(var3).orElse(null);
        if (var14 == null) {
            return null;
        }

        Reference var10 = var14;
        return new ItemStack((RegistryEntry) var10);
    }

    private ItemCooldownsModule() {
        super(
                "Cooldowns",
                "Отображает на каких предметах кд",
                200.0F,
                200.0F,
                "l",
                "CooldownsHudModule");
    }

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        this.renderContainer(var1);
    }

    private final long cooldownSignature(Map<Identifier, ?> var1) {
        long var2 = var1.size();

        for (Entry var5 : var1.entrySet()) {
            Identifier var6 = (Identifier) var5.getKey();
            Object var7 = var5.getValue();
            ItemCooldownEntryAccessor var10000 =
                    var7 instanceof ItemCooldownEntryAccessor
                            ? (ItemCooldownEntryAccessor) var7
                            : null;
            if ((var7 instanceof ItemCooldownEntryAccessor
                            ? (ItemCooldownEntryAccessor) var7
                            : null)
                    != null) {
                ItemCooldownEntryAccessor var8 = var10000;
                var2 = var2 * 31L + var6.hashCode();
                var2 = var2 * 31L + var8.rain$getStartTick();
                var2 = var2 * 31L + var8.rain$getEndTick();
            }
        }

        return var2;
    }

    static {
        INSTANCE = new ItemCooldownsModule();
        map = new LinkedHashMap();
        cooldownBuffer = new ArrayList();
        cachedTick = Integer.MIN_VALUE;
        cachedSignature = Long.MIN_VALUE;
    }
}
