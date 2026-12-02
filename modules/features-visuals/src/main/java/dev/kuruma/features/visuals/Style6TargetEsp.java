package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.TargetRings;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Camera;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3d;

/**
 * The sixth style's Target ESP (ADR-0120): marks round the targeted living entity in one of six
 * modes - ghosts (glowing points on six tilted circles), a ring running up and down with a fading
 * band, a spinning picture, an orbit of arrows, diamonds or cubes in layers, rings running out of
 * the silhouette on screen ({@link TargetRings}) or ribbons winding round the target and trailing
 * its movement. Every mark fades in and out over half a second; a hit tints it and speeds it up.
 *
 * <p>Formulas, constants and timings are those of the reference, written anew. What differs is the
 * owner's rule for marks (ADR-0112): a mark shows only within 20 blocks and while the player has a
 * line of sight to the entity, and every mark is depth tested.
 */
final class Style6TargetEsp {

    /** Farthest a mark shows, squared: the owner's 20 blocks (the reference: 100). */
    static final double MAX_DISTANCE_SQUARED = MarkRange.SQUARED;
    /** A fade's length, from wherever it stands. */
    static final double FADE_MILLIS = 500.0;
    /** Points along each ribbon, and the last index. */
    static final int RIBBON_POINTS = 44;
    private static final int RIBBON_LAST = RIBBON_POINTS - 1;
    /** Below this, a vector is taken as having no direction. */
    private static final double TINY = 9.99999658950374E-4;
    private static final double TURN = 6.283185895793643;
    /** The scanner band's half widths, core and halo, at a model 1.8 blocks tall, and its pull towards the camera. */
    private static final float SCAN_CORE = 0.05f;
    private static final float SCAN_HALO = 0.22f;
    private static final float SCAN_PULL = 0.998f;

    enum Mode { GHOSTS, CIRCLE, SQUARE, ORBIT, RINGS, RIBBONS, SCANNER }

    enum Shape { ARROWS, DIAMONDS, CUBES }

    /** Everything a frame needs from the settings. */
    record Look(Mode mode, float ghostSpeed, float ghostSize, int ghostCount, float circleSpeed, float squareSpeed,
                float squareSize, Shape shape, float orbitSpeed, int orbitCount, int orbitLayers, float orbitSpacing,
                float orbitDistance, float orbitSize, boolean orbitSpin, boolean orbitGlow, float orbitGlowSize,
                float orbitGlowAlpha, int ribbonCount, float ribbonLength, float ribbonSpeed, float ribbonSize,
                float ribbonGlow, boolean ribbonTrail, float ringStep, float ringWidth, float ringRange, float ringSpeed,
                int baseColor, boolean hitEffects, boolean hitTint, int hitColor, boolean hitSpeedUp,
                float hitMultiplier, float hitDuration) {

        /** How fast the spin and the phase run in this mode, before a hit speeds them up; 1.5 in the others. */
        float modeSpeed() {
            return switch (mode) {
                case GHOSTS -> ghostSpeed;
                case CIRCLE -> circleSpeed;
                case SQUARE -> squareSpeed;
                case ORBIT -> orbitSpeed;
                default -> 1.5f;
            };
        }
    }

    /**
     * A fade toward 0 or 1 over half a second from where it stands, linear. As in the reference, a
     * fade under way is not turned round toward a value it started from, is heading to or stands
     * at: a target lost while fading in first finishes fading in.
     */
    static final class Fade {
        private long began;
        private double length;
        private double start;
        private double end;
        private double now;

        private double done(long millis) {
            if (length <= 0) {
                return 1.0;
            }
            return (millis - began) / length;
        }

        boolean running(long millis) {
            return done(millis) < 1.0;
        }

        void toward(double goal, long millis) {
            boolean busy = running(millis);
            if (busy && (goal == start || goal == end || goal == now)) {
                return;
            }
            start = now;
            end = goal;
            began = millis;
            length = FADE_MILLIS;
        }

        void update(long millis) {
            if (running(millis)) {
                now = start + (end - start) * done(millis);
                return;
            }
            now = end;
            start = end;
            began = 0;
        }

        double value() {
            return now;
        }

        double target() {
            return end;
        }
    }

    /** One marked entity. */
    static final class Mark {
        final Fade fade = new Fade();
        /** Degrees, 0 to 360. */
        double spin;
        /** Radians, unbounded. */
        double phase;
        int lastHurt;
        long hitStart = Long.MIN_VALUE;
        boolean visible;
    }

    private static final float[] SIN = new float[361];
    private static final float[] COS = new float[361];
    private static final Vector3d[] GHOST_AXES = {
        unit(new Vector3d(1, 1, 1)), unit(new Vector3d(-1, 1, -1)), unit(new Vector3d(1, -1, 1)),
        unit(new Vector3d(-1, -1, 1)), unit(new Vector3d(1, 1, -1)), unit(new Vector3d(-1, -1, -1))
    };
    private static final Vector3d WORLD_UP = new Vector3d(0, 1, 0);
    private static final Vector3d WORLD_X = new Vector3d(1, 0, 0);
    private static final double GHOST_ARC = Math.toRadians(50.0) / 15.0;
    private static final double GHOST_MARGIN = 0.3000000610967008;
    private static final double GHOST_SPREAD = 3.141592895733897 / 2.0;
    private static final double GHOST_POLE = 0.9900000244327833;

    static {
        for (int degree = 0; degree < SIN.length; degree++) {
            SIN[degree] = (float) Math.sin(Math.toRadians(degree));
            COS[degree] = (float) Math.cos(Math.toRadians(degree));
        }
    }

    private static final WorldTexture TARGET = WorldTexture.classpath("/assets/kuruma/textures/targetrender/style6_target.png");
    private static final WorldTexture BLOOM = WorldTexture.classpath("/assets/kuruma/textures/body_glow.png");

