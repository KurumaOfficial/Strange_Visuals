package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.UUID;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;

/**
 * The fifth style's Target ESP (ADR-0221): the living entity under the crosshair is marked in one of
 * four ways - a spinning picture over the middle of the body that keeps its size on screen
 * (original), three swirling layers of glowing points (ghosts), three clusters of points running
 * round the body (circles), or a ring of small crystals with a glow round each (crystals). The mark
 * fades in and out over 300 ms along a sine, stays on a lost target for a second and turns red as
 * the target is hurt; its colour is the client's accent.
 *
 * <p>Formulas, constants and timings are the reference's, written anew. What differs is the
 * owner's rule for marks (ADR-0112): 20 blocks instead of 30, and the mark is drawn only while the
 * target is in direct sight, fading out too; every part is depth tested, the picture included (the
 * reference draws it on the HUD).
 */
final class Style5TargetEsp {

    enum Mode { ORIGINAL, GHOSTS, CIRCLES, CRYSTALS }

    /** Everything a frame needs from the settings and the theme. */
    record Look(Mode mode, boolean npcs, float size, float speed, int crystals, int accent) {
    }

    /** Farthest a mark shows, squared: the owner's 20 blocks (the reference: 30). */
    static final double MAX_DISTANCE_SQUARED = MarkRange.SQUARED;
    /** How long a target the crosshair left stays marked. */
    static final long HOLD_MILLIS = 1000L;
    static final double FADE_MILLIS = 300.0;
    /** The fade never steps further than this in one frame, as the reference's animation. */
    static final long MAX_STEP_MILLIS = 120L;
    /** How long a line-of-sight answer is kept for the same target. */
    static final long SIGHT_NANOS = 50_000_000L;
    static final int GHOST_LAYERS = 3;
    static final int GHOST_SEGMENTS = 20;
    static final int CLUSTERS = 3;
    static final int CLUSTER_DOTS = 6;
    private static final int HURT_RED = 0xFFFF4040;
    private static final EquipmentSlot[] SLOTS = EquipmentSlot.values();

    static final WorldTexture MARKER = WorldTexture.classpath("/assets/kuruma/textures/style5/marker.png");
    static final WorldTexture GLOW = WorldTexture.classpath("/assets/kuruma/textures/style5/glow.png");

    private final Matrix4f billboard = new Matrix4f();
    private final Vector3f projected = new Vector3f();
    private final Vector3f projectedUp = new Vector3f();
    private Friends friends;
    private LivingEntity lastTarget;
    private LivingEntity renderTarget;
    private long lastTargetTime;
    private float progress;
    private long lastFrame;
    private double rotationPhase;
    private double wavePhase;
    private long lastPhaseNanos;
    private LivingEntity sightTarget;
    private long sightTime;
    private boolean sightResult;

    void clear() {
        lastTarget = null;
        renderTarget = null;
        lastTargetTime = 0L;
        progress = 0.0f;
        lastFrame = 0L;
        resetPhases();
    }

    private void resetPhases() {
        rotationPhase = 0.0;
        wavePhase = 0.0;
        lastPhaseNanos = 0L;
        sightTarget = null;
        sightTime = 0L;
        sightResult = false;
    }

    /** The fade, eased: {@code -(cos(pi p) - 1) / 2}. */
    float shown() {
        return (float) (-(Math.cos(Math.PI * progress) - 1.0) / 2.0);
    }

    /** Moves the linear fade toward 1 or 0 by {@code millis}, at most {@link #MAX_STEP_MILLIS} at a time. */
    static float stepFade(float progress, boolean forward, long millis) {
        float step = (float) (Math.min(Math.max(millis, 0L), MAX_STEP_MILLIS) / FADE_MILLIS);
        return Math.clamp(progress + (forward ? step : -step), 0.0f, 1.0f);
    }

