package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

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
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;

import java.awt.Color;
import java.util.ArrayList;

public final class HitBubblesModule extends ClientModule {
    @NotNull private static final Identifier bubbleTexture;
    @NotNull private static final BooleanSetting useClientColor;
    @NotNull private static final ArrayList<HitBubblesModuleParticle> particles;
    @NotNull private static final ColorSetting bubbleColor;
    @NotNull public static final HitBubblesModule INSTANCE;
    @Nullable private static ClientWorld trackedWorld;

    public void onDisable() {
        this.clearState();
    }

    private static final boolean onUpdate$lambda$2(Function1 var0, Object var1) {
        return (Boolean) var0.invoke(var1);
    }

    private final float expoOut(float var1) {
        return var1 >= 1.0F ? 1.0F : 1.0F - (float) Math.pow(2.0F, -10.0F * var1);
    }

    private final float expoIn(float var1) {
        return var1 <= 0.0F ? 0.0F : (float) Math.pow(2.0F, 10.0F * var1 - 10.0F);
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            if (!particles.isEmpty()) {
                GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
                Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
                Vec3d var2 = EntityUtils.getPos(EntityUtils.getCamera(var10000));
                var var3 = (BufferAllocator & AutoCloseable) (new BufferAllocator(262144));
                Throwable var4 = null;

                try {
                    BufferAllocator var5 = (BufferAllocator) var3;
                    boolean var6 = false;
                    Immediate var31 = VertexConsumerProvider.immediate(var5);
                    Intrinsics.checkNotNullExpressionValue(var31, "immediate(...)");
                    Immediate var7 = var31;
                    RenderLayer var8 = RainRenderLayers.getTrailSprite(bubbleTexture);
                    VertexConsumer var32 = var7.getBuffer(var8);
                    Intrinsics.checkNotNullExpressionValue(var32, "getBuffer(...)");
                    VertexConsumer var9 = var32;
                    long var10 = System.currentTimeMillis();
                    Iterable var12 = (Iterable) particles;
                    boolean var13 = false;

                    for (Object var15 : var12) {
                        HitBubblesModuleParticle var16 = (HitBubblesModuleParticle) var15;
                        boolean var17 = false;
                        long var18 = var10 - var16.getCreatedAt();
                        float var20 = INSTANCE.computeAlpha(var18);
                        if (!(var20 <= 0.0F)) {
                            float var21 = var20;
                            float var22 = INSTANCE.computeRotationProgress(var18);
                            INSTANCE.renderParticle(var1, var9, var16, var2, var21, var20, var22);
                        }
                    }

                    Immediate var28 = var7;
                    Intrinsics.checkNotNull(var8);
                    RenderLayer var29 = var8;
                    boolean var30 = false;
                    var28.draw(var29);
                    Unit var27 = Unit.INSTANCE;
                } catch (Throwable var25) {
                    var4 = var25;
                    throw var25;
                } finally {
                    AutoCloseableKt.closeFinally(var3, var4);
                }
            }
        }
    }

    private final void renderParticle(
            Render3DEvent var1,
            VertexConsumer var2,
            HitBubblesModuleParticle var3,
            Vec3d var4,
            float var5,
            float var6,
            float var7) {
        Color var8 = this.selectedColor();
        Color var9 =
                new Color(
                        var8.getRed(),
                        var8.getGreen(),
                        var8.getBlue(),
                        RangesKt.coerceIn((int) (var6 * 255.0F), 0, 255));
        float var10 = var5 / 1.5F;
        var1.getMatrices().push();
        var1.getMatrices()
                .translate(
                        var3.getPosition().x - var4.x,
                        var3.getPosition().y - var4.y,
                        var3.getPosition().z - var4.z);
        var1.getMatrices().multiply((Quaternionfc) var3.getSpawnRotation());
        var1.getMatrices()
                .multiply(
                        (Quaternionfc)
                                RotationAxis.POSITIVE_X.rotationDegrees(var3.getRotX() * var7));
        var1.getMatrices()
                .multiply(
                        (Quaternionfc)
                                RotationAxis.POSITIVE_Y.rotationDegrees(var3.getRotY() * var7));
        var1.getMatrices()
                .multiply(
                        (Quaternionfc)
                                RotationAxis.POSITIVE_Z.rotationDegrees(
                                        var7 * 360.0F * var3.getRotZDir()));
        Entry var10000 = var1.getMatrices().peek();
        Intrinsics.checkNotNullExpressionValue(var10000, "last(...)");
        Entry var11 = var10000;
        byte var12 = 2;

        for (int var13 = 0; var13 < var12; var13++) {
            boolean var15 = false;
            var2.vertex(var11, -var10, var10, 0.0F)
                    .color(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha())
                    .texture(0.0F, 0.0F);
            var2.vertex(var11, var10, var10, 0.0F)
                    .color(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha())
                    .texture(1.0F, 0.0F);
            var2.vertex(var11, var10, -var10, 0.0F)
                    .color(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha())
                    .texture(1.0F, 1.0F);
            var2.vertex(var11, -var10, -var10, 0.0F)
                    .color(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha())
                    .texture(0.0F, 1.0F);
        }

        var1.getMatrices().pop();
    }

    private final void clearState() {
        particles.clear();
        trackedWorld = MinecraftAccess.getMc().world;
    }

    private final float computeRotationProgress(long var1) {
        return this.expoOut(RangesKt.coerceIn((float) var1 / 5000.0F, 0.0F, 1.0F)) * 2.0F;
    }

    private HitBubblesModule() {
        super(
                "HitBubbles",
                ModuleCategories.getRENDER(),
                "Создаёт порталы при ударе",
                "HitBubblesModule");
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            ClientWorld var10000 = MinecraftAccess.getMc().world;
            if (var10000 == null) {
                HitBubblesModule var5 = this;
                boolean var6 = false;
                var5.clearState();
            } else {
                ClientWorld var2 = var10000;
                if (trackedWorld != var2) {
                    this.clearState();
                    trackedWorld = var2;
                }

                ClientPlayerEntity var7 = MinecraftAccess.getMc().player;
                if (var7 != null) {
                    ClientPlayerEntity var3 = var7;
                    long var4 = System.currentTimeMillis();
                    java.util.ArrayList recoveredLongReferenceReceiver_1 = particles;
                    kotlin.jvm.functions.Function1<
                                    kotakbaz.rain.module.modules.render.HitBubblesModuleParticle,
                                    java.lang.Boolean>
                            recoveredLongReferenceFunction_1 =
                                    recoveredLongReferenceArgument_1 ->
                                            HitBubblesModule.onUpdate$lambda$1(
                                                    var4, var3, recoveredLongReferenceArgument_1);
                    recoveredLongReferenceReceiver_1.removeIf(
                            recoveredLongReferenceObject_1 ->
                                    HitBubblesModule.onUpdate$lambda$2(
                                            recoveredLongReferenceFunction_1,
                                            recoveredLongReferenceObject_1));
                }
            }
        }
    }

    private final float computeAlpha(long var1) {
        return var1 <= 1000L
                ? this.expoOut(RangesKt.coerceIn((float) var1 / 1000.0F, 0.0F, 1.0F))
                : (var1 <= 1600L
                        ? 1.0F
                                - this.expoIn(
                                        RangesKt.coerceIn(
                                                (float) (var1 - 1000L) / 600.0F, 0.0F, 1.0F))
                        : 0.0F);
    }

    private final float randomRange(float var1, float var2) {
        return var1 + Random.Default.nextFloat() * (var2 - var1);
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    private final Color selectedColor() {
        return useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) bubbleColor.getValue();
    }

    private static final boolean onUpdate$lambda$1(
            long var0, ClientPlayerEntity var2, HitBubblesModuleParticle var3) {
        Intrinsics.checkNotNullParameter(var3, "particle");
        return var0 - var3.getCreatedAt() > 3500L
                || EntityUtils.getPos((Entity) var2).distanceTo(var3.getPosition()) > 100.0;
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
            if (var10000 != null) {
                ClientPlayerEntity var2 = var10000;
                Entity var5 = var1.getEntity();
                LivingEntity var9 = var5 instanceof LivingEntity ? (LivingEntity) var5 : null;
                if ((var5 instanceof LivingEntity ? (LivingEntity) var5 : null) != null) {
                    LivingEntity var3 = var9;
                    if (!Intrinsics.areEqual(var3, var2)) {
                        Vec3d var10 =
                                EntityUtils.getPos((Entity) var2)
                                        .subtract(EntityUtils.getPos((Entity) var3));
                        Intrinsics.checkNotNullExpressionValue(var10, "subtract(...)");
                        Vec3d var4 = var10;
                        Vec3d var6 =
                                var4.lengthSquared() > 1.0E-6
                                        ? var4.normalize()
                                        : new Vec3d(0.0, 0.0, 1.0);
                        Intrinsics.checkNotNull(var6);
                        Vec3d var7 = var6;
                        Vec3d var11 =
                                EntityUtils.getPos((Entity) var3)
                                        .add(0.0, EntityUtils.getHeight((Entity) var3) / 1.55, 0.0)
                                        .add(
                                                var7.multiply(
                                                        EntityUtils.getWidth((Entity) var3) / 2.0
                                                                + 0.2));
                        Intrinsics.checkNotNullExpressionValue(var11, "add(...)");
                        var6 = var11;
                        ArrayList var12 = particles;
                        long var10003 = System.currentTimeMillis();
                        GameRenderer var10007 = MinecraftAccess.getMc().gameRenderer;
                        Intrinsics.checkNotNullExpressionValue(var10007, "gameRenderer");
                        var12.add(
                                new HitBubblesModuleParticle(
                                        var10003,
                                        var6,
                                        new Quaternionf(
                                                (Quaternionfc)
                                                        EntityUtils.getCamera(var10007)
                                                                .getRotation()),
                                        Random.Default.nextFloat() * 20.0F
                                                - this.randomRange(-25.0F, 30.0F),
                                        Random.Default.nextFloat() * 20.0F - 10.0F,
                                        Random.Default.nextBoolean() ? 1.0F : -1.0F));
                    }
                }
            }
        }
    }

    public void onEnable() {
        this.clearState();
    }

    private static final boolean bubbleColor$lambda$0() {
        return !(Boolean) useClientColor.getValue() || !InterfaceModule.INSTANCE.isEnabled();
    }

    static {
        Identifier var10000 = Identifier.of("rain", "textures/world/hit/bubble.png");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        INSTANCE = new HitBubblesModule();
        bubbleTexture = var10000;
        HitBubblesModule var0 = INSTANCE;
        String var10001 = "Цвет";
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        useClientColor =
                HitBubblesModule.INSTANCE
                        .booleanSetting("Цвет клиента", false, "useClientColor")
                        .setVisible(HitBubblesModule::useClientColor$lambda$0);
        bubbleColor =
                var0.color(var10001, var10002, "bubbleColor")
                        .setVisible(HitBubblesModule::bubbleColor$lambda$0);
        particles = new ArrayList();
    }
}