    private final Map<LivingEntity, Mark> marks = new IdentityHashMap<>();
    private final RibbonHistory history = new RibbonHistory();
    private final List<LivingEntity> gone = new ArrayList<>();
    private final Ribbons ribbonSet = new Ribbons();
    private final Matrix4f billboard = new Matrix4f();
    private final Vector3d first = new Vector3d();
    private final Vector3d second = new Vector3d();
    private final Vector3d third = new Vector3d();
    private final Vector3d fourth = new Vector3d();
    private final Vector3d slot = new Vector3d();
    private LivingEntity historyOwner;
    private LivingEntity target;
    private long lastSeen;
    private boolean following;
    private long lastFrame = System.currentTimeMillis();
    private Look lastLook;

    /** {@code v} divided by its length, in place. */
    static Vector3d unit(Vector3d v) {
        double length = Math.sqrt(v.x * v.x + v.y * v.y + v.z * v.z);
        return v.set(v.x / length, v.y / length, v.z / length);
    }

    /** {@code a × b} into {@code dest}, plainly multiplied (no fused operations). */
    static Vector3d cross(Vector3d a, Vector3d b, Vector3d dest) {
        return dest.set(a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x);
    }

    void clear() {
        marks.clear();
        history.reset();
        historyOwner = null;
        target = null;
        following = false;
        lastLook = null;
    }

    /**
     * A tick: the living entity under the crosshair (never oneself, never an invisible one) becomes
     * the target; once the crosshair rests on no entity, it stays the target for {@code lifetime}
     * seconds (on another, non-living entity it stays). Each mark's line of sight is checked here.
     */
    void tick(LocalPlayer player, HitResult crosshair, float lifetime, long now) {
        if (!(crosshair instanceof EntityHitResult hit)) {
            if (following && now - lastSeen >= (long) (int) (lifetime * 1000.0f)) {
                following = false;
                target = null;
            }
        } else if (hit.getEntity() instanceof LivingEntity living && living != player && allowed(player, living) && player.hasLineOfSight(living)) {
            following = true;
            lastSeen = now;
            target = living;
        }
        marks.forEach((entity, mark) -> mark.visible = player.hasLineOfSight(entity));
    }

    /** Whether {@code entity} may carry a mark now: alive, here, of some size and within 20 blocks. */
    static boolean allowed(LocalPlayer player, LivingEntity entity) {
        if (entity == null || !entity.isAlive() || entity.isSpectator() || entity.level() != player.level()
            || entity.isInvisibleTo(player)) {
            return false;
        }
        return entity.getBbWidth() > 0.0f && entity.getBbHeight() > 0.0f && entity.distanceToSqr(player) <= MAX_DISTANCE_SQUARED;
    }

    private boolean valid(LocalPlayer player, LivingEntity entity, Mark mark) {
        return allowed(player, entity) && (mark == null || mark.visible);
    }

    /** The mark most shown, above 0.01: the rings' and the lost target's ribbons' owner. */
    LivingEntity strongest(LocalPlayer player) {
        LivingEntity best = null;
        double most = 0.01;
        for (var entry : marks.entrySet()) {
            double shown = entry.getValue().fade.value();
            if (shown > most && valid(player, entry.getKey(), entry.getValue())) {
                best = entry.getKey();
                most = shown;
            }
        }
        return best;
    }

    /** The rings of this frame, for the same entity chosen when its model is captured. */
    TargetRings.Look rings(LivingEntity owner) {
        Look look = lastLook;
        if (owner == null || look == null || look.mode() != Mode.RINGS) {
            return null;
        }
        float missing = 1.0f - (float) marks.get(owner).fade.value();
        float reach = 1.0f - missing * missing;
        return new TargetRings.Look(look.ringStep(), look.ringWidth(), look.ringRange() * reach, look.ringSpeed(),
            color(look, owner) & 0xFFFFFF, owner.getBoundingBox());
    }

    void prepare(LocalPlayer player, Look look, long now) {
        lastLook = look;
        float delta = Math.clamp((now - lastFrame) / 1000.0f, 0.0f, 0.1f);
        lastFrame = now;
        if (target != null && valid(player, target, marks.get(target))) {
            Mark mark = marks.get(target);
            if (mark == null) {
                mark = new Mark();
                mark.visible = true;
                marks.put(target, mark);
            }
            mark.fade.toward(1.0, now);
        }
        gone.clear();
        for (var entry : marks.entrySet()) {
            LivingEntity entity = entry.getKey();
            Mark mark = entry.getValue();
            if (valid(player, entity, mark)) {
                if (entity != target) {
                    mark.fade.toward(0.0, now);
                }
                mark.fade.update(now);
                if (mark.fade.running(now) || mark.fade.target() != 0.0) {
                    advance(look, entity, mark, delta, now);
                    continue;
                }
            }
            gone.add(entity);
        }
        gone.forEach(marks::remove);
    }

    boolean claims(WorldRender.Context context, LocalPlayer player, LivingEntity entity) {
        Mark mark = marks.get(entity);
        return mark != null && drawable(context, entity, mark, ribbonOwner(player));
    }

    void render(WorldRender.Context context, Camera camera, LocalPlayer player, long now,
                java.util.function.Predicate<LivingEntity> allowed) {
        if (lastLook.mode() == Mode.RINGS) {
            return;
        }
        LivingEntity ribbon = ribbonOwner(player);
        Frame frame = new Frame(context, camera, lastLook, context.partialTick());
        for (var entry : marks.entrySet()) {
            LivingEntity entity = entry.getKey();
            Mark mark = entry.getValue();
            if (drawable(context, entity, mark, ribbon) && allowed.test(entity)) {
                draw(frame, entity, mark, now);
            }
        }
    }

