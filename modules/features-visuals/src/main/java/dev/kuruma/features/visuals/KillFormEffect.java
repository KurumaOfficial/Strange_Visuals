package dev.kuruma.features.visuals;

import com.mojang.blaze3d.buffers.Std140Builder;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.ModelForms;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * The kill effects that stand a copy of the dead model where it died and work on it with a shader
 * (ADR-0240..): burning, freezing and the black hole. Their vertex data is built here from the
 * model's quads ({@link FormBody}); the shaders move and paint it from the effect's progress.
 * At most {@value #LIMIT} at once. Render thread.
 */
final class KillFormEffect {

    /** The effects this class plays. */
    enum Kind { BURN, FREEZE, SINGULARITY }

    static final int LIMIT = 3;
    /** The progress at which frozen chunks break off; the same number as in the freeze shader. */
    static final float SHATTER = 0.44f;
    /** The accretion disk's outer radius, as the black hole shader reads it. */
    static final float DISK_OUTER = 3.4f;
    private static final float BURN_VOXEL = 0.075f;
    private static final int UNIFORM_BYTES = 256;

    private final Form[] forms = new Form[LIMIT];
    private final EffectSounds sounds;
    private final Matrix4f world = new Matrix4f();
    private ClientLevel level;
    private int next;

    KillFormEffect(EffectSounds sounds) {
        this.sounds = sounds;
    }

    boolean isEmpty() {
        for (Form form : forms) {
            if (form != null) {
                return false;
            }
        }
        return true;
    }

    void clear() {
        for (int i = 0; i < forms.length; i++) {
            close(i);
        }
        level = null;
        next = 0;
    }

    private void close(int slot) {
        if (forms[slot] != null && forms[slot].mesh != null) {
            forms[slot].mesh.close();
        }
        forms[slot] = null;
    }

    /** Starts {@code kind} on {@code target}, which has just died. */
    void start(ClientLevel current, LivingEntity target, Kind kind, int argb, float seconds) {
        if (current == null) {
            return;
        }
        if (current != level) {
            clear();
            level = current;
        }
        FormBody body = FormBody.of(target);
        if (body == null) {
            return;
        }
        Random random = new Random(System.nanoTime());
        Form form = new Form(kind, target.getX(), target.getY(), target.getZ(), body, argb, seconds, random.nextFloat(),
            System.nanoTime());
        switch (kind) {
            case SINGULARITY -> buildSingularity(form, random);
            case FREEZE -> buildFreeze(form, random);
            case BURN -> buildBurn(form, random);
        }
        close(next);
        forms[next] = form;
        next = (next + 1) % LIMIT;
        switch (kind) {
            case SINGULARITY -> sounds.play(current, form.x, form.y, form.z, SoundEvents.PORTAL_TRIGGER, SoundSource.PLAYERS,
                0.5f, 0.6f);
            case BURN -> sounds.play(current, form.x, form.y, form.z, SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS,
                1.0f, 0.8f);
            case FREEZE -> sounds.play(current, form.x, form.y, form.z, SoundEvents.POWDER_SNOW_PLACE,
                SoundSource.PLAYERS, 1.2f, 0.9f);
        }
    }

    void tick(ClientLevel current) {
        if (level != null && level != current) {
            clear();
            return;
        }
        long now = System.nanoTime();
        for (int i = 0; i < forms.length; i++) {
            Form form = forms[i];
            if (form == null) {
                continue;
            }
            float progress = form.progress(now);
            if (progress >= 1.0f) {
                close(i);
            } else if (form.kind == Kind.FREEZE && !form.shattered && progress >= SHATTER) {
                form.shattered = true;
                sounds.play(level, form.x, form.y, form.z, SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.5f, 0.8f);
            }
        }
    }

    void render(WorldRender.Context context, ClientLevel current) {
        if (level == null || level != current) {
            return;
        }
        long now = System.nanoTime();
        Vec3 camera = context.camera();
        Matrix4f pose = context.pose().last().pose();
        for (Form form : forms) {
            if (form == null) {
                continue;
            }
            float progress = form.progress(now);
            if (progress >= 1.0f) {
                continue;
            }
            world.set(pose).translate((float) (form.x - camera.x), (float) (form.y - camera.y),
                (float) (form.z - camera.z));
            Vector3f local = new Vector3f((float) (camera.x - form.x), (float) (camera.y - form.y),
                (float) (camera.z - form.z));
            switch (form.kind) {
                case SINGULARITY -> drawSingularity(form, progress, now, local);
                case FREEZE -> drawFreeze(form, progress);
                case BURN -> drawBurn(form, progress, local);
            }
        }
    }

    // ---- singularity ----------------------------------------------------------------------------

    private static final int HOLE_PART_BODY = 0;
    private static final int HOLE_PART_FAR_DISK = 1;
    private static final int HOLE_PART_HORIZON = 2;
    private static final int HOLE_PART_NEAR_DISK = 3;
    private static final int HOLE_PART_SHOCK = 4;
    private static final int HOLE_PART_FLASH = 5;

    private void buildSingularity(Form form, Random random) {
        int[] cellCount = new int[1];
        form.body.cut(0.085f, (quad, x, y, z, u, v) -> cellCount[0]++);
        ByteBuffer buffer = ModelForms.allocate(ModelForms.Shader.SINGULARITY, cellCount[0] * 6);
        int[] count = new int[1];
        form.body.cut(0.085f, (quad, x, y, z, u, v) -> {
            int[] order = {0, 1, 2, 0, 2, 3};
            for (int i : order) {
                ModelForms.put(buffer, x[i], y[i], z[i], u[i], v[i], 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1);
                count[0]++;
            }
        });
        form.mesh = ModelForms.upload(buffer, count[0]);
        float tilt = 0.3f + random.nextFloat() * 0.25f;
        float turn = random.nextFloat() * Mth2.TAU;
        form.normal.set(Mth2.sin(tilt) * Mth2.cos(turn), Mth2.cos(tilt), Mth2.sin(tilt) * Mth2.sin(turn)).normalize();
        form.centre.set(0.0f, form.body.height * 0.55f, 0.0f);
        form.radius = Math.max(0.3f, form.body.height * 0.27f);
    }

    private void drawSingularity(Form form, float progress, long now, Vector3f camera) {
        float appear = smooth(0.0f, 0.1f, progress);
        float collapse = 1.0f - smooth(0.78f, 0.84f, progress);
        float radius = form.radius * appear * collapse;
        float flash = smooth(0.78f, 0.84f, progress) * (1.0f - smooth(0.84f, 0.97f, progress));
        Vector3f toCamera = new Vector3f(camera).sub(form.centre).normalize();
        Vector3f right = new Vector3f(0.0f, 1.0f, 0.0f).cross(toCamera).normalize();
        Vector3f up = new Vector3f(toCamera).cross(right).normalize();
        Vector3f diskA = new Vector3f(form.normal).cross(0.0f, 0.0f, 1.0f);
        if (diskA.lengthSquared() < 1.0e-4f) {
            diskA.set(1.0f, 0.0f, 0.0f);
        }
        diskA.normalize();
        Vector3f diskB = new Vector3f(form.normal).cross(diskA).normalize();
        float axisX = form.normal.dot(right);
        float axisY = form.normal.dot(up);
        float seconds = form.seconds * progress;
        Vector3f origin = form.centre;
        float diskHalf = radius * DISK_OUTER * 1.05f;
        if (radius > 0.01f) {
            ByteBuffer far = quad(origin, diskA, diskB, diskHalf);
            ModelForms.drawOnce(ModelForms.Shader.SINGULARITY, ModelForms.Pass.GLOW, far, 6, form.body.skin,
                holeUniforms(form, HOLE_PART_FAR_DISK, progress, seconds, radius, camera, axisX, axisY, 0.0f));
        }
        if (progress < 0.9f) {
            ModelForms.draw(ModelForms.Shader.SINGULARITY, ModelForms.Pass.SOLID, form.mesh, 0, form.mesh.count(),
                form.body.skin, holeUniforms(form, HOLE_PART_BODY, progress, seconds, radius, camera, axisX, axisY, 0.0f));
        }
        if (radius > 0.01f) {
            ByteBuffer horizon = quad(origin, right, up, radius * 3.0f);
            ModelForms.drawOnce(ModelForms.Shader.SINGULARITY, ModelForms.Pass.GLOW, horizon, 6, form.body.skin,
                holeUniforms(form, HOLE_PART_HORIZON, progress, seconds, radius, camera, axisX, axisY, 0.0f));
            ByteBuffer near = quad(origin, diskA, diskB, diskHalf);
            ModelForms.drawOnce(ModelForms.Shader.SINGULARITY, ModelForms.Pass.GLOW, near, 6, form.body.skin,
                holeUniforms(form, HOLE_PART_NEAR_DISK, progress, seconds, radius, camera, axisX, axisY, 0.0f));
        }
        if (progress > 0.83f) {
            float k = Math.clamp((progress - 0.83f) / 0.17f, 0.0f, 1.0f);
            float ring = 0.6f + 4.2f * k;
            ByteBuffer shock = quad(origin, diskA, diskB, ring * 1.15f);
            ModelForms.drawOnce(ModelForms.Shader.SINGULARITY, ModelForms.Pass.GLOW, shock, 6, form.body.skin,
                holeUniforms(form, HOLE_PART_SHOCK, progress, seconds, radius, camera, axisX, axisY, 0.0f));
        }
        if (flash > 0.01f) {
            ByteBuffer burst = quad(origin, right, up, form.radius * 4.0f);
            ModelForms.drawOnce(ModelForms.Shader.SINGULARITY, ModelForms.Pass.GLOW, burst, 6, form.body.skin,
                holeUniforms(form, HOLE_PART_FLASH, progress, seconds, radius, camera, axisX, axisY, flash));
        }
    }

    /** A square of half side {@code half} round {@code centre} spanned by unit vectors, texture coordinates -1 to 1. */
    private static ByteBuffer quad(Vector3f centre, Vector3f a, Vector3f b, float half) {
        ByteBuffer buffer = ModelForms.scratchVertices(ModelForms.Shader.SINGULARITY, 6);
        float[][] corner = {{-1, -1}, {1, -1}, {1, 1}, {-1, -1}, {1, 1}, {-1, 1}};
        for (float[] c : corner) {
            ModelForms.put(buffer, centre.x + (a.x * c[0] + b.x * c[1]) * half, centre.y + (a.y * c[0] + b.y * c[1]) * half,
                centre.z + (a.z * c[0] + b.z * c[1]) * half, c[0], c[1], 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1);
        }
        return buffer;
    }

    private ByteBuffer holeUniforms(Form form, int part, float progress, float seconds, float radius, Vector3f camera,
                                    float axisX, float axisY, float flash) {
        Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
        block.putMat4f(world).putInt(part).putFloat(progress).putFloat(form.body.height)
            .putVec3(form.centre).putVec3(form.normal).putFloat(seconds).putFloat(form.seed)
            .putVec4(red(form.argb), green(form.argb), blue(form.argb), alpha(form.argb))
            .putFloat(radius).putVec3(camera).putVec2(axisX, axisY).putFloat(flash);
        return block.get();
    }

    // ---- freeze ---------------------------------------------------------------------------------

    private void buildFreeze(Form form, Random random) {
        // Cells of the body, each given to the nearest of a spread of chunk centres.
        List<float[]> cells = new ArrayList<>();
        form.body.cut(0.17f, (quad, x, y, z, u, v) -> {
            float[] cell = new float[20];
            for (int i = 0; i < 4; i++) {
                cell[i * 3] = x[i];
                cell[i * 3 + 1] = y[i];
                cell[i * 3 + 2] = z[i];
                cell[12 + i * 2] = u[i];
                cell[13 + i * 2] = v[i];
            }
            cells.add(cell);
        });
        int seeds = Math.min(30, Math.max(6, cells.size() / 5));
        float[][] centres = new float[cells.size()][3];
        for (int i = 0; i < cells.size(); i++) {
            float[] cell = cells.get(i);
            centres[i][0] = (cell[0] + cell[3] + cell[6] + cell[9]) / 4.0f;
            centres[i][1] = (cell[1] + cell[4] + cell[7] + cell[10]) / 4.0f;
            centres[i][2] = (cell[2] + cell[5] + cell[8] + cell[11]) / 4.0f;
        }
        int[] chosen = new int[seeds];
        float[] nearest = new float[cells.size()];
        Arrays.fill(nearest, Float.MAX_VALUE);
        chosen[0] = random.nextInt(cells.size());
        for (int s = 1; s < seeds; s++) {
            int far = 0;
            for (int i = 0; i < cells.size(); i++) {
                nearest[i] = Math.min(nearest[i], dist2(centres[i], centres[chosen[s - 1]]));
                if (nearest[i] > nearest[far]) {
                    far = i;
                }
            }
            chosen[s] = far;
        }
        int[] owner = new int[cells.size()];
        float[][] pivot = new float[seeds][4];
        for (int i = 0; i < cells.size(); i++) {
            int best = 0;
            float bestDistance = Float.MAX_VALUE;
            for (int s = 0; s < seeds; s++) {
                float d = dist2(centres[i], centres[chosen[s]]);
                if (d < bestDistance) {
                    bestDistance = d;
                    best = s;
                }
            }
            owner[i] = best;
            pivot[best][0] += centres[i][0];
            pivot[best][1] += centres[i][1];
            pivot[best][2] += centres[i][2];
            pivot[best][3] += 1.0f;
        }
        float[] radius = new float[seeds];
        float[] chunkRandom = new float[seeds];
        for (int s = 0; s < seeds; s++) {
            if (pivot[s][3] > 0) {
                pivot[s][0] /= pivot[s][3];
                pivot[s][1] /= pivot[s][3];
                pivot[s][2] /= pivot[s][3];
            }
            chunkRandom[s] = random.nextFloat();
        }
        for (int i = 0; i < cells.size(); i++) {
            radius[owner[i]] = Math.max(radius[owner[i]], (float) Math.sqrt(dist2(centres[i], pivot[owner[i]])));
        }
        // Edges between cells of different chunks, or of one cell alone, are the cracks.
        java.util.Map<Long, int[]> edges = new java.util.HashMap<>();
        for (int i = 0; i < cells.size(); i++) {
            float[] cell = cells.get(i);
            for (int e = 0; e < 4; e++) {
                int[] seen = edges.get(edgeKey(cell, e, (e + 1) % 4));
                if (seen == null) {
                    edges.put(edgeKey(cell, e, (e + 1) % 4), new int[] {owner[i], 1, 0});
                } else {
                    seen[1]++;
                    if (seen[0] != owner[i]) {
                        seen[2] = 1;
                    }
                }
            }
        }
        ByteBuffer buffer = ModelForms.allocate(ModelForms.Shader.FREEZE, cells.size() * 6 + 1);
        int count = 0;
        int[][] triangles = {{0, 1, 2}, {0, 2, 3}};
        for (int i = 0; i < cells.size(); i++) {
            float[] cell = cells.get(i);
            int s = owner[i];
            boolean[] crack = new boolean[4];
            for (int e = 0; e < 4; e++) {
                int[] seen = edges.get(edgeKey(cell, e, (e + 1) % 4));
                crack[e] = seen[1] == 1 || seen[2] == 1;
            }
            for (int[] triangle : triangles) {
                float triangleRandom = random.nextFloat();
                for (int k = 0; k < 3; k++) {
                    int corner = triangle[k];
                    // A component of the edge vector stays large unless the edge opposite its vertex is a crack.
                    float[] e3 = new float[3];
                    for (int m = 0; m < 3; m++) {
                        int a = triangle[(m + 1) % 3];
                        int b = triangle[(m + 2) % 3];
                        boolean boundary = isCellEdge(a, b) && crack[cellEdge(a, b)];
                        e3[m] = boundary ? (m == k ? 1.0f : 0.0f) : 10.0f;
                    }
                    ModelForms.put(buffer, cell[corner * 3], cell[corner * 3 + 1], cell[corner * 3 + 2],
                        cell[12 + corner * 2], cell[13 + corner * 2], pivot[s][0], pivot[s][1], pivot[s][2],
                        chunkRandom[s], 0, Math.max(0.1f, radius[s]), triangleRandom, e3[0], e3[1], e3[2], 1, 1, 1);
                    count++;
                }
            }
        }
        form.mesh = ModelForms.upload(buffer, count);
        form.spikes = spikes(form, random);
    }

    private static boolean isCellEdge(int a, int b) {
        return (a + 1) % 4 == b || (b + 1) % 4 == a;
    }

    private static int cellEdge(int a, int b) {
        return (a + 1) % 4 == b ? a : b;
    }

    private static long edgeKey(float[] cell, int a, int b) {
        long ka = pointKey(cell[a * 3], cell[a * 3 + 1], cell[a * 3 + 2]);
        long kb = pointKey(cell[b * 3], cell[b * 3 + 1], cell[b * 3 + 2]);
        long low = Math.min(ka, kb);
        long high = Math.max(ka, kb);
        return low * 31L + high;
    }

    private static long pointKey(float x, float y, float z) {
        long ix = Math.round(x * 200.0f) & 0xFFFFF;
        long iy = Math.round(y * 200.0f) & 0xFFFFF;
        long iz = Math.round(z * 200.0f) & 0xFFFFF;
        return ix << 40 ^ iy << 20 ^ iz;
    }

    private static float dist2(float[] a, float[] b) {
        float dx = a[0] - b[0];
        float dy = a[1] - b[1];
        float dz = a[2] - b[2];
        return dx * dx + dy * dy + dz * dz;
    }

    /** Ice spikes: base point, direction, length and the chunk random of each. */
    private float[][] spikes(Form form, Random random) {
        int count = 14;
        float[][] spikes = new float[count][];
        for (int i = 0; i < count; i++) {
            int quad = random.nextInt(form.body.quads);
            float s = 0.2f + random.nextFloat() * 0.6f;
            float t = 0.2f + random.nextFloat() * 0.6f;
            float px = bilinear(form.body, quad, 0, s, t);
            float py = bilinear(form.body, quad, 1, s, t);
            float pz = bilinear(form.body, quad, 2, s, t);
            Vector3f dir = new Vector3f(form.body.nx(quad), form.body.ny(quad) * 0.6f + 0.5f, form.body.nz(quad));
            if (dir.lengthSquared() < 1.0e-6f) {
                dir.set(0.0f, 1.0f, 0.0f);
            }
            dir.normalize();
            spikes[i] = new float[] {px, py, pz, dir.x, dir.y, dir.z, 0.25f + random.nextFloat() * 0.3f,
                random.nextFloat()};
        }
        return spikes;
    }

    private static float bilinear(FormBody body, int quad, int axis, float s, float t) {
        float p0 = body.positions[quad * 12 + axis];
        float p1 = body.positions[quad * 12 + 3 + axis];
        float p2 = body.positions[quad * 12 + 6 + axis];
        float p3 = body.positions[quad * 12 + 9 + axis];
        return (p0 * (1 - s) + p1 * s) * (1 - t) + (p3 * (1 - s) + p2 * s) * t;
    }

    private void drawFreeze(Form form, float progress) {
        ByteBuffer uniforms = freezeUniforms(form, progress);
        ModelForms.draw(ModelForms.Shader.FREEZE, ModelForms.Pass.SOLID, form.mesh, 0, form.mesh.count(), form.body.skin,
            uniforms);
        float front = form.body.height * (-0.05f + 1.15f * smooth(0.0f, 0.32f, progress));
        ByteBuffer spikes = ModelForms.scratchVertices(ModelForms.Shader.FREEZE, form.spikes.length * 12);
        int count = 0;
        for (float[] spike : form.spikes) {
            float grow = progress >= SHATTER ? 1.0f : smooth(0.0f, 0.12f, (front - spike[1]) / Math.max(0.1f, form.body.height) * 6.0f);
            if (grow <= 0.01f) {
                continue;
            }
            count += spike(spikes, form, spike, grow);
        }
        if (count > 0) {
            ModelForms.drawOnce(ModelForms.Shader.FREEZE, ModelForms.Pass.SOLID, spikes, count, form.body.skin,
                freezeUniforms(form, progress));
        }
    }

    /** A four-sided ice spike, its triangles as one chunk with the spike's random number. */
    private static int spike(ByteBuffer buffer, Form form, float[] s, float grow) {
        Vector3f base = new Vector3f(s[0], s[1], s[2]);
        Vector3f dir = new Vector3f(s[3], s[4], s[5]);
        Vector3f side = new Vector3f(dir).cross(0.0f, 1.0f, 0.0f);
        if (side.lengthSquared() < 1.0e-4f) {
            side.set(1.0f, 0.0f, 0.0f);
        }
        side.normalize();
        Vector3f other = new Vector3f(dir).cross(side).normalize();
        float width = 0.055f * (0.6f + s[6]);
        Vector3f tip = new Vector3f(base).fma(s[6] * grow, dir);
        Vector3f[] ring = {new Vector3f(base).fma(width, side), new Vector3f(base).fma(width, other),
            new Vector3f(base).fma(-width, side), new Vector3f(base).fma(-width, other)};
        Vector3f pivot = new Vector3f(base).fma(s[6] * 0.4f, dir);
        for (int i = 0; i < 4; i++) {
            Vector3f[] triangle = {ring[i], ring[(i + 1) % 4], tip};
            float[][] edges = {{0, 1, 1}, {1, 0, 1}, {1, 1, 0}};
            for (int k = 0; k < 3; k++) {
                ModelForms.put(buffer, triangle[k].x, triangle[k].y, triangle[k].z, 0, 0, pivot.x, pivot.y, pivot.z,
                    s[7], 2.0f, 0.25f, s[7], edges[k][0], edges[k][1], edges[k][2], 1, 1, 1);
            }
        }
        return 12;
    }

    private ByteBuffer freezeUniforms(Form form, float progress) {
        Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
        block.putMat4f(world).putFloat(progress).putFloat(form.seconds).putFloat(form.body.height)
            .putVec4(red(form.argb), green(form.argb), blue(form.argb), alpha(form.argb));
        return block.get();
    }

    // ---- burn -----------------------------------------------------------------------------------

    private void buildBurn(Form form, Random random) {
        FormBody body = form.body;
        List<float[]> voxels = new ArrayList<>();
        // Where the front of the decay starts and which way ash is carried.
        float turn = random.nextFloat() * Mth2.TAU;
        form.wind.set(Mth2.cos(turn), 0.0f, Mth2.sin(turn));
        form.sweep.set(form.wind).mul(0.35f).add(0.0f, -1.0f, 0.0f).normalize();
        float[] min = {Float.MAX_VALUE};
        float[] max = {-Float.MAX_VALUE};
        for (int i = 0; i < body.positions.length / 3; i++) {
            float key = body.positions[i * 3] * form.sweep.x + body.positions[i * 3 + 1] * form.sweep.y
                + body.positions[i * 3 + 2] * form.sweep.z;
            min[0] = Math.min(min[0], key);
            max[0] = Math.max(max[0], key);
        }
        form.keyRange = new float[] {min[0], max[0]};
        body.cut(BURN_VOXEL, (quad, x, y, z, u, v) -> {
            float cx = (x[0] + x[1] + x[2] + x[3]) / 4.0f;
            float cy = (y[0] + y[1] + y[2] + y[3]) / 4.0f;
            float cz = (z[0] + z[1] + z[2] + z[3]) / 4.0f;
            float cu = (u[0] + u[1] + u[2] + u[3]) / 4.0f;
            float cv = (v[0] + v[1] + v[2] + v[3]) / 4.0f;
            // A little under the skin so the cube sits on the body.
            voxels.add(new float[] {cx - body.nx(quad) * BURN_VOXEL * 0.35f, cy - body.ny(quad) * BURN_VOXEL * 0.35f,
                cz - body.nz(quad) * BURN_VOXEL * 0.35f, cu, cv, random.nextFloat()});
        });
        int flames = 46;
        ByteBuffer buffer = ModelForms.allocate(ModelForms.Shader.BURN, body.quads * 6 + voxels.size() * 36 + flames * 6);
        int count = 0;
        // The body, unmoved: quads as triangles, kind 0.
        for (int q = 0; q < body.quads; q++) {
            int[] order = {0, 1, 2, 0, 2, 3};
            for (int i : order) {
                ModelForms.put(buffer, body.x(q, i), body.y(q, i), body.z(q, i), body.u(q, i), body.v(q, i), 0, 0, 0, 0, 0,
                    0, 0, 0, 0, 0, 1, 1, 1);
                count++;
            }
        }
        int[][] faces = {{0, 1, 3, 2}, {4, 6, 7, 5}, {0, 4, 5, 1}, {2, 3, 7, 6}, {0, 2, 6, 4}, {1, 5, 7, 3}};
        for (float[] voxel : voxels) {
            for (int[] face : faces) {
                int[] order = {0, 1, 2, 0, 2, 3};
                for (int i : order) {
                    int corner = face[i];
                    ModelForms.put(buffer, (corner & 1) - 0.5f, (corner >> 1 & 1) - 0.5f, (corner >> 2 & 1) - 0.5f,
                        voxel[3], voxel[4], voxel[0], voxel[1], voxel[2], voxel[5], 1.0f, 0, 0, 0, 0, 0, 1, 1, 1);
                    count++;
                }
            }
        }
        form.flameStart = count;
        for (int i = 0; i < flames; i++) {
            int quad = random.nextInt(body.quads);
            float px = bilinear(body, quad, 0, 0.5f, 0.5f);
            float py = bilinear(body, quad, 1, 0.5f, 0.5f);
            float pz = bilinear(body, quad, 2, 0.5f, 0.5f);
            if (random.nextFloat() < 0.5f) {
                float s = 0.15f + random.nextFloat() * 0.7f;
                float t = 0.15f + random.nextFloat() * 0.7f;
                px = bilinear(body, quad, 0, s, t);
                py = bilinear(body, quad, 1, s, t);
                pz = bilinear(body, quad, 2, s, t);
            }
            float flameRandom = random.nextFloat();
            float flameHeight = 0.45f + random.nextFloat() * 0.45f;
            float[][] corner = {{-1, 0}, {1, 0}, {1, 1}, {-1, 0}, {1, 1}, {-1, 1}};
            for (float[] c : corner) {
                ModelForms.put(buffer, c[0], c[1], 0, c[0], c[1], px, py, pz, flameRandom, 3.0f, flameHeight, 0, 0, 0, 0, 1,
                    1, 1);
                count++;
            }
        }
        form.mesh = ModelForms.upload(buffer, count);
        form.count = count;
    }

    private void drawBurn(Form form, float progress, Vector3f camera) {
        ByteBuffer uniforms = burnUniforms(form, progress, camera);
        ModelForms.draw(ModelForms.Shader.BURN, ModelForms.Pass.SOLID, form.mesh, 0, form.flameStart, form.body.skin, uniforms);
        ModelForms.draw(ModelForms.Shader.BURN, ModelForms.Pass.PREMULTIPLIED, form.mesh, form.flameStart,
            form.count - form.flameStart, form.body.skin, burnUniforms(form, progress, camera));
    }

    private ByteBuffer burnUniforms(Form form, float progress, Vector3f camera) {
        Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
        block.putMat4f(world).putFloat(progress).putFloat(form.seconds).putFloat(form.seed).putFloat(form.body.height)
            .putVec3(form.wind).putVec3(form.sweep).putVec2(form.keyRange[0], form.keyRange[1]).putFloat(BURN_VOXEL)
            .putVec3(camera).putVec4(red(form.argb), green(form.argb), blue(form.argb), alpha(form.argb));
        return block.get();
    }

    // ---- shared ---------------------------------------------------------------------------------

    /** The block of a draw that is made at once; the same memory every call (ADR-0319). */
    private static ByteBuffer uniformBuffer() {
        return ModelForms.scratchUniforms(UNIFORM_BYTES);
    }

    static float smooth(float from, float to, float value) {
        float t = Math.clamp((value - from) / (to - from), 0.0f, 1.0f);
        return t * t * (3.0f - 2.0f * t);
    }

    private static float red(int argb) {
        return (argb >> 16 & 0xFF) / 255.0f;
    }

    private static float green(int argb) {
        return (argb >> 8 & 0xFF) / 255.0f;
    }

    private static float blue(int argb) {
        return (argb & 0xFF) / 255.0f;
    }

    private static float alpha(int argb) {
        return (argb >>> 24) / 255.0f;
    }

    /** Float maths without the double detour. */
    private static final class Mth2 {
        static final float TAU = (float) (Math.PI * 2.0);

        static float sin(float a) {
            return (float) Math.sin(a);
        }

        static float cos(float a) {
            return (float) Math.cos(a);
        }
    }

    /** One standing copy: where, which effect, its model's vertices on the graphics card. */
    private static final class Form {
        final Kind kind;
        final double x;
        final double y;
        final double z;
        final FormBody body;
        final int argb;
        final float seconds;
        final float seed;
        final long start;
        final Vector3f normal = new Vector3f(0.0f, 1.0f, 0.0f);
        final Vector3f centre = new Vector3f();
        final Vector3f wind = new Vector3f(1.0f, 0.0f, 0.0f);
        final Vector3f sweep = new Vector3f(0.0f, -1.0f, 0.0f);
        float[] keyRange = {0.0f, 1.0f};
        float radius;
        float[][] spikes = new float[0][];
        ModelForms.Mesh mesh;
        int flameStart;
        int count;
        boolean shattered;

        Form(Kind kind, double x, double y, double z, FormBody body, int argb, float seconds, float seed, long start) {
            this.kind = kind;
            this.x = x;
            this.y = y;
            this.z = z;
            this.body = body;
            this.argb = argb;
            this.seconds = seconds;
            this.seed = seed;
            this.start = start;
        }

        float progress(long now) {
            return Math.max(0.0f, (now - start) / 1.0e9f / seconds);
        }
    }
}