    /**
     * One frame's choice of target: the one under the crosshair, else the last one for a second while
     * it stays valid. Returns the entity to draw this frame, or {@code null}.
     */
    LivingEntity prepare(Minecraft minecraft, LocalPlayer player, Look look, Friends friends, float partialTick, long now) {
        this.friends = friends;
        LivingEntity aimed = aimed(minecraft, player, look);
        boolean retained;
        if (aimed != null) {
            lastTarget = aimed;
            renderTarget = aimed;
            lastTargetTime = now;
            retained = true;
        } else if (lastTarget != null && now - lastTargetTime < HOLD_MILLIS && valid(player, lastTarget, look)) {
            renderTarget = lastTarget;
            retained = true;
        } else {
            lastTarget = null;
            retained = false;
        }
        progress = stepFade(progress, retained, lastFrame == 0L ? 0L : now - lastFrame);
        lastFrame = now;
        if (progress <= 0.0f || renderTarget == null || !valid(player, renderTarget, look)
            || !inSight(player, renderTarget, partialTick)) {
            resetPhases();
            return null;
        }
        return renderTarget;
    }

    private LivingEntity aimed(Minecraft minecraft, LocalPlayer player, Look look) {
        if (minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity living
            && living != player && allowed(player, living, look) && player.distanceToSqr(living) <= MAX_DISTANCE_SQUARED) {
            return living;
        }
        return null;
    }

    private boolean valid(LocalPlayer player, LivingEntity entity, Look look) {
        return !entity.isRemoved() && entity.isAlive() && entity.level() == player.level() && allowed(player, entity, look)
            && player.distanceToSqr(entity) <= MAX_DISTANCE_SQUARED;
    }

    /** As the reference: no hidden NPCs unless asked, no friends, no invisible entity except a player wearing something. */
    private boolean allowed(LocalPlayer player, LivingEntity entity, Look look) {
        if (!look.npcs() && npc(player, entity)) {
            return false;
        }
        if (entity instanceof Player other) {
            if (friends != null && friends.isFriend(other)) {
                return false;
            }
            boolean invisible = other.isInvisible();
            return !invisible || equipped(other);
        }
        return !entity.isInvisible();
    }

