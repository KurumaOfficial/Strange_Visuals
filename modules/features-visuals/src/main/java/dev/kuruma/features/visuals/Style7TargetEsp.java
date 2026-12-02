package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

/**
 * Target render of the seventh style: a mark on the player last aimed at or hit, held for 3 s after
 * it was last aimed at. Five looks - a spinning picture (circle, square, modern) facing the camera
 * at the middle of the body, a band of light sweeping up and down around the body (ring), or two
 * chains of glowing sprites orbiting it (ghosts). The mark comes in and goes out over 120 ms (500 ms
 * for the ring), easing out along a quarter sine.
 *
 * <p>The pictures spin with a speed that swings between -25 and 25 degrees a tick; a hit can pulse
 * them smaller and redder for 0.52 s. The mark is shown only while the target is within 20 blocks
 * and in direct sight, so it never points at someone hidden.
 */
final class Style7TargetEsp {

    /** The look of the mark, in the reference's order. */
    enum Look { CIRCLE, SQUARE, RING, MODERN, GHOSTS }

    /** The settings, as the feature holds them now. */
    interface Settings {
        Look look();

        int argb();

        float markerSize();

        boolean hitAnimation();

        float ringSpeed();

        int ghostCount();

        float ghostSize();

        int ghostLength();

        float ghostSpeed();

        float ghostRadius();

        int ghostAlpha();
    }

    static final long HOLD_MILLIS = 3000L;
    static final long MARKER_FADE_MILLIS = 120L;
    static final long RING_FADE_MILLIS = 500L;
    static final long HIT_MILLIS = 520L;
    static final long HIT_RISE_MILLIS = 70L;
    static final float HIT_SHRINK = 0.28f;
    static final float HIT_RED_BLEND = 0.85f;
    static final int DAMAGE_RED = 0xFF2323;
    static final int RING_SEGMENTS = 360;
    static final float RING_RADIUS = 0.8f;
    static final float RING_BRIGHT = 0.88f;
    static final float RING_FADED = 0.01f;
    static final float RING_OUTLINE = 0.16f;
    static final float RING_LINE_WIDTH = 1.5f;
    private static final double RANGE_SQ = MarkRange.SQUARED;
    private static final String DIR = "/assets/kuruma/textures/targetrender/style7/";
    private static final WorldTexture CIRCLE = WorldTexture.classpath(DIR + "marker.png");
    private static final WorldTexture SQUARE = WorldTexture.classpath(DIR + "diamond.png");
    private static final WorldTexture MODERN = WorldTexture.classpath(DIR + "modern.png");
    private static final WorldTexture GHOSTS = WorldTexture.classpath(DIR + "ghosts.png");

    private final Fade shown = new Fade();
    private final Quaternionf spin = new Quaternionf();
    private Player tracked;
    private long lastSeen;
    private Player display;
    private double targetX;
    private double targetY;
    private double targetZ;
    private float targetHeight;
    private float targetWidth;
    private float rotation = 1.0f;
    private float prevRotation;
    private float rotationSpeed = 1.0f;
    private boolean flip;
    private long hitStart;
    private double sweepEdge;
    private double sweepTail;

    void clear() {
        tracked = null;
        display = null;
        lastSeen = 0;
        shown.snap(0.0f);
        reset();
    }

    private void reset() {
        rotation = 1.0f;
        prevRotation = 0.0f;
        rotationSpeed = 1.0f;
        flip = false;
        hitStart = 0L;
    }

    private static boolean usable(Player player) {
        return !player.isRemoved() && player.isAlive();
    }

    private static boolean shown(Player player) {
        return usable(player) && !player.isInvisible();
    }

    /** An attack on a player: it becomes the target, and the pictures pulse if chosen. */
    void attacked(Entity target, Settings settings) {
        if (target instanceof Player player && shown(player) && player != Minecraft.getInstance().player) {
            tracked = player;
            lastSeen = System.currentTimeMillis();
            if (settings.hitAnimation() && marker(settings.look())) {
                hitStart = lastSeen;
            }
        }
    }

