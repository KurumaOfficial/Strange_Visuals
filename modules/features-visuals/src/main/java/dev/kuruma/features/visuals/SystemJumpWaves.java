package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.Easing;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.SystemWaveOutline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;

/** A jump expands an annulus of outlines along the exposed terrain under the player. */
final class SystemJumpWaves {

    private static final int MAX_RADIUS = 10;
    private static final float REPLACEMENT_FADE = 300f;
    private static final Offset[] OFFSETS = offsets();
    private final List<Wave> waves = new ArrayList<>();
    private final BlockPos.MutableBlockPos column = new BlockPos.MutableBlockPos();

    void clear() {
        waves.clear();
    }

    void start(ClientLevel level, BlockPos ground) {
        long now = System.nanoTime();
        for (Wave wave : waves) {
            if (!wave.frozen) {
                wave.frozen = true;
                wave.replacedAt = now;
            }
        }
        Wave wave = new Wave(ground, now);
        refreshTerrain(level, wave);
        waves.add(wave);
    }

    void tick(ClientLevel level, float duration) {
        long now = System.nanoTime();
        for (int i = waves.size() - 1; i >= 0; i--) {
            Wave wave = waves.get(i);
            if (wave.expired(now, duration)) {
                waves.remove(i);
            } else {
                refreshTerrain(level, wave);
            }
        }
    }

    private void refreshTerrain(ClientLevel level, Wave wave) {
        for (int i = 0; i < OFFSETS.length; i++) {
            Offset offset = OFFSETS[i];
            int x = wave.ground.getX() + offset.x();
            int z = wave.ground.getZ() + offset.z();
            int top = wave.ground.getY() + 2;
            if (!level.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z))) {
                wave.surfaces[i] = null;
                wave.states[i] = null;
                continue;
            }
            BlockState above = level.getBlockState(column.set(x, top + 1, z));
            for (int y = top; y >= wave.ground.getY() - 4; y--) {
                BlockState state = level.getBlockState(column.set(x, y, z));
                if (above.isAir() && !state.isAir() && state.getRenderShape() != RenderShape.INVISIBLE) {
                    if (wave.states[i] != state || wave.heights[i] != y) {
                        VoxelShape shape = state.getShape(level, column);
                        wave.surfaces[i] = shape.isEmpty() ? null : shape.bounds().move(x, y, z);
                        wave.states[i] = state;
                        wave.heights[i] = y;
                    }
                    break;
                }
                above = state;
                if (y == wave.ground.getY() - 4) {
                    wave.surfaces[i] = null;
                    wave.states[i] = null;
                }
            }
        }
    }

    void render(WorldRender.Context context, int maxRadius, float duration, float appear, float disappear,
                float width, int color, boolean glow) {
        RenderType type = waves.isEmpty() ? null : SystemWaveOutline.type(glow);
        if (type == null) {
            return;
        }
        long now = System.nanoTime();
        Matrix4f pose = context.pose().last().pose();
        Vec3 camera = context.camera();
        VertexConsumer vertices = context.buffers().getBuffer(type);
        for (int i = 0; i < waves.size(); i++) {
            Wave wave = waves.get(i);
            if (wave.expired(now, duration)) {
                continue;
            }
            float age = ms(now - wave.born);
            if (!wave.frozen) {
                float target = (float) Easing.EASE_OUT.apply(age / duration) * maxRadius;
                wave.radius = approach(wave.radius, target, ms(now - wave.lastFrame));
            }
            wave.lastFrame = now;
            float alpha = opacity(age, duration, appear, disappear);
            if (wave.frozen) {
                alpha *= 1f - ms(now - wave.replacedAt) / REPLACEMENT_FADE;
            }
            if (alpha < 0.02f) {
                continue;
            }
            int rgb = color & 0xFFFFFF | (int) (alpha * (glow ? 0.5f : 1f) * 255f) << 24;
            int remaining = wave.frozen ? 100 : 400;
            float inner = Math.abs(wave.radius - 1f);
            float outer = wave.radius + 0.5f;
            for (int cell = 0; cell < OFFSETS.length && remaining > 0; cell++) {
                Offset offset = OFFSETS[cell];
                AABB bounds = wave.surfaces[cell];
                if (bounds == null || Math.abs(offset.x()) > maxRadius || Math.abs(offset.z()) > maxRadius
                    || offset.distance() < inner || offset.distance() > outer
                    || cubicInOut(1f - Math.abs(offset.distance() - wave.radius)) <= 0.02f) {
                    continue;
                }
                remaining--;
                if (context.frustum().isVisible(bounds)) {
                    SystemWaveOutline.draw(vertices, pose, bounds, camera, width * 0.01, rgb, glow);
                }
            }
        }
    }

    static float opacity(float age, float duration, float appear, float disappear) {
        float remaining = Math.max(0f, duration - age);
        return (float) Math.pow(remaining / duration, 0.6) * cubicInOut(age / appear) * cubicInOut(remaining / disappear);
    }

    private static float cubicInOut(float value) {
        float t = Math.clamp(value, 0f, 1f);
        float tail = 1f - t;
        return t < 0.5f ? 4f * t * t * t : 1f - 4f * tail * tail * tail;
    }

    private static float approach(float radius, float target, float delta) {
        return target + (radius - target) * (float) Math.pow(0.7, delta * 0.06);
    }

    private static float ms(long nanos) {
        return nanos * 0.000001f;
    }

    private static Offset[] offsets() {
        List<Offset> offsets = new ArrayList<>();
        for (int x = -MAX_RADIUS; x <= MAX_RADIUS; x++) {
            for (int z = -MAX_RADIUS; z <= MAX_RADIUS; z++) {
                float distance = (float) Math.sqrt(x * x + z * z);
                if (distance <= MAX_RADIUS + 0.5f) {
                    offsets.add(new Offset(x, z, distance));
                }
            }
        }
        return offsets.toArray(Offset[]::new);
    }

    private record Offset(int x, int z, float distance) {
    }

    private static final class Wave {
        final BlockPos ground;
        final long born;
        final AABB[] surfaces = new AABB[OFFSETS.length];
        final BlockState[] states = new BlockState[OFFSETS.length];
        final int[] heights = new int[OFFSETS.length];
        long lastFrame;
        boolean frozen;
        long replacedAt;
        float radius;

        Wave(BlockPos ground, long born) {
            this.ground = ground;
            this.born = born;
            this.lastFrame = born;
        }

        boolean expired(long now, float duration) {
            return ms(now - born) >= duration || frozen && ms(now - replacedAt) >= REPLACEMENT_FADE;
        }
    }
}
