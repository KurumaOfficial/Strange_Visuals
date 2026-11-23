package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;

import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

public final class SoundsControllerModule extends ClientModule {
    @NotNull private static final Set<String> expBottleMarkers;
    @NotNull private static final Set<String> tridentReturnMarkers;
    @NotNull private static final BooleanSetting expBottle;
    @NotNull private static final BooleanSetting tridentReturn;
    @NotNull public static final SoundsControllerModule INSTANCE;
    @NotNull private static final SliderSetting expBottleVolume;
    @NotNull private static final SliderSetting tridentReturnVolume;
    @NotNull private static final Set<String> fireworkMarkers;
    @NotNull private static final BooleanSetting firework;
    @NotNull private static final SliderSetting fireworkVolume;

    private static final boolean expBottleVolume$lambda$0() {
        return (Boolean) expBottle.getValue();
    }

    private static final boolean tridentReturnVolume$lambda$0() {
        return (Boolean) tridentReturn.getValue();
    }

    public final boolean shouldMutePlayback(@Nullable Identifier var1, @Nullable Identifier var2) {
        Float var10000 = this.getVolumeMultiplier(var1, var2);
        boolean var5;
        if (var10000 != null) {
            float var3 = ((Number) var10000).floatValue();
            boolean var4 = false;
            var5 = var3 <= 0.0F;
        } else {
            var5 = false;
        }

        return var5;
    }

    private final boolean isExpBottleSound(String var1) {
        Iterable var2 = (Iterable) expBottleMarkers;
        boolean var3 = false;
        boolean var10000;
        if (var2 instanceof Collection && ((Collection) var2).isEmpty()) {
            var10000 = false;
        } else {
            Iterator var4 = var2.iterator();

            while (true) {
                if (!var4.hasNext()) {
                    var10000 = false;
                    break;
                }

                Object var5 = var4.next();
                CharSequence var6 = (CharSequence) var5;
                boolean var7 = false;
                if (KotlinDefaults.contains$default((CharSequence) var1, var6, false, 2, null)) {
                    var10000 = true;
                    break;
                }
            }
        }

        return var10000;
    }