    static boolean marker(Look look) {
        return look == Look.CIRCLE || look == Look.SQUARE || look == Look.MODERN;
    }

    void tick(Minecraft minecraft, Settings settings) {
        long now = System.currentTimeMillis();
        if (minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() instanceof Player hovered
            && hovered != minecraft.player && usable(hovered)) {
            tracked = hovered;
            lastSeen = now;
        } else if (tracked != null && !usable(tracked) && now - lastSeen > HOLD_MILLIS) {
            tracked = null;
        }
        Player live = tracked != null && shown(tracked) && now - lastSeen <= HOLD_MILLIS ? tracked : null;
        if (live != null) {
            display = live;
        }
        prevRotation = rotation;
        Look look = settings.look();
        shown.run(live != null ? 1.0f : 0.0f, look == Look.RING ? RING_FADE_MILLIS : MARKER_FADE_MILLIS, now);
        if (live == null && shown.value() <= 0.0f) {
            display = null;
            reset();
        } else if (display != null && shown.value() > 0.0f && look != Look.RING) {
            spin();
        }
    }

    /** One tick of the pictures' spin: the speed swings between -25 and 25 and follows the fade. */
    private void spin() {
        if (shown.value() > 0.8f) {
            rotation += rotationSpeed;
            if (rotation >= 360.0f) {
                rotation -= 360.0f;
                prevRotation -= 360.0f;
            } else if (rotation <= -360.0f) {
                rotation += 360.0f;
                prevRotation += 360.0f;
            }
            if (rotationSpeed > 25.0f) {
                flip = true;
            }
            if (rotationSpeed < -25.0f) {
                flip = false;
            }
        }
        rotationSpeed = (flip ? rotationSpeed - 0.5f : rotationSpeed + 0.5f) * shown.value();
    }

    /** Smoothstep. */
    static float smoothStep(float t) {
        return t * t * (3.0f - 2.0f * t);
    }

    /** The hit pulse 0..1: up over 70 ms, back down over the next 450 ms. */
    static float hitFlash(long elapsed) {
        if (elapsed < 0 || elapsed >= HIT_MILLIS) {
            return 0.0f;
        }
        if (elapsed <= HIT_RISE_MILLIS) {
            return smoothStep(Mth.clamp((float) elapsed / HIT_RISE_MILLIS, 0.0f, 1.0f));
        }
        return 1.0f - smoothStep(Mth.clamp((float) (elapsed - HIT_RISE_MILLIS) / (HIT_MILLIS - HIT_RISE_MILLIS), 0.0f, 1.0f));
    }

    /** {@code from} towards {@code to} by {@code t}, per channel, truncated; RGB only. */
    static int blend(int from, int to, float t) {
        float k = Mth.clamp(t, 0.0f, 1.0f);
        float keep = 1.0f - k;
        int r = Mth.clamp((int) ((from >> 16 & 0xFF) * keep + (to >> 16 & 0xFF) * k), 0, 255);
        int g = Mth.clamp((int) ((from >> 8 & 0xFF) * keep + (to >> 8 & 0xFF) * k), 0, 255);
        int b = Mth.clamp((int) ((from & 0xFF) * keep + (to & 0xFF) * k), 0, 255);
        return r << 16 | g << 8 | b;
    }

    static double easeInOutQuad(double t) {
        return t < 0.5 ? 2.0 * t * t : 1.0 - Math.pow(-2.0 * t + 2.0, 2.0) * 0.5;
    }

