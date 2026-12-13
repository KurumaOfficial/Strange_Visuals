package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.render.WorldPipelines;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.function.LongSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Style 2's Ghost ("Призрак"): while the player moves, copies of its hitbox are left behind
 * and fade - glowing boxes, or the player's skin on a card facing the camera.
 *
 * <p>A copy is left at most every 520-180 ms and 1.15-0.28 blocks, by the chosen trail density;
 * it grows from 88% to full size over the first fifth of its life, fades in over the first 18% and
 * out to the end. Copies around the camera are not drawn.
 */
public final class GhostFeature extends Feature implements WorldRender.Listener {

    /** What a copy looks like. */
    public enum Mode { BOXES, PLAYER }

    private final IntSetting trail = settings().integer("trail", 1, 1, 10);
    // the reference's 300-3000 ms (ADR-0501)
    private final IntSetting time = settings().integer("time", 950, 300, 3000);
    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.BOXES);
    private final BooleanSetting shaderFill = settings().when(() -> mode.value() == Mode.BOXES).bool("shaderfill", false);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings()
        .when(() -> mode.value() == Mode.BOXES && shaderFill.get())
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final BooleanSetting dashed = settings().when(() -> mode.value() == Mode.BOXES).bool("dashed", false);
    private final ColorSetting color = settings().color("color", 0xFF50FF78);
    private final BooleanSetting rainbow = settings().bool("rainbow", false);
    private final BooleanSetting onlyMoving = settings().bool("onlymoving", true);

    /** Test seams (ADR-0133): the clock and what is read of the player and the camera. */
    interface Viewer {
        /** Whether there is a player in a world. */
        boolean present();

        Vec3 motion();

        Vec3 position();

        AABB box();

        int ticks();

        float cameraYaw();

        float cameraPitch();

        RenderType skin();
    }

    private static final Viewer GAME = new Viewer() {
        private static LocalPlayer player() {
            return Minecraft.getInstance().player;
        }

        @Override
        public boolean present() {
            return player() != null && Minecraft.getInstance().level != null;
        }

        @Override
        public Vec3 motion() {
            return player().getDeltaMovement();
        }

        @Override
        public Vec3 position() {
            return player().position();
        }

        @Override
        public AABB box() {
            return player().getBoundingBox();
        }

        @Override
        public int ticks() {
            return player().tickCount;
        }

        @Override
        public float cameraYaw() {
            return Minecraft.getInstance().gameRenderer.getMainCamera().yRot();
        }

        @Override
        public float cameraPitch() {
            return Minecraft.getInstance().gameRenderer.getMainCamera().xRot();
        }

        @Override
        public RenderType skin() {
            return RenderTypes.entityTranslucent(player().getSkin().body().texturePath());
        }
    };

    /** Test seam (ADR-0133): the render types drawn into. */
    interface Layers {
        RenderType quads();

        RenderType lines();
    }

    private static final Layers GLOW = new Layers() {
        @Override
        public RenderType quads() {
            return WorldPipelines.GLOW_QUADS;
        }

        @Override
        public RenderType lines() {
            return WorldPipelines.GLOW_LINES;
        }
    };

    LongSupplier clock = System::currentTimeMillis;
    Viewer viewer = GAME;
    Layers layers = GLOW;

    private static final int[] SKIN_CORNERS = {0, 1, 3, 2};
    private static final int[] BOX_VERTICES = {
        0, 1, 5, 4, 2, 3, 7, 6,
        0, 1, 3, 2, 4, 5, 7, 6,
        0, 4, 6, 2, 1, 5, 7, 3
    };

    private record Trace(AABB bounds, long started, long duration) {
        float age(long now) {
            return Mth.clamp((float) (now - started) / (float) duration, 0f, 1f);
        }
    }

    private final List<Trace> history = new ArrayList<>();
    private WorldRender world;
    private long lastPlacedAt;
    private Vec3 lastPlacedPosition;

    public GhostFeature() {
        super("ghost", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        world = services.require(WorldRender.class);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
            world = null;
        }
        history.clear();
        lastPlacedAt = 0;
        lastPlacedPosition = null;
    }

    @Override
    public void render(WorldRender.Context context) {
        Viewer player = viewer;
        if (!player.present()) {
            return;
        }

        long now = clock.getAsLong();
        history.removeIf(entry -> entry.age(now) >= 1f);
        remember(player, now);
        if (history.isEmpty()) {
            return;
        }

        Vec3 eye = context.camera();
        float phase = (player.ticks() + context.partialTick()) * 0.05f;
        for (Trace entry : history) {
            float age = entry.age(now);
            if (age < 1f) {
                show(context, player, eye, entry.bounds(), age, phase, now);
            }
        }
    }

    private void remember(Viewer player, long now) {
        if (onlyMoving.get()) {
            Vec3 motion = player.motion();
            if (motion.x * motion.x + motion.z * motion.z < 0.0025) {
                return;
            }
        }

        float density = (trail.get() - 1f) / 9f;
        long pause = (long) Mth.lerp(density, 520f, 180f);
        double spacing = Mth.lerp(density, 1.15, 0.28);
        Vec3 position = player.position();
        if (now - lastPlacedAt >= pause &&
            (lastPlacedPosition == null || !(position.distanceTo(lastPlacedPosition) < spacing))) {
            history.add(new Trace(player.box(), now, time.get()));
            lastPlacedAt = now;
            lastPlacedPosition = position;
        }
    }

    private void show(WorldRender.Context context, Viewer player, Vec3 eye, AABB bounds, float age, float phase, long now) {
        float remaining = 1f - age;
        float opacity = JumpHitFeature.smoothStep(Math.min(age / 0.18f, 1f)) * (remaining * remaining);
        float growth = 0.88f + 0.12f * JumpHitFeature.easeOutExpo(Math.min(age / 0.20f, 1f));
        int tint = traceTint(bounds, phase, now);
        double cx = (bounds.minX + bounds.maxX) * 0.5;
        double cy = (bounds.minY + bounds.maxY) * 0.5;
        double cz = (bounds.minZ + bounds.maxZ) * 0.5;
        double halfX = (bounds.maxX - bounds.minX) * 0.5 * growth;
        double halfZ = (bounds.maxZ - bounds.minZ) * 0.5 * growth;
        double height = (bounds.maxY - bounds.minY) * growth;
        AABB presented = new AABB(cx - halfX, bounds.minY, cz - halfZ, cx + halfX, bounds.minY + height, cz + halfZ);
        if (containsClosed(presented, eye) || eye.distanceToSqr(cx, cy, cz) < 1.4 * 1.4) {
            return;
        }

        switch (mode.value()) {
            case PLAYER -> drawSkin(context, player, eye, presented, tint, (int) (210f * opacity));
            case BOXES -> drawBox(context, presented.move(-eye.x, -eye.y, -eye.z), tint, opacity, now);
        }
    }

    private int traceTint(AABB bounds, float phase, long now) {
        double diagonal = bounds.minX + bounds.minZ;
        if (mode.value() == Mode.BOXES && shaderFill.get()) {
            return shaderTheme.value().color(now, phase * 0.85 + diagonal * 0.42);
        }
        if (rainbow.get()) {
            float hue = (phase * 0.18f + (float) (diagonal * 0.08f)) % 1f;
            return Color.HSBtoRGB(hue, 0.85f, 1f);
        }
        return color.get();
    }

    private static boolean containsClosed(AABB bounds, Vec3 point) {
        return point.x >= bounds.minX && point.x <= bounds.maxX
            && point.y >= bounds.minY && point.y <= bounds.maxY
            && point.z >= bounds.minZ && point.z <= bounds.maxZ;
    }

    private static void drawSkin(WorldRender.Context context, Viewer player, Vec3 eye, AABB bounds, int tint, int alpha) {
        if (alpha <= 4) {
            return;
        }
        PoseStack pose = context.pose();
        pose.pushPose();
        double x = (bounds.minX + bounds.maxX) * 0.5 - eye.x;
        double z = (bounds.minZ + bounds.maxZ) * 0.5 - eye.z;
        pose.translate(x, bounds.minY - eye.y, z);
        pose.mulPose(Axis.YP.rotationDegrees(-player.cameraYaw()));
        pose.mulPose(Axis.XP.rotationDegrees(player.cameraPitch()));
        pose.scale((float) ((bounds.maxX - bounds.minX) * 1.22f), (float) ((bounds.maxY - bounds.minY) * 1.06f), 1f);

        VertexConsumer canvas = context.buffers().getBuffer(player.skin());
        Matrix4f matrix = pose.last().pose();
        int red = (tint >>> 16) & 255;
        int green = (tint >>> 8) & 255;
        int blue = tint & 255;
        for (int corner : SKIN_CORNERS) {
            float u = corner & 1;
            float v = corner >>> 1;
            canvas.addVertex(matrix, u - 0.5f, 1f - v, 0f)
                .setColor(red, green, blue, alpha).setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT).setNormal(0, 0, 1);
        }
        pose.popPose();
    }

    private void drawBox(WorldRender.Context context, AABB bounds, int tint, float opacity, long now) {
        boolean dashes = dashed.get();
        float shift = dashShift(now);
        Matrix4f matrix = context.pose().last().pose();
        int inside = (int) (78f * opacity);
        if (inside > 0) {
            faces(context.buffers().getBuffer(layers.quads()), matrix, bounds, tint, inside);
        }

        VertexConsumer edges = context.buffers().getBuffer(layers.lines());
        int line = (int) (165f * opacity);
        if (line > 0) {
            outline(edges, matrix, bounds, tint, line, dashes, shift);
        }
        int halo = (int) (90f * opacity);
        if (halo > 0) {
            outline(edges, matrix, bounds.inflate(0.02), JumpHitFeature.mixWhite(tint, 0.45f), halo, dashes, shift);
        }
    }

    private static void faces(VertexConsumer vertices, Matrix4f matrix, AABB bounds, int tint, int opacity) {
        float red = (tint >>> 16 & 255) / 255f;
        float green = (tint >>> 8 & 255) / 255f;
        float blue = (tint & 255) / 255f;
        float alpha = opacity / 255f;
        for (int index : BOX_VERTICES) {
            float x = (float) ((index & 1) == 0 ? bounds.minX : bounds.maxX);
            float y = (float) ((index & 2) == 0 ? bounds.minY : bounds.maxY);
            float z = (float) ((index & 4) == 0 ? bounds.minZ : bounds.maxZ);
            vertices.addVertex(matrix, x, y, z).setColor(red, green, blue, alpha);
        }
    }

    private static void outline(VertexConsumer lines, Matrix4f matrix, AABB bounds, int tint, int opacity,
                                boolean dashes, float shift) {
        float red = (tint >>> 16 & 255) / 255f;
        float green = (tint >>> 8 & 255) / 255f;
        float blue = (tint & 255) / 255f;
        float alpha = opacity / 255f;
        if (!dashes) {
            JumpHitFeature.outline(lines, matrix, bounds, red, green, blue, alpha);
            return;
        }
        float x1 = (float) bounds.minX;
        float y1 = (float) bounds.minY;
        float z1 = (float) bounds.minZ;
        float x2 = (float) bounds.maxX;
        float y2 = (float) bounds.maxY;
        float z2 = (float) bounds.maxZ;
        dashedEdge(lines, matrix, x1, y1, z1, x2, y1, z1, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x2, y1, z1, x2, y1, z2, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x2, y1, z2, x1, y1, z2, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x1, y1, z2, x1, y1, z1, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x1, y2, z1, x2, y2, z1, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x2, y2, z1, x2, y2, z2, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x2, y2, z2, x1, y2, z2, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x1, y2, z2, x1, y2, z1, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x1, y1, z1, x1, y2, z1, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x2, y1, z1, x2, y2, z1, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x2, y1, z2, x2, y2, z2, red, green, blue, alpha, shift);
        dashedEdge(lines, matrix, x1, y1, z2, x1, y2, z2, red, green, blue, alpha, shift);
    }

    /** Length of a dash and the distance from one dash's start to the next's, in blocks. */
    static final float DASH = 0.05f;
    static final float DASH_PERIOD = 0.075f;
    /** How many times a second the dashes run a whole period along the edges. */
    static final float DASH_RATE = 1.2f;

    /** How far the dashes have run along the edges at {@code now}: a part of a period that grows and wraps. */
    static float dashShift(long now) {
        return (float) (now / 1000.0 * DASH_RATE % 1.0) * DASH_PERIOD;
    }

    /**
     * An edge as dashes of {@link #DASH} every {@link #DASH_PERIOD}, run {@code shift} along it from the start
     * (the first dash is cut at the corner); the reference's marching outline.
     */
    private static void dashedEdge(VertexConsumer lines, Matrix4f matrix, float x1, float y1, float z1, float x2,
                                   float y2, float z2, float r, float g, float b, float a, float shift) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float dz = z2 - z1;
        float length = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length <= 0.001f) {
            return;
        }
        for (float at = -shift; at < length; at += DASH_PERIOD) {
            float from = Math.max(at, 0.0f);
            float to = Math.min(at + DASH, length);
            if (to > from) {
                float t0 = from / length;
                float t1 = to / length;
                lines.addVertex(matrix, x1 + dx * t0, y1 + dy * t0, z1 + dz * t0).setColor(r, g, b, a);
                lines.addVertex(matrix, x1 + dx * t1, y1 + dy * t1, z1 + dz * t1).setColor(r, g, b, a);
            }
        }
    }
}
