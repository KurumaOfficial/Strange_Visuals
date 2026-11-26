package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Style 2's Target ESP: on the entity under the crosshair, a spinning picture, glowing ghosts
 * in one of three paths, or cubes - a ring of turning cubes or cubes rising round the target - all
 * added onto the scene and seen through walls, as the reference draws them. Every look reddens and
 * shrinks with the target's flinch.
 *
 * <p>The reference starts an eased animation anew every frame, so its fade (0.35 s, quartic ease
 * out) and its flinch (0.4 s) close a share of the gap each frame that depends on the frame's
 * length; that share is taken here from the frame's real length, so the look is the reference's
 * at any frame rate.
 */
final class Style2TargetEsp {

    /** What is drawn. */
    enum Mode { IMAGE, GHOSTS, CUBES }

    /** The reference's three ghost paths: its "ordinary", "new" and "old" ghosts. */
    enum Ghosts { CLASSIC, SPIRITS, ORBIT }

    /** The reference's ring of cubes ("new") or cubes rising round the target ("old"). */
    enum Cubes { RING, RISING }

    record Look(Mode mode, Ghosts ghosts, Cubes cubes, float imageSize, float cubeSize, int cubeCount,
                float risingSize, float spawnRate, int ghostCount, float ghostRadius, float ghostSpeed,
                float ghostPath, int color, Style2ShaderTheme theme) {
    }

    private static final String DIR = "/assets/kuruma/textures/targetrender/style2/";
    private static final WorldTexture PICTURE = WorldTexture.classpath(DIR + "targetn.png");
    private static final WorldTexture GLOW = WorldTexture.classpath(DIR + "glow.png");
    private static final WorldTexture BLOOM = WorldTexture.classpath("/assets/kuruma/textures/cubes/dashbloom.png");
    private static final float FADE_MILLIS = 350;
    private static final float FLINCH_MILLIS = 400;
    private static final long RISING_LIFE = 1000L;
    private static final int RISING_MAX = 50;
    private static final int RED = 0xC84646;

    private final List<Rising> rising = new ArrayList<>();
    private LivingEntity lastTarget;
    private float alpha;
    private float alphaGoal;
    private float flinch;
    private float flinchGoal;
    private long lastFrame;
    private long ghostsStart;
    private long spiritsLast;
    private float spiritsAge;
    private long risingLast = System.currentTimeMillis();
    private float risingDelta;
    private float risingSpawn;

    void reset() {
        lastTarget = null;
        alpha = 0;
        alphaGoal = 0;
        flinch = 0;
        flinchGoal = 0;
        lastFrame = 0;
        restart();
        rising.clear();
    }

    private void restart() {
        ghostsStart = 0;
        spiritsLast = 0;
        spiritsAge = 0;
    }

    /** The reference's quartic ease out of a share of {@code millis}. */
    private static float step(float frameMillis, float millis) {
        float t = Math.min(1, frameMillis / millis);
        return 1 - (float) Math.pow(1 - t, 4);
    }

    /**
     * Advances the fade and returns the candidate for this frame, including its last fading target.
     */
    LivingEntity prepare(LivingEntity target, boolean shown, Look look, long now) {
        float frameMillis = lastFrame == 0 ? 0 : now - lastFrame;
        lastFrame = now;
        // As the reference: the value moves towards the goal set last frame, then takes this frame's goal.
        alpha += (alphaGoal - alpha) * step(frameMillis, FADE_MILLIS);
        alphaGoal = target == null || !shown || target.isInvisible() ? 0 : 1;
        if (alpha <= 0.0001f && alphaGoal == 0) {
            alpha = 0;
            lastTarget = null;
            restart();
            rising.clear();
            return null;
        }
        if (target != null && target != lastTarget) {
            restart();
            lastTarget = target;
        }
        if (lastTarget == null) {
            return null;
        }
        flinch += (flinchGoal - flinch) * step(frameMillis, FLINCH_MILLIS);
        flinchGoal = (float) Math.sin(lastTarget.hurtTime * (Math.PI / 20D));
        if (alpha <= 0.0f || lastTarget.isInvisible() || lastTarget.isRemoved()) {
            return null;
        }
        boolean ready = switch (look.mode()) {
            case IMAGE -> PICTURE.type(WorldPipelines.Blend.ADD, false) != null;
            case GHOSTS -> GLOW.type(WorldPipelines.Blend.ADD, false) != null;
            case CUBES -> BLOOM.type(WorldPipelines.Blend.ADD, false) != null;
        };
        return ready ? lastTarget : null;
    }