    private LivingEntity ribbonOwner(LocalPlayer player) {
        if (lastLook.mode() != Mode.RIBBONS) {
            return null;
        }
        return target != null && valid(player, target, marks.get(target)) ? target : strongest(player);
    }

    private boolean drawable(WorldRender.Context context, LivingEntity entity, Mark mark, LivingEntity ribbon) {
        if (mark.fade.value() <= 0 || !context.frustum().isVisible(entity.getBoundingBox().inflate(entity.getBbWidth()))) {
            return false;
        }
        return switch (lastLook.mode()) {
            case RIBBONS -> entity == ribbon;
            case GHOSTS -> BLOOM.type(WorldPipelines.Blend.ADD, true) != null;
            case SQUARE -> TARGET.type(WorldPipelines.Blend.TRANSLUCENT, true) != null;
            case CIRCLE, ORBIT, SCANNER -> true;
            case RINGS -> false;
        };
    }

    private void draw(Frame frame, LivingEntity entity, Mark mark, long now) {
        float shown = (float) mark.fade.value();
        Mode mode = frame.look().mode();
        if (mode == Mode.GHOSTS) {
            ghosts(frame, entity, mark, shown);
        } else if (mode == Mode.CIRCLE) {
            circle(frame, entity, mark, shown);
        } else if (mode == Mode.SQUARE) {
            square(frame, entity, mark, shown);
        } else if (mode == Mode.ORBIT) {
            orbit(frame, entity, mark, shown);
        } else if (mode == Mode.RIBBONS) {
            ribbons(frame, entity, shown, now);
        } else if (mode == Mode.SCANNER) {
            scanner(frame, entity, mark, shown);
        }
    }

    /** One frame's drawing context. */
    private record Frame(WorldRender.Context context, Camera camera, Look look, float partial) {

        Vec3 eye() {
            return context.camera();
        }

        PoseStack.Pose pose() {
            return context.pose().last();
        }
    }

    /**
     * The scanner: a glowing band travelling up and down the target's model (ADR-0244). The model's quads are
     * taken in the pose it is drawn in this frame and painted by the scanner shader, depth-tested against the
     * world, so a target behind a wall shows nothing; marks reach no further than 20 blocks.
     */
    private void scanner(Frame frame, LivingEntity entity, Mark mark, float shown) {
        FormBody body = FormBody.frame(entity, frame.partial());
        if (body == null) {
            return;
        }
        Vec3 feet = entity.getPosition(frame.partial());
        Vec3 eye = frame.eye();
        float x = (float) (feet.x - eye.x);
        float y = (float) (feet.y - eye.y);
        float z = (float) (feet.z - eye.z);
        java.nio.ByteBuffer vertices = dev.kuruma.render.ModelForms.scratchVertices(
            dev.kuruma.render.ModelForms.Shader.SCANNER, body.quads * 6);
        int[] order = {0, 1, 2, 0, 2, 3};
        for (int q = 0; q < body.quads; q++) {
            for (int c : order) {
                vertices.putFloat(x + body.x(q, c)).putFloat(y + body.y(q, c)).putFloat(z + body.z(q, c))
                    .putFloat(body.u(q, c)).putFloat(body.v(q, c));
            }
        }
        float height = entity.getBbHeight();
        float plane = y + height * scannerPhase(mark.phase);
        float scale = height / 1.8f;
        int color = color(frame.look(), entity);
        java.nio.ByteBuffer uniforms = dev.kuruma.render.ModelForms.scratchUniforms(128);
        com.mojang.blaze3d.buffers.Std140Builder.intoBuffer(uniforms).putMat4f(frame.context().pose().last().pose())
            .putVec4((color >> 16 & 255) / 255.0f, (color >> 8 & 255) / 255.0f, (color & 255) / 255.0f, shown)
            .putVec4(plane, SCAN_CORE * scale, SCAN_HALO * scale, 1.0f).putVec4(0.0f, 0.0f, 0.0f, 0.0f)
            .putVec4(SCAN_PULL, 0.0f, 0.0f, 0.0f);
        dev.kuruma.render.ModelForms.drawOnce(dev.kuruma.render.ModelForms.Shader.SCANNER,
            dev.kuruma.render.ModelForms.Pass.PREMULTIPLIED, vertices, body.quads * 6, body.skin, uniforms);
    }

    /** Where the scanner stands on the model, 0 at the feet to 1 over the head: a smooth there-and-back. */
    static float scannerPhase(double phase) {
        return (float) (0.5 - 0.5 * Math.cos(phase));
    }

    /** Spin (degrees) and phase (radians) move on by the frame's time at the mode's speed. */
    private static void advance(Look look, LivingEntity entity, Mark mark, float delta, long now) {
        float speed = speed(look, entity, mark, now);
        mark.phase += delta * speed * 2.5;
        mark.spin = (mark.spin + delta * speed * 50.0) % 360.0;
    }

    /**
     * The mode's speed, raised after a hit (the entity's hurt time reaching 9 again): over the
     * effect's length the factor eases up to the multiplier within the first 15 % and back down.
     */
    static float speed(Look look, LivingEntity entity, Mark mark, long now) {
        float base = look.modeSpeed();
        if (!(look.hitEffects() && look.hitSpeedUp())) {
            return base;
        }
        boolean struck = entity.hurtTime >= 9 && mark.lastHurt < 9;
        mark.lastHurt = entity.hurtTime;
        if (struck) {
            mark.hitStart = now;
        }
        float since = mark.hitStart == Long.MIN_VALUE ? Float.MAX_VALUE : (now - mark.hitStart) / 1000.0f;
        if (since > look.hitDuration()) {
            return base;
        }
        float boost = look.hitMultiplier() - 1.0f;
        return base * (1.0f + boost * hitCurve(since / look.hitDuration()));
    }

