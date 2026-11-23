package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.module.HudModule;
import kotakbaz.rain.module.modules.render.FullbrightModule;
import kotakbaz.rain.ui.hud.DataLeading;
import kotakbaz.rain.ui.hud.DataLeadingResourceTexture;
import kotakbaz.rain.ui.hud.HudEntryFirst;
import kotakbaz.rain.ui.hud.HudEntrySecond;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public final class PotionEffectsModule extends HudModule {
    @NotNull private static StatusEffectInstance[] effectSnapshot;
    @NotNull private static final LinkedHashMap<HudEntryFirst, HudEntrySecond> map;
    @NotNull private static int[] durationDisplaySnapshot;
    @NotNull public static final PotionEffectsModule INSTANCE;
    private static int effectCount;
    @NotNull private static int[] amplifierSnapshot;

    private final void ensureSnapshotCapacity(int var1) {
        if (var1 > effectSnapshot.length) {
            int var2 = Math.max(var1, effectSnapshot.length * 2);
            Object[] var10000 = Arrays.copyOf(effectSnapshot, var2);
            Intrinsics.checkNotNullExpressionValue(var10000, "copyOf(...)");
            effectSnapshot = (StatusEffectInstance[]) var10000;
            int[] var3 = Arrays.copyOf(amplifierSnapshot, var2);
            Intrinsics.checkNotNullExpressionValue(var3, "copyOf(...)");
            amplifierSnapshot = var3;
            var3 = Arrays.copyOf(durationDisplaySnapshot, var2);
            Intrinsics.checkNotNullExpressionValue(var3, "copyOf(...)");
            durationDisplaySnapshot = var3;
        }
    }

    private PotionEffectsModule() {
        super("Potions", "Отображает активные зелья", 200.0F, 200.0F, "q", "EffectsModule");
    }

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        this.renderContainer(var1);
    }

    private final Identifier effectIconTexture(StatusEffectInstance var1) {
        Identifier var10000 =
                Registries.STATUS_EFFECT.getId(EntityUtils.getEffectType(var1).value());
        if (var10000 == null) {
            var10000 = Identifier.ofVanilla("speed");
            Intrinsics.checkNotNullExpressionValue(var10000, "withDefaultNamespace(...)");
        }

        Identifier var2 = var10000;
        var10000 = Identifier.of(var2.getNamespace(), var2.getPath() + "");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        return var10000;
    }

    @NotNull
    public final String durationText(int var1) {
        if (var1 == -1) {
            return "**:**";
        }

        int var2 = var1 / 20;
        int var3 = var2 / 60;
        int var4 = var3 / 60;
        int var5 = var3 % 60;
        int var6 = var2 % 60;
        String var10000;
        if (var4 > 0) {
            String var7 = "%d:%02d:%02d";
            Object[] var8 = new Object[] {var4, var5, var6};
            var8 = var8;
            var10000 = String.format(var7, Arrays.copyOf(var8, var8.length));
            Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
        } else if (var3 > 0) {
            String var9 = "%d:%02d";
            Object[] var11 = new Object[] {var3, var6};
            var11 = var11;
            var10000 = String.format(var9, Arrays.copyOf(var11, var11.length));
            Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
        } else {
            var10000 = var2 + "";
        }

        return var10000;
    }

    @NotNull
    protected Map<HudEntryFirst, HudEntrySecond> getCurrentData() {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            PotionEffectsModule var11 = this;
            boolean var13 = false;
            if (effectCount != 0) {
                effectCount = 0;
                map.clear();
            }

            return (Map<HudEntryFirst, HudEntrySecond>) map;
        } else {
            ClientPlayerEntity var1 = var10000;
            int var2 = 0;
            boolean var3 = false;

            for (StatusEffectInstance var5 : EntityUtils.getStatusEffects((LivingEntity) var1)) {
                if (!FullbrightModule.INSTANCE.isInjectedNightVisionEffect(var5)) {
                    this.ensureSnapshotCapacity(var2 + 1);
                    int var6 = this.durationDisplayKey(var5.getDuration());
                    if (effectSnapshot[var2] != var5
                            || amplifierSnapshot[var2] != var5.getAmplifier()
                            || durationDisplaySnapshot[var2] != var6) {
                        var3 = true;
                    }

                    effectSnapshot[var2] = var5;
                    amplifierSnapshot[var2] = var5.getAmplifier();
                    durationDisplaySnapshot[var2] = var6;
                    var2++;
                }
            }

            if (var2 != effectCount) {
                var3 = true;
            }

            effectCount = var2;
            if (!var3) {
                return (Map<HudEntryFirst, HudEntrySecond>) map;
            }

            map.clear();
            int var10 = 0;

            for (int var12 = effectCount; var10 < var12; var10++) {
                StatusEffectInstance var15 = effectSnapshot[var10];
                if (effectSnapshot[var10] != null) {
                    StatusEffectInstance var14 = var15;
                    String var7 = var14.getAmplifier() > 0 ? var14.getAmplifier() + 1 + "" : "";
                    String var8 =
                            Text.translatable(EntityUtils.getTranslationKey(var14)).getString()
                                    + var7;
                    String var9 = this.durationText(var14.getDuration());
                    ((Map) map)
                            .put(
                                    new HudEntryFirst(
                                            var8,
                                            (DataLeading)
                                                    (new DataLeadingResourceTexture(
                                                            this.effectIconTexture(var14)))),
                                    new HudEntrySecond(var9, HudStyle.INSTANCE.getVALUE_COLOR()));
                }
            }

            return (Map<HudEntryFirst, HudEntrySecond>) map;
        }
    }

    private final int durationDisplayKey(int var1) {
        return var1 == -1 ? -1 : var1 / 20;
    }

    static {
        INSTANCE = new PotionEffectsModule();
        map = new LinkedHashMap();
        effectSnapshot = new StatusEffectInstance[8];
        amplifierSnapshot = new int[8];
        durationDisplaySnapshot = new int[8];
    }
}