    void render(WorldRender.Context context, Look look, long now) {
        switch (look.mode()) {
            case IMAGE -> picture(context, look, now);
            case GHOSTS -> {
                switch (look.ghosts()) {
                    case CLASSIC -> ghosts(context, look, now);
                    case SPIRITS -> spirits(context, look, now);
                    case ORBIT -> orbit(context, look, now);
                }
            }
            case CUBES -> {
                if (look.cubes() == Cubes.RING) {
                    ring(context, look, now);
                } else {
                    rising(context, look, now);
                }
            }
        }
    }

    // --- colours, as the reference's ------------------------------------------------------------

    private static int color(Look look, long now, double phase) {
        return look.theme() != null ? look.theme().color(now, phase) : look.color();
    }

    static int argb(int r, int g, int b, int a) {
        return clamp(a) << 24 | clamp(r) << 16 | clamp(g) << 8 | clamp(b);
    }

    private static int clamp(int channel) {
        return Math.max(0, Math.min(255, channel));
    }

    private static int multAlpha(int color, float factor) {
        return argb(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF,
            Math.round((color >>> 24) * Math.max(0, Math.min(1, factor))));
    }

    private static int multDark(int color, float factor) {
        float f = Math.max(0, Math.min(1, factor));
        return argb((int) ((color >> 16 & 0xFF) * f), (int) ((color >> 8 & 0xFF) * f), (int) ((color & 0xFF) * f),
            color >>> 24);
    }

    private static int lerp(int from, int to, float t) {
        return (int) Math.round(from + (double) t * (to - from));
    }

    /** The reference's overCol: every channel, alpha too, from the first colour towards the second. */
    private static int over(int first, int second, float t) {
        float p = Math.max(0, Math.min(1, t));
        return argb(lerp(first >> 16 & 0xFF, second >> 16 & 0xFF, p), lerp(first >> 8 & 0xFF, second >> 8 & 0xFF, p),
            lerp(first & 0xFF, second & 0xFF, p), lerp(first >>> 24, second >>> 24, p));
    }

    private static int red(float alpha) {
        return RED | clamp((int) (255.0f * alpha)) << 24;
    }

    private static void vertex(VertexConsumer buffer, Matrix4f m, float x, float y, float u, float v, int color) {
        buffer.addVertex(m, x, y, 0).setUv(u, v).setColor(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, color >>> 24);
    }

    /** A camera-facing card from -0.5 to 0.5, its colour's channels with {@code alpha} in place of its own. */
    private static void card(VertexConsumer buffer, Matrix4f m, int color, int alpha) {
        int c = color & 0xFFFFFF | clamp(alpha) << 24;
        vertex(buffer, m, -0.5f, -0.5f, 0, 1, c);
        vertex(buffer, m, 0.5f, -0.5f, 1, 1, c);
        vertex(buffer, m, 0.5f, 0.5f, 1, 0, c);
        vertex(buffer, m, -0.5f, 0.5f, 0, 0, c);
    }

    private static void face(PoseStack pose, Camera view) {
        pose.mulPose(Axis.YP.rotationDegrees(-view.yRot()));
        pose.mulPose(Axis.XP.rotationDegrees(view.xRot()));
    }

    private Vec3 position(WorldRender.Context context) {
        return lastTarget.getPosition(context.partialTick());
    }

    // --- picture ---------------------------------------------------------------------------------