    /** Smooth rise over the first 15 % of the effect, smooth fall over the rest. */
    static float hitCurve(float progress) {
        return progress < 0.15f ? smooth(progress / 0.15f) : 1.0f - smooth((progress - 0.15f) / 0.85f);
    }

    private static float smooth(float t) {
        return t * t * (3.0f - 2.0f * t);
    }

    /** The mark's colour: the base, turned toward the hit colour by the hurt time (10 ticks) while hurt. */
    static int color(Look look, LivingEntity entity) {
        boolean tinted = look.hitEffects() && look.hitTint() && entity.hurtTime > 0;
        return tinted ? blend(look.baseColor(), look.hitColor(), entity.hurtTime / 10.0f) : look.baseColor();
    }

    /** The reference's hurt blend: each channel moved toward {@code to}, truncated; opaque. */
    static int blend(int from, int to, float amount) {
        int out = 0xFF000000;
        for (int shift = 0; shift <= 16; shift += 8) {
            int a = from >> shift & 255;
            int b = to >> shift & 255;
            out |= Math.clamp((int) (a + (b - a) * amount), 0, 255) << shift;
        }
        return out;
    }

    private static int withAlpha(int color, int alpha) {
        return Math.clamp(alpha, 0, 255) << 24 | color & 0xFFFFFF;
    }

    // Ghosts: on each of up to six circles tilted along a cube's diagonals, fifteen points over 50°.

    private void ghosts(Frame frame, LivingEntity entity, Mark mark, float shown) {
        Vec3 feet = entity.getPosition(frame.partial());
        double middle = feet.y + Math.max(entity.getBbHeight(), 0.5f) / 2.0f;
        double reach = Math.max(entity.getBbWidth(), 0.5f) + GHOST_MARGIN;
        int color = withAlpha(color(frame.look(), entity), Math.max(1, (int) (shown * 150.0)));
        for (int ghost = 0; ghost < frame.look().ghostCount(); ghost++) {
            Vector3d axis = GHOST_AXES[ghost];
            unit(cross(axis, Math.abs(axis.y) > GHOST_POLE ? WORLD_X : WORLD_UP, first));
            unit(cross(axis, first, second));
            double lead = mark.phase + ghost * GHOST_SPREAD;
            for (int point = 0; point < 15; point++) {
                double angle = point * GHOST_ARC + lead;
                along(first, Math.cos(angle), second, Math.sin(angle), reach, slot);
                float size = frame.look().ghostSize() * (1.0f + point / 15.0f);
                glowPoint(frame, feet.x + slot.x, middle + slot.y, feet.z + slot.z, size, color);
            }
        }
    }

    /** {@code (a·ka + b·kb)·scale} into {@code dest}. */
    private static void along(Vector3d a, double ka, Vector3d b, double kb, double scale, Vector3d dest) {
        dest.set((a.x * ka + b.x * kb) * scale, (a.y * ka + b.y * kb) * scale, (a.z * ka + b.z * kb) * scale);
    }

    /**
     * A soft point facing the camera: added onto the scene, or for a dark colour (brightness under
     * 0.2, which adds almost nothing) a faint white halo a fifth larger with the colour blended over
     * it. Drawn at once, as the reference does, so dark points blend in the order they come.
     */
    private void glowPoint(Frame frame, double x, double y, double z, float size, int color) {
        int alpha = color >>> 24;
        if (alpha == 0) {
            return;
        }
        int sum = (color >> 16 & 255) + (color >> 8 & 255) + (color & 255);
        boolean dark = sum / 765.0f < 0.2f;
        RenderType type = BLOOM.type(dark ? WorldPipelines.Blend.TRANSLUCENT : WorldPipelines.Blend.ADD, true);
        if (type == null) {
            return;
        }
        Vec3 eye = frame.eye();
        VertexConsumer out = frame.context().buffers().getBuffer(type);
        face(frame, x - eye.x, y - eye.y, z - eye.z, 0.0f, dark ? size * 1.2f : size);
        if (dark) {
            quad(out, Math.round(alpha * 0.3f) << 24 | 0xFFFFFF);
            billboard.scale(0.8333333f);
        }
        quad(out, color);
        frame.context().flush(type);
    }

    /** Sets the billboard matrix: at the point, turned to the camera, rolled by {@code degrees}, scaled. */
    private void face(Frame frame, double x, double y, double z, float degrees, float scale) {
        billboard.set(frame.pose().pose()).translate((float) x, (float) y, (float) z).rotate(frame.camera().rotation());
        if (degrees != 0.0f) {
            billboard.rotate(Axis.ZP.rotationDegrees(degrees));
        }
        billboard.scale(scale);
    }

    private void quad(VertexConsumer out, int color) {
        for (int corner = 0; corner < 4; corner++) {
            float u = corner == 1 || corner == 2 ? 1.0f : 0.0f;
            float v = corner >= 2 ? 1.0f : 0.0f;
            out.addVertex(billboard, u - 0.5f, v - 0.5f, 0.0f).setUv(u, v).setColor(color);
        }
    }

    // Circle: a ring eased between feet and head, a band fading behind it, its edge a 2-pixel line.

    /** Whether the circle is on its way down at {@code phase}. */
    static boolean falling(double phase) {
        return phase % TURN > TURN / 2.0;
    }

    /** Where the ring stands, 0 at the feet to 1 at the head (ease in and out, quadratic). */
    static double circleHeight(double phase) {
        double t = phase % TURN / (TURN / 2.0);
        t = falling(phase) ? t - 1.0 : 1.0 - t;
        if (t < 0.5) {
            return 2.0 * t * t;
        }
        return 1.0 - Math.pow(-2.0 * t + 2.0, 2.0) / 2.0;
    }

