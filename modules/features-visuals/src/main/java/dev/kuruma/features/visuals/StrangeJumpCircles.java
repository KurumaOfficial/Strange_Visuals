package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Strange Visuals' JumpCircle: a textured circle that spins open and closes on the ground, and a
 * scan - rings of lines spreading over the ground's surface - where the player jumps, a totem
 * pops or something is killed.
 *
 * <p>Circle: 4.2 s; its scale runs to 1 over 1 s (expo out), and from the first frame after 1.9 s
 * back to 0 over 2.3 s (expo in); size and opacity follow the scale through a smooth step; it turns
 * 0.9 of a turn as it opens and 3 back as it closes. Scan: three rings (inner, middle, outer) and
 * spokes, each point dropped onto the ground below, spreading to the scan radius with an ease out
 * and fading over its life; a little wave runs along it.
 */
final class StrangeJumpCircles {

    /** Which effects play. */
    enum Effect { CIRCLE, SCAN, BOTH }

    /** The values the feature's settings give. */
    record Look(Effect effect, int color, int accent, StrangeShaderTheme theme, float circleRadius, float scanRadius,
                float scanWidth, float scanLifetime, int scanSegments, float scanWave) {
    }

    private static final WorldTexture TEXTURE = WorldTexture.classpath("/assets/kuruma/textures/jumpcircles/strange.png");
    private static final long LIFETIME = 4_200L;
    private static final long OUT_START = 1_900L;
    private static final float APPEAR_SECONDS = 1.0f;
    private static final float MAX_SIZE = 2.95f;
    private static final float APPEAR_TURNS = 0.9f;
    private static final float DISAPPEAR_TURNS = 3.0f;

    private final List<Circle> circles = new ArrayList<>();
    private final List<Scan> scans = new ArrayList<>();

    private static final class Circle {
        final Vec3 at;
        final long born = System.currentTimeMillis();
        final float rotation = (float) (Math.random() * 360.0);
        double from;
        double to = 1;
        long animStart = born;
        double animSeconds = APPEAR_SECONDS;
        boolean reversing;
        double value;

        Circle(Vec3 at) {
            this.at = at;
        }

        /** The reference's scale animation, stepped each frame as it steps it. */
        void update(long now) {
            if (now - born > OUT_START && !reversing) {
                from = value;
                to = 0;
                animStart = now;
                animSeconds = (LIFETIME - OUT_START) / 1000.0f;
                reversing = true;
            }
            double part = (now - animStart) / (animSeconds * 1000.0);
            if (part < 1.0) {
                double eased = reversing ? expoIn(part) : expoOut(part);
                value = from + (to - from) * eased;
            } else {
                value = to;
            }
        }

        boolean dead(long now) {
            return now - born > LIFETIME;
        }

        float overall(long now) {
            return Math.min(1.0f, (now - born) / (float) LIFETIME);
        }

        float appear(long now) {
            return Math.max(0.0f, Math.min(1.0f, (now - born) / (APPEAR_SECONDS * 1000.0f)));
        }

        float out(long now) {
            float elapsed = now - born;
            if (elapsed <= OUT_START) {
                return 0.0f;
            }
            return Math.max(0.0f, Math.min(1.0f, (elapsed - OUT_START) / (float) (LIFETIME - OUT_START)));
        }
    }

    private record Scan(Vec3 origin, long born, long life) {

        float progress(long now) {
            return Math.min(1.0f, (now - born) / (float) life);
        }
    }

    void spawn(Vec3 at, Look look) {
        if (look.effect() != Effect.SCAN) {
            circles.add(new Circle(at));
        }
        if (look.effect() != Effect.CIRCLE) {
            scans.add(new Scan(at, System.currentTimeMillis(), Math.round(look.scanLifetime() * 1000.0f)));
        }
    }

    void clear() {
        circles.clear();
        scans.clear();
    }

    boolean isEmpty() {
        return circles.isEmpty() && scans.isEmpty();
    }