    private void picture(WorldRender.Context context, Look look, long now) {
        RenderType type = PICTURE.type(WorldPipelines.Blend.ADD, false);
        if (type == null) {
            return;
        }
        Camera view = Minecraft.getInstance().gameRenderer.getMainCamera();
        Vec3 camera = context.camera();
        Vec3 at = position(context);
        PoseStack pose = context.pose();
        pose.pushPose();
        pose.translate(at.x - camera.x, at.y - camera.y + lastTarget.getBbHeight() / 1.75f, at.z - camera.z);
        face(pose, view);
        float rotate = (float) Math.max(0, Math.min(720, (Math.sin(now / 1600D) + 1) / 2 * 720));
        pose.mulPose(Axis.ZP.rotationDegrees(rotate));
        int color = over(multAlpha(color(look, now, lastTarget.getId() * 0.41 + 0.3), alpha), red(alpha), flinch);
        float size = look.imageSize() - 0.9f * alpha + (0.35f - 0.35f * flinch);
        pose.scale(size, size, 1);
        card(context.buffers().getBuffer(type), pose.last().pose(), color, (int) (255 * alpha));
        pose.popPose();
    }

    // --- ghosts ----------------------------------------------------------------------------------

    /** The reference's "ordinary" ghosts: three trails of glowing cards round the middle of the target. */
    private void ghosts(WorldRender.Context context, Look look, long now) {
        RenderType type = GLOW.type(WorldPipelines.Blend.ADD, false);
        if (type == null) {
            return;
        }
        double radius = (0.3 + lastTarget.getBbWidth() / 2) * look.ghostRadius();
        float speed = 30 / Math.max(0.2f, look.ghostSpeed());
        float size = 0.4f - 0.1f * flinch;
        double distance = (6 - (int) (1 * flinch)) * look.ghostPath();
        int length = Math.max(16, look.ghostCount() * 3 - (int) (8 * flinch));
        if (ghostsStart == 0) {
            ghostsStart = now;
        }
        Vec3 at = position(context);
        Vec3 camera = context.camera();
        Camera view = Minecraft.getInstance().gameRenderer.getMainCamera();
        int base = over(multAlpha(color(look, now, now * 0.001 + lastTarget.getId() * 0.23), alpha), red(alpha), flinch);
        int c2 = multDark(base, 0.8f);
        int c3 = multDark(base, 0.6f);
        int c4 = multDark(base, 0.4f);
        VertexConsumer buffer = context.buffers().getBuffer(type);
        PoseStack pose = context.pose();
        pose.pushPose();
        pose.translate(at.x + 0.2 - camera.x, at.y + 0.32 + lastTarget.getBbHeight() / 2 - camera.y, at.z - camera.z);
        float shrink = 0.3f * look.ghostPath();
        for (int trail = 0; trail < 3; trail++) {
            for (int i = 0; i < length; i++) {
                double angle = 0.05f * (now - ghostsStart - i * distance) / speed;
                double s = Math.sin(angle * Math.PI) * radius;
                double c = Math.cos(angle * Math.PI) * radius;
                float t = i / (float) (length - 1);
                float cur = size * (1 - t * shrink);
                pose.pushPose();
                switch (trail) {
                    case 0 -> pose.translate(s, c, -c);
                    case 1 -> pose.translate(-s, s, -c);
                    default -> pose.translate(s, s, c);
                }
                pose.translate(-cur / 2, -cur / 2, 0);
                face(pose, view);
                pose.translate(cur / 2, cur / 2, 0);
                Matrix4f m = pose.last().pose();
                vertex(buffer, m, 0, -cur, 0, 0, base);
                vertex(buffer, m, -cur, -cur, 0, 1, c2);
                vertex(buffer, m, -cur, 0, 1, 1, c3);
                vertex(buffer, m, 0, 0, 1, 0, c4);
                pose.popPose();
            }
        }
        pose.popPose();
    }