    private void circle(Frame frame, LivingEntity entity, Mark mark, float shown) {
        Vec3 feet = entity.getPosition(frame.partial());
        Vec3 eye = frame.eye();
        float height = entity.getBbHeight();
        float radius = entity.getBbWidth() * 0.7f;
        double level = circleHeight(mark.phase);
        double trail = height / 2.0f * (level > 0.5 ? 1.0 - level : level) * (falling(mark.phase) ? -1 : 1);
        float ringY = (float) (feet.y + height * level - eye.y);
        float tailY = (float) (feet.y + height * level + trail - eye.y);
        double cx = feet.x - eye.x;
        double cz = feet.z - eye.z;
        int color = color(frame.look(), entity);
        float red = (color >> 16 & 255) / 255.0f;
        float green = (color >> 8 & 255) / 255.0f;
        float blue = (color & 255) / 255.0f;
        PoseStack.Pose pose = frame.pose();
        VertexConsumer lines = frame.context().buffers().getBuffer(WorldPipelines.TRANSLUCENT_WIDE_LINES);
        for (int degree = 0; degree < 360; degree++) {
            for (int end = degree; end <= degree + 1; end++) {
                lines.addVertex(pose, (float) (cx + COS[end] * radius), ringY, (float) (cz + SIN[end] * radius))
                    .setColor(red, green, blue, shown).setNormal(pose, -SIN[degree], 0.0f, COS[degree]).setLineWidth(2.0f);
            }
        }
        frame.context().flush(WorldPipelines.TRANSLUCENT_WIDE_LINES);
        float bandAlpha = 0.39215687f * shown;
        VertexConsumer band = frame.context().buffers().getBuffer(WorldPipelines.SORTED_TRANSLUCENT_TRIANGLES);
        for (int degree = 0; degree < 360; degree++) {
            float x1 = (float) (cx + COS[degree] * radius);
            float z1 = (float) (cz + SIN[degree] * radius);
            float x2 = (float) (cx + COS[degree + 1] * radius);
            float z2 = (float) (cz + SIN[degree + 1] * radius);
            band.addVertex(pose, x1, ringY, z1).setColor(red, green, blue, bandAlpha);
            band.addVertex(pose, x1, tailY, z1).setColor(red, green, blue, 0.0f);
            band.addVertex(pose, x2, tailY, z2).setColor(red, green, blue, 0.0f);
            band.addVertex(pose, x1, ringY, z1).setColor(red, green, blue, bandAlpha);
            band.addVertex(pose, x2, tailY, z2).setColor(red, green, blue, 0.0f);
            band.addVertex(pose, x2, ringY, z2).setColor(red, green, blue, bandAlpha);
        }
        frame.context().flush(WorldPipelines.SORTED_TRANSLUCENT_TRIANGLES);
    }

    // Square: the target picture at the body's middle, rolled by the spin, breathing by 5 %.

    private void square(Frame frame, LivingEntity entity, Mark mark, float shown) {
        RenderType type = TARGET.type(WorldPipelines.Blend.TRANSLUCENT, true);
        if (type == null) {
            return;
        }
        Vec3 feet = entity.getPosition(frame.partial());
        Vec3 eye = frame.eye();
        double breath = 1.0 + 0.0500000015302267 * Math.sin(mark.phase);
        float size = (float) (frame.look().squareSize() * breath) * shown;
        face(frame, feet.x - eye.x, feet.y + entity.getBbHeight() / 2.0f - eye.y, feet.z - eye.z, (float) mark.spin, size);
        quad(frame.context().buffers().getBuffer(type), withAlpha(color(frame.look(), entity), Math.max(1, (int) (shown * 255.0f))));
        frame.context().flush(type);
    }

    // Orbit: layers of solids round the body, each layer's ring narrower toward the ends.

    /**
     * Puts the point of layer {@code layer}, place {@code index} into {@code slot}; the layer's ring
     * is 30 % narrower at the outermost layers and odd layers turn half a place.
     */
    private void orbitSlot(Look look, Vec3 feet, float height, double spin, float radius, int layer, int index) {
        int count = look.orbitCount();
        int layers = look.orbitLayers();
        float middle = (layers - 1) / 2.0f;
        float span = height * look.orbitSpacing();
        float lift = (height - span) / 2.0f + span * layer / (layers - 1);
        float narrowing = 1.0f - Math.abs(layer - middle) / Math.max(middle, 0.001f) * 0.3f;
        float ring = radius * narrowing;
        double turn = 360.0 / count / 2.0 * (layer % 2);
        double angle = Math.toRadians(spin + turn + 360.0 * index / count);
        slot.set((float) (feet.x + ring * Math.cos(angle)), (float) (feet.y + lift), (float) (feet.z + ring * Math.sin(angle)));
    }

