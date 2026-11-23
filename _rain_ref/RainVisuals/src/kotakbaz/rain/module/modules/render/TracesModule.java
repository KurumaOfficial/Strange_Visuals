package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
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

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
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
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionfc;

import java.awt.Color;
import java.util.ArrayList;

public final class TracesModule extends ClientModule {
    private static final double MAX_POINT_DISTANCE = 3.0;
    @NotNull private static final ArrayList<TracesModuleTrailPoint> trailPoints;
    private static final int BUFFER_SIZE = 262144;
    @NotNull public static final TracesModule INSTANCE;
    @Nullable private static Vec3d lastSelfPosition;
    @NotNull private static final BooleanSetting useClientColor;
    @NotNull private static final ColorSetting trailColor;
    private static final double TRAIL_Y_OFFSET = 0.05;
    private static final double MIN_DISTANCE_FOR_YAW = 0.01;
    @NotNull private static final SliderSetting stepDistance;
    @NotNull private static final Identifier texture;
    @NotNull private static final SliderSetting trailLifetime;
    private static final float TRAIL_SIZE = 1.1F;
    @Nullable private static ClientWorld trackedWorld;

    private final void renderTrailPoint(
            Render3DEvent var1,
            VertexConsumer var2,
            TracesModuleTrailPoint var3,
            Vec3d var4,
            int var5,
            int var6,
            int var7,
            int var8) {
        float var9 = 0.55F;
        var1.getMatrices().push();
        var1.getMatrices()
                .translate(
                        var3.getPosition().x - var4.x,
                        var3.getPosition().y - var4.y + 0.05,
                        var3.getPosition().z - var4.z);
        var1.getMatrices()
                .multiply(
                        (Quaternionfc)
                                RotationAxis.POSITIVE_Y.rotationDegrees(-var3.getYaw() + 180.0F));
        var1.getMatrices().scale(1.1F, 1.1F, 1.1F);
        Entry var10000 = var1.getMatrices().peek();
        Intrinsics.checkNotNullExpressionValue(var10000, "last(...)");
        Entry var10 = var10000;
        var2.vertex(var10, -var9, 0.0F, -var9).color(var5, var6, var7, var8).texture(0.0F, 0.0F);
        var2.vertex(var10, var9, 0.0F, -var9).color(var5, var6, var7, var8).texture(1.0F, 0.0F);
        var2.vertex(var10, var9, 0.0F, var9).color(var5, var6, var7, var8).texture(1.0F, 1.0F);
        var2.vertex(var10, -var9, 0.0F, var9).color(var5, var6, var7, var8).texture(0.0F, 1.0F);
        var1.getMatrices().pop();
    }

    private final void clearState() {
        trailPoints.clear();
        trackedWorld = null;
        lastSelfPosition = null;
    }