    private void age(Look look, long now, float divisor) {
        if (spiritsLast == 0) {
            spiritsLast = now;
        }
        long passed = now - spiritsLast;
        if (passed > 0) {
            spiritsAge += look.ghostSpeed() * (5f * passed) / divisor;
        }
        spiritsLast = now;
    }

    /** The reference's "new" ghosts: three spiralling layers of glowing cards round the target. */
    private void spirits(WorldRender.Context context, Look look, long now) {
        RenderType type = GLOW.type(WorldPipelines.Blend.ADD, false);
        if (type == null) {
            return;
        }
        age(look, now, 900f);
        Vec3 at = position(context);
        Vec3 camera = context.camera();
        double x = at.x - camera.x;
        double y = at.y - camera.y;
        double z = at.z - camera.z;
        Camera view = Minecraft.getInstance().gameRenderer.getMainCamera();
        int fade = color(look, now, spiritsAge * 0.11 + lastTarget.getId() * 0.37);
        int base = over(multAlpha(fade, alpha), red(alpha), flinch);
        int count = Math.max(6, look.ghostCount());
        int layers = 9;
        float radius = look.ghostRadius();
        float path = look.ghostPath();
        VertexConsumer buffer = context.buffers().getBuffer(type);
        PoseStack pose = context.pose();
        for (int i = 0; i < layers; i += 3) {
            for (int j = 0; j < count; j++) {
                float turn = spiritsAge + j * 0.1f;
                int offset = i * i;
                double spiral = 0.75f * radius * (1.0 + Math.sin(spiritsAge * 0.5 + j * 0.3) * 0.2 * path);
                pose.pushPose();
                pose.translate(x + spiral * Math.sin(turn + offset),
                    y + 0.5f * path + (0.3f * path) * Math.sin(spiritsAge + j * 0.2f) + 0.2f * i,
                    z + spiral * Math.cos(turn - offset));
                float depth = (float) (1.0 - i / (float) layers * 0.3);
                float scale = (0.005f + j / 2000.0f) * depth;
                pose.scale(scale, scale, scale);
                face(pose, view);
                pose.mulPose(Axis.ZP.rotationDegrees(spiritsAge * 2 + j * 10));
                Matrix4f m = pose.last().pose();
                int c = base & 0xFFFFFF | clamp((int) (alpha * depth * 255)) << 24;
                vertex(buffer, m, -25, 25, 0, 1, c);
                vertex(buffer, m, 25, 25, 1, 1, c);
                vertex(buffer, m, 25, -25, 1, 0, c);
                vertex(buffer, m, -25, -25, 0, 0, c);
                pose.popPose();
            }
        }
    }

    /** The reference's "old" ghosts: three waving tails circling the target at its chest. */
    private void orbit(WorldRender.Context context, Look look, long now) {
        RenderType type = GLOW.type(WorldPipelines.Blend.ADD, false);
        if (type == null) {
            return;
        }
        age(look, now, 200f);
        Vec3 at = position(context);
        Vec3 camera = context.camera();
        double x = at.x - camera.x;
        double y = at.y + 1.1f - camera.y;
        double z = at.z - camera.z;
        int length = 17;
        int factor = 6;
        float shaking = Math.max(0.45f, 1.25f / look.ghostPath());
        float amplitude = 1.1f * look.ghostPath();
        double width = (lastTarget.getBbWidth() + 0.12f) * look.ghostRadius();
        Camera view = Minecraft.getInstance().gameRenderer.getMainCamera();
        int fade = color(look, now, spiritsAge * 0.17 + lastTarget.getId() * 0.61);
        int base = over(multAlpha(fade, alpha), red(alpha), flinch);
        VertexConsumer buffer = context.buffers().getBuffer(type);
        PoseStack pose = context.pose();
        for (int j = 0; j < 3; j++) {
            for (int i = 0; i <= length; i++) {
                double radians = Math.toRadians(((i / 1.5f + spiritsAge) * factor + j * 120) % (factor * 360));
                double wave = Math.sin(Math.toRadians(spiritsAge * 2 + i * (j + 1)) * amplitude) / shaking;
                float offset = i / (float) length;
                pose.pushPose();
                pose.translate(x + Math.cos(radians) * width, y + wave, z + Math.sin(radians) * width);
                face(pose, view);
                Matrix4f m = pose.last().pose();
                int c = multAlpha(base, offset * alpha);
                float s = Math.max(0.25f * offset, 0.22f);
                vertex(buffer, m, -s, s, 0, 1, c);
                vertex(buffer, m, s, s, 1, 1, c);
                vertex(buffer, m, s, -s, 1, 0, c);
                vertex(buffer, m, -s, -s, 0, 0, c);
                pose.popPose();
            }
        }
    }

