package kotakbaz.rain.render.entity;

import kotakbaz.rain.module.modules.render.predicts.ProjectileLaunch;
import kotakbaz.rain.module.modules.render.predicts.TrajectoryImpact;
import kotakbaz.rain.module.modules.render.predicts.TrajectoryPrediction;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;

public final class TrajectoryPredictor {
    private static final double SEARCH_MARGIN = 1.0;
    private static final int MAX_STEPS = 240;
    private static final double WORLD_HEIGHT_PADDING = 16.0;
    @NotNull public static final TrajectoryPredictor INSTANCE;

    @NotNull
    public final TrajectoryPrediction predict(
            @NotNull ClientWorld clientWorld,
            @NotNull PlayerEntity playerEntity,
            @NotNull ProjectileLaunch projectileLaunch) {
        Intrinsics.checkNotNullParameter(clientWorld, "world");
        Intrinsics.checkNotNullParameter(playerEntity, "shooter");
        Intrinsics.checkNotNullParameter(projectileLaunch, "launch");
        ArrayList arrayList = new ArrayList(241);
        Object object = null;
        object = projectileLaunch.getOrigin();
        Object object2 = null;
        object2 = this.initialVelocity(projectileLaunch);
        ((Collection) arrayList).add(object);
        int n = 240;
        for (int i = 0; i < n; ++i) {
            Object object3;
            int n2 = i;
            boolean bl = false;
            FluidState fluidState =
                    clientWorld.getFluidState(BlockPos.ofFloored((Position) object));
            Intrinsics.checkNotNullExpressionValue(fluidState, "getFluidState(...)");
            Object object4 = fluidState;
            TagKey<Fluid> tagKey = FluidTags.WATER;
            Intrinsics.checkNotNullExpressionValue(tagKey, "WATER");
            Object object5 = tagKey;
            boolean bl2 = false;
            boolean bl3 = ((FluidState) object4).isIn((TagKey<Fluid>) object5);
            object5 =
                    bl3
                            ? ((Vec3d) object2)
                                    .multiply(projectileLaunch.getProjectile().getWaterDrag())
                            : object2;
            Intrinsics.checkNotNull(object5);
            object4 = object5;
            Vec3d vec3d = ((Vec3d) object).add((Vec3d) object4);
            Intrinsics.checkNotNullExpressionValue(vec3d, "add(...)");
            object5 = vec3d;
            TrajectoryImpact trajectoryImpact =
                    INSTANCE.findCollision(
                            clientWorld, playerEntity, (Vec3d) object, (Vec3d) object5);
            if (trajectoryImpact != null) {
                ((Collection) arrayList).add(trajectoryImpact.getPosition());
                return new TrajectoryPrediction(arrayList, trajectoryImpact);
            }
            object = object5;
            ((Collection) arrayList).add(object);
            if (INSTANCE.isOutsideWorld(clientWorld, (Vec3d) object)) {
                return new TrajectoryPrediction(
                        arrayList,
                        new TrajectoryImpact(
                                TrajectoryImpactType.LIMIT, (Vec3d) object, null, 4, null));
            }
            if (bl3) {
                object3 = object4;
            } else {
                Vec3d vec3d2 =
                        ((Vec3d) object2).multiply(projectileLaunch.getProjectile().getAirDrag());
                object3 = vec3d2;
                Intrinsics.checkNotNullExpressionValue(vec3d2, "scale(...)");
            }
            object2 = object3;
            Vec3d vec3d3 =
                    ((Vec3d) object2).add(0.0, -projectileLaunch.getProjectile().getGravity(), 0.0);
            Intrinsics.checkNotNullExpressionValue(vec3d3, "add(...)");
            object2 = vec3d3;
        }
        return new TrajectoryPrediction(
                arrayList,
                new TrajectoryImpact(
                        TrajectoryImpactType.LIMIT,
                        (Vec3d) CollectionsKt.last(arrayList),
                        null,
                        4,
                        null));
    }

    private final boolean isOutsideWorld(ClientWorld clientWorld, Vec3d vec3d) {
        return vec3d.y < (double) EntityUtils.getBottomY(clientWorld) - 16.0
                || vec3d.y > (double) EntityUtils.getTopYInclusive(clientWorld) + 16.0;
    }

