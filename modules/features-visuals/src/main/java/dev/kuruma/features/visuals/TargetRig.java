package dev.kuruma.features.visuals;

import dev.kuruma.api.client.WorldRender;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * A lit rig round the entity under the crosshair: a ground ring filled by the target's health share,
 * with three orbiting shards, three tumbling cubes or a sweeping band. It eases in and out over
 * about an eighth of a second, stays on a lost target for the hold time and flares for 0.4 s after
 * an attack. The animation clock steps at most 50 ms a frame, times the speed.
 */
final class TargetRig {

    enum Style { ORBIT, CUBES, SWEEP }

    /** One frame's settings. */
    record Look(Style style, boolean react, int rgb, float opacity, float size, float hold, float speed) {
    }

    private static final int RING_SEGMENTS = 48;
    private static final int TAIL = 9;
    private static final float REACTION_SECONDS = 0.4f;
    private static final float MAX_STEP = 0.05f;
    private static final double MAX_DISTANCE_SQUARED = 64.0 * 64.0;

    private final GlowMesh mesh = new GlowMesh(0, RING_SEGMENTS * 2 + 3 * TAIL + 3 * 5 * 6, RING_SEGMENTS * 2 + 3 + 3 * 6);
    private final Vector3f a = new Vector3f();
    private final Vector3f b = new Vector3f();
    private final Vector3f c = new Vector3f();
    private final Vector3f d = new Vector3f();
    private Entity held;
    private Entity struckEntity;
    private long struckAt;
    private float presence;
    private float lostAt = -100.0f;
    private float clock;
    private long lastFrame = Long.MIN_VALUE;

    void clear() {
        held = null;
        struckEntity = null;
        presence = 0.0f;
        mesh.clear();
    }

    /** An attack was sent at {@code target}: the rig flares while it is the one marked. */
    void struck(Entity target, long nanos) {
        struckEntity = target;
        struckAt = nanos;
    }

    float presence() {
        return presence;
    }

    /**
     * Follows the crosshair and draws the rig. {@code wanted} is what the crosshair rests on this
     * frame, or {@code null}.
     */
    void render(WorldRender.Context context, Entity wanted, Look look, long nanos) {
        Minecraft minecraft = Minecraft.getInstance();
        float delta = step(nanos);
        clock += delta * look.speed();
        if (minecraft.level == null || minecraft.player == null) {
            clear();
            return;
        }
        if (held != null && (held.isRemoved() || minecraft.level.getEntity(held.getId()) != held)) {
            held = null;
        }
        if (struckEntity != null && (struckEntity.isRemoved() || minecraft.level.getEntity(struckEntity.getId()) != struckEntity)) {
            struckEntity = null;
        }
        if (follow(wanted, look.hold(), delta)) {
            return;
        }
        if (held.distanceToSqr(minecraft.player) > MAX_DISTANCE_SQUARED) {
            held = null;
            return;
        }
        float partial = context.partialTick();
        Vec3 lerped = held.getPosition(partial);
        AABB box = held.getBoundingBox().move(lerped.subtract(held.position()));
        draw(box, context.camera(), look, health(held), flare(look, nanos));
        if (!mesh.isEmpty()) {
            mesh.draw(context);
        }
    }

    /** Updates the marked entity and the ease; whether nothing is to be drawn this frame. */
    boolean follow(Entity wanted, float hold, float delta) {
        if (wanted != null) {
            if (wanted != held) {
                presence = 0.0f;
            }
            held = wanted;
            lostAt = clock;
        }
        boolean keeping = wanted != null || held != null && clock - lostAt < hold;
        presence += ((keeping ? 1.0f : 0.0f) - presence) * Math.min(1.0f, delta * 8.0f);
        if (presence < 0.01f || held == null || held.isRemoved()) {
            held = wanted;
            return true;
        }
        return false;
    }

    /** Seconds since the last frame, at most 50 ms; nothing on the first frame. */
    float step(long nanos) {
        float delta = lastFrame == Long.MIN_VALUE ? 0.0f : Math.min((nanos - lastFrame) / 1.0e9f, MAX_STEP);
        lastFrame = nanos;
        return delta;
    }

    /** What the crosshair rests on, other than the player. */
    static Entity aimed(Minecraft minecraft) {
        return minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() != minecraft.player
            ? hit.getEntity() : null;
    }

    /** The flare after an attack on the marked entity: {@code (1 - t/0.4 s)^2}, 0 when off or over. */
    float flare(Look look, long nanos) {
        if (!look.react() || struckEntity == null || struckEntity != held) {
            return 0.0f;
        }
        return reaction((nanos - struckAt) / 1.0e9f);
    }