    // --- cubes -----------------------------------------------------------------------------------

    /** One cube to draw: its turned frame and colours, and its bloom's frame and colour. */
    private record CubeDraw(Matrix4f cube, int fill, int edge, float size, Matrix4f glow, int glowColor, int glowAlpha) {
    }

    /**
     * Draws the cubes in three passes - faces, edges, blooms - since a buffer of the scene's source
     * ends when another is taken.
     */
    private static void cubes(WorldRender.Context context, RenderType bloom, List<CubeDraw> draws) {
        if (draws.isEmpty()) {
            return;
        }
        VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS_THROUGH);
        for (CubeDraw draw : draws) {
            faces(quads, draw.cube(), draw.fill(), draw.size());
        }
        VertexConsumer lines = context.buffers().getBuffer(WorldPipelines.GLOW_LINES_THROUGH);
        for (CubeDraw draw : draws) {
            edges(lines, draw.cube(), draw.edge(), draw.size());
        }
        VertexConsumer glows = context.buffers().getBuffer(bloom);
        for (CubeDraw draw : draws) {
            card(glows, draw.glow(), draw.glowColor(), draw.glowAlpha());
        }
    }

    private static void faces(VertexConsumer quads, Matrix4f m, int fill, float size) {
        float h = size / 2;
        float[][] faces = {
            {-h, h, -h, -h, h, h, h, h, h, h, h, -h},
            {-h, -h, -h, h, -h, -h, h, -h, h, -h, -h, h},
            {-h, h, h, -h, -h, h, h, -h, h, h, h, h},
            {-h, h, -h, h, h, -h, h, -h, -h, -h, -h, -h},
            {-h, h, -h, -h, -h, -h, -h, -h, h, -h, h, h},
            {h, h, -h, h, h, h, h, -h, h, h, -h, -h},
        };
        for (float[] f : faces) {
            for (int v = 0; v < 12; v += 3) {
                quads.addVertex(m, f[v], f[v + 1], f[v + 2])
                    .setColor(fill >> 16 & 0xFF, fill >> 8 & 0xFF, fill & 0xFF, fill >>> 24);
            }
        }
    }

    private static void edges(VertexConsumer lines, Matrix4f m, int edge, float size) {
        float h = size / 2;
        float[][] edges = {
            {-h, -h, -h, h, -h, -h}, {h, -h, -h, h, -h, h}, {h, -h, h, -h, -h, h}, {-h, -h, h, -h, -h, -h},
            {-h, h, -h, h, h, -h}, {h, h, -h, h, h, h}, {h, h, h, -h, h, h}, {-h, h, h, -h, h, -h},
            {-h, -h, -h, -h, h, -h}, {h, -h, -h, h, h, -h}, {h, -h, h, h, h, h}, {-h, -h, h, -h, h, h},
        };
        for (float[] e : edges) {
            lines.addVertex(m, e[0], e[1], e[2]).setColor(edge >> 16 & 0xFF, edge >> 8 & 0xFF, edge & 0xFF, edge >>> 24);
            lines.addVertex(m, e[3], e[4], e[5]).setColor(edge >> 16 & 0xFF, edge >> 8 & 0xFF, edge & 0xFF, edge >>> 24);
        }
    }

    /** The reference's "new" cubes: a ring round the target, each cube turning and bobbing, a bloom over each. */
    private void ring(WorldRender.Context context, Look look, long now) {
        RenderType bloom = BLOOM.type(WorldPipelines.Blend.ADD, false);
        if (bloom == null) {
            return;
        }
        Vec3 camera = context.camera();
        Vec3 at = position(context);
        Camera view = Minecraft.getInstance().gameRenderer.getMainCamera();
        int count = look.cubeCount();
        double radius = 0.4 + lastTarget.getBbWidth() / 2 + 0.35f - 0.35f * alpha;
        double height = lastTarget.getBbHeight();
        int fade = color(look, now, now * 0.0017 + lastTarget.getId() * 0.47);
        int color = over(multAlpha(fade, alpha * 0.35f), argb(200, 70, 70, (int) (60 * alpha)), flinch);
        int glow = over(multAlpha(fade, alpha), argb(200, 100, 100, (int) (255 * alpha)), flinch);
        List<CubeDraw> draws = new ArrayList<>(count);
        PoseStack pose = context.pose();
        for (int i = 0; i < count; i++) {
            double r1 = Math.sin(i * 132.12 + 4.12);
            double r3 = Math.sin(i * 789.34 + 9.87);
            double angleOffset = Math.PI * 2 / count * i;
            double angle = now / 6000.0 * (Math.PI * 2) + angleOffset;
            double ySpeed = 1.0 + r1 * 0.2;
            double yPhase = angleOffset + r3 * 2;
            double y = (Math.sin(now / 9000.0 * (Math.PI * 2) * ySpeed + yPhase) * 0.45 + 0.55) * height;
            pose.pushPose();
            pose.translate(at.x + Math.cos(angle) * radius - camera.x, at.y + y - camera.y,
                at.z + Math.sin(angle) * radius - camera.z);
            float size = look.cubeSize() * (1.0f + 0.15f * (float) Math.sin(now / 400.0 + i * 1.5));
            double hurt = flinch * (0.5 + 0.5 * Math.sin(i * 123.45));
            if (hurt > 0.05) {
                size *= (float) (1.0 - hurt * 0.2);
                double push = hurt * 0.4;
                pose.translate(Math.cos(angle) * push, 0, Math.sin(angle) * push);
            }
            pose.pushPose();
            float spin = 12000 + (float) r3 * 2000;
            float turn = now % (long) Math.abs(spin) / Math.abs(spin) * 360f;
            switch (i % 3) {
                case 0 -> {
                    pose.mulPose(Axis.YP.rotationDegrees(turn));
                    pose.mulPose(Axis.XP.rotationDegrees(turn));
                }
                case 1 -> {
                    pose.mulPose(Axis.ZP.rotationDegrees(turn));
                    pose.mulPose(Axis.YP.rotationDegrees(turn));
                }
                default -> {
                    pose.mulPose(Axis.XP.rotationDegrees(turn));
                    pose.mulPose(Axis.ZP.rotationDegrees(turn));
                }
            }
            Matrix4f cube = new Matrix4f(pose.last().pose());
            pose.popPose();
            pose.pushPose();
            face(pose, view);
            float glowSize = size * 3;
            pose.scale(glowSize, glowSize, glowSize);
            draws.add(new CubeDraw(cube, multAlpha(color, 0.5f), multAlpha(color, alpha), size,
                new Matrix4f(pose.last().pose()), glow, (int) (125 * alpha)));
            pose.popPose();
            pose.popPose();
        }
        cubes(context, bloom, draws);
    }

    /**
     * A rising cube of the reference's "old" cubes. As there, it starts where the camera is and
     * closes a fifth of the way to its place each frame (at 60 frames a second), so cubes stream in
     * towards the target before they rise.
     */
    private static final class Rising {
        final double x;
        double y;
        final double z;
        final double velocity;
        final long born;
        double posX;
        double posY;
        double posZ;
        /** The fade: in over 0.5 s, held to 0.8 s, out over 0.5 s, each half eased in and out. */
        float output;

        Rising(double x, double y, double z, long born) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.born = born;
            this.velocity = ThreadLocalRandom.current().nextDouble(0.01, 0.04);
        }

        static float inOut(float t) {
            return t < 0.5f ? 2 * t * t : 1 - (float) Math.pow(-2 * t + 2, 2) / 2;
        }

        boolean gone(long now) {
            return now - born >= RISING_LIFE - 200 + 500;
        }

        void update(long now) {
            long age = now - born;
            long turn = RISING_LIFE - 200;
            if (age <= turn) {
                output = inOut(Math.min(1, age / 500f));
            } else {
                output = 1 - inOut(Math.min(1, (age - turn) / 500f));
            }
        }
    }

    private void rising(WorldRender.Context context, Look look, long now) {
        RenderType bloom = BLOOM.type(WorldPipelines.Blend.ADD, false);
        if (bloom == null) {
            return;
        }
        rising.removeIf(cube -> cube.gone(now));
        risingDelta = Math.max(0.001f, Math.min(0.1f, (now - risingLast) / 1000.0f));
        risingLast = now;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        if (rising.size() < RISING_MAX) {
            risingSpawn += risingDelta;
            float interval = look.spawnRate();
            while (risingSpawn >= interval && rising.size() < RISING_MAX) {
                risingSpawn -= interval;
                double angle = random.nextDouble(0, 360) * Math.PI / 180;
                rising.add(new Rising(Math.cos(angle) * 0.7f, random.nextDouble(0.04, 0.2), Math.sin(angle) * 0.7f, now));
            }
        }
        if (rising.isEmpty()) {
            return;
        }
        int fade = color(look, now, now * 0.0021 + lastTarget.getId() * 0.73);
        int color = over(multAlpha(fade, alpha * 0.35f), argb(200, 70, 70, (int) (60 * alpha)), flinch);
        int glow = over(multAlpha(fade, alpha), argb(200, 100, 100, (int) (255 * alpha)), flinch);
        Vec3 camera = context.camera();
        Vec3 at = position(context);
        Camera view = Minecraft.getInstance().gameRenderer.getMainCamera();
        // A fifth of the gap a frame at 60 frames a second, whatever the frame rate.
        float follow = 1 - (float) Math.pow(0.8, risingDelta * 60);
        List<CubeDraw> draws = new ArrayList<>(rising.size());
        PoseStack pose = context.pose();
        Iterator<Rising> iterator = rising.iterator();
        while (iterator.hasNext()) {
            Rising cube = iterator.next();
            cube.update(now);
            cube.y += cube.velocity * (risingDelta * 60);
            cube.posX += (cube.x + at.x - camera.x - cube.posX) * follow;
            cube.posY += (cube.y + at.y - camera.y - cube.posY) * follow;
            cube.posZ += (cube.z + at.z - camera.z - cube.posZ) * follow;
            if (cube.output <= 0) {
                continue;
            }
            float rotation = (now - cube.born) / 10.0f;
            float size = look.risingSize() + 0.04f * cube.output;
            pose.pushPose();
            pose.translate(cube.posX, cube.posY, cube.posZ);
            pose.pushPose();
            pose.mulPose(Axis.XP.rotationDegrees(rotation));
            pose.mulPose(Axis.YP.rotationDegrees(rotation));
            pose.mulPose(Axis.ZP.rotationDegrees(rotation));
            Matrix4f frame = new Matrix4f(pose.last().pose());
            pose.popPose();
            pose.pushPose();
            face(pose, view);
            float glowSize = size * 3;
            pose.scale(glowSize, glowSize, glowSize);
            draws.add(new CubeDraw(frame, multAlpha(color, 0.5f * cube.output), multAlpha(color, alpha * cube.output), size,
                new Matrix4f(pose.last().pose()), glow, (int) (125 * alpha * cube.output)));
            pose.popPose();
            pose.popPose();
        }
        cubes(context, bloom, draws);
    }
}
