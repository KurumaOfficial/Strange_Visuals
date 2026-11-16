package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The reference's TargetRender: marks the living entity under the crosshair. Legacy - a spinning
 * marker texture facing the camera; Circle - a ring running up and down the target with a glowing
 * band trailing it; Ghosts - glowing orbs orbiting the target in trails. It fades in and out, turns
 * red as the target is hurt and can keep marking a lost target for a while.
 */
public final class TargetRenderFeature extends Feature implements WorldRender.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum RenderKind { LEGACY, CIRCLE, GHOSTS }

    public enum LegacyTexture {
        AMOGUS("amongus"), BO("bo"), CAPTURE("capture"), JEKA("jeka"), MARKER("marker"), SCIFI("scifi"),
        SIMPLE("simple"), SKULL("skull"), VEGAS("vegas"), ROCKFLY("rockfly");

        final WorldTexture texture;

        LegacyTexture(String file) {
            texture = WorldTexture.classpath("/assets/kuruma/textures/targetrender/legacy/" + file + ".png");
        }
    }

    public enum GhostTexture {
        BLOOM("bloom"), SOFT("bloom_soft");

        final WorldTexture texture;

        GhostTexture(String file) {
            texture = WorldTexture.classpath("/assets/kuruma/textures/targetrender/" + file + ".png");
        }
    }

    public enum GhostBlend {
        SMOKE(WorldPipelines.Blend.SCREEN), PLASMA(WorldPipelines.Blend.ADD);

        final WorldPipelines.Blend blend;

        GhostBlend(WorldPipelines.Blend blend) {
            this.blend = blend;
        }
    }

    public enum Trajectory { STANDARD, SPIRAL, ATOMIC }

    private static final int CIRCLE_SEGMENTS = 90;
    private static final float CIRCLE_LINE_WIDTH = 3;
    private static final long FADE_MILLIS = 500;

    private final GroupSetting colors = settings().group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<RenderKind> kind = settings().enumValue("rendertype", RenderKind.class, RenderKind.LEGACY);
    private final GroupSetting legacy = settings().when(() -> kind.value() == RenderKind.LEGACY).group("legacy");
    private final EnumSetting<LegacyTexture> legacyTexture = settings().in(legacy)
        .enumValue("legacytexture", LegacyTexture.class, LegacyTexture.CAPTURE);
    private final BooleanSetting optimalAim = settings().in(legacy).bool("optimalaim", false);
    private final BooleanSetting staticMode = settings().in(legacy).bool("staticmode", false);
    private final FloatSetting legacySize = settings().in(legacy).floating("legacysize", 1.0f, 0.5f, 1.5f);
    private final GroupSetting ghosts = settings().when(() -> kind.value() == RenderKind.GHOSTS).group("ghosts");
    private final GroupSetting ghostsVisual = settings().in(ghosts).group("ghostsvisual");
    private final EnumSetting<GhostTexture> ghostTexture = settings().in(ghostsVisual)
        .enumValue("ghoststexture", GhostTexture.class, GhostTexture.SOFT);
    private final EnumSetting<GhostBlend> ghostBlend = settings().in(ghostsVisual)
        .enumValue("ghostsblend", GhostBlend.class, GhostBlend.PLASMA);
    private final GroupSetting ghostsAnimation = settings().in(ghosts).group("ghostsanimation");
    private final FloatSetting ghostLength = settings().in(ghostsAnimation).floating("ghostslength", 1.3f, 0.5f, 1.5f);
    private final EnumSetting<Trajectory> trajectory = settings().in(ghostsAnimation)
        .enumValue("ghoststrajectory", Trajectory.class, Trajectory.STANDARD);
    private final GroupSetting ghostsSize = settings().in(ghosts).group("ghostssize");
    private final FloatSetting radiusModifier = settings().in(ghostsSize).floating("ghostsradiusmodifier", 1.6f, 0.5f, 2.0f);
    /** Size at the head of each trail (the reference's id names it the start). */
    private final FloatSetting headSize = settings().in(ghostsSize).floating("ghostsstartsize", 0.1f, 0.1f, 1.0f);
    /** Size at the tail of each trail. */
    private final FloatSetting tailSize = settings().in(ghostsSize).floating("ghostsendsize", 0.7f, 0.1f, 1.0f);
    private final IntSetting ghostCount = settings().in(ghostsSize).integer("ghostscount", 4, 1, 8);
    private final IntSetting subdivision = settings().in(ghostsSize).integer("ghostssubdivision", 5, 1, 8);
    private final GroupSetting behavior = settings().group("behavior");
    private final FloatSetting followTime = settings().in(behavior).floating("followtime", 0, 0, 10);
    private final FloatSetting speed = settings().in(behavior).floating("speedmod", 0.5f, 0.5f, 2.0f);
    private final FloatSetting maxDistance = settings().in(behavior).floating("maxdistance", 64, 16, 128);

    private final Quaternionf rotation = new Quaternionf();
    private final Vector3f corner = new Vector3f();
    private final Vector3f normal = new Vector3f();
    private final int[] legacyColors = new int[4];
    private final float[] ringX = new float[CIRCLE_SEGMENTS + 1];
    private final float[] ringZ = new float[CIRCLE_SEGMENTS + 1];
    private final int[] ringColors = new int[CIRCLE_SEGMENTS + 1];
    private WorldRender world;
    private ClientTheme theme;

    private LivingEntity target;
    private LivingEntity lastTarget;
    private long lastTargetTime;
    /** The fade's linear progress, 0 hidden to 1 shown; eased on output. */
    private float shown;
    private long lastFrame;
    private float spin = 1;
    private float spinSpeed = 1;
    private float previousSpin;
    private boolean slowing;
    private float circleStep;
    private float previousCircleStep;

    public TargetRenderFeature() {
        super("targetrender", FeatureCategory.VISUALS);
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        target = null;
        lastTarget = null;
        lastTargetTime = 0;
        shown = 0;
        lastFrame = 0;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }
        LivingEntity previous = target;
        target = null;
        if (minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity entity
            && entity.isAlive() && !entity.isDeadOrDying() && minecraft.player.distanceTo(entity) <= maxDistance.get()) {
            target = entity;
        }
        if (previous != null && target == null) {
            lastTargetTime = System.currentTimeMillis();
        }
        // The marker's spin speeds up one way, then the other; the ring steps up and down.
        float modifier = speed.get();
        previousSpin = spin;
        spin += spinSpeed * modifier;
        if (spinSpeed > 25) {
            slowing = true;
        }
        if (spinSpeed < -25) {
            slowing = false;
        }
        spinSpeed += slowing ? -0.5f * modifier : 0.5f * modifier;
        previousCircleStep = circleStep;
        circleStep += 0.15f * modifier;
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        long nanos = System.nanoTime();
        float frame = lastFrame == 0 ? 0 : (nanos - lastFrame) / 1e6f / FADE_MILLIS;
        lastFrame = nanos;
        if (minecraft.player == null) {
            return;
        }
        boolean show = target != null && context.frustum().isVisible(target.getBoundingBox());
        if (target == null && lastTarget != null) {
            show = System.currentTimeMillis() - lastTargetTime < (long) (followTime.get() * 1000)
                && context.frustum().isVisible(lastTarget.getBoundingBox())
                && lastTarget.isAlive() && !lastTarget.isDeadOrDying();
        }
        shown = Math.clamp(shown + (show ? frame : -frame), 0, 1);
        if (target != null) {
            lastTarget = target;
        }
        if (lastTarget == null || shown == 0 && !show) {
            return;
        }
        float fade = shown * (2 - shown);
        float partial = context.partialTick();
        float red = Math.clamp((lastTarget.hurtTime - partial) / 10.0f, 0, 1);
        int[] palette = palette();
        long now = System.currentTimeMillis();
        switch (kind.value()) {
            case LEGACY -> legacy(context, minecraft, fade, red, palette, now);
            case CIRCLE -> circle(context, fade, red, palette, now);
            case GHOSTS -> ghosts(context, minecraft, fade, red, palette, now);
        }
    }

    private int[] palette() {
        if (!custom()) {
            return null;
        }
        int count = colorCount.value().ordinal() + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    private int accent(int offset, long now) {
        return ColorCycles.accentFade(theme.accent() | 0xFF000000, offset, now);
    }

    /** The reference's straight blend, each channel truncated. */
    private static int lerp(int from, int to, float t) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= (int) (a + (b - a) * t) << shift;
        }
        return result;
    }

    /** Builds the camera-facing frame: local x, y and the reference's half turn about the view's up. */
    private void billboard(Camera camera) {
        rotation.set(camera.rotation());
    }

    /** The world offset of local billboard point ({@code x}, {@code y}), into {@link #corner}. */
    private Vector3f facing(float x, float y) {
        // The reference undoes the view's turn, which leaves the quad mirrored left to right.
        return rotation.transform(corner.set(-x, y, 0));
    }

    private void legacy(WorldRender.Context context, Minecraft minecraft, float fade, float red, int[] palette, long now) {
        LivingEntity entity = lastTarget;
        RenderType type = legacyTexture.value().texture.type(WorldPipelines.Blend.ADD, !minecraft.player.hasLineOfSight(entity));
        if (type == null) {
            return;
        }
        float partial = context.partialTick();
        Vec3 camera = context.camera();
        Vec3 at;
        if (optimalAim.get()) {
            Vec3 eye = minecraft.player.getEyePosition(partial);
            AABB box = entity.getBoundingBox();
            at = new Vec3(Math.clamp(eye.x, box.minX, box.maxX), Math.clamp(eye.y, box.minY, box.maxY),
                Math.clamp(eye.z, box.minZ, box.maxZ));
        } else {
            at = entity.getPosition(partial).add(0, entity.getBoundingBox().getYsize() / 2, 0);
        }
        float x = (float) (at.x - camera.x);
        float y = (float) (at.y - camera.y);
        float z = (float) (at.z - camera.z);
        float size = (2.2f - fade) * legacySize.get();
        float half = size / 2;
        double angle = Math.toRadians(staticMode.get() ? -90 : previousSpin + (spin - previousSpin) * partial);
        float cos = (float) Math.cos(angle);
        float sin = (float) Math.sin(angle);
        legacyColors[0] = ColorCycles.fade(legacyColor(22, red, palette, now), fade);
        legacyColors[1] = ColorCycles.fade(legacyColor(0, red, palette, now), fade);
        legacyColors[2] = ColorCycles.fade(legacyColor(45, red, palette, now), fade);
        legacyColors[3] = ColorCycles.fade(legacyColor(67, red, palette, now), fade);
        billboard(minecraft.gameRenderer.getMainCamera());
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer consumer = context.buffers().getBuffer(type);
        // Corners, texture coordinates and colours as the reference lays them.
        legacyVertex(consumer, pose, x, y, z, cos, sin, -half, half, 0, 0, legacyColors[0]);
        legacyVertex(consumer, pose, x, y, z, cos, sin, half, half, 0, 1, legacyColors[1]);
        legacyVertex(consumer, pose, x, y, z, cos, sin, half, -half, 1, 1, legacyColors[3]);
        legacyVertex(consumer, pose, x, y, z, cos, sin, -half, -half, 1, 0, legacyColors[2]);
    }

    private void legacyVertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float cos, float sin,
                              float u, float v, float texU, float texV, int color) {
        Vector3f offset = facing(u * cos - v * sin, u * sin + v * cos);
        consumer.addVertex(pose, x + offset.x, y + offset.y, z + offset.z).setUv(texU, texV).setColor(color);
    }

    private int legacyColor(int index, float red, int[] palette, long now) {
        int color = palette != null ? palette[index % palette.length] : accent(index * 4, now);
        return ColorCycles.towardsRed(color, red);
    }

    private void circle(WorldRender.Context context, float fade, float red, int[] palette, long now) {
        LivingEntity entity = lastTarget;
        float partial = context.partialTick();
        Vec3 camera = context.camera();
        Vec3 at = entity.getPosition(partial);
        float x = (float) (at.x - camera.x);
        float y = (float) (at.y - camera.y);
        float z = (float) (at.z - camera.z);
        double step = previousCircleStep + (circleStep - previousCircleStep) * partial;
        float width = entity.getBbWidth() * 0.9f;
        float height = entity.getBbHeight();
        float ring = (float) ((1 + Math.sin(step)) / 2 * height);
        float band = (float) ((1 + Math.sin(step - 0.45)) / 2 * height);
        for (int i = 0; i <= CIRCLE_SEGMENTS; i++) {
            double angle = i * Math.PI * 2 / CIRCLE_SEGMENTS;
            ringX[i] = (float) (Math.cos(angle) * width);
            ringZ[i] = (float) (-Math.sin(angle) * width);
            ringColors[i] = circleColor(i, red, palette, now);
        }
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
        for (int i = 0; i < CIRCLE_SEGMENTS; i++) {
            int top = ColorCycles.fade(ringColors[i], 0.6f * fade);
            int nextTop = ColorCycles.fade(ringColors[i + 1], 0.6f * fade);
            quads.addVertex(pose, x + ringX[i], y + ring, z + ringZ[i]).setColor(top);
            quads.addVertex(pose, x + ringX[i], y + band, z + ringZ[i]).setColor(ringColors[i] & 0x00FFFFFF);
            quads.addVertex(pose, x + ringX[i + 1], y + band, z + ringZ[i + 1]).setColor(ringColors[i + 1] & 0x00FFFFFF);
            quads.addVertex(pose, x + ringX[i + 1], y + ring, z + ringZ[i + 1]).setColor(nextTop);
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        for (int i = 0; i < CIRCLE_SEGMENTS; i++) {
            int color = ColorCycles.fade(ringColors[i], fade);
            normal.set(ringX[i + 1] - ringX[i], 0, ringZ[i + 1] - ringZ[i]).normalize();
            lines.addVertex(pose, x + ringX[i], y + ring, z + ringZ[i]).setColor(color)
                .setNormal(pose, normal).setLineWidth(CIRCLE_LINE_WIDTH);
            lines.addVertex(pose, x + ringX[i + 1], y + ring, z + ringZ[i + 1]).setColor(color)
                .setNormal(pose, normal).setLineWidth(CIRCLE_LINE_WIDTH);
        }
    }

    private int circleColor(int segment, float red, int[] palette, long now) {
        if (palette == null) {
            return ColorCycles.towardsRed(accent(segment * 4, now), red);
        }
        float span = 360.0f / palette.length;
        float degree = segment * 360.0f / CIRCLE_SEGMENTS;
        int first = (int) (degree / span) % palette.length;
        int second = (first + 1) % palette.length;
        return ColorCycles.towardsRed(lerp(palette[first], palette[second], degree % span / span), red);
    }

    private int ghostColor(float position, float red, int[] palette, long now) {
        if (palette == null) {
            return ColorCycles.towardsRed(accent((int) (position * 180.0f), now), red);
        }
        if (palette.length == 1) {
            return ColorCycles.towardsRed(palette[0], red);
        }
        float scaled = Math.clamp(position, 0, 1) * (palette.length - 1);
        int segment = Math.min((int) Math.floor(scaled), palette.length - 2);
        return ColorCycles.towardsRed(lerp(palette[segment], palette[segment + 1], scaled - segment), red);
    }

    private void ghosts(WorldRender.Context context, Minecraft minecraft, float fade, float red, int[] palette, long now) {
        RenderType type = ghostTexture.value().texture.type(ghostBlend.value().blend, true);
        if (type == null) {
            return;
        }
        LivingEntity entity = lastTarget;
        float partial = context.partialTick();
        Vec3 camera = context.camera();
        Vec3 at = entity.getPosition(partial);
        double vx = at.x - camera.x;
        double vy = at.y - camera.y;
        double vz = at.z - camera.z;
        double time = minecraft.player.tickCount - 1 + partial;
        float speedModifier = speed.get();
        float halfHeight = entity.getBbHeight() / 2 + 0.1f;
        float width = entity.getBbWidth();
        float radius = radiusModifier.get();
        Trajectory path = trajectory.value();
        int count = ghostCount.get();
        int length = Math.round(10 * ghostLength.get());
        int subdivisions = subdivision.get();
        float head = headSize.get();
        float tail = tailSize.get();
        double phaseStep = Math.toRadians(360.0 / count);
        billboard(minecraft.gameRenderer.getMainCamera());
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer consumer = context.buffers().getBuffer(type);
        for (int j = 0; j < count; j++) {
            double phase = phaseStep * j;
            double cosX = 0, sinX = 0, cosY = 0, sinY = 0, cosZ = 0, sinZ = 0;
            if (path == Trajectory.ATOMIC) {
                double angleX = phase + time * 0.02;
                double angleY = phase * 1.618 + time * 0.024;
                double angleZ = phase * 2.618 + time * 0.016;
                cosX = Math.cos(angleX);
                sinX = Math.sin(angleX);
                cosY = Math.cos(angleY);
                sinY = Math.sin(angleY);
                cosZ = Math.cos(angleZ);
                sinZ = Math.sin(angleZ);
            }
            for (int i = 0; i < length; i++) {
                for (int sub = 0; sub < subdivisions; sub++) {
                    float step = i + (float) sub / subdivisions;
                    float position = 1.0f - step / length;
                    double ox;
                    double oy;
                    double oz;
                    switch (path) {
                        case SPIRAL -> {
                            double radians = ((step / 2F + time * speedModifier) * length + Math.toDegrees(phase)) * Math.PI / 180.0;
                            double wobble = Math.sin((time * 2.5f * speedModifier + step * (j + halfHeight)) * 2 * Math.PI / 180.0) / 2;
                            ox = Math.cos(radians) * width * radius;
                            oy = halfHeight + wobble;
                            oz = Math.sin(radians) * width * radius;
                        }
                        case STANDARD -> {
                            int perOrbit = (count + 2) / 3;
                            double orbitPhase = (j / 3) * Math.PI * 2.0 / perOrbit;
                            double radians = (time * speedModifier + step * 0.5) * 0.3 + orbitPhase;
                            double r = width * radius * 0.7;
                            double s = Math.sin(radians) * r;
                            double c = Math.cos(radians) * r;
                            switch (j % 3) {
                                case 0 -> { ox = s; oy = c; oz = -c; }
                                case 1 -> { ox = -s; oy = s; oz = -c; }
                                default -> { ox = s; oy = -c; oz = -c; }
                            }
                            oy += halfHeight;
                        }
                        default -> {
                            double radians = (time * speedModifier + step * 0.5) * 0.15 + phase;
                            double orbit = radians * 2.0 + j;
                            double bx = Math.cos(orbit) * width * radius;
                            double by = Math.sin(orbit) * width * radius;
                            double bz = 0;
                            double ty = by * cosX - bz * sinX;
                            double tz = by * sinX + bz * cosX;
                            by = ty;
                            bz = tz;
                            double tx = bx * cosY + bz * sinY;
                            tz = -bx * sinY + bz * cosY;
                            bx = tx;
                            ox = bx * cosZ - by * sinZ;
                            oy = bx * sinZ + by * cosZ + halfHeight;
                            oz = tz;
                        }
                    }
                    int color = ColorCycles.fade(ghostColor(position, red, palette, now), position * fade);
                    float half = (tail + (head - tail) * position) * fade / 2;
                    float x = (float) (vx + ox);
                    float y = (float) (vy + oy);
                    float z = (float) (vz + oz);
                    ghostVertex(consumer, pose, x, y, z, -half, half, 0, 1, color);
                    ghostVertex(consumer, pose, x, y, z, half, half, 1, 1, color);
                    ghostVertex(consumer, pose, x, y, z, half, -half, 1, 0, color);
                    ghostVertex(consumer, pose, x, y, z, -half, -half, 0, 0, color);
                }
            }
        }
    }

    private void ghostVertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z,
                             float u, float v, float texU, float texV, int color) {
        Vector3f offset = facing(u, v);
        consumer.addVertex(pose, x + offset.x, y + offset.y, z + offset.z).setUv(texU, texV).setColor(color);
    }
}