    void render(WorldRender.Context context, Look look) {
        long now = System.currentTimeMillis();
        circles.removeIf(circle -> circle.dead(now));
        scans.removeIf(scan -> now - scan.born() >= scan.life());
        if (!circles.isEmpty()) {
            RenderType type = TEXTURE.glow();
            if (type != null) {
                VertexConsumer buffer = context.buffers().getBuffer(type);
                for (Circle circle : circles) {
                    circle.update(now);
                    float overall = circle.overall(now);
                    float pulse = 0.5f + 0.5f * (float) Math.sin(overall * Math.PI);
                    int base = base(look, circle.at.x * 0.16 + circle.at.z * 0.11 + overall * Math.PI * 2.0, now);
                    int accent = accent(look, circle.at.x * 0.08 + circle.at.z * 0.19 + overall * Math.PI * 3.0, now);
                    int color = interpolate(base, accent, pulse * 0.35f);
                    quad(context, buffer, circle, color, smoothStep((float) circle.value), look, now);
                }
            }
        }
        if (!scans.isEmpty()) {
            VertexConsumer lines = context.buffers().getBuffer(WorldPipelines.GLOW_LINES);
            Matrix4f matrix = context.pose().last().pose();
            for (Scan scan : scans) {
                scan(lines, matrix, context.camera(), scan, look, now);
            }
        }
    }

    private static void quad(WorldRender.Context context, VertexConsumer buffer, Circle circle, int color, float alphaPc,
                             Look look, long now) {
        float alpha = Math.max(0.0f, Math.min(1.0f, alphaPc));
        if (alpha <= 0.01f) {
            return;
        }
        float size = look.circleRadius() * (MAX_SIZE * smoothStep((float) circle.value));
        if (size <= 0.01f) {
            return;
        }
        float rotation = circle.rotation + 360.0f * APPEAR_TURNS * smoothStep(circle.appear(now))
            - 360.0f * DISAPPEAR_TURNS * smoothStep(circle.out(now));
        Vec3 camera = context.camera();
        PoseStack pose = context.pose();
        pose.pushPose();
        pose.translate(circle.at.x - camera.x, circle.at.y - camera.y, circle.at.z - camera.z);
        pose.mulPose(Axis.XP.rotationDegrees(90.0f));
        pose.mulPose(Axis.ZP.rotationDegrees(90.0f + rotation));
        Matrix4f m = pose.last().pose();
        int argb = replAlpha(color, (int) (255.0f * alpha));
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        int a = argb >>> 24;
        float x1 = -size / 2.0f;
        float y1 = -size / 2.0f;
        float x2 = x1 + size;
        float y2 = y1 + size;
        buffer.addVertex(m, x1, y1, 0.0f).setUv(0, 1).setColor(r, g, b, a);
        buffer.addVertex(m, x2, y1, 0.0f).setUv(1, 1).setColor(r, g, b, a);
        buffer.addVertex(m, x2, y2, 0.0f).setUv(1, 0).setColor(r, g, b, a);
        buffer.addVertex(m, x1, y2, 0.0f).setUv(0, 0).setColor(r, g, b, a);
        pose.popPose();
    }

    private static void scan(VertexConsumer lines, Matrix4f matrix, Vec3 camera, Scan scan, Look look, long now) {
        float progress = scan.progress(now);
        float inverted = 1.0f - progress;
        float radius = look.scanRadius() * (1.0f - inverted * inverted * inverted);
        float halfWidth = Math.max(0.16f, look.scanWidth() * (1.0f - progress * 0.45f));
        float alpha = 1.0f - progress;
        int segments = Math.max(18, look.scanSegments());
        Vec3 o = scan.origin();
        int base = base(look, o.x * 0.09 + o.z * 0.12 + progress * Math.PI * 1.8, now);
        int accent = accent(look, o.x * 0.13 + o.z * 0.07 + progress * Math.PI * 2.6, now);
        int inner = replAlpha(base, (int) (120.0f * alpha));
        int outer = replAlpha(interpolate(base, accent, 0.35f + 0.35f * progress), (int) (180.0f * alpha));
        int spoke = replAlpha(interpolate(accent, base, 0.45f), (int) (210.0f * alpha));
        int mid = replAlpha(interpolate(base, accent, 0.55f), (int) (145.0f * alpha));
        int tick = replAlpha(accent, (int) (120.0f * alpha));
        for (int i = 0; i < segments; i++) {
            double angle0 = Math.PI * 2.0 * i / segments;
            double angle1 = Math.PI * 2.0 * (i + 1) / segments;
            Vec3 inner0 = surface(scan, camera, radius - halfWidth, angle0, progress, look);
            Vec3 outer0 = surface(scan, camera, radius + halfWidth, angle0, progress, look);
            Vec3 inner1 = surface(scan, camera, radius - halfWidth, angle1, progress, look);
            Vec3 outer1 = surface(scan, camera, radius + halfWidth, angle1, progress, look);
            Vec3 mid0 = surface(scan, camera, radius, angle0, progress, look);
            Vec3 mid1 = surface(scan, camera, radius, angle1, progress, look);
            line(lines, matrix, inner0, inner1, inner);
            line(lines, matrix, outer0, outer1, outer);
            line(lines, matrix, mid0, mid1, mid);
            if ((i & 3) == 0) {
                line(lines, matrix, inner0, outer0, spoke);
            }
            if ((i & 7) == 2) {
                line(lines, matrix, mid0, outer0, tick);
            }
        }
    }