    private void orbit(Frame frame, LivingEntity entity, Mark mark, float shown) {
        Look look = frame.look();
        Vec3 feet = entity.getPosition(frame.partial());
        float height = entity.getBbHeight();
        double centreY = feet.y + height / 2.0f;
        float size = look.orbitSize() * shown;
        float radius = (float) (look.orbitDistance() + entity.getBbWidth() / 2.0f + Math.sin(mark.phase) * 0.08000002625566278);
        double spin = look.orbitSpin() ? mark.spin : 0.0;
        int color = color(look, entity);
        if (look.orbitGlow()) {
            int glow = withAlpha(color, (int) (shown * 255.0f * look.orbitGlowAlpha()));
            for (int layer = 0; layer < look.orbitLayers(); layer++) {
                for (int index = 0; index < look.orbitCount(); index++) {
                    orbitSlot(look, feet, height, spin, radius, layer, index);
                    if (look.shape() == Shape.ARROWS) {
                        first.set(feet.x - slot.x, centreY - slot.y, feet.z - slot.z);
                        if (first.length() > TINY) {
                            unit(first);
                        }
                        double push = size * 0.75f;
                        slot.set((float) (slot.x + first.x * push), (float) (slot.y + first.y * push), (float) (slot.z + first.z * push));
                    }
                    glowPoint(frame, slot.x, slot.y, slot.z, look.orbitGlowSize(), glow);
                }
            }
        }
        Solids solids = new Solids(frame.context().buffers().getBuffer(WorldPipelines.SORTED_TRANSLUCENT_TRIANGLES),
            frame.pose(), frame.eye(), color, (int) (shown * 220.0f));
        for (int layer = 0; layer < look.orbitLayers(); layer++) {
            for (int index = 0; index < look.orbitCount(); index++) {
                orbitSlot(look, feet, height, spin, radius, layer, index);
                Vector3d forward = unit(first.set(feet.x - slot.x, centreY - slot.y, feet.z - slot.z));
                Vector3d right = cross(forward, WORLD_UP, second);
                if (right.length() > TINY) {
                    unit(right);
                }
                Vector3d up = cross(right, forward, third);
                switch (look.shape()) {
                    case ARROWS -> solids.solid(slot, size, size, size, ARROW, ARROW_FACES, forward, up, right);
                    case DIAMONDS -> solids.solid(slot, size, size * 0.6f, size * 0.6f, DIAMOND, DIAMOND_FACES, up, right,
                        cross(up, right, fourth));
                    case CUBES -> solids.solid(slot, size, size, size, CUBE, CUBE_FACES, up, right, cross(up, right, fourth));
                }
            }
        }
        frame.context().flush(WorldPipelines.SORTED_TRANSLUCENT_TRIANGLES);
    }

    /** A pyramid pointing inward: the tip 1.5 sizes ahead, a square of half a size across behind it. */
    private static final double[][] ARROW = {{1.5, 0, 0}, {0, 0.5, 0}, {0, -0.5, 0}, {0, 0, 0.5}, {0, 0, -0.5}};
    private static final int[][] ARROW_FACES = {{0, 1, 3}, {0, 3, 2}, {0, 2, 4}, {0, 4, 1}};
    /** An octahedron 2.4 sizes tall; its waist, in units of 0.6 size, a square of side 2. */
    private static final double[][] DIAMOND = {
        {1.2000001195824168, 0, 0}, {-1.2000001195824168, 0, 0}, {0, 1, 1}, {0, 1, -1}, {0, -1, -1}, {0, -1, 1}
    };
    private static final int[][] DIAMOND_FACES = {
        {0, 2, 3}, {0, 3, 4}, {0, 4, 5}, {0, 5, 2}, {1, 3, 2}, {1, 4, 3}, {1, 5, 4}, {1, 2, 5}
    };
    /** A cube of one size; corners in the order of the three signs, the first slowest. */
    private static final double[][] CUBE = new double[8][];
    private static final int[][] CUBE_FACES = {
        {0, 1, 3}, {0, 3, 2}, {4, 6, 7}, {4, 7, 5}, {0, 4, 5}, {0, 5, 1},
        {2, 3, 7}, {2, 7, 6}, {0, 2, 6}, {0, 6, 4}, {1, 5, 7}, {1, 7, 3}
    };

    static {
        for (int corner = 0; corner < CUBE.length; corner++) {
            CUBE[corner] = new double[]{(corner >> 2) - 0.5, (corner >> 1 & 1) - 0.5, (corner & 1) - 0.5};
        }
    }

    /** The orbit's solids, as triangles whose first corner is a quarter more opaque than the other two. */
    private record Solids(VertexConsumer out, PoseStack.Pose pose, Vec3 eye, int color, int alpha) {

        /** {@code shape}'s corners: units {@code ua}, {@code ub}, {@code uc} along a, b, c times the table, from {@code at}. */
        void solid(Vector3d at, float ua, float ub, float uc, double[][] shape, int[][] faces, Vector3d a, Vector3d b, Vector3d c) {
            float[] corners = new float[shape.length * 3];
            for (int i = 0; i < shape.length; i++) {
                double[] k = shape[i];
                corners[i * 3] = (float) (at.x + a.x * ua * k[0] + b.x * ub * k[1] + c.x * uc * k[2] - eye.x);
                corners[i * 3 + 1] = (float) (at.y + a.y * ua * k[0] + b.y * ub * k[1] + c.y * uc * k[2] - eye.y);
                corners[i * 3 + 2] = (float) (at.z + a.z * ua * k[0] + b.z * ub * k[1] + c.z * uc * k[2] - eye.z);
            }
            int side = alpha * 3 / 4;
            for (int[] face : faces) {
                for (int i = 0; i < 3; i++) {
                    int c3 = face[i] * 3;
                    out.addVertex(pose, corners[c3], corners[c3 + 1], corners[c3 + 2])
                        .setColor(color >> 16 & 255, color >> 8 & 255, color & 255, i == 0 ? alpha : side);
                }
            }
        }
    }

    // Ribbons: up to four bands winding round the body, trailing its recent path, glowing.

    private void ribbons(Frame frame, LivingEntity entity, float shown, long now) {
        if (entity != historyOwner) {
            history.reset();
            historyOwner = entity;
        }
        ribbonSet.build(frame.look(), entity, frame.partial(), frame.eye(), shown, now, history);
        VertexConsumer quads = frame.context().buffers().getBuffer(WorldPipelines.GLOW_QUADS);
        float glow = frame.look().ribbonGlow() / 100.0f;
        if (frame.look().ribbonGlow() >= 1.0f) {
            ribbonSet.emit(quads, frame.pose(), 1.0f + 5.0f * glow, 0.09f * glow);
            ribbonSet.emit(quads, frame.pose(), 1.0f + 2.5f * glow, 0.14f * glow);
        }
        ribbonSet.emit(quads, frame.pose(), 1.5f, 0.2f);
        ribbonSet.emit(quads, frame.pose(), 1.0f, 0.75f);
        frame.context().flush(WorldPipelines.GLOW_QUADS);
    }

