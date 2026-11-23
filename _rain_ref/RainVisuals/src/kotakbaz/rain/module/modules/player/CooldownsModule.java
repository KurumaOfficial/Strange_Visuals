package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.mixin.ItemCooldownEntryAccessor;
import kotakbaz.rain.mixin.ItemCooldownManagerAccessor;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class CooldownsModule extends ClientModule {
    @NotNull public static final CooldownsModule INSTANCE;

    public final void renderHotbarCooldowns(@NotNull DrawContext var1, @NotNull PlayerEntity var2) {
        Intrinsics.checkNotNullParameter(var1, "context");
        Intrinsics.checkNotNullParameter(var2, "player");
        if (this.isEnabled()) {
            ItemCooldownManager var10000 = var2.getItemCooldownManager();
            Intrinsics.checkNotNullExpressionValue(var10000, "getCooldowns(...)");
            ItemCooldownManager var3 = var10000;
            ItemCooldownManagerAccessor var4 = (ItemCooldownManagerAccessor) var3;
            int var5 = var4.rain$getTick();
            Map var42 = var4.rain$getEntries();
            Intrinsics.checkNotNullExpressionValue(var42, "rain$getEntries(...)");
            Map var7 = var42;
            int var8 = 0;
            Map var9 = var7;
            Collection var10 = (Collection) (new ArrayList());
            boolean var11 = false;
            Map<?, ?> var12 = var9;
            boolean var13 = false;

            for (Entry var15 : var12.entrySet()) {
                Entry var16 = var15;
                boolean var17 = false;
                Entry var18 = var16;
                boolean var19 = false;
                Identifier var20 = (Identifier) var18.getKey();
                Object var21 = var18.getValue();
                ItemCooldownEntryAccessor var43 =
                        var21 instanceof ItemCooldownEntryAccessor
                                ? (ItemCooldownEntryAccessor) var21
                                : null;
                Pair var44;
                if ((var21 instanceof ItemCooldownEntryAccessor
                                ? (ItemCooldownEntryAccessor) var21
                                : null)
                        == null) {
                    var44 = null;
                } else {
                    ItemCooldownEntryAccessor var22 = var43;
                    var44 = TuplesKt.to(var20, var22);
                }

                if (var44 != null) {
                    Pair var23 = var44;
                    boolean var24 = false;
                    var10.add(var23);
                }
            }

            Map var6 = MapsKt.toMap((Iterable & List) var10);
            int var25 = var1.getScaledWindowWidth() / 2 - 91;
            var8 = var1.getScaledWindowHeight() - 20;

            for (int var27 = 0; var27 < 9; var27++) {
                ItemStack var45 = var2.getInventory().getStack(var27);
                Intrinsics.checkNotNullExpressionValue(var45, "getItem(...)");
                ItemStack var28 = var45;
                if (!var28.isEmpty()) {
                    ItemCooldownEntryAccessor var46 =
                            (ItemCooldownEntryAccessor) var6.get(var3.getGroup(var28));
                    if (var46 != null) {
                        ItemCooldownEntryAccessor var29 = var46;
                        int var30 = var29.rain$getEndTick() - var5;
                        if (var30 > 0) {
                            float var31 = var30 / 20.0F;
                            String var47;
                            if (var31 <= 1.0F) {
                                Locale var34 = Locale.US;
                                String var37 = "%.1f";
                                Object[] var39 = new Object[] {var31};
                                var39 = var39;
                                var47 =
                                        String.format(
                                                var34, var37, Arrays.copyOf(var39, var39.length));
                                Intrinsics.checkNotNullExpressionValue(var47, "format(...)");
                            } else {
                                var47 = String.valueOf((int) var31);
                            }

                            String var32 = var47;
                            TextRenderer var48 = MinecraftAccess.getMc().textRenderer;
                            Intrinsics.checkNotNullExpressionValue(var48, "font");
                            TextRenderer var35 = var48;
                            String var38 = var32;
                            boolean var41 = false;
                            int var33 = var35.getWidth(var38);
                            int var36 = var25 + var27 * 20 + 10 - var33 / 2;
                            var1.drawTextWithShadow(
                                    MinecraftAccess.getMc().textRenderer,
                                    var32,
                                    var36,
                                    var8 + 2,
                                    this.getColor(var31));
                        }
                    }
                }
            }
        }
    }

    private CooldownsModule() {
        super(
                "Cooldowns",
                ModuleCategories.getPLAYER(),
                "Отображение кд предметов в хотбаре",
                "CooldownsModule");
    }

    private final int getColor(float var1) {
        return var1 <= 3.0F ? -43691 : (var1 <= 10.0F ? -22016 : -1);
    }

    static {
        INSTANCE = new CooldownsModule();
    }
}
