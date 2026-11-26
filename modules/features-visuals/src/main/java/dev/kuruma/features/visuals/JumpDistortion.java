package dev.kuruma.features.visuals;

import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.render.WorldLens;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Batches local jump crests into one depth-aware pass. */
final class JumpDistortion {
    static final int CAPACITY = 8;
    private static final int CREST_COLOR = 0xFF8CC7FF;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/jumpdistortion");

    private final Vec3[] centers = new Vec3[CAPACITY];
    private final long[] started = new long[CAPACITY];
    private final float[] spots = new float[CAPACITY * 4];
    private final float[] phases = new float[CAPACITY * 4];
    private final Matrix4f projectionView = new Matrix4f();
    private final Vector3d camera = new Vector3d();

    private ClientLevel level;
    private WorldLens lens;
    private int next;
    private boolean warning;

    void start(ClientLevel current, Vec3 feet, long now) {
        if (current != level) {
            clear();
            level = current;
        }
        centers[next] = feet;
        started[next] = now;
        next = (next + 1) % CAPACITY;
    }

    void render(Minecraft minecraft, WorldProjection projection, float speed, float radius, float amplitude,
                float width, float lifetime, long now) {
        if (level == null || level != minecraft.level || amplitude <= 0.0f) {
            clear();
            return;
        }
        if (projection == null || !projection.lastFrame(projectionView, camera)) {
            return;
        }

        int count = 0;
        float limit = retention(lifetime, radius, speed);
        for (int i = 0; i < centers.length; i++) {
            Vec3 center = centers[i];
            if (center == null) {
                continue;
            }
            float age = Math.max(0.0f, (now - started[i]) / 1_000_000_000.0f);
            if (age >= limit) {
                centers[i] = null;
                continue;
            }

            int at = count++ * 4;
            float front = speed * age;
            spots[at] = (float) (center.x - camera.x);
            spots[at + 1] = (float) (center.y - camera.y);
            spots[at + 2] = (float) (center.z - camera.z);
            spots[at + 3] = front;
            phases[at] = width;
            phases[at + 1] = envelope(age, lifetime, front / radius);
            phases[at + 2] = amplitude;
        }
        if (count == 0) {
            return;
        }
        if (lens == null) {
            lens = new WorldLens(WorldLens.Kind.JUMP_DISTORTION);
        }
        try {
            lens.draw(minecraft.getMainRenderTarget(), projectionView, 0.0f, CREST_COLOR, spots, phases, count);
        } catch (RuntimeException failure) {
            if (!warning) {
                warning = true;
                LOGGER.warn("Could not draw the jump distortion", failure);
            }
        }
    }

    static float retention(float lifetime, float radius, float speed) {
        return lifetime * 1.6f + radius / speed * 1.4f;
    }

    static float envelope(float seconds, float lifetime, float radiusFraction) {
        float age = Mth.clamp(seconds / lifetime, 0.0f, 1.0f);
        float rise = Math.min(1.0f, age / 0.06f);
        float onset = rise * rise * (3.0f - 2.0f * rise);
        float release = Math.max(0.0f, (age - 0.15f) / 0.85f);
        float outskirts = Mth.clamp((radiusFraction - 0.55f) / 0.7f, 0.0f, 1.0f);
        return onset * (float) Math.pow(2.0, -5.0f * release - 6.0f * outskirts * outskirts);
    }

    void clear() {
        if (level == null) {
            return;
        }
        Arrays.fill(centers, null);
        level = null;
        next = 0;
        if (lens != null) {
            lens.close();
            lens = null;
        }
    }
}
