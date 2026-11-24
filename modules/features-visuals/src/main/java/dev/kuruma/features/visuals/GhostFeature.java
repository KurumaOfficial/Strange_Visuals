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
    private final IntSetting time = settings().integer("time", 950, 300, 3000);
    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.BOXES);
    private final BooleanSetting shaderFill = settings().when(() -> mode.value() == Mode.BOXES).bool("shaderfill", false);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings()
        .when(() -> mode.value() == Mode.BOXES && shaderFill.get())
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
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

    private final List<Copy> copies = new ArrayList<>();
    private WorldRender world;
    private long lastSpawn;
    private Vec3 lastSpawnPos;

    private record Copy(AABB box, long life, long spawned) {

        float progress(long now) {
            return Mth.clamp((float) (now - spawned) / (float) life, 0.0f, 1.0f);
        }
    }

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
        }
        world = null;
        copies.clear();
        lastSpawn = 0;
        lastSpawnPos = null;
    }

    @Override
    public void render(WorldRender.Context context) {
        Viewer player = viewer;
        if (!player.present()) {
            return;
        }
        long now = clock.getAsLong();
        spawn(player, now);
        if (copies.isEmpty()) {
            return;
        }
        Viewer camera = player;
        Vec3 view = context.camera();
        float clock = (player.ticks() + context.partialTick()) * 0.05f;
        for (int i = 0; i < copies.size(); i++) {
            Copy copy = copies.get(i);
            float progress = copy.progress(now);
            if (progress >= 1.0f) {
                copies.remove(i--);
                continue;
            }
            draw(context, camera, view, player, copy, progress, clock, now);
        }
    }

    /** The reference leaves copies as it draws, each frame. */
    private void spawn(Viewer player, long now) {
        copies.removeIf(copy -> copy.progress(now) >= 1.0f);
        if (onlyMoving.get()) {
            Vec3 motion = player.motion();
            if (motion.x * motion.x + motion.z * motion.z < 0.0025) {
                return;
            }
        }
        Vec3 position = player.position();
        float t = (trail.get() - 1.0f) / 9.0f;
        long delay = (long) Mth.lerp(t, 520.0f, 180.0f);
        double distance = Mth.lerp(t, 1.15, 0.28);
        if (now - lastSpawn < delay || lastSpawnPos != null && position.distanceTo(lastSpawnPos) < distance) {
            return;
        }
        copies.add(new Copy(player.box(), time.get(), now));
        lastSpawn = now;
        lastSpawnPos = position;
    }

    private void draw(WorldRender.Context context, Viewer camera, Vec3 view, Viewer player, Copy copy, float progress,
                      float clock, long now) {
        float fadeIn = Math.min(progress / 0.18f, 1.0f);
        float fadeOut = (1.0f - progress) * (1.0f - progress);
        float alphaCurve = JumpHitFeature.smoothStep(fadeIn) * fadeOut;
        float scale = 0.88f + 0.12f * JumpHitFeature.easeOutExpo(Math.min(progress / 0.20f, 1.0f));
        int rgb = colorOf(clock, copy.box(), now);

        AABB bb = copy.box();
        double cx = (bb.minX + bb.maxX) * 0.5;
        double cy = (bb.minY + bb.maxY) * 0.5;
        double cz = (bb.minZ + bb.maxZ) * 0.5;
        double hx = (bb.maxX - bb.minX) * 0.5 * scale;
        double hy = (bb.maxY - bb.minY) * scale;
        double hz = (bb.maxZ - bb.minZ) * 0.5 * scale;
        AABB scaled = new AABB(cx - hx, bb.minY, cz - hz, cx + hx, bb.minY + hy, cz + hz);
        if (inside(view, scaled) || view.distanceToSqr(cx, cy, cz) < 1.4 * 1.4) {
            return;
        }
        if (mode.value() == Mode.PLAYER) {
            card(context, camera, view, player, scaled, rgb, alphaCurve);
            return;
        }
        int fillA = (int) (78.0f * alphaCurve);
        int lineA = (int) (165.0f * alphaCurve);
        int glowA = (int) (90.0f * alphaCurve);
        AABB box = scaled.move(-view.x, -view.y, -view.z);
        Matrix4f matrix = context.pose().last().pose();
        if (fillA > 0) {
            fill(context.buffers().getBuffer(layers.quads()), matrix, box, rgb, fillA);
        }
        // Both outlines are one pixel wide, as the game draws the reference's wider ones.
        VertexConsumer lines = context.buffers().getBuffer(layers.lines());
        if (lineA > 0) {
            outline(lines, matrix, box, rgb, lineA);
        }
        if (glowA > 0) {
            outline(lines, matrix, box.inflate(0.02), JumpHitFeature.mixWhite(rgb, 0.45f), glowA);
        }
    }

    private static boolean inside(Vec3 point, AABB box) {
        return point.x >= box.minX && point.x <= box.maxX && point.y >= box.minY && point.y <= box.maxY
            && point.z >= box.minZ && point.z <= box.maxZ;
    }

    private int colorOf(float clock, AABB box, long now) {
        if (shaderFill.get() && mode.value() == Mode.BOXES) {
            return shaderTheme.value().color(now, clock * 0.85 + (box.minX + box.minZ) * 0.42);
        }
        if (rainbow.get()) {
            float hue = (clock * 0.18f + (float) ((box.minX + box.minZ) * 0.08f)) % 1.0f;
            return Color.HSBtoRGB(hue, 0.85f, 1.0f);
        }
        return color.get();
    }

    /** The player's whole skin texture on a card turned to the camera, tinted. */
    private static void card(WorldRender.Context context, Viewer camera, Vec3 view, Viewer player, AABB scaled, int rgb,
                             float alphaCurve) {
        int alpha = (int) (210.0f * alphaCurve);
        if (alpha <= 4) {
            return;
        }
        PoseStack pose = context.pose();
        pose.pushPose();
        pose.translate((scaled.minX + scaled.maxX) * 0.5 - view.x, scaled.minY - view.y, (scaled.minZ + scaled.maxZ) * 0.5 - view.z);
        pose.mulPose(Axis.YP.rotationDegrees(-camera.cameraYaw()));
        pose.mulPose(Axis.XP.rotationDegrees(camera.cameraPitch()));
        pose.scale((float) ((scaled.maxX - scaled.minX) * 1.22f), (float) ((scaled.maxY - scaled.minY) * 1.06f), 1.0f);
        Matrix4f matrix = pose.last().pose();
        VertexConsumer skin = context.buffers().getBuffer(player.skin());
        int r = rgb >> 16 & 0xFF;
        int g = rgb >> 8 & 0xFF;
        int b = rgb & 0xFF;
        float[][] corners = {{-0.5f, 1.0f, 0.0f, 0.0f}, {0.5f, 1.0f, 1.0f, 0.0f}, {0.5f, 0.0f, 1.0f, 1.0f}, {-0.5f, 0.0f, 0.0f, 1.0f}};
        for (float[] c : corners) {
            skin.addVertex(matrix, c[0], c[1], 0.0f).setColor(r, g, b, alpha).setUv(c[2], c[3])
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT).setNormal(0, 0, 1);
        }
        pose.popPose();
    }

    private static void fill(VertexConsumer quads, Matrix4f m, AABB bb, int rgb, int alpha) {
        float r = (rgb >> 16 & 0xFF) / 255.0f;
        float g = (rgb >> 8 & 0xFF) / 255.0f;
        float b = (rgb & 0xFF) / 255.0f;
        float a = alpha / 255.0f;
        float x1 = (float) bb.minX;
        float y1 = (float) bb.minY;
        float z1 = (float) bb.minZ;
        float x2 = (float) bb.maxX;
        float y2 = (float) bb.maxY;
        float z2 = (float) bb.maxZ;
        float[][] faces = {
            {x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2}, {x1, y2, z1, x2, y2, z1, x2, y2, z2, x1, y2, z2},
            {x1, y1, z1, x2, y1, z1, x2, y2, z1, x1, y2, z1}, {x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2},
            {x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1}, {x2, y1, z1, x2, y1, z2, x2, y2, z2, x2, y2, z1}};
        for (float[] f : faces) {
            for (int i = 0; i < 12; i += 3) {
                quads.addVertex(m, f[i], f[i + 1], f[i + 2]).setColor(r, g, b, a);
            }
        }
    }

    private static void outline(VertexConsumer lines, Matrix4f m, AABB bb, int rgb, int alpha) {
        JumpHitFeature.outline(lines, m, bb, (rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb & 0xFF) / 255.0f,
            alpha / 255.0f);
    }
}