    private final String normalize(String var1) {
        String var2 = var1;
        Locale var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var3 = var2.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var3, "toLowerCase(...)");
        return var3;
    }

    private SoundsControllerModule() {
        super(
                "SoundsController",
                ModuleCategories.getPLAYER(),
                "Регулировка выбранных звуков",
                "SoundsControllerModule");
    }

    private final boolean isFireworkSound(String var1) {
        Iterable var2 = (Iterable) fireworkMarkers;
        boolean var3 = false;
        boolean var10000;
        if (var2 instanceof Collection && ((Collection) var2).isEmpty()) {
            var10000 = false;
        } else {
            Iterator var4 = var2.iterator();

            while (true) {
                if (!var4.hasNext()) {
                    var10000 = false;
                    break;
                }

                Object var5 = var4.next();
                CharSequence var6 = (CharSequence) var5;
                boolean var7 = false;
                if (KotlinDefaults.contains$default((CharSequence) var1, var6, false, 2, null)) {
                    var10000 = true;
                    break;
                }
            }
        }

        return var10000;
    }

    private static final boolean fireworkVolume$lambda$0() {
        return (Boolean) firework.getValue();
    }

    private final Set<String> normalizedKeys(Identifier var1, Identifier var2) {
        Set var3 = SetsKt.createSetBuilder();
        Set var4 = var3;
        boolean var5 = false;
        if (var1 != null) {
            Identifier var6 = var1;
            boolean var7 = false;
            SoundsControllerModule var10001 = INSTANCE;
            String var10002 = var6.toString();
            Intrinsics.checkNotNullExpressionValue(var10002, "toString(...)");
            var4.add(var10001.normalize(var10002));
            var10001 = INSTANCE;
            var10002 = var6.getPath();
            Intrinsics.checkNotNullExpressionValue(var10002, "getPath(...)");
            var4.add(var10001.normalize(var10002));
        }

        if (var2 != null) {
            Identifier var8 = var2;
            boolean var9 = false;
            SoundsControllerModule var11 = INSTANCE;
            String var14 = var8.toString();
            Intrinsics.checkNotNullExpressionValue(var14, "toString(...)");
            var4.add(var11.normalize(var14));
            var11 = INSTANCE;
            var14 = var8.getPath();
            Intrinsics.checkNotNullExpressionValue(var14, "getPath(...)");
            var4.add(var11.normalize(var14));
        }

        return SetsKt.build(var3);
    }

    @Nullable
    public final Float getVolumeMultiplier(@Nullable Identifier var1, @Nullable Identifier var2) {
        if (!this.isEnabled()) {
            return null;
        }

        Set var3 = this.normalizedKeys(var1, var2);
        if (var3.isEmpty()) {
            return null;
        }

        if ((Boolean) expBottle.getValue()) {
            Iterable var4 = (Iterable) var3;
            boolean var5 = false;
            boolean var10000;
            if (var4 instanceof Collection && ((Collection) var4).isEmpty()) {
                var10000 = false;
            } else {
                Iterator var6 = var4.iterator();

                while (true) {
                    if (!var6.hasNext()) {
                        var10000 = false;
                        break;
                    }

                    Object var7 = var6.next();
                    String var8 = (String) var7;
                    boolean var9 = false;
                    if (this.isExpBottleSound(var8)) {
                        var10000 = true;
                        break;
                    }
                }
            }

            if (var10000) {
                return ((Number) expBottleVolume.getValue()).floatValue() / 10.0F;
            }
        }

        if ((Boolean) tridentReturn.getValue()) {
            Iterable var10 = (Iterable) var3;
            boolean var12 = false;
            boolean var22;
            if (var10 instanceof Collection && ((Collection) var10).isEmpty()) {
                var22 = false;
            } else {
                Iterator var14 = var10.iterator();

                while (true) {
                    if (!var14.hasNext()) {
                        var22 = false;
                        break;
                    }

                    Object var16 = var14.next();
                    String var18 = (String) var16;
                    boolean var20 = false;
                    if (this.isTridentReturnSound(var18)) {
                        var22 = true;
                        break;
                    }
                }
            }

            if (var22) {
                return ((Number) tridentReturnVolume.getValue()).floatValue() / 10.0F;
            }
        }

        if ((Boolean) firework.getValue()) {
            Iterable var11 = (Iterable) var3;
            boolean var13 = false;
            boolean var23;
            if (var11 instanceof Collection && ((Collection) var11).isEmpty()) {
                var23 = false;
            } else {
                Iterator var15 = var11.iterator();

                while (true) {
                    if (!var15.hasNext()) {
                        var23 = false;
                        break;
                    }

                    Object var17 = var15.next();
                    String var19 = (String) var17;
                    boolean var21 = false;
                    if (this.isFireworkSound(var19)) {
                        var23 = true;
                        break;
                    }
                }
            }

            if (var23) {
                return ((Number) fireworkVolume.getValue()).floatValue() / 10.0F;
            }
        }

        return null;
    }

    private final boolean isTridentReturnSound(String var1) {
        Iterable var2 = (Iterable) tridentReturnMarkers;
        boolean var3 = false;
        boolean var10000;
        if (var2 instanceof Collection && ((Collection) var2).isEmpty()) {
            var10000 = false;
        } else {
            Iterator var4 = var2.iterator();

            while (true) {
                if (!var4.hasNext()) {
                    var10000 = false;
                    break;
                }

                Object var5 = var4.next();
                CharSequence var6 = (CharSequence) var5;
                boolean var7 = false;
                if (KotlinDefaults.contains$default((CharSequence) var1, var6, false, 2, null)) {
                    var10000 = true;
                    break;
                }
            }
        }

        return var10000;
    }

    static {
        String[] var0 = new String[] {"experience_bottle", "experience_orb", "splash_potion"};
        INSTANCE = new SoundsControllerModule();
        expBottle =
                SoundsControllerModule.INSTANCE.booleanSetting("Пузырёк опыта", false, "expBottle");
        expBottleVolume =
                INSTANCE.slider(
                                "Громкость пузырька опыта",
                                10.0F,
                                0.0F,
                                10.0F,
                                1.0F,
                                "expBottleVolume")
                        .setVisible(SoundsControllerModule::expBottleVolume$lambda$0);
        tridentReturn =
                SoundsControllerModule.INSTANCE.booleanSetting(
                        "Возвращение трезубца", false, "tridentReturn");
        tridentReturnVolume =
                INSTANCE.slider(
                                "Громкость трезубца",
                                10.0F,
                                0.0F,
                                10.0F,
                                1.0F,
                                "tridentReturnVolume")
                        .setVisible(SoundsControllerModule::tridentReturnVolume$lambda$0);
        firework = INSTANCE.booleanSetting("Фейерверк", false, "firework");
        fireworkVolume =
                INSTANCE.slider("Громкость фейерверка", 10.0F, 0.0F, 10.0F, 1.0F, "fireworkVolume")
                        .setVisible(SoundsControllerModule::fireworkVolume$lambda$0);
        expBottleMarkers = SetsKt.setOf(var0);
        var0 =
                new String[] {
                    "item.trident.return", "item/trident/return", "trident.return", "trident/return"
                };
        tridentReturnMarkers = SetsKt.setOf(var0);
        var0 = new String[] {"firework_rocket", "firework_rocket", "firework", "fireworks"};
        fireworkMarkers = SetsKt.setOf(var0);
    }
}
