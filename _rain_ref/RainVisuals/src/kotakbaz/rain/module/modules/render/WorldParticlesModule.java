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

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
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
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionfc;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class WorldParticlesModule extends ClientModule {
    @NotNull private static final Identifier cubeGlowTexture;
    @NotNull private static final ModeSetting renderMode;
    @Nullable private static ClientWorld trackedWorld;
    @NotNull private static final ArrayList<WorldParticlesModuleWorldParticle> particles;
    @NotNull private static final ColorSetting particleColor;
    private static final double MAX_SPEED = 0.54;
    private static final long RETARGET_INTERVAL_NANOS = 700000000L;
    private static final float CUBE_GLOW_ALPHA = 0.19F;
    private static final int CUBE_MODE_INDEX = 1;
    private static final float CUBE_SIZE_MULTIPLIER = 0.78F;
    @NotNull public static final WorldParticlesModule INSTANCE;
    private static final double PARTICLE_LIFETIME_SECONDS = 5.0;
    private static final float APPEAR_FRACTION = 0.14F;
    private static final double MAX_PARTICLE_SIZE = 0.22;
    private static final double DRIFT_ACCELERATION = 0.055;
    private static final double INITIAL_SPEED = 0.36;
    private static double spawnCarry;
    private static final double MIN_PARTICLE_SIZE = 0.16;
    private static final double VELOCITY_DRAG = 0.3;
    private static final double RETARGET_DISTANCE_SQUARED = 0.36;
    private static final float CUBE_GLOW_SIZE_MULTIPLIER = 3.1F;
    private static final double MIN_ROTATION_SPEED = -0.65;
    private static final float RETARGET_END_FRACTION = 0.82F;
    @NotNull private static final BooleanSetting useClientColor;
    private static long lastSimulationAtNanos;
    private static final double DESPAWN_DISTANCE_SQUARED = 900.0;
    private static final double TARGET_RANGE = 3.2;
    private static final float CUBE_OUTLINE_WIDTH = 1.35F;
    private static final double MAX_ROTATION_SPEED = 0.65;
    private static final double MAX_PHYSICS_STEP_SECONDS = 0.008333333333333333;
    private static final float SLOWDOWN_START_FRACTION = 0.78F;
    private static final float SIZE_FADE_AMOUNT = 0.35F;
    private static final double SPAWN_HEIGHT = 14.0;
    private static final double PULSE_SPEED = 2.1;
    private static final double ROTATION_DRAG = 0.08;
    private static final double SPAWN_RADIUS = 22.0;
    private static final double GRAVITY_ACCELERATION = 0.144;
    @NotNull private static final SliderSetting spawnCount;
    private static final double MAX_FRAME_TIME_SECONDS = 0.1;
    private static final double NANOS_PER_SECOND = 1.0E9;
    private static final float FADE_FRACTION = 0.3F;
    private static final float SIZE_FADE_START = 0.68F;
    private static final double STEERING_ACCELERATION = 1.08;
    private static final float PULSE_AMOUNT = 0.035F;
    @NotNull private static final ModeSetting particleType;

    private final void spawnParticle(Vec3d var1) {
        if (particles.size() < 200) {
            double var2 = Random.Default.nextDouble() * Math.PI * 2.0;
            double var4 = Math.sqrt(Random.Default.nextDouble()) * 22.0;
            double var6 = var1.x + Math.cos(var2) * var4;
            double var8 = var1.z + Math.sin(var2) * var4;
            double var10 = var1.y + (Random.Default.nextDouble() - 0.5) * 14.0;
            Vec3d var12 = new Vec3d(var6, var10, var8);
            long var13 = System.nanoTime();
            particles.add(
                    new WorldParticlesModuleWorldParticle(
                            var12,
                            this.randomTargetAround(var12, 3.2),
                            new Vec3d(
                                    (Random.Default.nextDouble() - 0.5) * 0.36,
                                    (Random.Default.nextDouble() - 0.5) * 0.36,
                                    (Random.Default.nextDouble() - 0.5) * 0.36),
                            var13,
                            var13,
                            (float) Random.Default.nextDouble(0.16, 0.22),
                            Random.Default.nextDouble() * Math.PI * 2.0,
                            (float) Random.Default.nextDouble() * (float) (Math.PI * 2),
                            (float) Random.Default.nextDouble(-0.65, 0.65),
                            0.0F,
                            0.0F,
                            1536,
                            null));
        }
    }

    private final Identifier selectedTexture() {
        String var1 =
                switch (particleType.getSelectedIndex()) {
                    case 0 -> "dollar.png";
                    case 1 -> "glow.png";
                    case 2 -> "heart.png";
                    case 3 -> "lightning.png";
                    case 4 -> "point.png";
                    case 5 -> "snowflake.png";
                    case 6 -> "star.png";
                    case 7 -> "starnew.png";
                    default -> "snowflake.png";
                };
        Identifier var2 = Identifier.of("rain", var1 + "");
        Intrinsics.checkNotNullExpressionValue(var2, "fromNamespaceAndPath(...)");
        return var2;
    }

    private final boolean isCubeMode() {
        return renderMode.getSelectedIndex() == 1;
    }

    private static final boolean particleType$lambda$0() {
        return !INSTANCE.isCubeMode();
    }

    private WorldParticlesModule() {
        super(
                "World Particles",
                ModuleCategories.getRENDER(),
                "Добавляет летающие частицы в мире",
                "WorldParticlesModule");
    }

    private final void clearState() {
        particles.clear();
        trackedWorld = MinecraftAccess.getMc().world;
        lastSimulationAtNanos = 0L;
        spawnCarry = 0.0;
    }

    public void onEnable() {
        this.clearState();
    }

    private final void emitCubeOutline(
            VertexConsumer var1,
            Entry var2,
            float var3,
            int var4,
            int var5,
            int var6,
            int var7,
            float var8) {
        float var9 = -var3;
        float var10 = var3;
        this.emitLine(
                var1, var2, var9, var9, var9, var10, var9, var9, 1.0F, 0.0F, 0.0F, var4, var5, var6,
                var7, var8);
        this.emitLine(
                var1, var2, var9, var10, var9, var10, var10, var9, 1.0F, 0.0F, 0.0F, var4, var5,
                var6, var7, var8);
        this.emitLine(
                var1, var2, var9, var9, var10, var10, var9, var10, 1.0F, 0.0F, 0.0F, var4, var5,
                var6, var7, var8);
        this.emitLine(
                var1, var2, var9, var10, var10, var10, var10, var10, 1.0F, 0.0F, 0.0F, var4, var5,
                var6, var7, var8);
        this.emitLine(
                var1, var2, var9, var9, var9, var9, var10, var9, 0.0F, 1.0F, 0.0F, var4, var5, var6,
                var7, var8);
        this.emitLine(
                var1, var2, var10, var9, var9, var10, var10, var9, 0.0F, 1.0F, 0.0F, var4, var5,
                var6, var7, var8);
        this.emitLine(
                var1, var2, var9, var9, var10, var9, var10, var10, 0.0F, 1.0F, 0.0F, var4, var5,
                var6, var7, var8);
        this.emitLine(
                var1, var2, var10, var9, var10, var10, var10, var10, 0.0F, 1.0F, 0.0F, var4, var5,
                var6, var7, var8);
        this.emitLine(
                var1, var2, var9, var9, var9, var9, var9, var10, 0.0F, 0.0F, 1.0F, var4, var5, var6,
                var7, var8);
        this.emitLine(
                var1, var2, var10, var9, var9, var10, var9, var10, 0.0F, 0.0F, 1.0F, var4, var5,
                var6, var7, var8);
        this.emitLine(
                var1, var2, var9, var10, var9, var9, var10, var10, 0.0F, 0.0F, 1.0F, var4, var5,
                var6, var7, var8);
        this.emitLine(
                var1, var2, var10, var10, var9, var10, var10, var10, 0.0F, 0.0F, 1.0F, var4, var5,
                var6, var7, var8);
    }

    private final void emitLine(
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
            int var12,
            int var13,
            int var14,
            int var15,
            float var16) {
        var1.vertex(var2, var3, var4, var5)
                .color(var12, var13, var14, var15)
                .normal(var2, var9, var10, var11)
                .lineWidth(var16);
        var1.vertex(var2, var6, var7, var8)
                .color(var12, var13, var14, var15)
                .normal(var2, var9, var10, var11)
                .lineWidth(var16);
    }

    private final void renderParticle(
            Render3DEvent var1,
            VertexConsumer var2,
            WorldParticlesModuleWorldParticle var3,
            Vec3d var4,
            Color var5) {
        int var6 = RangesKt.coerceIn((int) (255.0F * var3.getAlpha()), 0, 255);
        float var7 = var3.getSize();
        var1.getMatrices().push();
        var1.getMatrices()
                .translate(
                        var3.getPosition().x - var4.x,
                        var3.getPosition().y - var4.y,
                        var3.getPosition().z - var4.z);
        MatrixStack var10000 = var1.getMatrices();
        GameRenderer var10001 = MinecraftAccess.getMc().gameRenderer;
        Intrinsics.checkNotNullExpressionValue(var10001, "gameRenderer");
        var10000.multiply((Quaternionfc) EntityUtils.getCamera(var10001).getRotation());
        var1.getMatrices()
                .multiply((Quaternionfc) RotationAxis.POSITIVE_Z.rotation(var3.getRotation()));
        Entry var9 = var1.getMatrices().peek();
        Intrinsics.checkNotNullExpressionValue(var9, "last(...)");
        Entry var8 = var9;
        var2.vertex(var8, -var7, var7, 0.0F)
                .color(var5.getRed(), var5.getGreen(), var5.getBlue(), var6)
                .texture(0.0F, 0.0F);
        var2.vertex(var8, var7, var7, 0.0F)
                .color(var5.getRed(), var5.getGreen(), var5.getBlue(), var6)
                .texture(1.0F, 0.0F);
        var2.vertex(var8, var7, -var7, 0.0F)
                .color(var5.getRed(), var5.getGreen(), var5.getBlue(), var6)
                .texture(1.0F, 1.0F);
        var2.vertex(var8, -var7, -var7, 0.0F)
                .color(var5.getRed(), var5.getGreen(), var5.getBlue(), var6)
                .texture(0.0F, 1.0F);
        var1.getMatrices().pop();
    }

    public void onDisable() {
        this.clearState();
    }

    private static final boolean particleColor$lambda$0() {
        return !(Boolean) useClientColor.getValue() || !InterfaceModule.INSTANCE.isEnabled();
    }

    private final void simulateParticle(
            WorldParticlesModuleWorldParticle var1, double var2, float var4, double var5) {
        Vec3d var10000 = var1.getTarget().subtract(var1.getPosition());
        Intrinsics.checkNotNullExpressionValue(var10000, "subtract(...)");
        Vec3d var7 = var10000;
        float var8 = RangesKt.coerceIn((var4 - 0.78F) / 0.22000003F, 0.0F, 1.0F);
        double var9 = 1.0 - var8 * 0.65;
        double var11 = var1.getDriftPhase();
        var10000 =
                new Vec3d(
                                Math.sin(var2 * 0.85 + var11),
                                Math.sin(var2 * 0.62 + var11 * 1.7) * 0.55,
                                Math.cos(var2 * 0.78 + var11 * 0.73))
                        .multiply(0.055);
        Intrinsics.checkNotNullExpressionValue(var10000, "scale(...)");
        Vec3d var13 = var10000;
        Vec3d var10001 =
                var1.getVelocity()
                        .add(var7.multiply(1.08 * var9 * var5))
                        .add(var13.multiply(var5))
                        .add(0.0, -0.144 * var9 * var5, 0.0);
        Intrinsics.checkNotNullExpressionValue(var10001, "add(...)");
        var1.setVelocity(var10001);
        double var14 = 0.54 * RangesKt.coerceAtLeast(var9, 0.35);
        double var16 = var1.getVelocity().lengthSquared();
        if (var16 > var14 * var14) {
            var10001 = var1.getVelocity().multiply(var14 / Math.sqrt(var16));
            Intrinsics.checkNotNullExpressionValue(var10001, "scale(...)");
            var1.setVelocity(var10001);
        }

        var10001 = var1.getVelocity().multiply(Math.exp(-0.3 * var5));
        Intrinsics.checkNotNullExpressionValue(var10001, "scale(...)");
        var1.setVelocity(var10001);
        var10001 = var1.getPosition().add(var1.getVelocity().multiply(var5));
        Intrinsics.checkNotNullExpressionValue(var10001, "add(...)");
        var1.setPosition(var10001);
        var1.setRotation(
                var1.getRotation() + var1.getAngularVelocity() * (float) var5 * (float) var9);
        var1.setAngularVelocity(var1.getAngularVelocity() * (float) Math.exp(-0.08 * var5));
    }

    private final Color selectedColor() {
        return useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) particleColor.getValue();
    }

    private final float smootherstep(float var1) {
        return var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
    }

    private final Vec3d randomTargetAround(Vec3d var1, double var2) {
        Vec3d var10000 =
                var1.add(
                        (Random.Default.nextDouble() - 0.5) * var2,
                        (Random.Default.nextDouble() - 0.5) * var2,
                        (Random.Default.nextDouble() - 0.5) * var2);
        Intrinsics.checkNotNullExpressionValue(var10000, "add(...)");
        return var10000;
    }

    private final boolean updateParticle(
            WorldParticlesModuleWorldParticle var1, Vec3d var2, long var3, double var5) {
        double var7 = RangesKt.coerceAtLeast(var3 - var1.getCreatedAtNanos(), 0L) / 1.0E9;
        if (var7 >= 5.0) {
            return false;
        }

        if (var2.squaredDistanceTo(var1.getPosition()) > 900.0) {
            return false;
        }

        float var9 = RangesKt.coerceIn((float) (var7 / 5.0), 0.0F, 1.0F);
        float var10 = this.smootherstep(RangesKt.coerceIn(var9 / 0.14F, 0.0F, 1.0F));
        float var11 = this.smootherstep(RangesKt.coerceIn((1.0F - var9) / 0.3F, 0.0F, 1.0F));
        float var12 =
                1.0F
                        - this.smootherstep(RangesKt.coerceIn((var9 - 0.68F) / 0.32F, 0.0F, 1.0F))
                                * 0.35F;
        float var13 = 1.0F + (float) Math.sin(var7 * 2.1 + var1.getDriftPhase()) * 0.035F;
        var1.setAlpha(var10 * var11);
        var1.setSize(var1.getBaseSize() * (0.72F + var10 * 0.28F) * var12 * var13);
        byte var15 = 1;
        int var16 = (int) Math.ceil(var5 / 0.008333333333333333);
        int var14 = Math.max(var15, var16);
        double var20 = var5 / var14;

        for (int var17 = 0; var17 < var14; var17++) {
            boolean var19 = false;
            INSTANCE.simulateParticle(var1, var7, var9, var20);
        }

        Vec3d var10000 = var1.getTarget().subtract(var1.getPosition());
        Intrinsics.checkNotNullExpressionValue(var10000, "subtract(...)");
        Vec3d var21 = var10000;
        if (var9 <= 0.82F
                && var21.lengthSquared() < 0.36
                && var3 - var1.getLastRetargetAtNanos() > 700000000L) {
            var1.setTarget(this.randomTargetAround(var1.getPosition(), 3.2));
            var1.setLastRetargetAtNanos(var3);
        }

        return true;
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            ClientWorld var10000 = MinecraftAccess.getMc().world;
            if (var10000 == null) {
                WorldParticlesModule var5 = this;
                boolean var28 = false;
                var5.clearState();
            } else {
                ClientWorld var2 = var10000;
                ClientPlayerEntity var56 = MinecraftAccess.getMc().player;
                if (var56 != null) {
                    ClientPlayerEntity var3 = var56;
                    if (trackedWorld != var2) {
                        this.clearState();
                        trackedWorld = var2;
                    }

                    long var4 = System.nanoTime();
                    Vec3d var57 = var3.getLerpedPos(var1.getPartialTicks());
                    Intrinsics.checkNotNullExpressionValue(var57, "getPosition(...)");
                    Vec3d var6 = var57;
                    if (lastSimulationAtNanos == 0L) {
                        lastSimulationAtNanos = var4;
                    } else {
                        double var7 =
                                RangesKt.coerceAtMost(
                                        RangesKt.coerceAtLeast(var4 - lastSimulationAtNanos, 0L)
                                                / 1.0E9,
                                        0.1);

                        for (spawnCarry =
                                        spawnCarry
                                                + var7
                                                        * ((Number) spawnCount.getValue())
                                                                .doubleValue()
                                                        * 10.0;
                                spawnCarry >= 1.0;
                                spawnCarry--) {
                            this.spawnParticle(var6);
                        }

                        Iterator var58 = particles.iterator();
                        Intrinsics.checkNotNullExpressionValue(var58, "iterator(...)");
                        Iterator var9 = var58;

                        while (var9.hasNext()) {
                            Object var59 = var9.next();
                            Intrinsics.checkNotNullExpressionValue(var59, "next(...)");
                            WorldParticlesModuleWorldParticle var10 =
                                    (WorldParticlesModuleWorldParticle) var59;
                            if (!this.updateParticle(var10, var6, var4, var7)) {
                                var9.remove();
                            }
                        }

                        lastSimulationAtNanos = var4;
                    }

                    if (!particles.isEmpty()) {
                        GameRenderer var60 = MinecraftAccess.getMc().gameRenderer;
                        Intrinsics.checkNotNullExpressionValue(var60, "gameRenderer");
                        Vec3d var29 = EntityUtils.getPos(EntityUtils.getCamera(var60));
                        Color var8 = this.selectedColor();
                        var var30 = (BufferAllocator & AutoCloseable) (new BufferAllocator(262144));
                        Throwable var31 = null;

                        try {
                            BufferAllocator var11 = (BufferAllocator) var30;
                            boolean var12 = false;
                            Immediate var61 = VertexConsumerProvider.immediate(var11);
                            Intrinsics.checkNotNullExpressionValue(var61, "immediate(...)");
                            Immediate var13 = var61;
                            if (INSTANCE.isCubeMode()) {
                                RenderLayer var33 =
                                        RainRenderLayers.getTrailSprite(cubeGlowTexture);
                                VertexConsumer var63 = var13.getBuffer(var33);
                                Intrinsics.checkNotNullExpressionValue(var63, "getBuffer(...)");
                                VertexConsumer var34 = var63;
                                Iterable var36 = (Iterable) particles;
                                boolean var40 = false;

                                for (Object var48 : var36) {
                                    WorldParticlesModuleWorldParticle var51 =
                                            (WorldParticlesModuleWorldParticle) var48;
                                    boolean var54 = false;
                                    if (!(var51.getAlpha() <= 0.0F) && !(var51.getSize() <= 0.0F)) {
                                        INSTANCE.renderCubeGlow(var1, var34, var51, var29, var8);
                                    }
                                }

                                Immediate var37 = var13;
                                Intrinsics.checkNotNull(var33);
                                RenderLayer var41 = var33;
                                boolean var45 = false;
                                var37.draw(var41);
                                RenderLayer var38 = RainRenderLayers.getHitBoxLine(1.35F);
                                VertexConsumer var64 = var13.getBuffer(var38);
                                Intrinsics.checkNotNullExpressionValue(var64, "getBuffer(...)");
                                VertexConsumer var42 = var64;
                                Iterable var46 = (Iterable) particles;
                                boolean var49 = false;

                                for (Object var55 : var46) {
                                    WorldParticlesModuleWorldParticle var22 =
                                            (WorldParticlesModuleWorldParticle) var55;
                                    boolean var23 = false;
                                    if (!(var22.getAlpha() <= 0.0F) && !(var22.getSize() <= 0.0F)) {
                                        renderCubeOutline$default(
                                                INSTANCE, var1, var42, var22, var29, var8, 0.0F,
                                                0.0F, 0.0F, 224, null);
                                    }
                                }

                                Immediate var47 = var13;
                                Intrinsics.checkNotNull(var38);
                                RenderLayer var50 = var38;
                                boolean var53 = false;
                                var47.draw(var50);
                            } else {
                                RenderLayer var14 =
                                        RainRenderLayers.getTrailSprite(INSTANCE.selectedTexture());
                                VertexConsumer var62 = var13.getBuffer(var14);
                                Intrinsics.checkNotNullExpressionValue(var62, "getBuffer(...)");
                                VertexConsumer var15 = var62;
                                Iterable var16 = (Iterable) particles;
                                boolean var17 = false;

                                for (Object var19 : var16) {
                                    WorldParticlesModuleWorldParticle var20 =
                                            (WorldParticlesModuleWorldParticle) var19;
                                    boolean var21 = false;
                                    if (!(var20.getAlpha() <= 0.0F) && !(var20.getSize() <= 0.0F)) {
                                        INSTANCE.renderParticle(var1, var15, var20, var29, var8);
                                    }
                                }

                                Immediate var35 = var13;
                                Intrinsics.checkNotNull(var14);
                                RenderLayer var39 = var14;
                                boolean var43 = false;
                                var35.draw(var39);
                            }

                            Unit var32 = Unit.INSTANCE;
                        } catch (Throwable var26) {
                            var31 = var26;
                            throw var26;
                        } finally {
                            AutoCloseableKt.closeFinally(var30, var31);
                        }
                    }
                }
            }
        }
    }

    private final void renderCubeGlow(
            Render3DEvent var1,
            VertexConsumer var2,
            WorldParticlesModuleWorldParticle var3,
            Vec3d var4,
            Color var5) {
        int var6 = RangesKt.coerceIn((int) (var3.getAlpha() * 0.19F * 255.0F), 0, 255);
        if (var6 > 0) {
            float var7 = var3.getSize() * 3.1F;
            var1.getMatrices().push();
            var1.getMatrices()
                    .translate(
                            var3.getPosition().x - var4.x,
                            var3.getPosition().y - var4.y,
                            var3.getPosition().z - var4.z);
            MatrixStack var10000 = var1.getMatrices();
            GameRenderer var10001 = MinecraftAccess.getMc().gameRenderer;
            Intrinsics.checkNotNullExpressionValue(var10001, "gameRenderer");
            var10000.multiply((Quaternionfc) EntityUtils.getCamera(var10001).getRotation());
            Entry var9 = var1.getMatrices().peek();
            Intrinsics.checkNotNullExpressionValue(var9, "last(...)");
            Entry var8 = var9;
            var2.vertex(var8, -var7, var7, 0.0F)
                    .color(var5.getRed(), var5.getGreen(), var5.getBlue(), var6)
                    .texture(0.0F, 0.0F);
            var2.vertex(var8, var7, var7, 0.0F)
                    .color(var5.getRed(), var5.getGreen(), var5.getBlue(), var6)
                    .texture(1.0F, 0.0F);
            var2.vertex(var8, var7, -var7, 0.0F)
                    .color(var5.getRed(), var5.getGreen(), var5.getBlue(), var6)
                    .texture(1.0F, 1.0F);
            var2.vertex(var8, -var7, -var7, 0.0F)
                    .color(var5.getRed(), var5.getGreen(), var5.getBlue(), var6)
                    .texture(0.0F, 1.0F);
            var1.getMatrices().pop();
        }
    }

    private final void renderCubeOutline(
            Render3DEvent var1,
            VertexConsumer var2,
            WorldParticlesModuleWorldParticle var3,
            Vec3d var4,
            Color var5,
            float var6,
            float var7,
            float var8) {
        int var9 = RangesKt.coerceIn((int) (var3.getAlpha() * var7 * 255.0F), 0, 255);
        if (var9 > 0) {
            float var10 = var3.getSize() * 0.78F * var6;
            float var11 = (float) var3.getDriftPhase();
            var1.getMatrices().push();
            var1.getMatrices()
                    .translate(
                            var3.getPosition().x - var4.x,
                            var3.getPosition().y - var4.y,
                            var3.getPosition().z - var4.z);
            var1.getMatrices()
                    .multiply(
                            (Quaternionfc)
                                    RotationAxis.POSITIVE_Y.rotation(var3.getRotation() + var11));
            var1.getMatrices()
                    .multiply(
                            (Quaternionfc)
                                    RotationAxis.POSITIVE_X.rotation(
                                            var3.getRotation() * 0.68F + var11 * 0.57F));
            var1.getMatrices()
                    .multiply(
                            (Quaternionfc)
                                    RotationAxis.POSITIVE_Z.rotation(
                                            var3.getRotation() * 0.43F - var11 * 0.31F));
            Entry var10002 = var1.getMatrices().peek();
            Intrinsics.checkNotNullExpressionValue(var10002, "last(...)");
            this.emitCubeOutline(
                    var2,
                    var10002,
                    var10,
                    var5.getRed(),
                    var5.getGreen(),
                    var5.getBlue(),
                    var9,
                    var8);
            var1.getMatrices().pop();
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void renderCubeOutline$default(
            WorldParticlesModule worldParticlesModule,
            Render3DEvent render3DEvent,
            VertexConsumer vertexConsumer,
            WorldParticlesModuleWorldParticle worldParticlesModuleWorldParticle,
            Vec3d vec3d,
            Color color,
            float f,
            float f2,
            float f3,
            int n,
            Object object) {
        if ((n & 0x20) != 0) {
            f = 1.0f;
        }
        if ((n & 0x40) != 0) {
            f2 = 1.0f;
        }
        if ((n & 0x80) != 0) {
            f3 = 1.35f;
        }
        worldParticlesModule.renderCubeOutline(
                render3DEvent,
                vertexConsumer,
                worldParticlesModuleWorldParticle,
                vec3d,
                color,
                f,
                f2,
                f3);
    }

    static {
        INSTANCE = new WorldParticlesModule();
        WorldParticlesModule var10000 = INSTANCE;
        String var10001 = "Режим";
        String[] var0 = new String[] {"Частицы", "Кубы 3D"};
        List var10002 = CollectionsKt.listOf(var0);
        String var10004 = "renderMode";
        var0 = new String[] {"particles", "cubes"};
        renderMode =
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
        var10001 = "Стиль";
        var0 =
                new String[] {
                    "Доллар", "Свечение", "Сердце", "Молния", "Точка", "Снежинка", "Звезда", "Руб"
                };
        var10002 = CollectionsKt.listOf(var0);
        var10004 = "particleType";
        var0 =
                new String[] {
                    "dollar", "glow", "heart", "lightning", "dot", "snowflake", "star", "ruble"
                };
        particleType =
                ClientModule.mode$default(
                                var10000,
                                var10001,
                                var10002,
                                0,
                                var10004,
                                CollectionsKt.listOf(var0),
                                4,
                                null)
                        .setVisible(WorldParticlesModule::particleType$lambda$0);
        var10000 = INSTANCE;
        var10001 = "Цвет";
        Color var10 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        spawnCount = INSTANCE.slider("Количество", 15.0F, 1.0F, 30.0F, 1.0F, "spawnCount");
        useClientColor = INSTANCE.booleanSetting("Цвет клиента", true, "useClientColor");
        particleColor =
                var10000.color(var10001, var10, "particleColor")
                        .setVisible(WorldParticlesModule::particleColor$lambda$0);
        Identifier var6 = Identifier.of("rain", "textures/world/particles/glow.png");
        Intrinsics.checkNotNullExpressionValue(var6, "fromNamespaceAndPath(...)");
        cubeGlowTexture = var6;
        particles = new ArrayList();
    }
}
