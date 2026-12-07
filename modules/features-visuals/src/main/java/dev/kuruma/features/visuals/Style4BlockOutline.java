package dev.kuruma.features.visuals;

import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldBoxOutline;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3d;

/** Tracks the bounds of the vanilla crosshair target, easing position, size and opacity. */
final class Style4BlockOutline {

    private final Motion motion = new Motion();
    private ClientLevel level;
    private long previousFrame;

    void reset() {
        level = null;
        previousFrame = 0;
        motion.opacity = 0.0f;
    }

    void render(WorldRender.Context context, int outline, int fill, double radius, float corner, int speed, boolean through) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (minecraft.level == null || player == null) {
            reset();
            return;
        }
        if (minecraft.level != level) {
            reset();
            level = minecraft.level;
        }
        long now = System.nanoTime();
        float dt = previousFrame == 0 ? 0.0f : Math.min(0.1f, (now - previousFrame) / 1_000_000_000.0f);
        previousFrame = now;

        double eyeX = player.getX();
        double eyeY = player.getEyeY();
        double eyeZ = player.getZ();
        double reach = player.blockInteractionRange();
        if (!motion.withinReach(eyeX, eyeY, eyeZ, reach)) {
            motion.opacity = 0.0f;
        }
        boolean hasTarget = updateTarget(minecraft.hitResult);
        motion.advance(dt, speed, hasTarget);
        if (motion.opacity > 0.0f && motion.withinReach(eyeX, eyeY, eyeZ, reach)) {
            WorldBoxOutline.draw(context, motion.min, motion.max,
                fade(outline, motion.opacity), fade(fill, motion.opacity), radius, corner, through);
        }
    }

    private boolean updateTarget(HitResult result) {
        if (!(result instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
            return false;
        }
        BlockPos pos = hit.getBlockPos();
        VoxelShape shape = level.getBlockState(pos).getShape(level, pos);
        if (shape.isEmpty()) {
            return false;
        }
        motion.target(pos, shape);
        return true;
    }

    private static int fade(int color, float opacity) {
        int alpha = (int) ((color >>> 24) / 255.0f * opacity * 255.0f);
        return color & 0x00FFFFFF | alpha << 24;
    }

    static final class Motion {

        final Vector3d min = new Vector3d();
        final Vector3d max = new Vector3d();
        private final Vector3d targetMin = new Vector3d();
        private final Vector3d targetMax = new Vector3d();
        float opacity;

        void target(BlockPos pos, VoxelShape shape) {
            targetMin.set(pos.getX() + shape.min(Axis.X), pos.getY() + shape.min(Axis.Y), pos.getZ() + shape.min(Axis.Z));
            targetMax.set(pos.getX() + shape.max(Axis.X), pos.getY() + shape.max(Axis.Y), pos.getZ() + shape.max(Axis.Z));
            if (opacity == 0.0f) {
                min.set(targetMin);
                max.set(targetMax);
            }
        }

        void advance(float dt, int speed, boolean hasTarget) {
            opacity = Math.clamp(opacity + (hasTarget ? dt : -dt) * 5.0f, 0.0f, 1.0f);
            if (opacity != 0.0f) {
                float step = Math.min(1.0f, dt * speed);
                min.lerp(targetMin, step);
                max.lerp(targetMax, step);
            }
        }

        boolean withinReach(double eyeX, double eyeY, double eyeZ, double reach) {
            double dx = eyeX - Math.clamp(eyeX, min.x, max.x);
            double dy = eyeY - Math.clamp(eyeY, min.y, max.y);
            double dz = eyeZ - Math.clamp(eyeZ, min.z, max.z);
            return dx * dx + dy * dy + dz * dz <= reach * reach;
        }
    }
}
