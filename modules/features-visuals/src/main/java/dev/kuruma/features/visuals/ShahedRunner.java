package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

/**
 * The target of the drone scene does not fall dead: it runs (ADR-0493). Its body is left out of the world pass while it
 * is dying, and a copy of it, as it looked when it was hit (armour, held items, skin), stands a moment, turns away from
 * the drone coming in and runs, picks up speed in panic after the blast behind it, and is gone in a puff of dust a couple
 * of seconds later. The path follows the ground, steps up half blocks, and turns aside from walls and drops; it is worked
 * out once when the scene starts, so a frame only reads it. Numbers are this client's own. Render thread.
 */
final class ShahedRunner {

    /** Seconds it stands before it turns, and seconds the turn takes. */
    static final float STARTLE = 0.2f;
    static final float TURN = 0.35f;
    /** Blocks a second until the hit, and after it. */
    static final float RUN_SPEED = 3.0f;
    static final float PANIC_SPEED = 4.6f;
    /** Blocks a second squared, to either speed. */
    static final float ACCELERATION = 6.0f;
    /** Scene seconds after which it is gone. */
    static final float GONE = ShahedRig.HIT + 2.2f;
    /** The farthest it gets, in blocks. */
    static final float MAX_REACH = 17.0f;
    /** A path shorter than this is tried in another direction. */
    static final float WANTED_REACH = 8.0f;
    private static final float STEP = 0.25f;
    private static final int SAMPLES = (int) (MAX_REACH / STEP) + 1;
    private static final float STEP_UP = 0.6f;
    private static final float DROP = 3.0f;
    /** Degrees off the straight way from the drone that are tried, in order, when that way is short. */
    private static final float[] TURNS = {0.0f, 35.0f, -35.0f, 70.0f, -70.0f, 110.0f, -110.0f};

    /** The dying entity whose body this copy stands in for. */
    final LivingEntity body;
    private final LivingEntityRenderState state;
    private final double startX;
    private final double startY;
    private final double startZ;
    private final float dirX;
    private final float dirZ;
    private final float startYaw;
    private final float fleeYaw;
    private final float reach;
    private final float[] heights;
    private final float startAge;
    private final float startWalk;
    private final BlockPos.MutableBlockPos lightAt = new BlockPos.MutableBlockPos();
    private double x;
    private double y;
    private double z;
    private boolean gone;

    private ShahedRunner(LivingEntity body, LivingEntityRenderState state, float fleeYaw, float dirX, float dirZ, float reach,
                         float[] heights) {
        this.body = body;
        this.state = state;
        this.startX = body.getX();
        this.startY = body.getY();
        this.startZ = body.getZ();
        this.dirX = dirX;
        this.dirZ = dirZ;
        this.startYaw = body.yBodyRot;
        this.fleeYaw = fleeYaw;
        this.reach = reach;
        this.heights = heights;
        this.startAge = state.ageInTicks;
        this.startWalk = state.walkAnimationPos;
        this.x = startX;
        this.y = startY;
        this.z = startZ;
        // the copy is alive: no fall, no red flash, no name or leash, no fire, and no shadow left where it died
        state.deathTime = 0.0f;
        state.hasRedOverlay = false;
        state.nameTag = null;
        state.leashStates = null;
        state.displayFireAnimation = false;
        state.outlineColor = 0;
        state.shadowRadius = 0.0f;
        state.shadowPieces.clear();
        state.xRot = 0.0f;
    }

    /**
     * The copy of {@code body} that runs from a drone coming in along {@code headingX, headingZ} (the unit way from the
     * point of the hit to where the drone starts), or null when the body's look cannot be taken.
     */
    static ShahedRunner of(ClientLevel level, LivingEntity body, float headingX, float headingZ) {
        EntityRenderState extracted = Minecraft.getInstance().getEntityRenderDispatcher().extractEntity(body, 1.0f);
        if (!(extracted instanceof LivingEntityRenderState living)) {
            return null;
        }
        float away = yaw(-headingX, -headingZ);
        float height = Math.max(0.5f, body.getBbHeight());
        float[] best = null;
        float bestReach = -1.0f;
        float bestYaw = away;
        for (float turn : TURNS) {
            float yaw = away + turn;
            float[] heights = new float[SAMPLES];
            float length = path(level, body.getX(), body.getY(), body.getZ(), dirX(yaw), dirZ(yaw), height, heights);
            if (length > bestReach) {
                best = heights;
                bestReach = length;
                bestYaw = yaw;
            }
            if (length >= WANTED_REACH) {
                break;
            }
        }
        return new ShahedRunner(body, living, bestYaw, dirX(bestYaw), dirZ(bestYaw), bestReach, best);
    }

    /** The game's yaw, in degrees, of a horizontal direction: 0 faces +z, 90 faces -x. */
    static float yaw(float dx, float dz) {
        return (float) Math.toDegrees(Math.atan2(-dx, dz));
    }

    static float dirX(float yaw) {
        return -Mth.sin(yaw * Mth.DEG_TO_RAD);
    }

    static float dirZ(float yaw) {
        return Mth.cos(yaw * Mth.DEG_TO_RAD);
    }