    /** A point of the scan, dropped onto the ground below it, camera-relative. */
    private static Vec3 surface(Scan scan, Vec3 camera, double radius, double angle, float progress, Look look) {
        double actual = Math.max(0.1, radius);
        double x = scan.origin().x + Math.cos(angle) * actual;
        double z = scan.origin().z + Math.sin(angle) * actual;
        double wave = Math.sin(angle * 6.0 + progress * 14.0) * look.scanWave() * (1.0 - progress) * 0.25;
        return new Vec3(x - camera.x, ground(scan, x, z) + wave - camera.y, z - camera.z);
    }

    private static double ground(Scan scan, double x, double z) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return scan.origin().y;
        }
        Vec3 start = new Vec3(x, scan.origin().y + 2.75, z);
        Vec3 end = new Vec3(x, scan.origin().y - 5.5, z);
        BlockHitResult hit = minecraft.level.clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE,
            minecraft.player));
        if (hit.getType() == HitResult.Type.BLOCK) {
            return hit.getLocation().y + 0.035;
        }
        return BlockPos.containing(x, scan.origin().y - 0.1, z).getY() + 0.035;
    }

    private static void line(VertexConsumer lines, Matrix4f matrix, Vec3 from, Vec3 to, int color) {
        int r = color >> 16 & 0xFF;
        int g = color >> 8 & 0xFF;
        int b = color & 0xFF;
        int a = color >>> 24;
        lines.addVertex(matrix, (float) from.x, (float) from.y, (float) from.z).setColor(r, g, b, a);
        lines.addVertex(matrix, (float) to.x, (float) to.y, (float) to.z).setColor(r, g, b, a);
    }

    private static int base(Look look, double phase, long now) {
        return look.theme() != null ? look.theme().color(now, phase) : look.color();
    }

    private static int accent(Look look, double phase, long now) {
        return look.theme() != null ? look.theme().color(now, phase + Math.PI * 0.5) : look.accent();
    }

    /** The reference's colour blend: each channel rounded, the amount kept to 0..1. */
    static int interpolate(int from, int to, double amount) {
        double t = (float) Math.max(0, Math.min(1, amount));
        int a = channel(from >>> 24, to >>> 24, t);
        int r = channel(from >> 16 & 0xFF, to >> 16 & 0xFF, t);
        int g = channel(from >> 8 & 0xFF, to >> 8 & 0xFF, t);
        int b = channel(from & 0xFF, to & 0xFF, t);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static int channel(int from, int to, double t) {
        return Math.max(0, Math.min(255, (int) Math.round(from + t * (to - from))));
    }

    static int replAlpha(int color, int alpha) {
        return Math.max(0, Math.min(255, alpha)) << 24 | color & 0xFFFFFF;
    }

    static float smoothStep(float value) {
        float t = Math.max(0.0f, Math.min(1.0f, value));
        return t * t * (3.0f - 2.0f * t);
    }

    private static double expoOut(double value) {
        return value != 1.0 ? 1.0 - Math.pow(2.0, -10.0 * value) : value;
    }

    private static double expoIn(double value) {
        return value != 0.0 ? Math.pow(2.0, 10.0 * value - 10.0) : value;
    }
}
