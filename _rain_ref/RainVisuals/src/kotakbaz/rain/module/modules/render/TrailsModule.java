package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class TrailsModule extends ClientModule {
    @NotNull private static final Identifier glowTexture;
    @NotNull private static final SliderSetting size;
    @NotNull private static final ColorSetting trailColor;
    @NotNull private static final BooleanSetting useClientColor;
    @NotNull public static final TrailsModule INSTANCE;
    @NotNull private static final ArrayList<Pair<Long, Vec3d>> trail;
    @NotNull private static final ModeSetting mode;
    @NotNull private static final SliderSetting length;
    @NotNull private static final Identifier pointTexture;

    private final void renderLineMode(Render3DEvent var1, PlayerEntity var2, double var3) {
        if (trail.size() >= 2) {
            GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
            Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
            Vec3d var5 = EntityUtils.getPos(EntityUtils.getCamera(var10000));
            Iterable var7 = (Iterable) trail;
            boolean var8 = false;
            Iterable var9 = var7;
            Collection var10 = (Collection) (new ArrayList());
            boolean var11 = false;
            Iterable var12 = var9;
            boolean var13 = false;

            for (Object var15 : var12) {
                Object var16 = var15;
                boolean var17 = false;
                Pair var18 = (Pair) var16;
                boolean var19 = false;
                long var20 = ((Number) var18.component1()).longValue();
                Vec3d var22 = (Vec3d) var18.component2();
                int var23 = INSTANCE.alpha(var20, var3);
                TrailsModuleTrailPoint var26 =
                        var23 <= 0 ? null : new TrailsModuleTrailPoint(var22, var23);
                if (var26 != null) {
                    TrailsModuleTrailPoint var24 = var26;
                    boolean var25 = false;
                    var10.add(var24);
                }
            }

            List var6 = (List) var10;
            if (var6.size() >= 2) {
                this.renderRibbonFill(var1, var2, var5, var6);
                this.renderRibbonLine(var1, var2, var5, var6, false);
                this.renderRibbonLine(var1, var2, var5, var6, true);
            }
        }
    }

    private final Color selectedColor() {
        return useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) trailColor.getValue();
    }

    private final int maxTrailPoints() {
        return RangesKt.coerceAtLeast(
                (int) (((Number) length.getValue()).floatValue() * 240.0F), 120);
    }

    private TrailsModule() {
        super("Trails", ModuleCategories.getRENDER(), "Визуальный след за игроком", "TrailsModule");
    }

    private final Color tintedColor(int var1) {
        Color var2 = this.selectedColor();
        return new Color(
                var2.getRed(), var2.getGreen(), var2.getBlue(), RangesKt.coerceIn(var1, 0, 255));
    }

    public void onDisable() {
        trail.clear();
    }

    private final void renderNewMode(Render3DEvent var1, PlayerEntity var2, double var3) {
        if (!trail.isEmpty()) {
            GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
            Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
            Camera var5 = EntityUtils.getCamera(var10000);
            Vec3d var6 = EntityUtils.getPos(var5);
            RenderLayer var7 = RainRenderLayers.getTrailSprite(this.resolveSpriteTexture());
            BufferAllocator var8 = new BufferAllocator(262144);

            try {
                Immediate var30 = VertexConsumerProvider.immediate(var8);
                Intrinsics.checkNotNullExpressionValue(var30, "immediate(...)");
                Immediate var9 = var30;
                VertexConsumer var31 = var9.getBuffer(var7);
                Intrinsics.checkNotNullExpressionValue(var31, "getBuffer(...)");
                VertexConsumer var10 = var31;
                Color var11 = this.selectedColor();
                Iterable var12 = (Iterable) trail;
                boolean var13 = false;
                int var14 = 0;

                for (Object var16 : var12) {
                    int var17 = var14++;
                    if (var17 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }

                    Pair var18 = (Pair) var16;
                    boolean var20 = false;
                    Vec3d var33 = ((Vec3d) var18.getSecond()).subtract(var6);
                    Intrinsics.checkNotNullExpressionValue(var33, "subtract(...)");
                    Vec3d var21 = var33;
                    int var22 = INSTANCE.alpha(((Number) var18.getFirst()).longValue(), var3);
                    if (var22 > 0) {
                        Color var23 =
                                new Color(
                                        var11.getRed(),
                                        var11.getGreen(),
                                        var11.getBlue(),
                                        RangesKt.coerceIn(var22, 0, 255));
                        float var24 = ((Number) size.getValue()).floatValue();
                        var1.getMatrices().push();
                        var1.getMatrices()
                                .translate(
                                        var21.x,
                                        var21.y + EntityUtils.getHeight((Entity) var2) * 0.5,
                                        var21.z);
                        var1.getMatrices().multiply((Quaternionfc) var5.getRotation());
                        var1.getMatrices().scale(0.1F, 0.1F, 0.1F);
                        Entry var34 = var1.getMatrices().peek();
                        Intrinsics.checkNotNullExpressionValue(var34, "last(...)");
                        Entry var25 = var34;
                        var10.vertex(var25, -var24, var24, 0.0F)
                                .color(
                                        var23.getRed(),
                                        var23.getGreen(),
                                        var23.getBlue(),
                                        var23.getAlpha())
                                .texture(0.0F, 0.0F);
                        var10.vertex(var25, var24, var24, 0.0F)
                                .color(
                                        var23.getRed(),
                                        var23.getGreen(),
                                        var23.getBlue(),
                                        var23.getAlpha())
                                .texture(1.0F, 0.0F);
                        var10.vertex(var25, var24, -var24, 0.0F)
                                .color(
                                        var23.getRed(),
                                        var23.getGreen(),
                                        var23.getBlue(),
                                        var23.getAlpha())
                                .texture(1.0F, 1.0F);
                        var10.vertex(var25, -var24, -var24, 0.0F)
                                .color(
                                        var23.getRed(),
                                        var23.getGreen(),
                                        var23.getBlue(),
                                        var23.getAlpha())
                                .texture(0.0F, 1.0F);
                        var1.getMatrices().pop();
                    }
                }

                Immediate var28 = var9;
                var13 = false;
                var28.draw();
            } finally {
                var8.close();
            }
        }
    }

    private final int alpha(long var1, double var3) {
        long var5 = System.currentTimeMillis();
        double var7 = var3 * 1000.0 - (var5 - var1);
        double var9 = var3 * 1000.0;
        double var11 = var9 <= 0.0 ? 0.0 : var7 / var9;
        return MathHelper.clamp((int) (150.0 * var11), 0, 150);
    }

    private final void renderRibbonLine(
            Render3DEvent var1,
            PlayerEntity var2,
            Vec3d var3,
            List<TrailsModuleTrailPoint> var4,
            boolean var5) {
        var var6 = (BufferAllocator & AutoCloseable) (new BufferAllocator(262144));
        Throwable var7 = null;

        try {
            BufferAllocator var8 = (BufferAllocator) var6;
            boolean var9 = false;
            Immediate var10000 = VertexConsumerProvider.immediate(var8);
            Intrinsics.checkNotNullExpressionValue(var10000, "immediate(...)");
            Immediate var10 = var10000;
            RenderLayer var11 = RainRenderLayers.getHitBoxLine(3.0);
            VertexConsumer var39 = var10.getBuffer(var11);
            Intrinsics.checkNotNullExpressionValue(var39, "getBuffer(...)");
            VertexConsumer var12 = var39;
            Box var40 = var2.getBoundingBox();
            Intrinsics.checkNotNullExpressionValue(var40, "getBoundingBox(...)");
            float var13 =
                    RangesKt.coerceAtLeast(
                            (float) EntityUtils.getLengthY(var40),
                            EntityUtils.getHeight((Entity) var2));
            float var14 = 0.02F;
            float var15 = 0.02F;
            var1.getMatrices().push();
            var1.getMatrices().translate(-var3.x, -var3.y, -var3.z);
            Entry var41 = var1.getMatrices().peek();
            Intrinsics.checkNotNullExpressionValue(var41, "last(...)");
            Entry var16 = var41;
            Iterable var17 = (Iterable) var4;
            boolean var18 = false;

            for (Object var20 : var17) {
                TrailsModuleTrailPoint var21 = (TrailsModuleTrailPoint) var20;
                boolean var22 = false;
                Color var23 = INSTANCE.tintedColor(var21.getAlpha());
                float var24 =
                        var5
                                ? (float) var21.getPosition().y + var13 - var15
                                : (float) var21.getPosition().y + var14;
                VertexConsumer var42 =
                        var12.vertex(
                                        var16,
                                        (float) var21.getPosition().x,
                                        var24,
                                        (float) var21.getPosition().z)
                                .color(
                                        var23.getRed(),
                                        var23.getGreen(),
                                        var23.getBlue(),
                                        var23.getAlpha());
                Intrinsics.checkNotNullExpressionValue(var42, "setColor(...)");
                VertexConsumer var25 = var42;
                Entry var26 = var16;
                float var27 = 0.0F;
                float var28 = 1.0F;
                float var29 = 0.0F;
                boolean var30 = false;
                VertexConsumer var43 = var25.normal(var26, var27, var28, var29);
                Intrinsics.checkNotNullExpressionValue(var43, "setNormal(...)");
                var43.lineWidth(3.0F);
            }

            var1.getMatrices().pop();
            Immediate var36 = var10;
            Intrinsics.checkNotNull(var11);
            RenderLayer var37 = var11;
            boolean var38 = false;
            var36.draw(var37);
            Unit var35 = Unit.INSTANCE;
        } catch (Throwable var33) {
            var7 = var33;
            throw var33;
        } finally {
            AutoCloseableKt.closeFinally(var6, var7);
        }
    }

    private final void addRibbonQuad(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11,
            float var12,
            float var13,
            float var14,
            Color var15,
            Color var16) {
        var1.vertex(var2, var3, var4, var5)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
        var1.vertex(var2, var6, var7, var8)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
        var1.vertex(var2, var9, var10, var11)
                .color(var16.getRed(), var16.getGreen(), var16.getBlue(), var16.getAlpha());
        var1.vertex(var2, var12, var13, var14)
                .color(var16.getRed(), var16.getGreen(), var16.getBlue(), var16.getAlpha());
    }

    private static final boolean onRender3D$lambda$0(long var0, long var2, Pair var4) {
        Intrinsics.checkNotNullParameter(var4, "it");
        return var0 - ((Number) var4.getFirst()).longValue() > var2;
    }

    private static final boolean size$lambda$0() {
        return mode.getSelectedIndex() == 1;
    }

    private final Identifier resolveSpriteTexture() {
        return mode.getSelectedIndex() == 1 ? glowTexture : pointTexture;
    }

    private static final boolean trailColor$lambda$0() {
        return !(Boolean) useClientColor.getValue();
    }

    public void onEnable() {
        trail.clear();
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var2 = var10000;
            if (this.isEnabled()) {
                if (MinecraftAccess.getMc().world != null) {
                    double var3 = ((Number) length.getValue()).floatValue();
                    long var5 = RangesKt.coerceAtLeast((long) (var3 * 1000.0), 1L);
                    long var7 = System.currentTimeMillis();
                    java.util.ArrayList recoveredTwoLongReceiver_1 = trail;
                    kotlin.jvm.functions.Function1<kotlin.Pair, java.lang.Boolean>
                            recoveredTwoLongFunction_1 =
                                    recoveredTwoLongArgument_1 ->
                                            TrailsModule.onRender3D$lambda$0(
                                                    var7, var5, recoveredTwoLongArgument_1);
                    recoveredTwoLongReceiver_1.removeIf(
                            recoveredTwoLongObject_1 ->
                                    TrailsModule.onRender3D$lambda$1(
                                            recoveredTwoLongFunction_1, recoveredTwoLongObject_1));
                    Vec3d var9 = this.getSmoothPos((PlayerEntity) var2, var1.getPartialTicks());
                    Pair var11 = (Pair) CollectionsKt.lastOrNull((List) trail);
                    Vec3d var10 = var11 != null ? (Vec3d) var11.getSecond() : null;
                    if (var10 == null || var10.squaredDistanceTo(var9) > 1.0E-4) {
                        trail.add(TuplesKt.to(var7, var9));

                        while (trail.size() > this.maxTrailPoints()) {
                            trail.remove(0);
                        }
                    }

                    GameOptions var12 = MinecraftAccess.getMc().options;
                    Intrinsics.checkNotNullExpressionValue(var12, "options");
                    if (!EntityUtils.getPerspective(var12).isFirstPerson()) {
                        if (mode.getSelectedIndex() == 0) {
                            this.renderLineMode(var1, (PlayerEntity) var2, var3);
                        } else {
                            this.renderNewMode(var1, (PlayerEntity) var2, var3);
                        }
                    }
                }
            }
        }
    }

    private final void renderRibbonFill(
            Render3DEvent var1, PlayerEntity var2, Vec3d var3, List<TrailsModuleTrailPoint> var4) {
        var var5 = (BufferAllocator & AutoCloseable) (new BufferAllocator(262144));
        Throwable var6 = null;

        try {
            BufferAllocator var7 = (BufferAllocator) var5;
            boolean var8 = false;
            Immediate var10000 = VertexConsumerProvider.immediate(var7);
            Intrinsics.checkNotNullExpressionValue(var10000, "immediate(...)");
            Immediate var9 = var10000;
            RenderLayer var10 = RainRenderLayers.getHitBoxQuad(true);
            VertexConsumer var34 = var9.getBuffer(var10);
            Intrinsics.checkNotNullExpressionValue(var34, "getBuffer(...)");
            VertexConsumer var11 = var34;
            Box var35 = var2.getBoundingBox();
            Intrinsics.checkNotNullExpressionValue(var35, "getBoundingBox(...)");
            float var12 =
                    RangesKt.coerceAtLeast(
                            (float) EntityUtils.getLengthY(var35),
                            EntityUtils.getHeight((Entity) var2));
            float var13 = 0.02F;
            float var14 = 0.02F;
            var1.getMatrices().push();
            var1.getMatrices().translate(-var3.x, -var3.y, -var3.z);
            Entry var36 = var1.getMatrices().peek();
            Intrinsics.checkNotNullExpressionValue(var36, "last(...)");
            Entry var15 = var36;
            int var16 = 0;

            for (int var17 = CollectionsKt.getLastIndex(var4); var16 < var17; var16++) {
                TrailsModuleTrailPoint var18 = (TrailsModuleTrailPoint) var4.get(var16);
                TrailsModuleTrailPoint var19 = (TrailsModuleTrailPoint) var4.get(var16 + 1);
                Color var20 = INSTANCE.tintedColor(var18.getAlpha());
                Color var21 = INSTANCE.tintedColor(var19.getAlpha());
                float var22 = (float) var18.getPosition().y + var13;
                float var23 = (float) var18.getPosition().y + var12 - var14;
                float var24 = (float) var19.getPosition().y + var13;
                float var25 = (float) var19.getPosition().y + var12 - var14;
                INSTANCE.addRibbonQuad(
                        var11,
                        var15,
                        (float) var18.getPosition().x,
                        var22,
                        (float) var18.getPosition().z,
                        (float) var18.getPosition().x,
                        var23,
                        (float) var18.getPosition().z,
                        (float) var19.getPosition().x,
                        var25,
                        (float) var19.getPosition().z,
                        (float) var19.getPosition().x,
                        var24,
                        (float) var19.getPosition().z,
                        var20,
                        var21);
            }

            var1.getMatrices().pop();
            Immediate var31 = var9;
            Intrinsics.checkNotNull(var10);
            RenderLayer var32 = var10;
            boolean var33 = false;
            var31.draw(var32);
            Unit var30 = Unit.INSTANCE;
        } catch (Throwable var28) {
            var6 = var28;
            throw var28;
        } finally {
            AutoCloseableKt.closeFinally(var5, var6);
        }
    }

    private static final boolean onRender3D$lambda$1(Function1 var0, Object var1) {
        return (Boolean) var0.invoke(var1);
    }

    private final Vec3d getSmoothPos(PlayerEntity var1, float var2) {
        Vec3d var10000 = var1.getLerpedPos(var2);
        Intrinsics.checkNotNullExpressionValue(var10000, "getPosition(...)");
        return var10000;
    }

    static {
        INSTANCE = new TrailsModule();
        TrailsModule var10000 = INSTANCE;
        String var10001 = "Стиль";
        String[] var0 = new String[] {"Линия", "Новый"};
        List var10002 = CollectionsKt.listOf(var0);
        String var10004 = "mode";
        var0 = new String[] {"line", "new"};
        mode =
                ClientModule.mode$default(
                        var10000,
                        var10001,
                        var10002,
                        0,
                        var10004,
                        CollectionsKt.listOf(var0),
                        4,
                        null);
        var10000 = INSTANCE;
        var10001 = "Цвет";
        Color var6 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        length = INSTANCE.slider("Длина", 0.3F, 0.1F, 2.0F, 0.1F, "length");
        size =
                TrailsModule.INSTANCE
                        .slider("Размер", 2.0F, 0.5F, 4.0F, 0.1F, "size")
                        .setVisible(TrailsModule::size$lambda$0);
        useClientColor =
                TrailsModule.INSTANCE.booleanSetting("Цвет клиента", false, "useClientColor");
        trailColor =
                var10000.color(var10001, var6, "trailColor")
                        .setVisible(TrailsModule::trailColor$lambda$0);
        Identifier var3 = Identifier.of("rain", "textures/world/particles/glow.png");
        Intrinsics.checkNotNullExpressionValue(var3, "fromNamespaceAndPath(...)");
        glowTexture = var3;
        Identifier var4 = Identifier.of("rain", "textures/world/particles/point.png");
        Intrinsics.checkNotNullExpressionValue(var4, "fromNamespaceAndPath(...)");
        pointTexture = var4;
        trail = new ArrayList();
    }
}