    /**
     * Where the ring's bright edge is above the feet and how far its tail reaches from it, at
     * {@code now}: it sweeps up the body and back down once per 2000/speed ms (at least 350 ms),
     * easing in and out, the tail longest mid-sweep and trailing behind the edge.
     */
    void sweep(long now, double height, float speed) {
        double period = Math.max(2000.0 / speed, 350.0);
        double half = period * 0.5;
        double phase = now % (long) period;
        boolean down = phase > half;
        double t = phase / half;
        t = down ? t - 1.0 : 1.0 - t;
        t = easeInOutQuad(Mth.clamp(t, 0.0, 1.0));
        sweepTail = height / 1.2 * (t > 0.5 ? 1.0 - t : t) * (down ? -1.0 : 1.0);
        sweepEdge = height * t;
    }

    double sweepEdge() {
        return sweepEdge;
    }

    double sweepTail() {
        return sweepTail;
    }

    Player prepare(WorldRender.Context context, Settings settings, long now) {
        LocalPlayer self = Minecraft.getInstance().player;
        shown.update(now);
        float show = Mth.clamp(shown.value(), 0.0f, 1.0f);
        if (self == null || display == null || show <= 0.0f || display.isSpectator()
            || display.isInvisibleTo(self) || display.isInvisible()) {
            return null;
        }
        if (shown(display)) {
            Vec3 at = display.getPosition(context.partialTick());
            targetX = at.x;
            targetY = at.y;
            targetZ = at.z;
            targetHeight = display.getBbHeight();
            targetWidth = display.getBbWidth();
        }
        if (display.level() != self.level() || self.distanceToSqr(targetX, targetY, targetZ) > RANGE_SQ
            || !self.hasLineOfSight(display)) {
            return null;
        }
        Look look = settings.look();
        if (look == Look.RING) {
            return ringAlpha(RING_BRIGHT * show) > 0 ? display : null;
        }
        int alpha = settings.argb() >>> 24;
        if (look == Look.GHOSTS) {
            return alpha * show * Math.clamp(settings.ghostAlpha(), 0, 100) / 100f >= 1
                && GHOSTS.glow() != null ? display : null;
        }
        return alpha * show >= 1 && picture(look).type(WorldPipelines.Blend.ADD, true) != null ? display : null;
    }

    void render(WorldRender.Context context, Settings settings) {
        Minecraft minecraft = Minecraft.getInstance();
        float show = Mth.clamp(shown.value(), 0.0f, 1.0f);
        switch (settings.look()) {
            case RING -> ring(context, settings, show);
            case GHOSTS -> ghosts(context, minecraft.gameRenderer.getMainCamera(), settings, show);
            default -> marker(context, minecraft.gameRenderer.getMainCamera(), settings, show);
        }
    }

    private static WorldTexture picture(Look look) {
        return switch (look) {
            case SQUARE -> SQUARE;
            case MODERN -> MODERN;
            default -> CIRCLE;
        };
    }