    static float reaction(float seconds) {
        float age = seconds / REACTION_SECONDS;
        return age >= 1.0f ? 0.0f : (1.0f - age) * (1.0f - age);
    }

    private static float health(Entity entity) {
        if (!(entity instanceof LivingEntity living) || living.getMaxHealth() <= 0.0f) {
            return -1.0f;
        }
        return Math.clamp(living.getHealth() / living.getMaxHealth(), 0.0f, 1.0f);
    }

    private void draw(AABB box, Vec3 camera, Look look, float health, float flare) {
        Vec3 center = box.getCenter();
        float midX = (float) (center.x - camera.x);
        float midZ = (float) (center.z - camera.z);
        float low = (float) (box.minY - camera.y);
        float high = (float) (box.maxY - camera.y);
        float radius = ((float) Math.max(box.getXsize(), box.getZsize()) * 0.72f + 0.14f) * look.size();
        float show = presence * look.opacity();
        ring(midX, midZ, low + 0.02f, radius, show, clock * 0.8f, health, look.rgb());
        switch (look.style()) {
            case ORBIT -> orbit(midX, midZ, low, high, radius, show, flare, look.rgb());
            case CUBES -> cubes(midX, midZ, low, high, radius, show, flare, look.rgb());
            case SWEEP -> sweep(midX, midZ, low, high, radius, show, flare, look.rgb());
        }
    }

    private void ring(float midX, float midZ, float y, float radius, float show, float turn, float health, int rgb) {
        int deep = GlowMesh.deepen(rgb, 0.25f);
        int bright = GlowMesh.lift(rgb, 0.5f);
        float band = radius * 0.07f;
        float step = (float) (Math.PI * 2.0 / RING_SEGMENTS);
        float open = radius * (1.0f + (1.0f - presence) * 1.2f);
        for (int i = 0; i < RING_SEGMENTS; i++) {
            float from = turn + i * step;
            float to = from + step * 0.7f;
            boolean filled = health < 0.0f || i / (float) RING_SEGMENTS <= health;
            float alpha = (filled ? 0.5f : 0.1f) * show;
            plot(a, midX, midZ, from, open - band, y);
            plot(b, midX, midZ, to, open - band, y);
            plot(c, midX, midZ, to, open + band, y);
            plot(d, midX, midZ, from, open + band, y);
            mesh.body(a, b, c, d, GlowMesh.argb(filled ? bright : deep, alpha), GlowMesh.argb(deep, alpha * 0.25f));
            if (filled) {
                mesh.light(a, b, c, d, GlowMesh.argb(bright, alpha * 0.45f), GlowMesh.argb(bright, 0.0f));
            }
        }
    }

    private void orbit(float midX, float midZ, float low, float high, float radius, float show, float flare, int rgb) {
        float centre = low + (high - low) * 0.55f;
        float lift = (high - low) * 0.22f;
        float out = radius * (1.15f + (1.0f - presence) * 1.1f);
        float grow = 1.0f + flare * 0.5f;
        int deep = GlowMesh.deepen(rgb, 0.25f);
        int bright = GlowMesh.lift(rgb, 0.5f);
        for (int shard = 0; shard < 3; shard++) {
            float lead = (float) (Math.PI * 2.0 * shard / 3);
            for (int step = 0; step < TAIL; step++) {
                float angle = clock * 1.9f + lead - step * 0.05f;
                float fade = 1.0f - step / (float) TAIL;
                fade *= fade;
                float cos = (float) Math.cos(angle);
                float sin = (float) Math.sin(angle);
                float y = centre + (float) Math.sin(angle * 1.5f) * lift;
                float span = radius * 0.16f * fade * grow;
                float cx = midX + cos * out;
                float cz = midZ + sin * out;
                a.set(cx, y + span, cz);
                b.set(cx - sin * span, y, cz + cos * span);
                c.set(cx, y - span, cz);
                d.set(cx + sin * span, y, cz - cos * span);
                float alpha = fade * 0.55f * show;
                int edge = GlowMesh.argb(deep, alpha * 0.6f);
                mesh.bodyQuad(a, b, c, d, GlowMesh.argb(bright, alpha), edge, edge, edge);
                if (step == 0) {
                    int rim = GlowMesh.argb(bright, 0.15f * show);
                    mesh.lightQuad(a, b, c, d, GlowMesh.argb(bright, 0.5f * show), rim, rim, rim);
                }
            }
        }
    }