    /**
     * Walks the ground from the start along the direction in steps of a quarter block and writes the ground's height over
     * the start's at each step to {@code heights}; returns how far it gets before a wall, a drop or the end.
     */
    private static float path(ClientLevel level, double x, double y, double z, float dx, float dz, float height,
                              float[] heights) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        double ground = y;
        heights[0] = 0.0f;
        int last = 0;
        for (int i = 1; i < SAMPLES; i++) {
            double px = x + dx * i * STEP;
            double pz = z + dz * i * STEP;
            double next = SceneGround.groundY(level, px, ground + STEP_UP, pz);
            if (next - ground > STEP_UP || ground - next > DROP || blocked(level, pos, px, next, pz, height)) {
                break;
            }
            ground = next;
            heights[i] = (float) (ground - y);
            last = i;
        }
        for (int i = last + 1; i < SAMPLES; i++) {
            heights[i] = heights[last];
        }
        return last * STEP;
    }

    /** Whether a block stands in the body's way at its feet, its middle or its head. */
    private static boolean blocked(ClientLevel level, BlockPos.MutableBlockPos pos, double x, double ground, double z,
                                   float height) {
        for (float up = 0.3f; up < height; up += 0.9f) {
            pos.set(x, ground + up, z);
            if (!level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /** Blocks run by scene second {@code t} with no wall in the way. */
    static float distance(float t) {
        if (t <= STARTLE) {
            return 0.0f;
        }
        float rampA = RUN_SPEED / ACCELERATION;
        float before = Math.min(t, ShahedRig.HIT) - STARTLE;
        float d = before < rampA
            ? 0.5f * ACCELERATION * before * before
            : 0.5f * ACCELERATION * rampA * rampA + RUN_SPEED * (before - rampA);
        if (t <= ShahedRig.HIT) {
            return d;
        }
        float after = t - ShahedRig.HIT;
        float rampB = (PANIC_SPEED - RUN_SPEED) / ACCELERATION;
        return d + (after < rampB
            ? RUN_SPEED * after + 0.5f * ACCELERATION * after * after
            : RUN_SPEED * rampB + 0.5f * ACCELERATION * rampB * rampB + PANIC_SPEED * (after - rampB));
    }

    /** Blocks a second at scene second {@code t} with no wall in the way. */
    static float speed(float t) {
        if (t <= STARTLE) {
            return 0.0f;
        }
        if (t <= ShahedRig.HIT) {
            return Math.min(RUN_SPEED, ACCELERATION * (t - STARTLE));
        }
        return Math.min(PANIC_SPEED, RUN_SPEED + ACCELERATION * (t - ShahedRig.HIT));
    }

    /** Whether the copy has gone. */
    boolean gone() {
        return gone;
    }

    /** At the end, the dust it leaves. */
    void tick(ClientLevel level, float t) {
        if (gone || t < GONE) {
            return;
        }
        gone = true;
        for (int i = 0; i < 10; i++) {
            double a = i * Math.PI * 0.2;
            level.addParticle(ParticleTypes.CLOUD, x + Math.cos(a) * 0.3, y + 0.2 + (i % 3) * 0.4, z + Math.sin(a) * 0.3,
                Math.cos(a) * 0.04 + dirX * 0.08, 0.03, Math.sin(a) * 0.04 + dirZ * 0.08);
        }
    }

    /** Draws the copy at scene second {@code t} into the entity pass. */
    void submit(ClientLevel level, PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector, float t) {
        if (gone || t >= GONE) {
            return;
        }
        float free = distance(t);
        float d = Math.min(free, reach);
        float v = free >= reach ? 0.0f : speed(t) * Math.min(1.0f, (reach - d) / 0.4f);
        float at = Math.min(d / STEP, SAMPLES - 1.0f);
        int i = Math.min((int) at, SAMPLES - 2);
        float lift = Mth.lerp(at - i, heights[i], heights[i + 1]);
        x = startX + dirX * d;
        y = startY + lift;
        z = startZ + dirZ * d;
        float turning = Math.clamp((t - STARTLE) / TURN, 0.0f, 1.0f);
        float facing = Mth.rotLerp(turning * turning * (3.0f - 2.0f * turning), startYaw, fleeYaw);
        state.x = x;
        state.y = y;
        state.z = z;
        state.bodyRot = facing;
        state.yRot = 0.0f;
        state.ageInTicks = startAge + t * 20.0f;
        // the game's own walk: the legs swing by four times the blocks gone, harder the faster up to five a second
        state.walkAnimationPos = startWalk + d * 4.0f;
        state.walkAnimationSpeed = Math.min(1.0f, v / 5.0f);
        state.lightCoords = LevelRenderer.getLightColor(level, lightAt.set(x, y + 0.5, z));
        double dx = x - camera.pos.x;
        double dy = y - camera.pos.y;
        double dz = z - camera.pos.z;
        state.distanceToCameraSq = dx * dx + dy * dy + dz * dz;
        Minecraft.getInstance().getEntityRenderDispatcher().submit(state, camera, dx, dy, dz, pose, collector);
    }
}