    private void marker(WorldRender.Context context, Camera camera, Settings settings, float show) {
        int alpha = Mth.clamp((int) ((settings.argb() >>> 24) * show), 0, 255);
        WorldTexture texture = picture(settings.look());
        RenderType type = texture.type(WorldPipelines.Blend.ADD, true);
        if (alpha <= 0 || type == null) {
            return;
        }
        if (!settings.hitAnimation()) {
            hitStart = 0L;
        }
        float pulse = hitStart <= 0L ? 0.0f : hitFlash(System.currentTimeMillis() - hitStart);
        int rgb = blend(settings.argb(), DAMAGE_RED, pulse * HIT_RED_BLEND);
        int color = alpha << 24 | rgb;
        float angle = Mth.lerp(context.partialTick(), prevRotation, rotation);
        float size = settings.markerSize() * (1.0f + 0.5f * (1.0f - show)) * (1.0f - HIT_SHRINK * pulse);
        float half = size * 0.5f;
        Vec3 view = context.camera();
        PoseStack pose = context.pose();
        pose.pushPose();
        double x = targetX - view.x;
        double y = targetY - view.y + targetHeight * 0.5;
        double z = targetZ - view.z;
        double distanceSqr = x * x + y * y + z * z;
        // Put the billboard just in front of the visible body, and still obey the world depth.
        double forward = (0.5 * (targetWidth * (Math.abs(x) + Math.abs(z)) + targetHeight * Math.abs(y)) + 0.01)
            / Math.max(0.01, distanceSqr);
        double bodyOffset = 1.0 - Math.min(0.9, forward);
        pose.translate(x * bodyOffset, y * bodyOffset, z * bodyOffset);
        pose.mulPose(camera.rotation());
        pose.mulPose(spin.rotationZ((float) Math.toRadians(angle)));
        pose.translate(-half, -half, 0.0f);
        PoseStack.Pose last = pose.last();
        VertexConsumer consumer = context.buffers().getBuffer(type);
        consumer.addVertex(last, 0.0f, 0.0f, 0.0f).setUv(0.0f, 1.0f).setColor(color);
        consumer.addVertex(last, size, 0.0f, 0.0f).setUv(1.0f, 1.0f).setColor(color);
        consumer.addVertex(last, size, size, 0.0f).setUv(1.0f, 0.0f).setColor(color);
        consumer.addVertex(last, 0.0f, size, 0.0f).setUv(0.0f, 0.0f).setColor(color);
        pose.popPose();
    }

