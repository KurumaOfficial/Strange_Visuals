package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.World;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionfc;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class HitParticlesModule extends ClientModule {
    private static final double MAX_CATCH_UP_TIME = 0.12;
    @NotNull private static final SliderSetting size;
    private static final double SURFACE_FRICTION = 0.74;
    private static final double MAX_PHYSICS_STEP = 0.008333333333333333;
    @NotNull private static final SliderSetting lifeTime;
    @NotNull private static final ModeSetting particleType;
    private static final double GROUND_DRAG = 5.5;
    private static final double NANOS_PER_SECOND = 1.0E9;
    @NotNull private static final ColorSetting particleColor;
    private static final double SIZE_POP_PORTION = 0.16;
    @NotNull private static final SliderSetting count;
    private static final double SETTLE_FRICTION = 0.72;
    private static final double IMPACT_PULSE_DECAY = 9.0;
    private static final int MAX_PARTICLES = 800;
    @NotNull private static final BooleanSetting useClientColor;
    @NotNull private static final ModeSetting physicsMode;
    private static final int RANDOM_MODE_INDEX;
    private static final double ANGLE_JITTER = 0.09;
    private static final int TEXTURE_BUFFER_SIZE = 131072;
    private static final int FALLBACK_BUFFER_SIZE = 1024;
    @NotNull public static final HitParticlesModule INSTANCE;
    @Nullable private static HitParticlesModuleParticleRenderResources renderResources;
    private static final double MIN_BOUNCE_SPEED = 0.24;
    private static final int MAX_BOUNCES = 4;
    private static final float FULL_STEP_IMPACT_DECAY;
    @NotNull private static final List<Identifier> PARTICLE_TEXTURES;
    @NotNull private static final ArrayList<HitParticlesModuleBurstParticle> particles;
    @NotNull private static final SliderSetting gravity;
    private static final float FULL_STEP_ROTATION_DECAY;
    private static final double ROTATION_DRAG = 0.55;
    private static final int BOUNCE_MODE_INDEX = 1;
    private static final double FULL_STEP_GROUND_DRAG;
    private static final double GOLDEN_ANGLE;
    private static final double COLLISION_EPSILON = 0.012;
    private static final double APPEAR_PORTION = 0.1;
    @NotNull private static final SliderSetting speed;

    private final double smoothStep(double var1) {
        return var1 * var1 * (3.0 - 2.0 * var1);
    }

    private static final boolean particleColor$lambda$0() {
        return !(Boolean) useClientColor.getValue() || !InterfaceModule.INSTANCE.isEnabled();
    }

    private final void simulateFreeParticle(HitParticlesModuleBurstParticle var1, double var2) {
        double var4 = this.dragFactor(var1, var2);
        var1.setVelocityX(var1.getVelocityX() * var4);
        var1.setVelocityY((var1.getVelocityY() - var1.getGravity() * var2) * var4);
        var1.setVelocityZ(var1.getVelocityZ() * var4);
        var1.setPositionX(var1.getPositionX() + var1.getVelocityX() * var2);
        var1.setPositionY(var1.getPositionY() + var1.getVelocityY() * var2);
        var1.setPositionZ(var1.getPositionZ() + var1.getVelocityZ() * var2);
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    // $VF: Unable to simplify switch on enum

    private final HitParticlesModuleSpawnMotion createSpawnMotion(
            HitParticlesModuleParticlePhysics var1, int var2, int var3, double var4, double var6) {
        double var8 = var4 + var2 * GOLDEN_ANGLE + Random.Default.nextDouble(-0.09, 0.09);

        return switch (var1) {
            case EXPLOSION -> {
                double var17 = 1.0 - 2.0 * ((var2 + 0.5) / var3);
                double var18 = Math.sqrt(RangesKt.coerceAtLeast(1.0 - var17 * var17, 0.0));
                Vec3d var20 =
                        new Vec3d(Math.cos(var8) * var18, var17, Math.sin(var8) * var18)
                                .normalize();
                Intrinsics.checkNotNullExpressionValue(var20, "normalize(...)");
                Vec3d var19 = var20;
                double var15 = Random.Default.nextDouble(1.5, 2.25) * var6;
                Vec3d var10003 = var19.multiply(var15).add(0.0, 0.12 * var6, 0.0);
                Intrinsics.checkNotNullExpressionValue(var10003, "add(...)");
                yield new HitParticlesModuleSpawnMotion(
                        var19,
                        var10003,
                        Random.Default.nextDouble(1.15, 1.65),
                        0.0,
                        0.88F,
                        0.48,
                        0.58,
                        0.0,
                        (float) Random.Default.nextDouble(-8.0, 8.0));
            }
            case BOUNCE -> {
                double var10 = Random.Default.nextDouble(0.48, 1.05) * var6;
                double var12 = Random.Default.nextDouble(0.9, 1.55) * var6;
                Vec3d var14 = new Vec3d(Math.cos(var8), 0.0, Math.sin(var8));
                Vec3d var10002 =
                        new Vec3d(Math.cos(var8) * 0.78, 0.62, Math.sin(var8) * 0.78).normalize();
                Intrinsics.checkNotNullExpressionValue(var10002, "normalize(...)");
                yield new HitParticlesModuleSpawnMotion(
                        var10002,
                        new Vec3d(var14.x * var12, var10, var14.z * var12),
                        Random.Default.nextDouble(0.14, 0.28),
                        2.2,
                        1.55F,
                        0.7,
                        0.24,
                        Random.Default.nextDouble(0.52, 0.68),
                        (float) Random.Default.nextDouble(-7.0, 7.0));
            }
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    private final double dragFactor(HitParticlesModuleBurstParticle var1, double var2) {
        return var2 == 0.008333333333333333
                ? var1.getFullStepDrag()
                : Math.exp(-var1.getDrag() * var2);
    }

    private HitParticlesModule() {
        super(
                "HitParticles",
                ModuleCategories.getRENDER(),
                "Частицы при попадании по цели",
                "HitParticlesModule");
    }

    private final double easeOutBack(double var1) {
        double var3 = var1 - 1.0;
        return 1.0 + 2.70158 * var3 * var3 * var3 + 1.70158 * var3 * var3;
    }

    public void onDisable() {
        particles.clear();
        if (renderResources != null) {
            renderResources.close();
        }

        renderResources = null;
    }

    public void onEnable() {
        particles.clear();
    }

    private final void simulateBouncingParticle(
            HitParticlesModuleBurstParticle var1,
            double var2,
            ClientWorld var4,
            PlayerEntity var5) {
        if (var1.getGrounded()) {
            double var37 =
                    var2 == 0.008333333333333333 ? FULL_STEP_GROUND_DRAG : Math.exp(-5.5 * var2);
            var1.setVelocityX(var1.getVelocityX() * var37);
            var1.setVelocityY(0.0);
            var1.setVelocityZ(var1.getVelocityZ() * var37);
            var1.setPositionX(var1.getPositionX() + var1.getVelocityX() * var2);
            var1.setPositionZ(var1.getPositionZ() + var1.getVelocityZ() * var2);
        } else {
            double var6 = this.dragFactor(var1, var2);
            var1.setVelocityX(var1.getVelocityX() * var6);
            var1.setVelocityY((var1.getVelocityY() - var1.getGravity() * var2) * var6);
            var1.setVelocityZ(var1.getVelocityZ() * var6);
            double var8 = var1.getPositionX() + var1.getVelocityX() * var2;
            double var10 = var1.getPositionY() + var1.getVelocityY() * var2;
            double var12 = var1.getPositionZ() + var1.getVelocityZ() * var2;
            Vec3d var14 = new Vec3d(var1.getPositionX(), var1.getPositionY(), var1.getPositionZ());
            Vec3d var15 = new Vec3d(var8, var10, var12);
            World var17 = (World) var4;
            RaycastContext var18 =
                    new RaycastContext(
                            var14, var15, ShapeType.COLLIDER, FluidHandling.NONE, (Entity) var5);
            boolean var19 = false;
            BlockHitResult var10000 = var17.raycast(var18);
            Intrinsics.checkNotNullExpressionValue(var10000, "clip(...)");
            BlockHitResult var16 = var10000;
            if (var16.getType() == Type.MISS) {
                var1.setPositionX(var8);
                var1.setPositionY(var10);
                var1.setPositionZ(var12);
            } else {
                Direction var41 = var16.getSide();
                Intrinsics.checkNotNullExpressionValue(var41, "getDirection(...)");
                Direction var38 = var41;
                double var39 = var38.getOffsetX();
                double var20 = var38.getOffsetY();
                double var22 = var38.getOffsetZ();
                double var24 =
                        var1.getVelocityX() * var39
                                + var1.getVelocityY() * var20
                                + var1.getVelocityZ() * var22;
                double var26 = Math.max(0.012, var1.getInitialSize() * 0.58);
                var1.setPositionX(var16.getPos().x + var39 * var26);
                var1.setPositionY(var16.getPos().y + var20 * var26);
                var1.setPositionZ(var16.getPos().z + var22 * var26);
                if (!(var24 >= 0.0)) {
                    double var28 = (var1.getVelocityX() - var39 * var24) * 0.74;
                    double var30 = (var1.getVelocityY() - var20 * var24) * 0.74;
                    double var32 = (var1.getVelocityZ() - var22 * var24) * 0.74;
                    double var34 = -var24 * var1.getRestitution();
                    int var36 = var1.getBounceCount();
                    var1.setBounceCount(var36 + 1);
                    var1.setImpactPulse(1.0F);
                    var1.setAngularVelocity(var1.getAngularVelocity() * -0.72F);
                    boolean var40 = var20 > 0.5;
                    if (!var40 || !(var34 < 0.24) && var1.getBounceCount() < 4) {
                        var1.setVelocityX(var28 + var39 * var34);
                        var1.setVelocityY(var30 + var20 * var34);
                        var1.setVelocityZ(var32 + var22 * var34);
                    } else {
                        var1.setVelocityX(var28 * 0.72);
                        var1.setVelocityY(0.0);
                        var1.setVelocityZ(var32 * 0.72);
                        var1.setGrounded(true);
                    }
                }
            }
        }
    }

    private final HitParticlesModuleParticleRenderResources renderResources() {
        HitParticlesModuleParticleRenderResources var10000 = renderResources;
        if (renderResources == null) {
            HitParticlesModuleParticleRenderResources var1 =
                    new HitParticlesModuleParticleRenderResources();
            HitParticlesModuleParticleRenderResources var2 = var1;
            boolean var3 = false;
            renderResources = var2;
            var10000 = var1;
        }

        return var10000;
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            if (MinecraftAccess.getMc().player != null && MinecraftAccess.getMc().world != null) {
                this.updateParticles();
                if (!particles.isEmpty()) {
                    GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
                    Intrinsics.checkNotNullExpressionValue(var10000, "gameRenderer");
                    Vec3d var2 = EntityUtils.getPos(EntityUtils.getCamera(var10000));
                    Color var3 = this.selectedColor();
                    HitParticlesModuleParticleRenderResources var4 = this.renderResources();
                    int var5 = 0;

                    for (int var6 = ((Collection) particles).size(); var5 < var6; var5++) {
                        Object var11 = particles.get(var5);
                        Intrinsics.checkNotNullExpressionValue(var11, "get(...)");
                        HitParticlesModuleBurstParticle var7 =
                                (HitParticlesModuleBurstParticle) var11;
                        if (!(var7.getAlpha() <= 0.0F) && !(var7.getCurrentSize() <= 0.0F)) {
                            RenderLayer var8 = var4.getLayers()[var7.getTextureIndex()];
                            VertexConsumer var10002 = var4.getConsumers().getBuffer(var8);
                            Intrinsics.checkNotNullExpressionValue(var10002, "getBuffer(...)");
                            this.renderParticle(var1, var10002, var7, var2, var3);
                        }
                    }

                    Immediate var9 = var4.getConsumers();
                    boolean var10 = false;
                    var9.draw();
                }
            }
        }
    }

    private final void updateParticles() {
        long var1 = System.nanoTime();
        ClientWorld var10000 = MinecraftAccess.getMc().world;
        if (var10000 != null) {
            ClientWorld var3 = var10000;
            ClientPlayerEntity var25 = MinecraftAccess.getMc().player;
            if (var25 != null) {
                ClientPlayerEntity var4 = var25;
                int var5 = 0;
                int var6 = 0;

                for (int var7 = ((Collection) particles).size(); var6 < var7; var6++) {
                    Object var26 = particles.get(var6);
                    Intrinsics.checkNotNullExpressionValue(var26, "get(...)");
                    HitParticlesModuleBurstParticle var8 = (HitParticlesModuleBurstParticle) var26;
                    long var9 = RangesKt.coerceAtLeast(var1 - var8.getSpawnedAtNanos(), 0L);
                    if (var9 < var8.getLifeTimeNanos()) {
                        if (var5 != var6) {
                            particles.set(var5, var8);
                        }

                        var5++;
                        double var11 =
                                RangesKt.coerceIn(
                                        (double) var9 / var8.getLifeTimeNanos(), 0.0, 1.0);
                        double var13 =
                                RangesKt.coerceAtMost(
                                        RangesKt.coerceAtLeast(
                                                        var1 - var8.getLastUpdatedAtNanos(), 0L)
                                                / 1.0E9,
                                        0.12);
                        var8.setLastUpdatedAtNanos(var1);
                        this.simulateParticle(var8, var13, var3, (PlayerEntity) var4);
                        double var15 = this.smoothStep(RangesKt.coerceIn(var11 / 0.1, 0.0, 1.0));
                        double var17 =
                                this.smoothStep(
                                        RangesKt.coerceIn(
                                                (var11 - var8.getFadeStart())
                                                        / (1.0 - var8.getFadeStart()),
                                                0.0,
                                                1.0));
                        double var19 = this.easeOutBack(RangesKt.coerceIn(var11 / 0.16, 0.0, 1.0));
                        double var21 = 1.0 - var11 * var8.getShrinkAmount();
                        double var23 = 1.0 + var8.getImpactPulse() * 0.16;
                        var8.setAlpha(
                                RangesKt.coerceIn((float) (var15 * (1.0 - var17)), 0.0F, 1.0F));
                        var8.setCurrentSize(
                                RangesKt.coerceAtLeast(
                                        (float) (var8.getInitialSize() * var19 * var21 * var23),
                                        0.0F));
                    }
                }

                if (var5 < particles.size()) {
                    particles.subList(var5, particles.size()).clear();
                }
            }
        }
    }

    private final int selectedTextureIndex() {
        return particleType.getSelectedIndex() == RANDOM_MODE_INDEX
                ? Random.Default.nextInt(PARTICLE_TEXTURES.size())
                : RangesKt.coerceIn(
                        particleType.getSelectedIndex(),
                        0,
                        CollectionsKt.getLastIndex(PARTICLE_TEXTURES));
    }

    private final Color selectedColor() {
        return useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) particleColor.getValue();
    }

    private final void renderParticle(
            Render3DEvent var1,
            VertexConsumer var2,
            HitParticlesModuleBurstParticle var3,
            Vec3d var4,
            Color var5) {
        int var6 = RangesKt.coerceIn((int) (255.0F * var3.getAlpha()), 0, 255);
        float var7 = var3.getCurrentSize();
        var1.getMatrices().push();
        var1.getMatrices()
                .translate(
                        var3.getPositionX() - var4.x,
                        var3.getPositionY() - var4.y,
                        var3.getPositionZ() - var4.z);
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

    private static final boolean gravity$lambda$0() {
        return physicsMode.getSelectedIndex() == 1;
    }

    private final long secondsToNanos(float var1) {
        return (long) (RangesKt.coerceAtLeast(var1, 0.01F) * (float) 1000000000L);
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            if (MinecraftAccess.getMc().player != null && MinecraftAccess.getMc().world != null) {
                Entity var2 = var1.getEntity();
                HitResult var4 = MinecraftAccess.getMc().crosshairTarget;
                Vec3d var10000;
                if (var4 instanceof EntityHitResult) {
                    if (Intrinsics.areEqual(((EntityHitResult) var4).getEntity(), var2)) {
                        var10000 = EntityUtils.getPos(var4);
                    } else {
                        Vec3d var5 =
                                EntityUtils.getPos(var2)
                                        .add(0.0, EntityUtils.getHeight(var2) * 0.5, 0.0);
                        Intrinsics.checkNotNull(var5);
                        var10000 = var5;
                    }
                } else {
                    var10000 =
                            EntityUtils.getPos(var2)
                                    .add(0.0, EntityUtils.getHeight(var2) * 0.5, 0.0);
                    Intrinsics.checkNotNullExpressionValue(var10000, "add(...)");
                }

                Vec3d var3 = var10000;
                long var18 = System.nanoTime();
                double var6 = ((Number) speed.getValue()).floatValue();
                HitParticlesModuleParticlePhysics var8 =
                        (HitParticlesModuleParticlePhysics)
                                HitParticlesModuleParticlePhysics.getEntries()
                                        .get(
                                                RangesKt.coerceIn(
                                                        physicsMode.getSelectedIndex(),
                                                        0,
                                                        CollectionsKt.getLastIndex(
                                                                (List)
                                                                        HitParticlesModuleParticlePhysics
                                                                                .getEntries())));
                byte var10 = 1;
                int var11 = (int) ((Number) count.getValue()).floatValue();
                int var9 = Math.max(var10, var11);
                double var19 = Random.Default.nextDouble(0.0, Math.PI * 2);

                for (int var12 = 0; var12 < var9; var12++) {
                    int var13 = var12;
                    boolean var14 = false;
                    HitParticlesModuleSpawnMotion var15 =
                            INSTANCE.createSpawnMotion(var8, var13, var9, var19, var6);
                    var10000 =
                            var3.add(
                                            var15.getDirection()
                                                    .multiply(
                                                            Random.Default.nextDouble(0.035, 0.12)))
                                    .add(
                                            Random.Default.nextDouble(-0.025, 0.025),
                                            Random.Default.nextDouble(-0.02, 0.025),
                                            Random.Default.nextDouble(-0.025, 0.025));
                    Intrinsics.checkNotNullExpressionValue(var10000, "add(...)");
                    Vec3d var16 = var10000;
                    float var17 =
                            ((Number) lifeTime.getValue()).floatValue()
                                    * var15.getLifeTimeMultiplier()
                                    * (float) Random.Default.nextDouble(0.88, 1.12);
                    particles.add(
                            new HitParticlesModuleBurstParticle(
                                    var8,
                                    var18,
                                    var18,
                                    INSTANCE.secondsToNanos(var17),
                                    ((Number) size.getValue()).floatValue()
                                            * (float) Random.Default.nextDouble(0.82, 1.18),
                                    INSTANCE.selectedTextureIndex(),
                                    var15.getDrag(),
                                    ((Number) gravity.getValue()).floatValue()
                                            * var15.getGravityMultiplier()
                                            * Random.Default.nextDouble(0.92, 1.08),
                                    var15.getAngularVelocity(),
                                    var15.getFadeStart(),
                                    var15.getShrinkAmount(),
                                    var15.getRestitution(),
                                    var16.x,
                                    var16.y,
                                    var16.z,
                                    var15.getVelocity().x,
                                    var15.getVelocity().y,
                                    var15.getVelocity().z,
                                    Math.exp(-var15.getDrag() * 0.008333333333333333),
                                    0.0F,
                                    Random.Default.nextFloat() * (float) Math.PI * 2.0F,
                                    0.0F,
                                    0.0F,
                                    0,
                                    false,
                                    31981568,
                                    null));
                }

                if (particles.size() > 800) {
                    particles.subList(0, particles.size() - 800).clear();
                }
            }
        }
    }

    // $VF: Unable to simplify switch on enum

    private final void simulateParticle(
            HitParticlesModuleBurstParticle var1,
            double var2,
            ClientWorld var4,
            PlayerEntity var5) {
        double var6 = var2;

        while (var6 > 0.0) {
            double var8 = Math.min(var6, 0.008333333333333333);
            switch (var1.getPhysics()) {
                case EXPLOSION:
                    this.simulateFreeParticle(var1, var8);
                    break;
                case BOUNCE:
                    this.simulateBouncingParticle(var1, var8, var4, var5);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }

            var1.setRotation(var1.getRotation() + var1.getAngularVelocity() * (float) var8);
            boolean var10 = var8 == 0.008333333333333333;
            var1.setAngularVelocity(
                    var1.getAngularVelocity()
                            * (var10 ? FULL_STEP_ROTATION_DECAY : (float) Math.exp(-0.55 * var8)));
            var1.setImpactPulse(
                    var1.getImpactPulse()
                            * (var10 ? FULL_STEP_IMPACT_DECAY : (float) Math.exp(-9.0 * var8)));
            var6 -= var8;
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public static final /* synthetic */ List access$getPARTICLE_TEXTURES$p() {
        return PARTICLE_TEXTURES;
    }

    static {
        INSTANCE = new HitParticlesModule();
        HitParticlesModule var10000 = INSTANCE;
        String var10001 = "Цвет";
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        useClientColor =
                HitParticlesModule.INSTANCE
                        .booleanSetting("Цвет клиента", true, "useClientColor")
                        .setVisible(HitParticlesModule::useClientColor$lambda$0);
        particleColor =
                var10000.color(var10001, var10002, "particleColor")
                        .setVisible(HitParticlesModule::particleColor$lambda$0);
        var10000 = INSTANCE;
        var10001 = "Физика";
        String[] var0 = new String[] {"Взрыв", "Отскоки"};
        List var20 = CollectionsKt.listOf(var0);
        String var10004 = "physicsMode";
        var0 = new String[] {"burst", "bounce"};
        physicsMode = var10000.mode(var10001, var20, 0, var10004, CollectionsKt.listOf(var0));
        var10000 = INSTANCE;
        var10001 = "Стиль";
        var0 =
                new String[] {
                    "Доллар",
                    "Свечение",
                    "Сердце",
                    "Молния",
                    "Точка",
                    "Снежинка",
                    "Звезда",
                    "Руб",
                    "Рандом"
                };
        List var21 = CollectionsKt.listOf(var0);
        var10004 = "particleType";
        var0 =
                new String[] {
                    "dollar",
                    "glow",
                    "heart",
                    "lightning",
                    "dot",
                    "snowflake",
                    "star",
                    "ruble",
                    "random"
                };
        particleType = var10000.mode(var10001, var21, 1, var10004, CollectionsKt.listOf(var0));
        var0 =
                new String[] {
                    "dollar.png",
                    "glow.png",
                    "heart.png",
                    "lightning.png",
                    "point.png",
                    "snowflake.png",
                    "star.png",
                    "starnew.png"
                };
        var0 = var0;
        boolean var1 = false;
        String[] var2 = var0;
        Collection var3 = (Collection) (new ArrayList(var0.length));
        boolean var4 = false;
        int var5 = 0;
        for (int var6 = var2.length; var5 < var6; var5++) {
            String var7 = var2[var5];
            String var8 = var7;
            Collection var10 = var3;
            boolean var9 = false;
            var10.add(Identifier.of("rain", var8 + ""));
        }
        count = HitParticlesModule.INSTANCE.slider("Количество", 20.0F, 1.0F, 40.0F, 1.0F, "count");
        size = HitParticlesModule.INSTANCE.slider("Размер", 0.15F, 0.1F, 0.25F, 0.01F, "size");
        speed = INSTANCE.slider("Сила разлёта", 1.5F, 0.6F, 2.0F, 0.05F, "Скорость");
        gravity =
                INSTANCE.slider("Гравитация", 4.0F, 0.0F, 4.0F, 0.1F, "gravity")
                        .setVisible(HitParticlesModule::gravity$lambda$0);
        lifeTime =
                HitParticlesModule.INSTANCE.slider(
                        "Время жизни", 0.8F, 0.5F, 2.0F, 0.05F, "lifeTime");
        particles = new ArrayList();
        FULL_STEP_ROTATION_DECAY = (float) Math.exp(-0.004583333333333333);
        FULL_STEP_IMPACT_DECAY = (float) Math.exp(-0.075);
        FULL_STEP_GROUND_DRAG = Math.exp(-0.04583333333333333);
        GOLDEN_ANGLE = Math.PI * (3.0 - Math.sqrt(5.0));
        PARTICLE_TEXTURES = (List<Identifier>) var3;
        RANDOM_MODE_INDEX = PARTICLE_TEXTURES.size();
    }
}
