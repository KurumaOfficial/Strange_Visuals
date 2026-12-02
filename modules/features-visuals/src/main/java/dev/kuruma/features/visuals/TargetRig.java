package dev.kuruma.features.visuals;

import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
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
    /** The arc behind the runner's head that is lit, in radians. */
    private static final float RUNNER_LENGTH = 1.3f;
    private static final double MAX_DISTANCE_SQUARED = MarkRange.SQUARED;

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
        lostAt = -100.0f;
        clock = 0.0f;
        lastFrame = Long.MIN_VALUE;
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
     * Follows the crosshair and returns the entity to draw, including the held target during a fade.
     */
    Entity prepare(Entity wanted, Look look, long nanos) {
        Minecraft minecraft = Minecraft.getInstance();
        float delta = step(nanos);
        clock += delta * look.speed();
        var level = minecraft.level;
        LocalPlayer player = minecraft.player;
        if (level == null || player == null) {
            clear();
            return null;
        }
        // An entity of an old world or one that left this one is never kept.
        held = stillIn(level, held);
        struckEntity = stillIn(level, struckEntity);
        Entity visibleWanted = wanted != null && visible(player, wanted) ? wanted : null;
        if (follow(visibleWanted, look.hold(), delta)) {
            return null;
        }
        if (held != visibleWanted && !visible(player, held)) {
            held = null;
        }
        return look.opacity() > 0.0f ? held : null;
    }

    void render(WorldRender.Context context, Look look, long nanos) {
        float partial = context.partialTick();
        Vec3 lerped = held.getPosition(partial);
        AABB box = held.getBoundingBox().move(lerped.subtract(held.position()));
        draw(box, context.camera(), look, health(held), flare(look, nanos));
        if (!mesh.isEmpty()) {
            mesh.draw(context);
        }
    }

    private static Entity stillIn(net.minecraft.world.level.Level level, Entity entity) {
        return entity == null || entity.isRemoved() || level.getEntity(entity.getId()) != entity ? null : entity;
    }

    private static boolean visible(LocalPlayer player, Entity entity) {
        return entity != player && entity.level() == player.level() && !entity.isRemoved() && !entity.isSpectator()
            && !entity.isInvisible() && !entity.isInvisibleTo(player)
            && player.distanceToSqr(entity) <= MAX_DISTANCE_SQUARED && player.hasLineOfSight(entity);
    }

    /** Updates the marked entity and the ease; whether nothing is to be drawn this frame. */
    boolean follow(Entity wanted, float hold, float delta) {
        boolean aimed = wanted != null;
        if (aimed) {
            if (held != wanted) {
                held = wanted;
                presence = 0.0f;
            }
            lostAt = clock;
        }
        float goal = aimed || held != null && clock - lostAt < hold ? 1.0f : 0.0f;
        presence += (goal - presence) * Math.min(1.0f, 8.0f * delta);
        boolean hidden = presence < 0.01f || held == null || held.isRemoved();
        if (hidden) {
            held = wanted;
        }
        return hidden;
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
        float left = Math.max(0.0f, 1.0f - age);
        return left * left;
    }

    private static float health(Entity entity) {
        float most = entity instanceof LivingEntity living ? living.getMaxHealth() : 0.0f;
        return most > 0.0f ? Math.clamp(((LivingEntity) entity).getHealth() / most, 0.0f, 1.0f) : -1.0f;
    }

    private void draw(AABB box, Vec3 camera, Look look, float health, float flare) {
        Vec3 middle = box.getCenter().subtract(camera);
        float cx = (float) middle.x;
        float cz = (float) middle.z;
        float floor = (float) (box.minY - camera.y);
        float top = floor + (float) box.getYsize();
        float widest = (float) Math.max(box.getXsize(), box.getZsize());
        float reach = look.size() * (0.14f + 0.72f * widest);
        float alpha = look.opacity() * presence;
        int rgb = look.rgb();
        healthRing(cx, cz, floor + 0.02f, reach, alpha, health, rgb);
        if (look.style() == Style.SWEEP) {
            sweep(cx, cz, floor, top, reach, alpha, flare, rgb);
        } else {
            boolean cubes = look.style() == Style.CUBES;
            float tall = top - floor;
            orbiters(cx, cz, floor + 0.55f * tall, tall * (cubes ? 0.2f : 0.22f),
                reach * ((cubes ? 1.2f : 1.15f) + 1.1f * (1.0f - presence)), alpha,
                1.0f + flare * (cubes ? 0.6f : 0.5f), reach, cubes, rgb);
        }
    }

    /** Sets the corners of a flat piece of ring between two angles and two radii at height {@code y}. */
    private void flatPiece(float cx, float cz, float y, float from, float to, float inner, float outer) {
        float cosFrom = (float) Math.cos(from);
        float sinFrom = (float) Math.sin(from);
        float cosTo = (float) Math.cos(to);
        float sinTo = (float) Math.sin(to);
        a.set(cx + cosFrom * inner, y, cz + sinFrom * inner);
        b.set(cx + cosTo * inner, y, cz + sinTo * inner);
        c.set(cx + cosTo * outer, y, cz + sinTo * outer);
        d.set(cx + cosFrom * outer, y, cz + sinFrom * outer);
    }

    /** 48 pieces filled up to the target's health share, turning slowly, opening wide as it fades in. */
    private void healthRing(float cx, float cz, float y, float reach, float alpha, float health, int rgb) {
        int dim = GlowMesh.deepen(rgb, 0.25f);
        int lit = GlowMesh.lift(rgb, 0.5f);
        float middle = reach * (2.2f - 1.2f * presence);
        float half = 0.07f * reach;
        float turn = 0.8f * clock;
        for (int piece = 0; piece < RING_SEGMENTS; piece++) {
            float from = turn + piece * SEGMENT;
            flatPiece(cx, cz, y, from, from + 0.7f * SEGMENT, middle - half, middle + half);
            boolean full = health < 0.0f || piece / (float) RING_SEGMENTS <= health;
            float strength = alpha * (full ? 0.5f : 0.1f);
            mesh.glassBand(GlowMesh.argb(full ? lit : dim, strength), GlowMesh.argb(dim, 0.25f * strength), a, b, c, d);
            if (full) {
                mesh.glowBand(GlowMesh.argb(lit, 0.45f * strength), lit & 0xFFFFFF, a, b, c, d);
            }
        }
    }

    /** Three orbiters with fading tails: diamonds (nine steps) or turning cubes (five). */
    private void orbiters(float cx, float cz, float height, float bob, float distance, float alpha, float grow, float reach,
                          boolean cubes, int rgb) {
        int dim = GlowMesh.deepen(rgb, 0.25f);
        int lit = GlowMesh.lift(rgb, 0.5f);
        int steps = cubes ? 5 : TAIL;
        float speed = cubes ? 1.6f : 1.9f;
        float lag = cubes ? 0.07f : 0.05f;
        float wobble = cubes ? 1.4f : 1.5f;
        for (int which = 0; which < 3; which++) {
            float lead = (float) (Math.PI * 2.0 * which / 3);
            for (int step = 0; step < steps; step++) {
                float angle = speed * clock + lead - lag * step;
                float tail = 1.0f - step / (float) steps;
                tail *= tail;
                float px = cx + (float) Math.cos(angle) * distance;
                float pz = cz + (float) Math.sin(angle) * distance;
                float py = height + bob * (float) Math.sin(wobble * angle);
                if (cubes) {
                    cube(px, py, pz, reach * 0.13f * tail * grow, 1.3f * clock + which, tail * alpha, step == 0, dim, lit);
                } else {
                    diamond(px, py, pz, angle, reach * 0.16f * tail * grow, tail * alpha, step == 0, dim, lit, alpha);
                }
            }
        }
    }

    private void diamond(float px, float py, float pz, float angle, float span, float strength, boolean head, int dim,
                         int lit, float alpha) {
        float tangentX = -(float) Math.sin(angle) * span;
        float tangentZ = (float) Math.cos(angle) * span;
        a.set(px, py + span, pz);
        b.set(px + tangentX, py, pz + tangentZ);
        c.set(px, py - span, pz);
        d.set(px - tangentX, py, pz - tangentZ);
        int edge = GlowMesh.argb(dim, 0.33f * strength);
        mesh.glass(GlowMesh.argb(lit, 0.55f * strength), edge, edge, edge, a, b, c, d);
        if (head) {
            int rim = GlowMesh.argb(lit, 0.15f * alpha);
            mesh.glow(GlowMesh.argb(lit, 0.5f * alpha), rim, rim, rim, a, b, c, d);
        }
    }

    private void cube(float px, float py, float pz, float half, float spin, float strength, boolean head, int dim, int lit) {
        float turnX = half * (float) Math.cos(spin);
        float turnZ = half * (float) Math.sin(spin);
        int glass = GlowMesh.argb(dim, 0.5f * strength);
        int glassFar = GlowMesh.argb(dim, 0.32f * strength);
        int light = GlowMesh.argb(lit, 0.22f * strength);
        for (float[] face : CUBE_FACES) {
            for (int corner = 0; corner < 4; corner++) {
                float lx = face[corner * 3];
                float ly = face[corner * 3 + 1];
                float lz = face[corner * 3 + 2];
                corner(corner).set(px + lx * turnX - lz * turnZ, py + ly * half, pz + lx * turnZ + lz * turnX);
            }
            mesh.glassBand(glass, glassFar, a, b, c, d);
            if (head) {
                mesh.glowBand(light, lit & 0xFFFFFF, a, b, c, d);
            }
        }
    }

    private Vector3f corner(int index) {
        return switch (index) {
            case 0 -> a;
            case 1 -> b;
            case 2 -> c;
            default -> d;
        };
    }

    /** A skirt running up and down the target and a light band with a bright runner on its rim. */
    private void sweep(float cx, float cz, float floor, float top, float reach, float alpha, float flare, int rgb) {
        float tall = Math.max(0.4f, top - floor);
        float phase = clock * 0.42f % 2.0f;
        boolean up = phase < 1.0f;
        float travel = GlowMesh.smoothstep(0.0f, 1.0f, up ? phase : 2.0f - phase);
        float y = floor + tall * travel;
        float radius = reach * (1.9f - 0.9f * presence);
        float hang = (up ? -0.3f : 0.3f) * tall;
        int hot = GlowMesh.mix(rgb, 0xFF2A20, flare);
        int dim = GlowMesh.deepen(hot, 0.2f);
        int lit = GlowMesh.lift(hot, 0.55f);
        int skirt = GlowMesh.argb(dim, alpha * (0.45f + 0.3f * flare));
        int skirtEdge = GlowMesh.argb(dim, 0.02f);
        for (int piece = 0; piece < RING_SEGMENTS; piece++) {
            flatPiece(cx, cz, y, piece * SEGMENT, piece * SEGMENT + SEGMENT, radius, radius);
            c.y = y + hang;
            d.y = y + hang;
            mesh.glassBand(skirt, skirtEdge, a, b, c, d);
        }
        float half = 0.045f * radius;
        float head = 1.4f * clock;
        int bandEdge = GlowMesh.argb(lit, 0.05f * alpha);
        for (int piece = 0; piece < RING_SEGMENTS; piece++) {
            float from = piece * SEGMENT;
            flatPiece(cx, cz, y, from, from + 0.8f * SEGMENT, radius - half, radius + half);
            float glow = 0.35f + 0.65f * runner(from, head);
            mesh.glowBand(GlowMesh.argb(lit, glow * alpha * (0.3f + 0.4f * flare)), bandEdge, a, b, c, d);
        }
    }

    /** The brightness of the band at {@code angle} behind a head at {@code head}, fading over 1.3 rad. */
    static float runner(float angle, float head) {
        float tau = (float) (Math.PI * 2.0);
        float behind = head - angle;
        behind -= tau * (float) Math.floor(behind / tau);
        float share = 1.0f - behind / RUNNER_LENGTH;
        return share < 0.0f ? 0.0f : share * share;
    }

    private static final float SEGMENT = (float) (Math.PI * 2.0 / RING_SEGMENTS);
    /** The six faces of a unit cube, four corners each, in the order the quads are lit. */
    private static final float[][] CUBE_FACES = {
        {1, -1, -1, 1, -1, 1, 1, 1, 1, 1, 1, -1}, {-1, -1, -1, -1, -1, 1, -1, 1, 1, -1, 1, -1},
        {-1, 1, -1, 1, 1, -1, 1, 1, 1, -1, 1, 1}, {-1, -1, -1, 1, -1, -1, 1, -1, 1, -1, -1, 1},
        {-1, -1, 1, 1, -1, 1, 1, 1, 1, -1, 1, 1}, {-1, -1, -1, 1, -1, -1, 1, 1, -1, -1, 1, -1},
    };
}