    private void ring(WorldRender.Context context, Settings settings, float show) {
        sweep(System.currentTimeMillis(), targetHeight, settings.ringSpeed());
        float radius = targetWidth * RING_RADIUS;
        Vec3 view = context.camera();
        float x = (float) (targetX - view.x);
        float z = (float) (targetZ - view.z);
        float edge = (float) (targetY - view.y + sweepEdge);
        float tail = (float) (edge + sweepTail);
        int rgb = settings.argb() & 0xFFFFFF;
        int bright = ringAlpha(RING_BRIGHT * show) << 24 | rgb;
        int faded = ringAlpha(RING_FADED * show) << 24 | rgb;
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer band = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
        for (int i = 0; i < RING_SEGMENTS; i++) {
            float x0 = x + ringX(i, radius);
            float z0 = z + ringZ(i, radius);
            float x1 = x + ringX(i + 1, radius);
            float z1 = z + ringZ(i + 1, radius);
            band.addVertex(pose, x0, edge, z0).setColor(bright);
            band.addVertex(pose, x0, tail, z0).setColor(faded);
            band.addVertex(pose, x1, tail, z1).setColor(faded);
            band.addVertex(pose, x1, edge, z1).setColor(bright);
        }
        // The reference hands 361 points to a line list: every other one-degree step is drawn.
        int outline = ringAlpha(RING_OUTLINE * show) << 24 | rgb;
        VertexConsumer lines = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_WIDE_LINES);
        for (int i = 0; i < RING_SEGMENTS; i++) {
            lines.addVertex(pose, x + ringX(i, radius), edge, z + ringZ(i, radius)).setColor(outline)
                .setNormal(pose, 0.0f, 1.0f, 0.0f).setLineWidth(RING_LINE_WIDTH);
        }
    }

    /** An alpha of {@code factor} of full, truncated; the colour's own alpha is replaced, as the reference does. */
    static int ringAlpha(float factor) {
        return Mth.clamp((int) (Mth.clamp(factor, 0.0f, 1.0f) * 255.0f), 0, 255);
    }

    private static float ringX(int i, float radius) {
        return (float) (Math.cos(Math.min(i, RING_SEGMENTS) * (Math.PI * 2) / RING_SEGMENTS) * radius);
    }

    private static float ringZ(int i, float radius) {
        return (float) (-Math.sin(Math.min(i, RING_SEGMENTS) * (Math.PI * 2) / RING_SEGMENTS) * radius);
    }

    private void ghosts(WorldRender.Context context, Camera camera, Settings settings, float show) {
        RenderType type = GHOSTS.glow();
        if (type == null) {
            return;
        }
        int rgb = settings.argb() & 0xFFFFFF;
        double clock = System.currentTimeMillis() * 0.0016 * settings.ghostSpeed();
        int chains = Mth.clamp(settings.ghostCount(), 1, 12);
        int length = Mth.clamp(settings.ghostLength(), 1, 128);
        float sizeScale = settings.ghostSize() / 0.13f;
        float width = targetWidth > 0.0f ? targetWidth : 0.6f;
        double radius = width * 1.5f * Math.max(0.5f, 1.2f - 0.5f * show) * (settings.ghostRadius() / 0.6f);
        float opacity = Mth.clamp(settings.ghostAlpha(), 0, 100) / 100.0f;
        double spacing = Math.PI * 2 / chains;
        double step = Math.toRadians(2.0);
        double height = targetHeight;
        int alpha = Mth.clamp((int) ((settings.argb() >>> 24) * show * opacity), 0, 255);
        int glowAlpha = Mth.clamp((int) (alpha * 0.05f), 0, 255);
        if (alpha <= 0) {
            return;
        }
        Vec3 view = context.camera();
        PoseStack pose = context.pose();
        VertexConsumer consumer = context.buffers().getBuffer(type);
        for (int chain = 0; chain < chains; chain++) {
            double offset = chain * spacing;
            for (int j = 0; j < length; j++) {
                float grow = j * 2.0f;
                double angle = clock + offset + j * step;
                double y = height / 1.5 + height / 3.0 * Math.sin(j * step * 0.5 + clock * 0.2 + offset * 0.5);
                float core = (0.13f + 0.005f * grow) * sizeScale;
                float glow = (0.7f + 0.005f * grow) * sizeScale;
                pose.pushPose();
                pose.translate(targetX - view.x + Math.sin(angle) * radius, targetY - view.y + y,
                    targetZ - view.z - Math.cos(angle) * radius);
                pose.mulPose(camera.rotation());
                pose.mulPose(spin.rotationZ((float) Math.toRadians(j * 17.0f)));
                PoseStack.Pose last = pose.last();
                if (glowAlpha > 0) {
                    sprite(consumer, last, glow * 0.5f, glowAlpha << 24 | rgb);
                }
                sprite(consumer, last, core * 0.5f, alpha << 24 | rgb);
                pose.popPose();
            }
        }
    }

    private static void sprite(VertexConsumer consumer, PoseStack.Pose pose, float half, int color) {
        consumer.addVertex(pose, -half, half, 0.0f).setUv(0.0f, 0.0f).setColor(color);
        consumer.addVertex(pose, half, half, 0.0f).setUv(1.0f, 0.0f).setColor(color);
        consumer.addVertex(pose, half, -half, 0.0f).setUv(1.0f, 1.0f).setColor(color);
        consumer.addVertex(pose, -half, -half, 0.0f).setUv(0.0f, 1.0f).setColor(color);
    }

    /**
     * The mark's fade: a run from the current value to 0 or 1 over a duration, easing out along a
     * quarter sine. A new run toward the value it is already running from or to is ignored until
     * the run ends, as in the reference.
     */
    static final class Fade {
        private long start;
        private long duration;
        private float from;
        private float to;
        private float value;

        void snap(float target) {
            value = target;
            from = target;
            to = target;
            duration = 0;
        }

        float value() {
            return value;
        }

        private boolean running(long now) {
            return duration > 0 && now - start < duration;
        }

        void run(float target, long millis, long now) {
            if (running(now) && (target == from || target == to || target == value)) {
                return;
            }
            duration = millis;
            start = now;
            from = value;
            to = target;
        }

        void update(long now) {
            if (running(now)) {
                double part = (double) (now - start) / duration;
                value = (float) (from + (to - from) * Math.sin(part * Math.PI / 2.0));
            } else {
                value = to;
            }
        }
    }
}