    /** The reference's hash of a whole number, 0 to 1. */
    static float hash(int n) {
        float value = (float) (Math.sin(n * 12.9898F + 1.7F) * 43758.56F);
        return value - (float) Math.floor(value);
    }

    /** Hermite smoothstep of {@code value} clamped to 0..1. */
    static float smoothstep(float value) {
        return smooth(Math.clamp(value, 0.0f, 1.0f));
    }

    /** The ribbons' points, colours and half-widths, built anew each frame. */
    static final class Ribbons {
        // Rates and phases of the ribbons' waves, in the reference's (float-born) values.
        private static final double BOB = 0.4699998263707552;
        private static final double BOB_BASE = 0.8999997637528397;
        private static final double LIFT = 0.5500000238673242;
        private static final double SWAY = 0.2800000671266847;
        private static final double STRANDS = 0.5500000238673242;
        private static final double[] SWING = {0.7200000596652452, 10.5, 6.800002395362118, 0.2800000671266847, 23.0, 11.0,
            3.1000002919739944};
        private static final double[] WEAVE = {6.400000194653936, 5.199998226800132, 1.700000725073051, 1.299999532718391};
        private static final double[] FLICKER = {47.0, 8.300002885804862, 2.4000004892281264};
        private static final double[] TWIST = {0.6000000004775451, 7.300000149017666, 5.399999524156042};
        private static final double FULL_LENGTH = 0.6000000004775451;
        private static final double CLOCK = 9.99999658950374E-4;

        private final double[] trailX = new double[RIBBON_POINTS];
        private final double[] trailY = new double[RIBBON_POINTS];
        private final double[] trailZ = new double[RIBBON_POINTS];
        private float[] points = new float[0];
        private float[] halves = new float[0];
        private int[] colors = new int[0];
        private int count;

        void build(Look look, LivingEntity entity, float partial, Vec3 eye, float shown, long millis, RibbonHistory history) {
            count = Math.max(look.ribbonCount(), 1);
            if (colors.length < count * RIBBON_POINTS) {
                points = new float[count * RIBBON_POINTS * 3];
                halves = new float[count * RIBBON_POINTS * 3];
                colors = new int[count * RIBBON_POINTS];
            }
            double clock = millis % 86400000L * CLOCK;
            Vec3 at = entity.getPosition(partial);
            history.add(clock, at.x, at.y, at.z);
            double length = look.ribbonLength();
            for (int i = 0; i < RIBBON_POINTS; i++) {
                history.smoothed(look.ribbonTrail() ? clock - length * i / 43.0 : clock);
                trailX[i] = history.x;
                trailY[i] = history.y;
                trailZ[i] = history.z;
            }
            int color = color(look, entity);
            float[] hsb = java.awt.Color.RGBtoHSB(color >> 16 & 255, color >> 8 & 255, color & 255, null);
            Strand strand = new Strand(look.ribbonSpeed(), length, clock, entity.getBbWidth() * 0.8f + 0.15f,
                entity.getBbHeight() * LIFT, entity.getBbHeight() * SWAY, look.ribbonSize() * 0.5f * shown,
                look.ribbonSize() * 0.3f * shown, Math.min((float) (length / FULL_LENGTH), 1.0f), eye);
            for (int ribbon = 0; ribbon < count; ribbon++) {
                float spread = (ribbon - (count - 1) * 0.5f) * 0.04f;
                for (int i = 0; i < RIBBON_POINTS; i++) {
                    int index = ribbon * RIBBON_POINTS + i;
                    strand.point(ribbon, i / 43.0f, spread, trailX[i], trailY[i], trailZ[i], points, halves, index * 3);
                    colors[index] = strand.color(ribbon, i / 43.0f, hsb, color >>> 24, shown);
                }
            }
        }

        /** One pass of quads, {@code widthScale} times as wide, alpha times {@code alphaScale}; the inner edge at 45 %. */
        void emit(VertexConsumer quads, PoseStack.Pose pose, float widthScale, float alphaScale) {
            for (int ribbon = 0; ribbon < count; ribbon++) {
                for (int i = 0; i < RIBBON_LAST; i++) {
                    int a = ribbon * RIBBON_POINTS + i;
                    int edgeA = scaled(colors[a], alphaScale);
                    int edgeB = scaled(colors[a + 1], alphaScale);
                    corner(quads, pose, a, -widthScale, edgeA);
                    corner(quads, pose, a, widthScale, scaled(edgeA, 0.45f));
                    corner(quads, pose, a + 1, widthScale, scaled(edgeB, 0.45f));
                    corner(quads, pose, a + 1, -widthScale, edgeB);
                }
            }
        }

        private void corner(VertexConsumer quads, PoseStack.Pose pose, int index, float side, int color) {
            int at = index * 3;
            quads.addVertex(pose, points[at] + halves[at] * side, points[at + 1] + halves[at + 1] * side,
                points[at + 2] + halves[at + 2] * side).setColor(color);
        }

        private static int scaled(int color, float factor) {
            return withAlpha(color, (int) ((color >>> 24) * factor));
        }
    }

