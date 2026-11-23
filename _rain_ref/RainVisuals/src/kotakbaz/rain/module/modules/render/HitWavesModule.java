package kotakbaz.rain.module.modules.render;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.block.BlockState;
import net.minecraft.block.PlantBlock;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class HitWavesModule extends ClientModule {
    private static final float END_FADE_PORTION = 0.35F;
    @NotNull private static final BooleanSetting hh;
    @NotNull public static final HitWavesModule INSTANCE;
    private static final float FILLED_ALPHA_SCALE = 0.35F;
    @NotNull private static final ArrayList<HitWavesModuleWave> waves;
    private static final int BUFFER_SIZE = 262144;
    @NotNull private static final SliderSetting speed;
    @NotNull private static final ColorSetting waveColor;
    @NotNull private static final BooleanSetting useClientColor;
    private static final float WAVE_THICKNESS = 1.0F;
    private static final float OUTLINE_WIDTH = 0.015F;
    @NotNull private static final SliderSetting radius;

    private static final boolean waveColor$lambda$0() {
        return !(Boolean) useClientColor.getValue() || !InterfaceModule.INSTANCE.isEnabled();
    }

    private final boolean isSurfaceBlock(BlockState var1, BlockState var2, BlockPos var3) {
        ClientWorld var10000 = MinecraftAccess.getMc().world;
        if (var10000 == null) {
            return false;
        } else {
            ClientWorld var4 = var10000;
            if (var2.isAir()) {
                return false;
            } else {
                return !var1.isAir()
                        ? false
                        : !var2.getCollisionShape((BlockView) var4, var3).isEmpty();
            }
        }
    }

    private HitWavesModule() {
        super(
                "HitWaves",
                ModuleCategories.getRENDER(),
                "Визуальная волна при ударе",
                "HitWavesModule");
    }

    private final void spawnWave(Vec3d var1, float var2, float var3, Color var4) {
        List var5 = this.collectSurfaceBlocks(var1, var2);
        float var6 = var2 / Math.max(0.1F, var3);
        float var7 = var6;
        waves.add(
                new HitWavesModuleWave(
                        var1, var2, var3, var7, var4, System.currentTimeMillis(), var5));
    }

    private final Color selectedColor() {
        return useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) waveColor.getValue();
    }

    private final void addBoxVertices(
            MatrixStack var1,
            VertexConsumer var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            int var9,
            int var10,
            int var11,
            int var12) {
        Entry var10000 = var1.peek();
        Intrinsics.checkNotNullExpressionValue(var10000, "last(...)");
        Entry var13 = var10000;
        this.addVertex(var2, var13, var3, var4, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var4, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var4, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var4, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var7, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var7, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var7, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var7, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var4, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var7, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var7, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var4, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var4, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var7, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var7, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var4, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var4, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var6, var7, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var7, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var4, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var4, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var7, var8, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var7, var5, var9, var10, var11, var12);
        this.addVertex(var2, var13, var3, var4, var5, var9, var10, var11, var12);
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled() && !waves.isEmpty()) {
            BufferAllocator var2 = new BufferAllocator(262144);
            GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
            Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
            Vec3d var3 = EntityUtils.getPos(EntityUtils.getCamera(var10000));
            long var4 = System.currentTimeMillis();
            GlStateManager._enableBlend();
            GlStateManager._blendFuncSeparate(770, 771, 1, 0);
            GlStateManager._enableDepthTest();
            GlStateManager._disableCull();

            try {
                Immediate var35 = VertexConsumerProvider.immediate(var2);
                Intrinsics.checkNotNullExpressionValue(var35, "immediate(...)");
                Immediate var6 = var35;
                VertexConsumer var36 = var6.getBuffer(RainRenderLayers.getHitBoxQuad(true));
                Intrinsics.checkNotNullExpressionValue(var36, "getBuffer(...)");
                VertexConsumer var7 = var36;
                var1.getMatrices().push();
                var1.getMatrices().translate(-var3.x, -var3.y, -var3.z);
                Iterator var37 = waves.iterator();
                Intrinsics.checkNotNullExpressionValue(var37, "iterator(...)");
                Iterator var8 = var37;

                while (var8.hasNext()) {
                    Object var38 = var8.next();
                    Intrinsics.checkNotNullExpressionValue(var38, "next(...)");
                    HitWavesModuleWave var9 = (HitWavesModuleWave) var38;
                    float var10 = (float) (var4 - var9.getStartTime()) / 1000.0F;
                    if (var10 > var9.getDurationSeconds()) {
                        var8.remove();
                    } else {
                        float var11 = Math.min(var10 * var9.getSpeed(), var9.getRadius());
                        float var12 =
                                RangesKt.coerceAtLeast(var9.getDurationSeconds() * 0.35F, 0.001F);
                        float var13 =
                                RangesKt.coerceIn(
                                        (var9.getDurationSeconds() - var10) / var12, 0.0F, 1.0F);

                        for (BlockPos var15 : var9.getBlocks()) {
                            Vec3d var16 =
                                    new Vec3d(
                                            var15.getX() + 0.5,
                                            var15.getY() + 0.5,
                                            var15.getZ() + 0.5);
                            float var17 =
                                    (float) Math.sqrt(var16.squaredDistanceTo(var9.getCenter()));
                            if (!(var17 > var9.getRadius())) {
                                float var18 = this.computeAlphaForBlock(var9, var17, var11) * var13;
                                if (!(var18 <= 0.0F)) {
                                    int var19 =
                                            RangesKt.coerceIn(
                                                    (int) (150.0F * var18 * 0.35F), 0, 255);
                                    Color var20 = var9.getColor();
                                    Box var22 = new Box(var15);
                                    double var23 = 0.002;
                                    boolean var25 = false;
                                    Box var39 = var22.expand(var23);
                                    Intrinsics.checkNotNullExpressionValue(var39, "inflate(...)");
                                    Box var21 = var39;
                                    this.drawSolidBox(
                                            var1.getMatrices(),
                                            var7,
                                            var21,
                                            var20.getRed(),
                                            var20.getGreen(),
                                            var20.getBlue(),
                                            var19);
                                    if ((Boolean) hh.getValue()) {
                                        int var32 =
                                                RangesKt.coerceIn((int) (255.0F * var18), 0, 255);
                                        Color var33 =
                                                new Color(
                                                        RangesKt.coerceAtMost(
                                                                var20.getRed() + 40, 255),
                                                        RangesKt.coerceAtMost(
                                                                var20.getGreen() + 40, 255),
                                                        RangesKt.coerceAtMost(
                                                                var20.getBlue() + 40, 255),
                                                        var32);
                                        MatrixStack var10001 = var1.getMatrices();
                                        Box var24 = new Box(var15);
                                        double var34 = 0.005;
                                        boolean var27 = false;
                                        Box var10003 = var24.expand(var34);
                                        Intrinsics.checkNotNullExpressionValue(
                                                var10003, "inflate(...)");
                                        this.drawWireframeBox(
                                                var10001,
                                                var7,
                                                var10003,
                                                0.015F,
                                                var33.getRed(),
                                                var33.getGreen(),
                                                var33.getBlue(),
                                                var33.getAlpha());
                                    }
                                }
                            }
                        }
                    }
                }

                var1.getMatrices().pop();
                Immediate var30 = var6;
                boolean var31 = false;
                var30.draw();
            } finally {
                var2.close();
                GlStateManager._enableCull();
                GlStateManager._disableBlend();
            }
        }
    }

    private final List<BlockPos> collectSurfaceBlocks(Vec3d var1, float var2) {
        ClientWorld var10000 = MinecraftAccess.getMc().world;
        if (var10000 == null) {
            return CollectionsKt.emptyList();
        }

        ClientWorld var3 = var10000;
        ArrayList var4 = new ArrayList();
        int var5 = (int) Math.ceil(var2);
        BlockPos var17 = BlockPos.ofFloored((Position) var1);
        Intrinsics.checkNotNullExpressionValue(var17, "containing(...)");
        BlockPos var6 = var17;
        float var7 = var2 * var2;
        int var8 = -var5;
        if (var8 <= var5) {
            while (true) {
                int var9 = -var5;
                if (var9 <= var5) {
                    while (true) {
                        int var10 = -var5;
                        if (var10 <= var5) {
                            while (true) {
                                BlockPos var18 = var6.add(var8, var9, var10);
                                Intrinsics.checkNotNullExpressionValue(var18, "offset(...)");
                                BlockPos var11 = var18;
                                Vec3d var12 =
                                        new Vec3d(
                                                var11.getX() + 0.5,
                                                var11.getY() + 0.5,
                                                var11.getZ() + 0.5);
                                if (!(var12.squaredDistanceTo(var1) > var7)) {
                                    BlockPos var13 = var11;
                                    BlockState var19 = var3.getBlockState(var13);
                                    Intrinsics.checkNotNullExpressionValue(
                                            var19, "getBlockState(...)");
                                    BlockState var14 = var19;
                                    if (var14.getBlock() instanceof PlantBlock) {
                                        BlockPos var20 = var13.down();
                                        Intrinsics.checkNotNullExpressionValue(var20, "below(...)");
                                        BlockPos var15 = var20;
                                        BlockState var21 = var3.getBlockState(var15);
                                        Intrinsics.checkNotNullExpressionValue(
                                                var21, "getBlockState(...)");
                                        BlockState var16 = var21;
                                        if (!var16.isAir()) {
                                            var13 = var15;
                                            var14 = var16;
                                        }
                                    }

                                    BlockState var10001 = var3.getBlockState(var13.up());
                                    Intrinsics.checkNotNullExpressionValue(
                                            var10001, "getBlockState(...)");
                                    if (this.isSurfaceBlock(var10001, var14, var13)) {
                                        var4.add(var13);
                                    }
                                }

                                if (var10 == var5) {
                                    break;
                                }

                                var10++;
                            }
                        }

                        if (var9 == var5) {
                            break;
                        }

                        var9++;
                    }
                }

                if (var8 == var5) {
                    break;
                }

                var8++;
            }
        }

        return (List<BlockPos>) var4;
    }

    public void onDisable() {
        waves.clear();
    }

    private final float computeAlphaForBlock(HitWavesModuleWave var1, float var2, float var3) {
        float var4 = Math.min(var1.getColor().getAlpha() / 255.0F, 0.8F);
        float var5 = Math.abs(var2 - var3);
        return var5 > 1.0F ? 0.0F : var4 * (1.0F - var5 / 1.0F);
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            if (MinecraftAccess.getMc().world != null) {
                this.spawnWave(
                        EntityUtils.getPos(var1.getEntity()),
                        ((Number) radius.getValue()).floatValue(),
                        ((Number) speed.getValue()).floatValue(),
                        this.selectedColor());
            }
        }
    }

    public void onEnable() {
        waves.clear();
    }

    private final void drawWireframeBox(
            MatrixStack var1,
            VertexConsumer var2,
            Box var3,
            float var4,
            int var5,
            int var6,
            int var7,
            int var8) {
        float var9 = (float) var3.minX;
        float var10 = (float) var3.minY;
        float var11 = (float) var3.minZ;
        float var12 = (float) var3.maxX;
        float var13 = (float) var3.maxY;
        float var14 = (float) var3.maxZ;
        this.addBoxVertices(
                var1,
                var2,
                var9 - var4,
                var10,
                var11 - var4,
                var9 + var4,
                var13,
                var11 + var4,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var12 - var4,
                var10,
                var11 - var4,
                var12 + var4,
                var13,
                var11 + var4,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var9 - var4,
                var10,
                var14 - var4,
                var9 + var4,
                var13,
                var14 + var4,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var12 - var4,
                var10,
                var14 - var4,
                var12 + var4,
                var13,
                var14 + var4,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var9,
                var10 - var4,
                var11 - var4,
                var12,
                var10 + var4,
                var11 + var4,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var9,
                var10 - var4,
                var14 - var4,
                var12,
                var10 + var4,
                var14 + var4,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var9,
                var13 - var4,
                var11 - var4,
                var12,
                var13 + var4,
                var11 + var4,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var9,
                var13 - var4,
                var14 - var4,
                var12,
                var13 + var4,
                var14 + var4,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var9 - var4,
                var10 - var4,
                var11,
                var9 + var4,
                var10 + var4,
                var14,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var12 - var4,
                var10 - var4,
                var11,
                var12 + var4,
                var10 + var4,
                var14,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var9 - var4,
                var13 - var4,
                var11,
                var9 + var4,
                var13 + var4,
                var14,
                var5,
                var6,
                var7,
                var8);
        this.addBoxVertices(
                var1,
                var2,
                var12 - var4,
                var13 - var4,
                var11,
                var12 + var4,
                var13 + var4,
                var14,
                var5,
                var6,
                var7,
                var8);
    }

    private final void addVertex(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            int var6,
            int var7,
            int var8,
            int var9) {
        var1.vertex(var2, var3, var4, var5).color(var6, var7, var8, var9);
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    private final void drawSolidBox(
            MatrixStack var1,
            VertexConsumer var2,
            Box var3,
            int var4,
            int var5,
            int var6,
            int var7) {
        this.addBoxVertices(
                var1,
                var2,
                (float) var3.minX,
                (float) var3.minY,
                (float) var3.minZ,
                (float) var3.maxX,
                (float) var3.maxY,
                (float) var3.maxZ,
                var4,
                var5,
                var6,
                var7);
    }

    static {
        INSTANCE = new HitWavesModule();
        HitWavesModule var10000 = INSTANCE;
        String var10001 = "Цвет";
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        radius = INSTANCE.slider("Радиус", 10.0F, 8.0F, 16.0F, 0.5F, "radius");
        speed = INSTANCE.slider("Скорость", 20.0F, 10.0F, 18.0F, 0.5F, "speed");
        useClientColor =
                INSTANCE.booleanSetting("Цвет клиента", false, "useClientColor")
                        .setVisible(HitWavesModule::useClientColor$lambda$0);
        waveColor =
                var10000.color(var10001, var10002, "waveColor")
                        .setVisible(HitWavesModule::waveColor$lambda$0);
        hh = HitWavesModule.INSTANCE.booleanSetting("Обводка", true, "hh");
        waves = new ArrayList();
    }
}