    private final TrajectoryImpact findCollision(
            ClientWorld clientWorld, PlayerEntity playerEntity, Vec3d vec3d, Vec3d vec3d2) {
        Vec3d vec3d3;
        ClientWorld raycastWorld = clientWorld;
        Object object2 =
                new RaycastContext(
                        vec3d,
                        vec3d2,
                        RaycastContext.ShapeType.COLLIDER,
                        RaycastContext.FluidHandling.NONE,
                        playerEntity);
        boolean bl = false;
        BlockHitResult blockHitResult = raycastWorld.raycast((RaycastContext) object2);
        Intrinsics.checkNotNullExpressionValue(blockHitResult, "clip(...)");
        BlockHitResult blockHitResult2 = blockHitResult;
        if (blockHitResult2.getType() == HitResult.Type.MISS) {
            vec3d3 = vec3d2;
        } else {
            Vec3d vec3d4 = blockHitResult2.getPos();
            vec3d3 = vec3d4;
            Intrinsics.checkNotNullExpressionValue(vec3d4, "getLocation(...)");
        }
        Object object = vec3d3;
        Box box = new Box(vec3d, (Vec3d) object).expand(1.0);
        Intrinsics.checkNotNullExpressionValue(box, "inflate(...)");
        object2 = box;
        double d = vec3d.squaredDistanceTo((Vec3d) object);
        EntityHitResult entityHitResult =
                ProjectileUtil.raycast(
                        playerEntity,
                        vec3d,
                        (Vec3d) object,
                        (Box) object2,
                        arg_0 -> TrajectoryPredictor.findCollision$lambda$0(playerEntity, arg_0),
                        d);
        if (entityHitResult != null) {
            Vec3d vec3d5 = entityHitResult.getPos();
            Intrinsics.checkNotNullExpressionValue(vec3d5, "getLocation(...)");
            Entity entity = entityHitResult.getEntity();
            Intrinsics.checkNotNull(
                    entity,
                    "null cannot be cast to non-null type net.minecraft.world.entity.LivingEntity");
            return new TrajectoryImpact(TrajectoryImpactType.ENTITY, vec3d5, (LivingEntity) entity);
        }
        if (blockHitResult2.getType() != HitResult.Type.MISS) {
            Vec3d vec3d6 = blockHitResult2.getPos();
            Intrinsics.checkNotNullExpressionValue(vec3d6, "getLocation(...)");
            return new TrajectoryImpact(TrajectoryImpactType.BLOCK, vec3d6, null, 4, null);
        }
        return null;
    }

    private TrajectoryPredictor() {
        super();
    }

    private final boolean isValidTarget(PlayerEntity playerEntity, Entity entity) {
        LivingEntity livingEntity = entity instanceof LivingEntity ? (LivingEntity) entity : null;
        if (livingEntity == null) {
            return false;
        }
        LivingEntity livingEntity2 = livingEntity;
        if (livingEntity2 == playerEntity
                || livingEntity2.isRemoved()
                || !livingEntity2.isAlive()) {
            return false;
        }
        if (!livingEntity2.canBeHitByProjectile()) {
            return false;
        }
        if (livingEntity2.isConnectedThroughVehicle(playerEntity)) {
            return false;
        }
        return !(livingEntity2 instanceof PlayerEntity)
                || playerEntity.shouldDamagePlayer((PlayerEntity) livingEntity2);
    }

    private final Vec3d initialVelocity(ProjectileLaunch projectileLaunch) {
        Vec3d vec3d =
                projectileLaunch.getDirection().normalize().multiply(projectileLaunch.getSpeed());
        Intrinsics.checkNotNullExpressionValue(vec3d, "scale(...)");
        Vec3d vec3d2 = vec3d;
        if (!projectileLaunch.getProjectile().getInheritsShooterMovement()) {
            return vec3d2;
        }
        Vec3d vec3d3 =
                vec3d2.add(
                        projectileLaunch.getInheritedMovement().x,
                        projectileLaunch.getInheritedMovement().y,
                        projectileLaunch.getInheritedMovement().z);
        Intrinsics.checkNotNullExpressionValue(vec3d3, "add(...)");
        vec3d2 = vec3d3;
        return vec3d2;
    }

    private static final boolean findCollision$lambda$0(PlayerEntity playerEntity, Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return INSTANCE.isValidTarget(playerEntity, entity);
    }

    static {
        INSTANCE = new TrajectoryPredictor();
    }
}