    private void cubes(float midX, float midZ, float low, float high, float radius, float show, float flare, int rgb) {
        int trail = 5;
        float centre = low + (high - low) * 0.55f;
        float lift = (high - low) * 0.2f;
        float out = radius * (1.2f + (1.0f - presence) * 1.1f);
        float grow = 1.0f + flare * 0.6f;
        for (int i = 0; i < 3; i++) {
            float lead = (float) (Math.PI * 2.0 * i / 3);
            for (int step = 0; step < trail; step++) {
                float angle = clock * 1.6f + lead - step * 0.07f;
                float fade = 1.0f - step / (float) trail;
                fade *= fade;
                float half = radius * 0.13f * fade * grow;
                float y = centre + (float) Math.sin(angle * 1.4f) * lift;
                cube(midX + (float) Math.cos(angle) * out, y, midZ + (float) Math.sin(angle) * out, half,
                    clock * 1.3f + i, fade * show, step == 0, rgb);
            }
        }
    }

    private void cube(float x, float y, float z, float half, float spin, float alpha, boolean head, int rgb) {
        int deep = GlowMesh.deepen(rgb, 0.25f);
        int bright = GlowMesh.lift(rgb, 0.5f);
        float cos = (float) Math.cos(spin) * half;
        float sin = (float) Math.sin(spin) * half;
        for (int face = 0; face < 6; face++) {
            int axis = face >> 1;
            float sign = (face & 1) == 0 ? 1.0f : -1.0f;
            for (int corner = 0; corner < 4; corner++) {
                float u = corner == 0 || corner == 3 ? -1.0f : 1.0f;
                float v = corner < 2 ? -1.0f : 1.0f;
                float lx = axis == 0 ? sign : u;
                float ly = axis == 0 ? v : axis == 1 ? sign : v;
                float lz = axis == 0 ? u : axis == 1 ? v : sign;
                Vector3f target = corner == 0 ? a : corner == 1 ? b : corner == 2 ? c : d;
                target.set(x + lx * cos - lz * sin, y + ly * half, z + lx * sin + lz * cos);
            }
            mesh.body(a, b, c, d, GlowMesh.argb(deep, alpha * 0.5f), GlowMesh.argb(deep, alpha * 0.32f));
            if (head) {
                mesh.light(a, b, c, d, GlowMesh.argb(bright, alpha * 0.22f), GlowMesh.argb(bright, 0.0f));
            }
        }
    }

    private void sweep(float midX, float midZ, float low, float high, float radius, float show, float flare, int rgb) {
        float tall = Math.max(0.4f, high - low);
        float cycle = clock * 0.42f % 2.0f;
        boolean rising = cycle < 1.0f;
        float along = rising ? cycle : 2.0f - cycle;
        float y = low + tall * along * along * (3.0f - 2.0f * along);
        float out = radius * (1.0f + (1.0f - presence) * 0.9f);
        float skirt = tall * 0.3f * (rising ? -1.0f : 1.0f);
        int hot = GlowMesh.mix(rgb, 0xFF2A20, flare);
        int deep = GlowMesh.deepen(hot, 0.2f);
        int bright = GlowMesh.lift(hot, 0.55f);
        float step = (float) (Math.PI * 2.0 / RING_SEGMENTS);
        for (int i = 0; i < RING_SEGMENTS; i++) {
            float from = i * step;
            float to = from + step;
            plot(a, midX, midZ, from, out, y);
            plot(b, midX, midZ, to, out, y);
            plot(c, midX, midZ, to, out, y + skirt);
            plot(d, midX, midZ, from, out, y + skirt);
            mesh.body(a, b, c, d, GlowMesh.argb(deep, (0.45f + flare * 0.3f) * show), GlowMesh.argb(deep, 0.02f));
        }
        float band = out * 0.045f;
        float head = clock * 1.4f;
        for (int i = 0; i < RING_SEGMENTS; i++) {
            float from = i * step;
            float to = from + step * 0.8f;
            float lit = 0.35f + 0.65f * runner(from, head);
            plot(a, midX, midZ, from, out - band, y);
            plot(b, midX, midZ, to, out - band, y);
            plot(c, midX, midZ, to, out + band, y);
            plot(d, midX, midZ, from, out + band, y);
            mesh.light(a, b, c, d, GlowMesh.argb(bright, (0.3f + flare * 0.4f) * lit * show),
                GlowMesh.argb(bright, 0.05f * show));
        }
    }

    /** The brightness of the band at {@code angle} behind a head at {@code head}, fading over 1.3 rad. */
    static float runner(float angle, float head) {
        float full = (float) (Math.PI * 2.0);
        float behind = (head - angle) % full;
        if (behind < 0.0f) {
            behind += full;
        }
        if (behind > 1.3f) {
            return 0.0f;
        }
        float fade = 1.0f - behind / 1.3f;
        return fade * fade;
    }

    private static void plot(Vector3f out, float midX, float midZ, float angle, float radius, float y) {
        out.set(midX + (float) Math.cos(angle) * radius, y, midZ + (float) Math.sin(angle) * radius);
    }
}