    private final void updateSelfTrail(long var1) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            TracesModule var6 = this;
            boolean var7 = false;
            lastSelfPosition = null;
        } else {
            ClientPlayerEntity var3 = var10000;
            Vec3d var4 = EntityUtils.getPos((Entity) var3);
            Vec3d var5 = lastSelfPosition;
            if (var5 == null) {
                lastSelfPosition = var4;
            } else {
                this.appendTrailPointIfNeeded(
                        var4,
                        var5,
                        EntityUtils.getVelocity((Entity) var3),
                        var3.isOnGround(),
                        var1);
                lastSelfPosition = this.resolveLastPosition(var5, var4, var3.isOnGround());
            }
        }
    }

    public void onEnable() {
        this.clearState();
    }

    private static final boolean onUpdate$lambda$2(Function1 var0, Object var1) {
        return (Boolean) var0.invoke(var1);
    }

    private final float calculateAlpha(float var1) {
        return var1 < 0.2F
                ? RangesKt.coerceIn(var1 / 0.2F, 0.0F, 1.0F)
                : (var1 > 0.8F ? RangesKt.coerceIn(1.0F - (var1 - 0.8F) / 0.2F, 0.0F, 1.0F) : 1.0F);
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            if (!trailPoints.isEmpty()) {
                GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
                Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
                Vec3d var2 = EntityUtils.getPos(EntityUtils.getCamera(var10000));
                long var3 = System.currentTimeMillis();
                float var5 = RangesKt.coerceAtLeast((float) this.lifetimeMillis(), 1.0F);
                Color var6 =
                        useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                                ? InterfaceModule.INSTANCE.getClientColor()
                                : (Color) trailColor.getValue();
                RenderLayer var7 = RainRenderLayers.getTrailSprite(texture);
                BufferAllocator var8 = new BufferAllocator(262144);

                try {
                    Immediate var24 = VertexConsumerProvider.immediate(var8);
                    Intrinsics.checkNotNullExpressionValue(var24, "immediate(...)");
                    Immediate var9 = var24;
                    VertexConsumer var25 = var9.getBuffer(var7);
                    Intrinsics.checkNotNullExpressionValue(var25, "getBuffer(...)");
                    VertexConsumer var10 = var25;
                    Iterable var11 = (Iterable) trailPoints;
                    boolean var12 = false;

                    for (Object var14 : var11) {
                        TracesModuleTrailPoint var15 = (TracesModuleTrailPoint) var14;
                        boolean var16 = false;
                        float var17 =
                                RangesKt.coerceAtLeast(
                                        (float) (var3 - var15.getTime()) / var5, 0.0F);
                        float var18 = INSTANCE.calculateAlpha(var17);
                        if (!(var18 <= 0.0F)) {
                            int var19 = RangesKt.coerceIn((int) (var6.getAlpha() * var18), 0, 255);
                            if (var19 > 0) {
                                INSTANCE.renderTrailPoint(
                                        var1,
                                        var10,
                                        var15,
                                        var2,
                                        var6.getRed(),
                                        var6.getGreen(),
                                        var6.getBlue(),
                                        var19);
                            }
                        }
                    }

                    Immediate var22 = var9;
                    var12 = false;
                    var22.draw();
                } finally {
                    var8.close();
                }
            }
        }
    }

    private final void appendTrailPointIfNeeded(
            Vec3d var1, Vec3d var2, Vec3d var3, boolean var4, long var5) {
        double var7 = var1.distanceTo(var2);
        if (var4 && var7 >= ((Number) stepDistance.getValue()).floatValue() && var7 <= 3.0) {
            trailPoints.add(
                    new TracesModuleTrailPoint(
                            var1, this.calculateMovementYaw(var3, var2, var1), var5));
        }
    }

    private static final boolean trailColor$lambda$0() {
        return !(Boolean) useClientColor.getValue() || !InterfaceModule.INSTANCE.isEnabled();
    }

    private final float calculateMovementYaw(Vec3d var1, Vec3d var2, Vec3d var3) {
        double var4 = Math.sqrt(var1.x * var1.x + var1.z * var1.z);
        if (var4 > 0.01) {
            return (float) Math.toDegrees(Math.atan2(-var1.x, var1.z));
        }

        double var6 = var3.x - var2.x;
        double var8 = var3.z - var2.z;
        double var10 = Math.sqrt(var6 * var6 + var8 * var8);
        return var10 > 0.01 ? (float) Math.toDegrees(Math.atan2(-var6, var8)) : 0.0F;
    }

    private TracesModule() {
        super("Traces", ModuleCategories.getRENDER(), "Визуальные следы ходьбы", "TracesModule");
    }

    private final Vec3d resolveLastPosition(Vec3d var1, Vec3d var2, boolean var3) {
        double var4 = var2.distanceTo(var1);
        return var3
                        && (!(var4 >= ((Number) stepDistance.getValue()).floatValue())
                                || !(var4 <= 3.0))
                ? var1
                : var2;
    }

    private final long lifetimeMillis() {
        return RangesKt.coerceAtLeast(
                (long) (((Number) trailLifetime.getValue()).floatValue() * 1000.0F), 1L);
    }

    private static final boolean onUpdate$lambda$1(
            long var0, long var2, TracesModuleTrailPoint var4) {
        Intrinsics.checkNotNullParameter(var4, "it");
        return var0 - var4.getTime() > var2;
    }

    public void onDisable() {
        this.clearState();
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            ClientWorld var10000 = MinecraftAccess.getMc().world;
            if (var10000 == null) {
                TracesModule var7 = this;
                boolean var6 = false;
                var7.clearState();
            } else {
                ClientWorld var2 = var10000;
                if (trackedWorld != var2) {
                    this.clearState();
                    trackedWorld = var2;
                }

                long var3 = System.currentTimeMillis();
                long var5 = this.lifetimeMillis();
                java.util.ArrayList recoveredTwoLongReceiver_1 = trailPoints;
                kotlin.jvm.functions.Function1<
                                kotakbaz.rain.module.modules.render.TracesModuleTrailPoint,
                                java.lang.Boolean>
                        recoveredTwoLongFunction_1 =
                                recoveredTwoLongArgument_1 ->
                                        TracesModule.onUpdate$lambda$1(
                                                var3, var5, recoveredTwoLongArgument_1);
                recoveredTwoLongReceiver_1.removeIf(
                        recoveredTwoLongObject_1 ->
                                TracesModule.onUpdate$lambda$2(
                                        recoveredTwoLongFunction_1, recoveredTwoLongObject_1));
                this.updateSelfTrail(var3);
            }
        }
    }

    static {
        INSTANCE = new TracesModule();
        TracesModule var10000 = INSTANCE;
        String var10001 = "Цвет";
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        trailLifetime = INSTANCE.slider("Время жизни", 1.5F, 0.5F, 5.0F, 0.1F, "trailLifetime");
        stepDistance = INSTANCE.slider("Дистанция", 1.5F, 1.0F, 2.5F, 0.1F, "stepDistance");
        useClientColor =
                INSTANCE.booleanSetting("Цвет клиента", false, "useClientColor")
                        .setVisible(TracesModule::useClientColor$lambda$0);
        trailColor =
                var10000.color(var10001, var10002, "trailColor")
                        .setVisible(TracesModule::trailColor$lambda$0);
        Identifier var0 = Identifier.of("rain", "textures/world/traces/trail.png");
        Intrinsics.checkNotNullExpressionValue(var0, "fromNamespaceAndPath(...)");
        texture = var0;
        trailPoints = new ArrayList();
    }
}