    /** One frame's ribbon parameters; evaluates a point of a ribbon. */
    private record Strand(double speed, double length, double clock, float radius, double lift, double sway, float half,
                          float wave, float stretch, Vec3 eye) {

        void point(int ribbon, float u, float spread, double x, double y, double z, float[] points, float[] halves, int at) {
            double strandPhase = ribbon * Ribbons.STRANDS;
            float k1 = 1.0f + 0.15f * hash(ribbon * 7 + 1);
            float k2 = 0.7f + 0.45f * hash(ribbon * 13 + 5);
            float k3 = 0.85f + 0.25f * hash(ribbon * 5 + 2);
            double past = clock - length * u;
            double heading = past * (6.0 * speed);
            float cos = (float) Math.cos(heading);
            float sin = (float) Math.sin(heading);
            float envelope = 0.1f + 0.9f * smoothstep(u / 0.55f);
            float amplitude = wave * envelope * k3;
            double[] s = Ribbons.SWING;
            float swing = (float) (s[0] * Math.sin(u * s[1] * k1 * stretch - clock * s[2] * speed + strandPhase)
                + s[3] * Math.sin(u * s[4] * stretch - clock * s[5] * speed + strandPhase * s[6]));
            double[] w = Ribbons.WEAVE;
            float weave = (float) Math.sin(u * w[0] * k1 * stretch - clock * w[1] * speed + strandPhase * w[2] + w[3]);
            float out = weave * 0.35f * amplitude + spread * envelope;
            double bob = Math.sin(past * (6.0 * speed * Ribbons.BOB + Ribbons.BOB_BASE)) * sway;
            points[at] = (float) (x + cos * (radius + out) - eye.x);
            points[at + 1] = (float) (y + lift + bob + swing * 0.8f * amplitude - eye.y);
            points[at + 2] = (float) (z + sin * (radius + out) - eye.z);
            double[] t = Ribbons.TWIST;
            float roll = (float) (t[0] * Math.sin(u * t[1] * stretch - clock * t[2] * speed + strandPhase));
            float width = (0.45f + 0.55f * Math.min(1.0f, u * 4.0f)) * (1.0f - smoothstep((u - 0.5f) / 0.5f) * 0.95f);
            float edge = half * width * k2;
            halves[at] = cos * (float) Math.sin(roll) * edge;
            halves[at + 1] = (float) Math.cos(roll) * edge;
            halves[at + 2] = sin * (float) Math.sin(roll) * edge;
        }

        int color(int ribbon, float u, float[] hsb, int alpha, float shown) {
            double strandPhase = ribbon * Ribbons.STRANDS;
            double[] f = Ribbons.FLICKER;
            float flicker = (float) (0.5 + 0.5 * Math.sin(u * f[0] - clock * f[1] * speed + strandPhase * f[2]));
            float tail = smoothstep((u - 0.45f) / 0.55f);
            float fade = Math.min(1.0f, u * 14.0f) * (0.9f - 0.45f * u) * (1.0f - tail * (0.55f + 0.45f * flicker));
            float saturation = Math.clamp(hsb[1] * (0.35f + 0.65f * Math.min(1.0f, u * 9.0f)), 0.0f, 1.0f);
            int rgb = java.awt.Color.HSBtoRGB((hsb[0] * 360.0f + 10.0f * u) / 360.0f, saturation, Math.clamp(hsb[2], 0.0f, 1.0f));
            return withAlpha(rgb, (int) (alpha * shown * fade));
        }
    }

    /**
     * The ribbons' owner's recent positions by time: up to 512 samples, one at most every 4 ms
     * (a sooner one replaces the newest); a jump of more than 8 blocks starts afresh. Read back
     * between samples linearly, and smoothed over five reads 25 ms apart weighted 1, 2, 3, 2, 1.
     */
    static final class RibbonHistory {
        private static final int CAPACITY = 512;
        /** Time, x, y, z of each sample, in turn. */
        private final double[] samples = new double[CAPACITY * 4];
        private int written;
        double x;
        double y;
        double z;

        void reset() {
            written = 0;
        }

        private int base(int sample) {
            return (sample & CAPACITY - 1) * 4;
        }

        void add(double time, double px, double py, double pz) {
            if (written > 0) {
                int last = base(written - 1);
                double jump = Vec3.ZERO.distanceToSqr(px - samples[last + 1], py - samples[last + 2], pz - samples[last + 3]);
                if (jump > 64.0) {
                    written = 0;
                }
            }
            boolean replace = written > 0 && !(time - samples[base(written - 1)] > 0.004000000043694937);
            int at = replace ? base(written - 1) : base(written++);
            samples[at] = time;
            samples[at + 1] = px;
            samples[at + 2] = py;
            samples[at + 3] = pz;
        }

        /** The position at {@code time}: between the newest sample not after it and the next. */
        void at(double time) {
            int floor = Math.max(0, written - CAPACITY);
            int found = written - 1;
            while (found > floor && samples[base(found)] > time) {
                found--;
            }
            int a = base(found);
            if (found < written - 1 && !(samples[a] > time)) {
                int b = base(found + 1);
                double gap = samples[b] - samples[a];
                double t = gap > 1.000000002277963E-6 ? (time - samples[a]) / gap : 1.0;
                x = samples[a + 1] + (samples[b + 1] - samples[a + 1]) * t;
                y = samples[a + 2] + (samples[b + 2] - samples[a + 2]) * t;
                z = samples[a + 3] + (samples[b + 3] - samples[a + 3]) * t;
            } else {
                x = samples[a + 1];
                y = samples[a + 2];
                z = samples[a + 3];
            }
        }

        void smoothed(double time) {
            double sx = 0.0;
            double sy = 0.0;
            double sz = 0.0;
            for (int k = -2; k <= 2; k++) {
                int weight = 3 - Math.abs(k);
                at(time + k * 0.025000000284233083);
                sx += x * weight;
                sy += y * weight;
                sz += z * weight;
            }
            x = sx / 9.0;
            y = sy / 9.0;
            z = sz / 9.0;
        }
    }

    /** Marks shown now, for tests. */
    int markCount() {
        return marks.size();
    }

    Mark mark(LivingEntity entity) {
        return marks.get(entity);
    }

    LivingEntity target() {
        return target;
    }
}
