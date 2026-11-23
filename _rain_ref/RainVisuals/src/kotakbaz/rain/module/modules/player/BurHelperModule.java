package kotakbaz.rain.module.modules.player;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.entity.RainUserBoxRenderer;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class BurHelperModule extends ClientModule {
    @NotNull public static final BurHelperModule INSTANCE;
    private static long lastFrameNanos;
    private static final double BOX_EXPANSION = 0.002;
    private static float alpha;
    @NotNull private static final Regex bulldozerRegex;
    @NotNull private static List<? extends Box> previewBoxes;
    private static final float FADE_SPEED = 9.5F;

    public void onEnable() {
        this.resetAnimation();
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        float var2 = this.frameDeltaSeconds();
        List var3 = this.currentPreview();
        if (var3 != null) {
            previewBoxes = var3;
        }

        float var4 = var3 != null ? 1.0F : 0.0F;
        alpha = this.approach(alpha, var4, 9.5F, var2);
        if (alpha <= 0.003F) {
            if (var3 == null) {
                previewBoxes = CollectionsKt.emptyList();
            }
        } else {
            int var5 = MathKt.roundToInt(RangesKt.coerceIn(alpha, 0.0F, 1.0F) * 255.0F);
            RainUserBoxRenderer.render$default(
                    RainUserBoxRenderer.INSTANCE,
                    var1,
                    (Iterable) previewBoxes,
                    null,
                    new Color(255, 255, 255, var5),
                    1.5F,
                    false,
                    0.0F,
                    100,
                    null);
        }
    }

    private final List<Box> currentPreview() {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            return null;
        }

        ClientPlayerEntity var1 = var10000;
        ClientWorld var19 = MinecraftAccess.getMc().world;
        if (var19 == null) {
            return null;
        }

        ClientWorld var2 = var19;
        ItemStack var10001 = var1.getMainHandStack();
        Intrinsics.checkNotNullExpressionValue(var10001, "getMainHandItem(...)");
        int var3 = this.bulldozerLevel(var10001);
        if (var3 <= 0) {
            return null;
        }

        HitResult var6 = MinecraftAccess.getMc().crosshairTarget;
        BlockHitResult var20 = var6 instanceof BlockHitResult ? (BlockHitResult) var6 : null;
        if ((var6 instanceof BlockHitResult ? (BlockHitResult) var6 : null) == null) {
            return null;
        }

        BlockHitResult var4 = var20;
        if (var4.getType() == Type.BLOCK && !var4.isAgainstWorldBorder()) {
            BlockPos var21 = var4.getBlockPos();
            Intrinsics.checkNotNullExpressionValue(var21, "getBlockPos(...)");
            BlockPos var5 = var21;
            Direction var22 = var4.getSide();
            Intrinsics.checkNotNullExpressionValue(var22, "getDirection(...)");
            Direction var15 = var22;
            ArrayList var7 = new ArrayList(9 * var3);

            for (int var8 = 0; var8 < var3; var8++) {
                int var9 = var8;
                boolean var10 = false;
                BlockPos var23 = var5.offset(var15.getOpposite(), var9);
                Intrinsics.checkNotNullExpressionValue(var23, "relative(...)");
                BlockPos var11 = var23;

                for (int var12 = -1; var12 < 2; var12++) {
                    for (int var13 = -1; var13 < 2; var13++) {
                        BurHelperModule var24 = INSTANCE;
                        Axis var10002 = var15.getAxis();
                        Intrinsics.checkNotNullExpressionValue(var10002, "getAxis(...)");
                        BlockPos var14 = var24.offsetInFacePlane(var11, var10002, var12, var13);
                        if (var2.isInBuildLimit(var14)) {
                            ((Collection) var7).add(new Box(var14).expand(0.002));
                        }
                    }
                }
            }

            ArrayList var16 = var7;
            ArrayList var17 = var16;
            boolean var18 = false;
            return (List<Box>) (!((Collection) var17).isEmpty() ? var16 : null);
        } else {
            return null;
        }
    }

    private BurHelperModule() {
        super(
                "BurHelper",
                ModuleCategories.getPLAYER(),
                "Показывает зону копания бульдозером",
                "BurHelperModule");
    }

    private final int bulldozerLevel(ItemStack var1) {
        if (!var1.isEmpty() && var1.isIn(ItemTags.PICKAXES)) {
            Set var10000 = var1.getEnchantments().getEnchantmentEntries();
            Intrinsics.checkNotNullExpressionValue(var10000, "entrySet(...)");
            Iterable var2 = (Iterable) var10000;
            boolean var3 = false;

            for (Object var5 : var2) {
                Entry var6 = (Entry) var5;
                boolean var7 = false;
                StringBuilder var8 = new StringBuilder();
                StringBuilder var9 = var8;
                int var10 = 0;
                var9.append(
                        Enchantment.getName((RegistryEntry) var6.getKey(), var6.getIntValue())
                                .getString());
                var9.append(' ');
                var9.append(((RegistryEntry) var6.getKey()).getIdAsString());
                String var11 = var8.toString();
                Integer var29 = INSTANCE.parseBulldozerLevel(var11, var6.getIntValue());
                if (var29 != null) {
                    var10 = ((Number) var29).intValue();
                    boolean var12 = false;
                    return var10;
                }
            }

            String var10001 = var1.getName().getString();
            Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
            Integer var13 = parseBulldozerLevel$default(this, var10001, 0, 2, null);
            if (var13 != null) {
                int var17 = ((Number) var13).intValue();
                boolean var20 = false;
                return var17;
            }

            LoreComponent var30 = (LoreComponent) var1.get(DataComponentTypes.LORE);
            if (var30 != null) {
                List var31 = var30.lines();
                if (var31 != null) {
                    Iterable var16 = (Iterable) var31;
                    boolean var18 = false;

                    for (Object var23 : var16) {
                        Text var24 = (Text) var23;
                        boolean var25 = false;
                        BurHelperModule var32 = INSTANCE;
                        var10001 = var24.getString();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
                        Integer var33 = parseBulldozerLevel$default(var32, var10001, 0, 2, null);
                        if (var33 != null) {
                            int var27 = ((Number) var33).intValue();
                            boolean var28 = false;
                            return var27;
                        }
                    }
                }
            }

            label44:
            {
                NbtComponent var14 = (NbtComponent) var1.get(DataComponentTypes.CUSTOM_DATA);
                if (var14 != null) {
                    NbtCompound var35 = var14.copyNbt();
                    if (var35 != null) {
                        var10001 = var35.toString();
                        break label44;
                    }
                }

                var10001 = null;
            }

            if (var10001 == null) {
                var10001 = "";
            }

            Integer var15 = parseBulldozerLevel$default(this, var10001, 0, 2, null);
            if (var15 != null) {
                int var19 = ((Number) var15).intValue();
                boolean var22 = false;
                return var19;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final float approach(float var1, float var2, float var3, float var4) {
        float var5 = (float) (1.0 - Math.exp(-var3 * var4));
        return var1 + (var2 - var1) * RangesKt.coerceIn(var5, 0.0F, 1.0F);
    }

    private final void resetAnimation() {
        previewBoxes = CollectionsKt.emptyList();
        alpha = 0.0F;
        lastFrameNanos = 0L;
    }

    private final BlockPos offsetInFacePlane(BlockPos var1, Axis var2, int var3, int var4) {
        BlockPos var10000;
        switch (var2) {
            case X:
                var10000 = var1.add(0, var3, var4);
                Intrinsics.checkNotNullExpressionValue(var10000, "offset(...)");
                break;
            case Y:
                var10000 = var1.add(var3, 0, var4);
                Intrinsics.checkNotNullExpressionValue(var10000, "offset(...)");
                break;
            case Z:
                var10000 = var1.add(var3, var4, 0);
                Intrinsics.checkNotNullExpressionValue(var10000, "offset(...)");
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }

        return var10000;
    }

    private final float frameDeltaSeconds() {
        long var1 = System.nanoTime();
        if (lastFrameNanos == 0L) {
            lastFrameNanos = var1;
            return 0.016666668F;
        } else {
            float var3 =
                    (float)
                            RangesKt.coerceAtMost(
                                    RangesKt.coerceAtLeast(var1 - lastFrameNanos, 0L) / 1.0E9, 0.1);
            lastFrameNanos = var1;
            return var3;
        }
    }

    public void onDisable() {
        this.resetAnimation();
    }

    private final Integer parseBulldozerLevel(String var1, int var2) {
        int var8;

        MatchResult var10000 =
                KotlinDefaults.find$default(bulldozerRegex, (CharSequence) var1, 0, 2, null);
        if (var10000 == null) {
            return null;
        }

        MatchResult var3 = var10000;
        String var6 = (String) CollectionsKt.getOrNull(var3.getGroupValues(), 1);
        String var7;
        if (var6 != null) {
            var7 = var6.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var7, "toLowerCase(...)");
        } else {
            var7 = null;
        }

        label36:
        {
            label35:
            {
                label34:
                {
                    String var5 = var7;
                    if (var5 != null) {
                        switch (var5.hashCode()) {
                            case 49:
                                if (var5.equals("1")) {
                                    break label34;
                                }
                                break;
                            case 50:
                                if (var5.equals("2")) {
                                    break label35;
                                }
                                break;
                            case 105:
                                if (var5.equals("i")) {
                                    break label34;
                                }
                                break;
                            case 3360:
                                if (var5.equals("ii")) {
                                    break label35;
                                }
                        }
                    }

                    var8 = var2;
                    break label36;
                }

                var8 = 1;
                break label36;
            }

            var8 = 2;
        }

        int var4 = var8;
        return RangesKt.coerceIn(var4, 1, 2);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ Integer parseBulldozerLevel$default(
            BurHelperModule burHelperModule, String string, int n, int n2, Object object) {
        if ((n2 & 2) != 0) {
            n = 1;
        }
        return burHelperModule.parseBulldozerLevel(string, n);
    }

    static {
        INSTANCE = new BurHelperModule();
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
        bulldozerRegex =
                new Regex(
                        "(?:бульдозер|bulldozer)[^\\p{L}\\p{N}]{0,6}(ii|2|i|1)?",
                        SetsKt.setOf(RegexOption.IGNORE_CASE));
        previewBoxes = CollectionsKt.emptyList();
    }
}