    private static boolean equipped(Player player) {
        for (EquipmentSlot slot : SLOTS) {
            if (!player.getItemBySlot(slot).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /** An armour stand, or a player with no latency and an all-zero id: a server's NPC. */
    static boolean npc(LocalPlayer self, LivingEntity entity) {
        if (entity instanceof ArmorStand) {
            return true;
        }
        if (!(entity instanceof Player player) || player == self) {
            return false;
        }
        var connection = Minecraft.getInstance().getConnection();
        if (connection == null) {
            return false;
        }
        PlayerInfo info = connection.getPlayerInfo(player.getUUID());
        if (info != null && info.getLatency() != 0) {
            return false;
        }
        return zero(player.getGameProfile().id()) || zero(player.getUUID());
    }

    static boolean zero(UUID id) {
        return id != null && id.getMostSignificantBits() == 0L && id.getLeastSignificantBits() == 0L;
    }

    /** No block between the eye and the middle of the body; kept 50 ms for the same target. */
    private boolean inSight(LocalPlayer player, LivingEntity target, float partialTick) {
        long nanos = System.nanoTime();
        if (target == sightTarget && nanos - sightTime <= SIGHT_NANOS) {
            return sightResult;
        }
        Vec3 eye = player.getEyePosition(partialTick);
        Vec3 centre = target.getPosition(partialTick).add(0.0, target.getBbHeight() * 0.5, 0.0);
        BlockHitResult hit = player.level().clip(new ClipContext(eye, centre, ClipContext.Block.COLLIDER,
            ClipContext.Fluid.NONE, player));
        sightResult = hit.getType() != HitResult.Type.BLOCK
            || hit.getLocation().distanceToSqr(eye) >= centre.distanceToSqr(eye) - 1e-3;
        sightTarget = target;
        sightTime = nanos;
        return sightResult;
    }

    void render(WorldRender.Context context, Camera camera, LocalPlayer player, LivingEntity target, Look look,
                WorldProjection projection, float guiHeight, long now) {
        switch (look.mode()) {
            case ORIGINAL -> original(context, camera, player, target, look, projection, guiHeight, now);
            case GHOSTS -> ghosts(context, camera, target, look);
            case CIRCLES -> circles(context, camera, target, look);
            case CRYSTALS -> crystals(context, camera, player, target, look);
        }
    }

    // Original: the picture keeps the reference's size in GUI pixels at the middle of the body.

    /**
     * The picture's side in GUI pixels: {@code max(10, 1000 / d) * size / 30 / (fov / 70)} for the
     * camera's distance to the feet, less a tenth of the level distance, never under 0.3 of the size.
     */
    static float originalPixels(float size, float shown, double cameraDistance, double levelDistance, double fov) {
        double scale = Math.max(10.0, 1000.0 / cameraDistance) * (size * shown / 30.0) / (fov == 70.0 ? 1.0 : fov / 70.0);
        return Math.max((float) scale - (float) levelDistance * 0.1f, size * 0.3f);
    }

    /**
     * How far the original picture is moved from the middle of the body toward the camera: out of a
     * body {@code width} wide (its half diagonal and a tenth of a block), never closer than half a block
     * to the camera, never behind the middle.
     */
    static double towardCamera(float width, double cameraDistance) {
        return Math.max(0.0, Math.min(width * 0.71 + 0.1, cameraDistance - 0.5));
    }

    /** The picture's colour: the accent at 0.85 of the fade, toward red by {@code |sin(hurtTime / 2)|}. */
    static int originalColor(int accent, float shown, int hurtTime) {
        int alpha = (int) (255 * shown * 0.85f);
        float hurt = hurtTime > 0 ? (float) Math.abs(Math.sin(hurtTime * 0.5)) : 0.0f;
        return fade(alpha << 24 | accent & 0xFFFFFF, alpha << 24 | 0xFF0000, hurt);
    }

    private void original(WorldRender.Context context, Camera camera, LocalPlayer player, LivingEntity target, Look look,
                          WorldProjection projection, float guiHeight, long now) {
        float partial = context.partialTick();
        Vec3 feet = target.getPosition(partial);
        double cx = feet.x;
        double cy = feet.y + target.getBbHeight() / 2.0f;
        double cz = feet.z;
        Vec3 eye = context.camera();
        Vector3fc up = camera.upVector();
        Vector3fc forward = camera.forwardVector();
        if (!projection.project(cx, cy, cz, projected) || !(projected.z > 0.0f) || !(projected.z < 1.0f)
            || !projection.project(cx + up.x(), cy + up.y(), cz + up.z(), projectedUp)) {
            return;
        }
        float perBlock = Math.abs(projected.y - projectedUp.y);
        double depth = (cx - eye.x) * forward.x() + (cy - eye.y) * forward.y() + (cz - eye.z) * forward.z();
        if (perBlock <= 0.0f || depth <= 0.0) {
            return;
        }
        double fov = Math.toDegrees(2.0 * Math.atan(guiHeight / (2.0 * depth * perBlock)));
        double dx = feet.x - player.getX();
        double dz = feet.z - player.getZ();
        float shown = shown();
        float pixels = originalPixels(look.size(), shown, eye.distanceTo(feet), Math.sqrt(dx * dx + dz * dz), fov);
        RenderType type = MARKER.type(WorldPipelines.Blend.TRANSLUCENT, true);
        if (type == null) {
            return;
        }
        float rotation = (float) (Math.sin(now / 1000.0) * 180.0);
        // The reference draws the picture on the HUD, in front of everything; here it is depth tested, so it is
        // moved along the line to the camera out of the body it marks, and made smaller by the same share to keep
        // its size on screen.
        double toX = eye.x - cx;
        double toY = eye.y - cy;
        double toZ = eye.z - cz;
        double distance = Math.sqrt(toX * toX + toY * toY + toZ * toZ);
        double lift = towardCamera(target.getBbWidth(), distance);
        float side = pixels / perBlock;
        if (lift > 0.0) {
            cx += toX / distance * lift;
            cy += toY / distance * lift;
            cz += toZ / distance * lift;
            side *= (float) ((distance - lift) / distance);
        }
        // The HUD turns the picture clockwise for a positive angle; facing the camera that is negative.
        face(context, camera, cx - eye.x, cy - eye.y, cz - eye.z, -rotation, side);
        quad(context.buffers().getBuffer(type), originalColor(look.accent(), shown, target.hurtTime));
    }

    // Ghosts and circles: glowing points added onto the scene.

    /** Advances both phases by the frame's time and the speed setting, as the reference does. */
    private void advancePhases(float speed) {
        long nanos = System.nanoTime();
        if (lastPhaseNanos == 0L) {
            lastPhaseNanos = nanos;
            return;
        }
        double seconds = (nanos - lastPhaseNanos) / 1_000_000_000.0;
        lastPhaseNanos = nanos;
        double clamped = Mth.clamp(speed, 0.2f, 3.0f);
        rotationPhase = wrap((rotationPhase + seconds * clamped * 0.45) % 1.0);
        wavePhase = wrap((wavePhase + seconds * clamped * 0.7) % 1.0);
    }

    private static double wrap(double phase) {
        return phase < 0.0 ? phase + 1.0 : phase;
    }

    /** How red a hurt target's points are: the hurt time left, over ten ticks. */
    static float hurtFactor(int hurtTime, float partialTick) {
        return Mth.clamp((hurtTime - partialTick) / 10.0f, 0.0f, 1.0f);
    }

    /**
     * One ghost point relative to the feet into {@code out} (x, y, z, size, alpha 0 to 1), or
     * {@code false} when it is too faint or too small to draw.
     */
    static boolean ghost(int layer, int segment, double rotation, double wave, float shown, float width, float height,
                         float[] out) {
        float offset = (float) (segment + GHOST_SEGMENTS) / (GHOST_SEGMENTS * 2.0f);
        float alpha = offset * shown;
        if (alpha <= 0.01f) {
            return false;
        }
        double fraction = segment / (double) GHOST_SEGMENTS;
        double angle = (rotation + fraction + layer / 3.0) % 1.0 * Mth.TWO_PI;
        double phase = (wave + fraction * 0.75 + layer * 0.22) % 1.0;
        double vertical = Math.sin(phase * Mth.TWO_PI) * 0.45 * shown;
        double radius = Math.max(width, 0.55f) * Mth.lerp(offset, 0.6f, 1.0f) * shown;
        float scale = 0.5f * offset * shown;
        if (scale <= 0.01f) {
            return false;
        }
        out[0] = (float) (Math.cos(angle) * radius);
        out[1] = (float) (height / 2.0f + 0.1f + vertical);
        out[2] = (float) (Math.sin(angle) * radius);
        out[3] = Math.max(scale, 0.02f);
        out[4] = alpha;
        return true;
    }

    /** A point's colour: the accent lifted toward white by {@code white}, then toward red by the hurt. */
    static int pointColor(int accent, int alpha, float white, float hurt) {
        int a = alpha << 24;
        return fade(fade(a | accent & 0xFFFFFF, a | 0xFFFFFF, white), a | HURT_RED & 0xFFFFFF, hurt);
    }

    private final float[] point = new float[5];

    private void ghosts(WorldRender.Context context, Camera camera, LivingEntity target, Look look) {
        RenderType type = GLOW.type(WorldPipelines.Blend.ADD, true);
        float shown = Math.clamp(shown(), 0.0f, 1.0f);
        if (type == null || shown <= 0.0f) {
            return;
        }
        float partial = context.partialTick();
        Vec3 feet = target.getPosition(partial).subtract(context.camera());
        float hurt = hurtFactor(target.hurtTime, partial);
        advancePhases(look.speed());
        VertexConsumer out = context.buffers().getBuffer(type);
        for (int layer = 0; layer < GHOST_LAYERS; layer++) {
            for (int segment = 0; segment < GHOST_SEGMENTS; segment++) {
                if (!ghost(layer, segment, rotationPhase, wavePhase, shown, target.getBbWidth(), target.getBbHeight(), point)) {
                    continue;
                }
                int alpha = Mth.clamp(Math.round(point[4] * 255.0f), 0, 255);
                face(context, camera, feet.x + point[0], feet.y + point[1], feet.z + point[2], 0.0f, point[3]);
                quad(out, pointColor(look.accent(), alpha, 0.35f, hurt));
            }
        }
    }

    /** One circle point relative to the feet into {@code out} (x, y, z). */
    static void circlePoint(int cluster, int dot, double rotation, double wave, float shown, float width, float height,
                            float[] out) {
        float radius = Math.max(width * 0.8f, 0.4f);
        double bob = Math.sin(wave * Mth.TWO_PI) * 0.3 * shown;
        double ringY = height * 0.6f + bob + 0.25 * shown;
        double normalized = dot / (double) (CLUSTER_DOTS - 1) - 0.5;
        double fraction = wrap((rotation + cluster / (double) CLUSTERS + normalized * 0.2) % 1.0);
        double angle = fraction * Mth.TWO_PI;
        double radial = 1.0 + normalized * 0.25;
        out[0] = (float) (Math.cos(angle) * radius * radial);
        out[1] = (float) ringY;
        out[2] = (float) (Math.sin(angle) * radius * radial);
    }

    private void circles(WorldRender.Context context, Camera camera, LivingEntity target, Look look) {
        RenderType type = GLOW.type(WorldPipelines.Blend.ADD, true);
        float shown = Math.clamp(shown(), 0.0f, 1.0f);
        if (type == null || shown <= 0.0f) {
            return;
        }
        float partial = context.partialTick();
        advancePhases(look.speed());
        Vec3 feet = target.getPosition(partial).subtract(context.camera());
        float hurt = hurtFactor(target.hurtTime, partial);
        float size = Math.max(0.35f * shown, 0.04f);
        int color = pointColor(look.accent(), Mth.clamp(Math.round(shown * 240.0f), 0, 255), 0.25f, hurt);
        VertexConsumer out = context.buffers().getBuffer(type);
        for (int cluster = 0; cluster < CLUSTERS; cluster++) {
            for (int dot = 0; dot < CLUSTER_DOTS; dot++) {
                circlePoint(cluster, dot, rotationPhase, wavePhase, shown, target.getBbWidth(), target.getBbHeight(), point);
                face(context, camera, feet.x + point[0], feet.y + point[1], feet.z + point[2], 0.0f, size);
                quad(out, color);
            }
        }
    }

    // Crystals: small double pyramids pointing out from the body, each over a faint glow.

    /** Crystal {@code index} of {@code count} relative to the feet into {@code out}: x, y, z and its angle in degrees. */
    static void crystal(int index, int count, float time, float halfWidth, float height, float[] out) {
        float seed1 = (float) Math.sin(index * 1.7f + 0.3f) * 0.5f + 0.5f;
        float seed2 = (float) Math.cos(index * 2.3f + 0.7f) * 0.5f + 0.5f;
        float seed3 = (float) Math.sin(index * 3.1f + 1.1f) * 0.5f + 0.5f;
        float angle = time + index * (360.0f / count) + seed1 * 12.0f;
        float radius = halfWidth + 0.25f + seed3 * 0.15f;
        out[0] = radius * (float) Math.cos(Math.toRadians(angle));
        out[1] = seed2 * height;
        out[2] = radius * (float) Math.sin(Math.toRadians(angle));
        out[3] = angle;
    }

    /** Ease-out cubic, the crystals' growth. */
    static float easeOutCubic(float t) {
        float c = 1.0f - t;
        return 1.0f - c * c * c;
    }

    /** The eight faces: tip, two waist corners; the first two lit, the next two plain, the lower four shaded. */
    private static final float[][] FACES = {
        {0, 0, 1, -0.5f, 0, 0, 0, 0.5f, 0}, {0, 0, 1, 0, 0.5f, 0, 0.5f, 0, 0},
        {0, 0, 1, 0.5f, 0, 0, 0, -0.5f, 0}, {0, 0, 1, 0, -0.5f, 0, -0.5f, 0, 0},
        {0, 0, -1, 0, 0.5f, 0, -0.5f, 0, 0}, {0, 0, -1, 0.5f, 0, 0, 0, 0.5f, 0},
        {0, 0, -1, 0, -0.5f, 0, 0.5f, 0, 0}, {0, 0, -1, -0.5f, 0, 0, 0, -0.5f, 0}
    };

    private final Matrix4f body = new Matrix4f();

    private void crystals(WorldRender.Context context, Camera camera, LocalPlayer player, LivingEntity target, Look look) {
        float shown = shown();
        if (shown <= 0.01f) {
            return;
        }
        float eased = easeOutCubic(shown);
        float partial = context.partialTick();
        Vec3 feet = target.getPosition(partial).subtract(context.camera());
        float time = (player.tickCount + partial) * 6.0f;
        float halfWidth = target.getBbWidth() * 0.5f;
        float height = target.getBbHeight();
        int count = Math.max(1, look.crystals());
        int rgb = look.accent() & 0xFFFFFF;
        float scale = 0.18f * eased;
        RenderType glow = GLOW.type(WorldPipelines.Blend.ADD, true);
        if (glow != null) {
            VertexConsumer out = context.buffers().getBuffer(glow);
            int color = Math.max(0, Math.min(255, (int) (255 * (shown * 0.3f)))) << 24 | rgb;
            for (int index = 0; index < count; index++) {
                crystal(index, count, time, halfWidth, height, point);
                face(context, camera, feet.x + point[0], feet.y + point[1], feet.z + point[2], 0.0f, scale * 3.6f);
                quad(out, color);
            }
        }
        int r = rgb >> 16 & 255;
        int g = rgb >> 8 & 255;
        int b = rgb & 255;
        int alpha = (int) (180 * (shown * 0.7f));
        int plain = alpha << 24 | rgb;
        int lit = alpha << 24 | Math.min(255, (int) (r * 1.3f)) << 16 | Math.min(255, (int) (g * 1.3f)) << 8
            | Math.min(255, (int) (b * 1.3f));
        int shaded = alpha << 24 | (int) (r * 0.6f) << 16 | (int) (g * 0.6f) << 8 | (int) (b * 0.6f);
        VertexConsumer out = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_TRIANGLES);
        for (int index = 0; index < count; index++) {
            crystal(index, count, time, halfWidth, height, point);
            body.set(context.pose().last().pose())
                .translate((float) feet.x + point[0], (float) feet.y + point[1], (float) feet.z + point[2])
                .rotate(Axis.YP.rotationDegrees(-point[3] + 90.0f))
                .scale(scale);
            for (int face = 0; face < FACES.length; face++) {
                float[] f = FACES[face];
                int color = face < 2 ? lit : face < 4 ? plain : shaded;
                out.addVertex(body, f[0], f[1], f[2]).setColor(color);
                out.addVertex(body, f[3], f[4], f[5]).setColor(color);
                out.addVertex(body, f[6], f[7], f[8]).setColor(color);
            }
        }
    }

    // Shared drawing.

    /** Each channel mixed as the reference does: {@code (int) (a (1 - t) + b t)}. */
    static int fade(int from, int to, float t) {
        int a = (int) ((from >>> 24) * (1 - t) + (to >>> 24) * t);
        int r = (int) ((from >> 16 & 255) * (1 - t) + (to >> 16 & 255) * t);
        int g = (int) ((from >> 8 & 255) * (1 - t) + (to >> 8 & 255) * t);
        int b = (int) ((from & 255) * (1 - t) + (to & 255) * t);
        return a << 24 | r << 16 | g << 8 | b;
    }

    /** Sets the billboard matrix: at the camera-relative point, facing the camera, rolled, {@code size} across. */
    private void face(WorldRender.Context context, Camera camera, double x, double y, double z, float degrees, float size) {
        billboard.set(context.pose().last().pose()).translate((float) x, (float) y, (float) z).rotate(camera.rotation());
        if (degrees != 0.0f) {
            billboard.rotate(Axis.ZP.rotationDegrees(degrees));
        }
        billboard.scale(size);
    }

    /** A unit square on the billboard, the picture upright: its top row at the top. */
    private void quad(VertexConsumer out, int color) {
        out.addVertex(billboard, -0.5f, 0.5f, 0.0f).setUv(0.0f, 0.0f).setColor(color);
        out.addVertex(billboard, -0.5f, -0.5f, 0.0f).setUv(0.0f, 1.0f).setColor(color);
        out.addVertex(billboard, 0.5f, -0.5f, 0.0f).setUv(1.0f, 1.0f).setColor(color);
        out.addVertex(billboard, 0.5f, 0.5f, 0.0f).setUv(1.0f, 0.0f).setColor(color);
    }
}
