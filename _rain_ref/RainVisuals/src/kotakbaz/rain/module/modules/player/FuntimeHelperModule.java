package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.RenderEventData;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.event.impl.UseItemEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.entity.BoxRenderer;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class FuntimeHelperModule extends ClientModule {
    private static final float CIRCLE_LINE_WIDTH_MULTIPLIER = 1.15F;
    private static long trapTimerStartedAt;
    @NotNull private static final FuntimeHelperModuleHeldNameCache mainHandNameCache;
    @NotNull private static final BooleanSetting trapka;
    @NotNull private static final BooleanSetting dragonTrap;
    @NotNull private static final BooleanSetting greenInTarget;
    private static final float PLAST_PITCH_THRESHOLD = 45.0F;
    private static final float PREVIEW_OUTLINE_WIDTH = 1.0F;
    @NotNull private static final BooleanSetting timeTrap;
    @NotNull private static final String[] sugarDustKeywords;
    private static final int SMALL_CIRCLE_SEGMENTS = 64;
    @NotNull private static final BooleanSetting fireTornadoCircle;
    @NotNull private static final String[] fireTornadoKeywords;
    @NotNull private static final BooleanSetting enderEyeCircle;
    private static final long TRAP_TIMER_DURATION_MS = 15000L;
    @NotNull private static final FuntimeHelperModuleHeldNameCache offHandNameCache;
    @NotNull public static final FuntimeHelperModule INSTANCE;
    private static final int LARGE_CIRCLE_SEGMENTS = 128;
    @NotNull private static final BooleanSetting plast;
    @NotNull private static final BooleanSetting godsAura;
    @NotNull private static final String[] enderEyeKeywords;
    @NotNull private static final String[] godsAuraKeywords;
    @NotNull private static final BooleanSetting sugarDustCircle;

    private final String normalizedName(ItemStack var1, FuntimeHelperModuleHeldNameCache var2) {
        if (var1.isEmpty()) {
            return "";
        }

        int var3 = var1.getComponentChanges().hashCode();
        if (var2.getStack() != var1 || var2.getComponentsHash() != var3) {
            var2.setStack(var1);
            var2.setComponentsHash(var3);
            String var10001 = EntityUtils.getName(var1).getString();
            Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
            String var4 = var10001;
            Locale var5 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            var10001 = var4.toLowerCase(var5);
            Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
            var2.setName(var10001);
        }

        return var2.getName();
    }

    private FuntimeHelperModule() {
        super(
                "FuntimeHelper",
                ModuleCategories.getPLAYER(),
                "Полезные утилиты для сервера FunTime",
                "FuntimeHelperModule");
    }

    private final void renderTrapkaCube(
            Render3DEvent var1,
            VertexConsumer var2,
            VertexConsumer var3,
            double var4,
            double var6,
            double var8) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var10 = var10000;
            BlockPos var40 = BlockPos.ofFloored(var10.getX(), var10.getY(), var10.getZ());
            Intrinsics.checkNotNullExpressionValue(var40, "containing(...)");
            BlockPos var11 = var40;
            double var12 = dragonTrap.getValue() ? 2.0 : 0.0;
            double var14 = dragonTrap.getValue() ? 1.0 : 0.0;
            double var16 = var11.getX() - 2.0 - var14;
            double var18 = var11.getY() - 2.0 + 2.01;
            double var20 = var11.getZ() - 2.0 - var14;
            double var22 = var16 + 5.01 + var12;
            double var24 = var18 + 4.01 + var12;
            double var26 = var20 + 5.0 + var12;
            boolean var28 = (Boolean) greenInTarget.getValue() && this.hasPlayerInRadius(3.1);
            Color var29 = var28 ? new Color(0, 255, 0, 255) : new Color(255, 255, 255, 255);
            Color var30 = new Color(var29.getRed(), var29.getGreen(), var29.getBlue(), 38);
            Box var32 = new Box(var16, var18, var20, var22, var24, var26);
            double var33 = -var4;
            double var35 = -var6;
            double var37 = -var8;
            boolean var39 = false;
            Box var41 = var32.offset(var33, var35, var37);
            Intrinsics.checkNotNullExpressionValue(var41, "move(...)");
            Box var31 = var41;
            BoxRenderer.draw$default(
                    BoxRenderer.INSTANCE,
                    (RenderEventData) var1,
                    var2,
                    null,
                    var31,
                    var30,
                    true,
                    false,
                    false,
                    0.0F,
                    0.0F,
                    0.0F,
                    1028,
                    null);
            BoxRenderer.draw$default(
                    BoxRenderer.INSTANCE,
                    (RenderEventData) var1,
                    var2,
                    var3,
                    var31,
                    var29,
                    false,
                    true,
                    false,
                    1.0F,
                    0.0F,
                    0.0F,
                    1024,
                    null);
        }
    }

    private final Pair<Integer, Integer> directionFromYaw(float var1) {
        float var2 = (var1 % 360.0F + 360.0F) % 360.0F;
        return var2 >= 337.5F || var2 < 22.5F
                ? TuplesKt.to(0, 1)
                : (var2 < 67.5F
                        ? TuplesKt.to(-1, 1)
                        : (var2 < 112.5F
                                ? TuplesKt.to(-1, 0)
                                : (var2 < 157.5F
                                        ? TuplesKt.to(-1, -1)
                                        : (var2 < 202.5F
                                                ? TuplesKt.to(0, -1)
                                                : (var2 < 247.5F
                                                        ? TuplesKt.to(1, -1)
                                                        : (var2 < 292.5F
                                                                ? TuplesKt.to(1, 0)
                                                                : TuplesKt.to(1, 1)))))));
    }

    private static final boolean dragonTrap$lambda$0() {
        return (Boolean) trapka.getValue();
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        boolean var53;
        boolean var54;

        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
            if (var10000 != null) {
                ItemStack var3;
                ItemStack var4;
                label380:
                {
                    ClientPlayerEntity var2 = var10000;
                    ItemStack var51 = var2.getMainHandStack();
                    Intrinsics.checkNotNullExpressionValue(var51, "getMainHandItem(...)");
                    var3 = var51;
                    ItemStack var52 = var2.getOffHandStack();
                    Intrinsics.checkNotNullExpressionValue(var52, "getOffhandItem(...)");
                    var4 = var52;
                    if ((Boolean) trapka.getValue()) {
                        Item var10003 = Items.NETHERITE_SCRAP;
                        Intrinsics.checkNotNullExpressionValue(
                                Items.NETHERITE_SCRAP, "NETHERITE_SCRAP");
                        if (this.isHeld(var3, var4, var10003)) {
                            var53 = true;
                            break label380;
                        }
                    }

                    var53 = false;
                }

                boolean var5;
                label375:
                {
                    var5 = var53;
                    if ((Boolean) plast.getValue()) {
                        Item var60 = Items.DRIED_KELP;
                        Intrinsics.checkNotNullExpressionValue(Items.DRIED_KELP, "DRIED_KELP");
                        if (this.isHeld(var3, var4, var60)) {
                            var54 = true;
                            break label375;
                        }
                    }

                    var54 = false;
                }

                boolean var6 = var54;
                Item var61 = Items.ENDER_EYE;
                Intrinsics.checkNotNullExpressionValue(Items.ENDER_EYE, "ENDER_EYE");
                boolean var7 = this.isHeld(var3, var4, var61);
                var61 = Items.SUGAR;
                Intrinsics.checkNotNullExpressionValue(Items.SUGAR, "SUGAR");
                boolean var8 = this.isHeld(var3, var4, var61);
                var61 = Items.FIRE_CHARGE;
                Intrinsics.checkNotNullExpressionValue(Items.FIRE_CHARGE, "FIRE_CHARGE");
                boolean var9 = this.isHeld(var3, var4, var61);
                var61 = Items.PHANTOM_MEMBRANE;
                Intrinsics.checkNotNullExpressionValue(Items.PHANTOM_MEMBRANE, "PHANTOM_MEMBRANE");
                boolean var10 = this.isHeld(var3, var4, var61);
                boolean var11 =
                        (Boolean) enderEyeCircle.getValue() && !var7
                                || (Boolean) sugarDustCircle.getValue() && !var8
                                || (Boolean) fireTornadoCircle.getValue() && !var9
                                || (Boolean) godsAura.getValue() && !var10;
                String var12 = var11 ? this.normalizedName(var3, mainHandNameCache) : "";
                String var13 = var11 ? this.normalizedName(var4, offHandNameCache) : "";
                boolean var14 =
                        (Boolean) enderEyeCircle.getValue()
                                && (var7 || this.containsKeyword(var12, var13, enderEyeKeywords));
                boolean var15 =
                        (Boolean) sugarDustCircle.getValue()
                                && (var8 || this.containsKeyword(var12, var13, sugarDustKeywords));
                boolean var16 =
                        (Boolean) fireTornadoCircle.getValue()
                                && (var9
                                        || this.containsKeyword(var12, var13, fireTornadoKeywords));
                boolean var17 =
                        (Boolean) godsAura.getValue()
                                && (var10 || this.containsKeyword(var12, var13, godsAuraKeywords));
                if (var5 || var6 || var14 || var15 || var16 || var17) {
                    GameRenderer var55 = MinecraftAccess.getMc().gameRenderer;
                    Intrinsics.checkNotNullExpressionValue(var55, "gameRenderer");
                    Vec3d var18 = EntityUtils.getPos(EntityUtils.getCamera(var55));
                    var var19 = (BufferAllocator & AutoCloseable) (new BufferAllocator(262144));
                    Throwable var20 = null;

                    try {
                        BufferAllocator var21 = (BufferAllocator) var19;
                        boolean var22 = false;
                        Immediate var56 = VertexConsumerProvider.immediate(var21);
                        Intrinsics.checkNotNullExpressionValue(var56, "immediate(...)");
                        Immediate var23 = var56;
                        VertexConsumer var57 =
                                var23.getBuffer(RainRenderLayers.getHitBoxQuad(true));
                        Intrinsics.checkNotNullExpressionValue(var57, "getBuffer(...)");
                        VertexConsumer var24 = var57;
                        if (!var5 && !var6) {
                            INSTANCE.renderCircles(var1, var23, var14, var15, var16, var17);
                            Immediate var46 = var23;
                            boolean var47 = false;
                            var46.draw();
                        } else {
                            var var25 =
                                    (BufferAllocator & AutoCloseable) (new BufferAllocator(262144));
                            Throwable var26 = null;

                            try {
                                BufferAllocator var27 = (BufferAllocator) var25;
                                boolean var28 = false;
                                Immediate var58 = VertexConsumerProvider.immediate(var27);
                                Intrinsics.checkNotNullExpressionValue(var58, "immediate(...)");
                                Immediate var29 = var58;
                                VertexConsumer var59 =
                                        var29.getBuffer(RainRenderLayers.getHitBoxLine(1.0));
                                Intrinsics.checkNotNullExpressionValue(var59, "getBuffer(...)");
                                VertexConsumer var30 = var59;
                                if (var5) {
                                    INSTANCE.renderTrapkaCube(
                                            var1, var24, var30, var18.x, var18.y, var18.z);
                                }

                                if (var6) {
                                    INSTANCE.renderPlastPreview(
                                            var1, var24, var30, var18.x, var18.y, var18.z);
                                }

                                INSTANCE.renderCircles(var1, var23, var14, var15, var16, var17);
                                Immediate var31 = var23;
                                boolean var32 = false;
                                var31.draw();
                                var31 = var29;
                                var32 = false;
                                var31.draw();
                                Unit var48 = Unit.INSTANCE;
                            } catch (Throwable var41) {
                                var26 = var41;
                                throw var41;
                            } finally {
                                AutoCloseableKt.closeFinally(var25, var26);
                            }
                        }

                        Unit var45 = Unit.INSTANCE;
                    } catch (Throwable var43) {
                        var20 = var43;
                        throw var43;
                    } finally {
                        AutoCloseableKt.closeFinally(var19, var20);
                    }
                }
            }
        }
    }

    private final boolean isHeld(ItemStack var1, ItemStack var2, Item var3) {
        return var1.isOf(var3) || var2.isOf(var3);
    }

    private final Box createCardinalPlastBox(BlockPos var1, int var2, int var3) {
        double var4 = var1.getX();
        double var6 = var1.getY();
        double var8 = var1.getZ();
        return var3 == 1
                ? new Box(var4 - 2.0, var6 - 1.0, var8 + 2.0, var4 + 3.0, var6 + 4.0, var8 + 4.0)
                : (var3 == -1
                        ? new Box(
                                var4 - 2.0,
                                var6 - 1.0,
                                var8 - 3.0,
                                var4 + 3.0,
                                var6 + 4.0,
                                var8 - 1.0)
                        : (var2 == 1
                                ? new Box(
                                        var4 + 2.0,
                                        var6 - 1.0,
                                        var8 - 2.0,
                                        var4 + 4.0,
                                        var6 + 4.0,
                                        var8 + 3.0)
                                : new Box(
                                        var4 - 3.0,
                                        var6 - 1.0,
                                        var8 - 2.0,
                                        var4 - 1.0,
                                        var6 + 4.0,
                                        var8 + 3.0)));
    }

    public final void renderTrapTimer(@NotNull DrawContext var1) {
        Intrinsics.checkNotNullParameter(var1, "context");
        if (this.isEnabled() && (Boolean) trapka.getValue() && (Boolean) timeTrap.getValue()) {
            Double var10000 = this.remainingTrapSeconds();
            if (var10000 != null) {
                double var2 = var10000;
                Locale var6 = Locale.US;
                String var7 = "%.1f";
                Object[] var8 = new Object[] {var2};
                var8 = var8;
                String var15 = String.format(var6, var7, Arrays.copyOf(var8, var8.length));
                Intrinsics.checkNotNullExpressionValue(var15, "format(...)");
                String var4 = var15 + "";
                int var16 = var1.getScaledWindowWidth();
                TextRenderer var10001 = MinecraftAccess.getMc().textRenderer;
                Intrinsics.checkNotNullExpressionValue(var10001, "font");
                TextRenderer var9 = var10001;
                var7 = var4;
                boolean var14 = false;
                int var5 = (var16 - var9.getWidth(var7)) / 2;
                int var10 =
                        var1.getScaledWindowHeight()
                                - MathKt.roundToInt(HudStyle.INSTANCE.scaled(68.0F));
                int var12 = var2 <= 3.0 ? -43691 : -1250064;
                var1.drawTextWithShadow(
                        MinecraftAccess.getMc().textRenderer, var4, var5, var10, var12);
            }
        }
    }

    private final void renderCircles(
            Render3DEvent var1,
            Immediate var2,
            boolean var3,
            boolean var4,
            boolean var5,
            boolean var6) {
        if (var3) {
            this.renderCircle(var1, var2, 10.0, 128, 2.0F);
        }

        if (var4) {
            this.renderCircle(var1, var2, 10.0, 128, 2.0F);
        }

        if (var5) {
            this.renderCircle(var1, var2, 10.0, 128, 2.0F);
        }

        if (var6) {
            this.renderCircle(var1, var2, 2.0, 64, 3.0F);
        }
    }

    private final boolean containsKeyword(String var1, String var2, String[] var3) {
        int var4 = 0;

        for (int var5 = var3.length; var4 < var5; var4++) {
            String var6 = var3[var4];
            if (KotlinDefaults.contains$default(
                            (CharSequence) var1, (CharSequence) var6, false, 2, null)
                    || KotlinDefaults.contains$default(
                            (CharSequence) var2, (CharSequence) var6, false, 2, null)) {
                return true;
            }
        }

        return false;
    }

    private final void renderPlastPreview(
            Render3DEvent var1,
            VertexConsumer var2,
            VertexConsumer var3,
            double var4,
            double var6,
            double var8) {
        List<Box> var10 = this.collectPlastPreviewBoxes();
        if (!var10.isEmpty()) {
            boolean var11 = (Boolean) greenInTarget.getValue() && this.hasPlayerInBoxes(var10);
            Color var12 = var11 ? new Color(0, 255, 0, 255) : new Color(255, 255, 255, 255);
            Color var13 = new Color(var12.getRed(), var12.getGreen(), var12.getBlue(), 38);

            for (Box var15 : var10) {
                Box var17 = var15;
                double var18 = -var4;
                double var20 = -var6;
                double var22 = -var8;
                boolean var24 = false;
                Box var10000 = var17.offset(var18, var20, var22);
                Intrinsics.checkNotNullExpressionValue(var10000, "move(...)");
                Box var16 = var10000;
                BoxRenderer.draw$default(
                        BoxRenderer.INSTANCE,
                        (RenderEventData) var1,
                        var2,
                        null,
                        var16,
                        var13,
                        true,
                        false,
                        false,
                        0.0F,
                        0.0F,
                        0.0F,
                        1028,
                        null);
                BoxRenderer.draw$default(
                        BoxRenderer.INSTANCE,
                        (RenderEventData) var1,
                        var2,
                        var3,
                        var16,
                        var12,
                        false,
                        true,
                        false,
                        1.0F,
                        0.0F,
                        0.0F,
                        1024,
                        null);
            }
        }
    }

    private final List<Box> createDiagonalPlastBoxes(BlockPos var1, int var2, int var3) {
        int var4 = var1.getX() + var2 * 2;
        int var5 = var1.getZ() + var3 * 2;
        int var6 = -var3;
        int var7 = var2;
        int var8 = var1.getY() + 1;
        Iterable var9 = (Iterable) (new IntRange(-2, 2));
        boolean var10 = false;
        Iterable var11 = var9;
        Collection var12 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
        boolean var13 = false;
        Iterator var14 = var11.iterator();

        while (var14.hasNext()) {
            int var15 = ((IntIterator) var14).nextInt();
            int var16 = var15;
            Collection var20 = var12;
            boolean var17 = false;
            int var18 = var4 + var16 * var6;
            int var19 = var5 + var16 * var7;
            var20.add(new Box(var18, var8 - 2, var19, var18 + 1, var8 + 3, var19 + 1));
        }

        return (List<Box>) var12;
    }

    private final Double remainingTrapSeconds() {
        if (trapTimerStartedAt <= 0L) {
            return null;
        } else {
            long var1 = System.currentTimeMillis() - trapTimerStartedAt;
            long var3 = 15000L - var1;
            if (var3 <= 0L) {
                trapTimerStartedAt = 0L;
                return null;
            } else {
                return var3 / 1000.0;
            }
        }
    }

    private static final boolean timeTrap$lambda$0() {
        return (Boolean) trapka.getValue();
    }

    private final boolean hasPlayerInRadius(double var1) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            return false;
        }

        ClientPlayerEntity var3 = var10000;
        ClientWorld var12 = MinecraftAccess.getMc().world;
        if (var12 == null) {
            return false;
        }

        ClientWorld var4 = var12;
        float var5 = (float) var1;
        List var13 = var4.getPlayers();
        Intrinsics.checkNotNullExpressionValue(var13, "players(...)");
        Iterable var6 = (Iterable) var13;
        boolean var7 = false;
        boolean var14;
        if (var6 instanceof Collection && ((Collection) var6).isEmpty()) {
            var14 = false;
        } else {
            Iterator var8 = var6.iterator();

            while (true) {
                if (!var8.hasNext()) {
                    var14 = false;
                    break;
                }

                Object var9 = var8.next();
                AbstractClientPlayerEntity var10 = (AbstractClientPlayerEntity) var9;
                boolean var11 = false;
                if (!Intrinsics.areEqual(var10, var3) && var10.distanceTo((Entity) var3) <= var5) {
                    var14 = true;
                    break;
                }
            }
        }

        return var14;
    }

    private final List<Box> collectPlastPreviewBoxes() {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            return CollectionsKt.emptyList();
        } else {
            ClientPlayerEntity var1 = var10000;
            BlockPos var8 = BlockPos.ofFloored(var1.getX(), var1.getY(), var1.getZ());
            Intrinsics.checkNotNullExpressionValue(var8, "containing(...)");
            BlockPos var2 = var8;
            float var3 = EntityUtils.getPitch((Entity) var1);
            if (Math.abs(var3) > 45.0F) {
                double var7 = var3 > 0.0F ? -3.0 : 2.0;
                return CollectionsKt.listOf(
                        new Box(
                                var2.getX() - 2.0,
                                var2.getY() + var7,
                                var2.getZ() - 2.0,
                                var2.getX() + 3.0,
                                var2.getY() + var7 + 2.0,
                                var2.getZ() + 3.0));
            } else {
                Pair var4 = this.directionFromYaw(EntityUtils.getYaw((Entity) var1));
                int var5 = ((Number) var4.component1()).intValue();
                int var6 = ((Number) var4.component2()).intValue();
                return var5 != 0 && var6 != 0
                        ? this.createDiagonalPlastBoxes(var2, var5, var6)
                        : CollectionsKt.listOf(this.createCardinalPlastBox(var2, var5, var6));
            }
        }
    }

    private final boolean hasPlayerInBoxes(List<? extends Box> var1) {
        boolean var19;

        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            return false;
        }

        ClientPlayerEntity var2 = var10000;
        ClientWorld var16 = MinecraftAccess.getMc().world;
        if (var16 == null) {
            return false;
        }

        ClientWorld var3 = var16;
        List var17 = var3.getPlayers();
        Intrinsics.checkNotNullExpressionValue(var17, "players(...)");
        Iterable var4 = (Iterable) var17;
        boolean var5 = false;
        boolean var20;
        if (var4 instanceof Collection && ((Collection) var4).isEmpty()) {
            var20 = false;
        } else {
            Iterator var6 = var4.iterator();

            while (true) {
                if (!var6.hasNext()) {
                    var20 = false;
                    break;
                }

                label46:
                {
                    Object var7 = var6.next();
                    AbstractClientPlayerEntity var8 = (AbstractClientPlayerEntity) var7;
                    boolean var9 = false;
                    if (!Intrinsics.areEqual(var8, var2)) {
                        Iterable var10 = (Iterable) var1;
                        boolean var11 = false;
                        boolean var18;
                        if (var10 instanceof Collection && ((Collection) var10).isEmpty()) {
                            var18 = false;
                        } else {
                            Iterator var12 = var10.iterator();

                            while (true) {
                                if (!var12.hasNext()) {
                                    var18 = false;
                                    break;
                                }

                                Object var13 = var12.next();
                                Box var14 = (Box) var13;
                                boolean var15 = false;
                                if (var14.intersects(var8.getBoundingBox())) {
                                    var18 = true;
                                    break;
                                }
                            }
                        }

                        if (var18) {
                            var19 = true;
                            break label46;
                        }
                    }

                    var19 = false;
                }

                if (var19) {
                    var20 = true;
                    break;
                }
            }
        }

        return var20;
    }

    @Subscribe
    public final void onItemUse(@NotNull UseItemEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled() && (Boolean) trapka.getValue() && (Boolean) timeTrap.getValue()) {
            ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
            if (var10000 != null) {
                ClientPlayerEntity var2 = var10000;
                if (var1.getPlayer() == var2) {
                    if (!Intrinsics.areEqual(var1.getActionResult(), ActionResult.FAIL)) {
                        LivingEntity var4 = (LivingEntity) var1.getPlayer();
                        Hand var5 = var1.getHand();
                        boolean var6 = false;
                        ItemStack var7 = var4.getStackInHand(var5);
                        Intrinsics.checkNotNullExpressionValue(var7, "getItemInHand(...)");
                        ItemStack var3 = var7;
                        if (var3.isOf(Items.NETHERITE_SCRAP)) {
                            trapTimerStartedAt = System.currentTimeMillis();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        trapTimerStartedAt = 0L;
    }

    private final void renderCircle(
            Render3DEvent var1, Immediate var2, double var3, int var5, float var6) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var7 = var10000;
            GameRenderer var40 = MinecraftAccess.getMc().gameRenderer;
            Intrinsics.checkNotNullExpressionValue(var40, "gameRenderer");
            Vec3d var8 = EntityUtils.getPos(EntityUtils.getCamera(var40));
            Vec3d var41 = var7.getLerpedPos(var1.getPartialTicks());
            Intrinsics.checkNotNullExpressionValue(var41, "getPosition(...)");
            Vec3d var9 = var41;
            double var10 = var9.x - var8.x;
            double var12 = var9.y - var8.y + 1.2;
            double var14 = var9.z - var8.z;
            double var16 = Math.sqrt(var10 * var10 + var12 * var12 + var14 * var14);
            float var18 = var6 * 1.15F;
            float var19 =
                    RangesKt.coerceIn((float) (var18 / Math.max(1.0, var16 / 20.0)), 1.0F, var18);
            RenderLayer var20 = RainRenderLayers.getDebugLineStrip(var19);
            VertexConsumer var42 = var2.getBuffer(var20);
            Intrinsics.checkNotNullExpressionValue(var42, "getBuffer(...)");
            VertexConsumer var21 = var42;
            boolean var22 = this.hasPlayerInRadius(var3);
            Color var23 = var22 ? new Color(0, 255, 0, 230) : new Color(255, 255, 255, 255);
            Entry var43 = var1.getMatrices().peek();
            Intrinsics.checkNotNullExpressionValue(var43, "last(...)");
            Entry var24 = var43;
            int var25 = 0;
            if (var25 <= var5) {
                while (true) {
                    double var26 = (Math.PI * 2) * var25 / var5;
                    double var28 = var10 + Math.cos(var26) * var3;
                    double var30 = var14 + Math.sin(var26) * var3;
                    VertexConsumer var44 =
                            var21.vertex(var24, (float) var28, (float) var12, (float) var30)
                                    .color(
                                            var23.getRed(),
                                            var23.getGreen(),
                                            var23.getBlue(),
                                            var23.getAlpha());
                    Intrinsics.checkNotNullExpressionValue(var44, "setColor(...)");
                    VertexConsumer var32 = var44;
                    Entry var33 = var24;
                    float var34 = 0.0F;
                    float var35 = 1.0F;
                    float var36 = 0.0F;
                    boolean var37 = false;
                    VertexConsumer var45 = var32.normal(var33, var34, var35, var36);
                    Intrinsics.checkNotNullExpressionValue(var45, "setNormal(...)");
                    var45.lineWidth(var19);
                    if (var25 == var5) {
                        break;
                    }

                    var25++;
                }
            }

            Immediate var38 = var2;
            Intrinsics.checkNotNull(var20);
            RenderLayer var39 = var20;
            boolean var27 = false;
            var38.draw(var39);
        }
    }

    private static final boolean greenInTarget$lambda$0() {
        return (Boolean) trapka.getValue() || (Boolean) plast.getValue();
    }

    static {
        String[] var0 =
                new String[] {
                    "дезор", "око дезориентации", "disorientation eye", "eye of disorientation"
                };
        INSTANCE = new FuntimeHelperModule();
        enderEyeKeywords = var0;
        var0 = new String[] {"явная", "пыль", "сахар", "sugar"};
        sugarDustKeywords = var0;
        var0 = new String[] {"огн", "смерч", "fire", "tornado"};
        fireTornadoKeywords = var0;
        var0 = new String[] {"бож", "аур", "god", "aura"};
        godsAuraKeywords = var0;
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
        mainHandNameCache = new FuntimeHelperModuleHeldNameCache();
        offHandNameCache = new FuntimeHelperModuleHeldNameCache();
        trapka = FuntimeHelperModule.INSTANCE.booleanSetting("Трапка", true, "trapka");
        timeTrap =
                FuntimeHelperModule.INSTANCE
                        .booleanSetting("Таймер трапки", true, "timeTrap")
                        .setVisible(FuntimeHelperModule::timeTrap$lambda$0);
        dragonTrap =
                FuntimeHelperModule.INSTANCE
                        .booleanSetting("Драконья трапка", true, "dragonTrap")
                        .setVisible(FuntimeHelperModule::dragonTrap$lambda$0);
        plast = INSTANCE.booleanSetting("Пласт", true, "plast");
        greenInTarget =
                FuntimeHelperModule.INSTANCE
                        .booleanSetting("Изменять цвет при игроке", true, "greenInTarget")
                        .setVisible(FuntimeHelperModule::greenInTarget$lambda$0);
        enderEyeCircle =
                FuntimeHelperModule.INSTANCE.booleanSetting(
                        "Дезореинтация", true, "enderEyeCircle");
        sugarDustCircle = INSTANCE.booleanSetting("Явная пыль", true, "sugarDustCircle");
        fireTornadoCircle =
                FuntimeHelperModule.INSTANCE.booleanSetting(
                        "Огненный смерч", true, "fireTornadoCircle");
        godsAura = INSTANCE.booleanSetting("Божья аура", true, "godsAura");
    }
}
